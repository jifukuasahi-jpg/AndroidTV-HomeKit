package uk.org.fancy.AndroidTvHomeKit;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;

import io.github.hapjava.accessories.TelevisionAccessory;
import io.github.hapjava.characteristics.impl.television.RemoteKeyEnum;
import io.github.hapjava.server.impl.HomekitServer;
import io.github.hapjava.server.impl.HomekitStandaloneAccessoryServer;

import java.math.BigInteger;
import java.util.concurrent.CompletableFuture;

public class HomeKitService extends Service {
    private static final String CHANNEL_ID = "HomeKitTvChannel";
    private HomekitStandaloneAccessoryServer homekitServer;
    private UniversalTvController tvController;

    @Override
    public void onCreate() {
        super.onCreate();
        tvController = new UniversalTvController();
        createNotificationChannel();
        Notification notification = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("HomeKit TV (D0480)")
                .setContentText("Apple TV Remote 待機中")
                .setSmallIcon(android.R.drawable.ic_media_play)
                .build();
        startForeground(1, notification);
        startHomeKitServer();
    }

    private void startHomeKitServer() {
        new Thread(() -> {
            try {
                // PIN: 111-11-111, ポート: 9123
                HomekitServer server = new HomekitServer(9123);
                SimpleAuthInfo authInfo = new SimpleAuthInfo("111-11-111", "AA:BB:CC:DD:EE:FF",
                        HomekitServer.generateKey(), BigInteger.valueOf(123456));

                // テレビアクセサリ定義（iPhone/iPadのApple TV Remoteと連動）
                D0480TelevisionAccessory tvAccessory = new D0480TelevisionAccessory(tvController);
                homekitServer = server.createStandalone(authInfo, tvAccessory);
                homekitServer.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID, "HomeKit TV Service", NotificationManager.IMPORTANCE_LOW);
            getSystemService(NotificationManager.class).createNotificationChannel(channel);
        }
    }
}

package uk.org.fancy.AndroidTvHomeKit;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String DEFAULT_PIN = "111-11-111";
    private static final String SETUP_URI = "X-HM://0023ISYWY1111"; // HomeKitペアリング用URI

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView statusText = findViewById(R.id.status_text);
        TextView pinText = findViewById(R.id.pin_text);
        ImageView qrImage = findViewById(R.id.qr_image);

        pinText.setText("PINコード: " + DEFAULT_PIN);

        try {
            // 1. Philips専用APIのチェックをスキップし、直接HomeKitサービスを起動
            Intent serviceIntent = new Intent(this, HomeKitService.class);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                startForegroundService(serviceIntent);
            } else {
                startService(serviceIntent);
            }

            // 2. ペアリング用QRコードを生成して画面に表示
            Bitmap qrBitmap = QrCodeGenerator.generate(SETUP_URI, 512, 512);
            if (qrBitmap != null) {
                qrImage.setImageBitmap(qrBitmap);
            }
            statusText.setText("状態: HomeKit待機中 (D0480汎用モード)\niPhone/iPadの「ホーム」アプリで読み取ってください");

        } catch (Exception e) {
            // クラッシュを防ぎ、画面上にエラー理由を表示
            statusText.setText("起動エラー: " + e.getMessage());
            Toast.makeText(this, "初期化中にエラーが発生しました", Toast.LENGTH_LONG).show();
        }
    }
}

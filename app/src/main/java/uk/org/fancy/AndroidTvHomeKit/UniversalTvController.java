package uk.org.fancy.AndroidTvHomeKit;

import android.util.Log;
import java.io.OutputStream;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UniversalTvController {
    private static final String TAG = "UniversalTvController";
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    // Apple TV Remoteのキー入力をAndroid TVのKeyEvent番号に変換
    public void sendRemoteKey(int homeKitKey) {
        int androidKeyCode;
        switch (homeKitKey) {
            case 4:  // Up
                androidKeyCode = 19; // KEYCODE_DPAD_UP
                break;
            case 5:  // Down
                androidKeyCode = 20; // KEYCODE_DPAD_DOWN
                break;
            case 6:  // Left
                androidKeyCode = 21; // KEYCODE_DPAD_LEFT
                break;
            case 7:  // Right
                androidKeyCode = 22; // KEYCODE_DPAD_RIGHT
                break;
            case 8:  // Select (決定)
                androidKeyCode = 23; // KEYCODE_DPAD_CENTER
                break;
            case 9:  // Back (戻る)
                androidKeyCode = 4;  // KEYCODE_BACK
                break;
            case 11: // Play / Pause
                androidKeyCode = 85; // KEYCODE_MEDIA_PLAY_PAUSE
                break;
            case 15: // Information / Home
                androidKeyCode = 3;  // KEYCODE_HOME
                break;
            default:
                Log.w(TAG, "未対応のキーコード: " + homeKitKey);
                return;
        }
        executeKeyEvent(androidKeyCode);
    }

    // 音量ボタン（iPhone/iPadの側面ボタン連動）
    public void sendVolume(boolean up) {
        executeKeyEvent(up ? 24 : 25); // 24: VOLUME_UP, 25: VOLUME_DOWN
    }

    // D0480自身（ローカルADBポート5555）へキーイベントを送信
    private void executeKeyEvent(int keyCode) {
        executor.execute(() -> {
            try {
                // ※実際のビルド時は jadb や dadb などの軽量Java ADBライブラリで
                // "127.0.0.1:5555" に接続して "input keyevent " + keyCode を実行
                Process process = Runtime.getRuntime().exec(new String[]{"sh", "-c", "input keyevent " + keyCode});
                process.waitFor();
            } catch (Exception e) {
                Log.e(TAG, "キー送信エラー（ローカルADB接続を確認してください）", e);
            }
        });
    }
}

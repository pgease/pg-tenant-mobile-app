package in.pgease.tenant;

import android.os.Build;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;

/** Brand-coloured system bars that stay clear of the WebView on Android 15+. */
public final class SystemBarStyling {

    public static final int BRAND = 0xFF008080;

    private SystemBarStyling() {}

    public static void enable(ComponentActivity activity) {
        EdgeToEdge.enable(activity, SystemBarStyle.dark(BRAND), SystemBarStyle.dark(BRAND));
        Window window = activity.getWindow();
        window.setStatusBarColor(BRAND);
        window.setNavigationBarColor(BRAND);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            window.setStatusBarContrastEnforced(false);
            window.setNavigationBarContrastEnforced(false);
        }
        WindowInsetsControllerCompat controller = WindowCompat.getInsetsController(window, window.getDecorView());
        controller.setAppearanceLightStatusBars(false);
        controller.setAppearanceLightNavigationBars(false);
    }
}

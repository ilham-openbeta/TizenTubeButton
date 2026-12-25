package id.web.ilham.tizentubebutton;

import android.accessibilityservice.AccessibilityService;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityEvent;

/** Catches the YouTube key (F1 on the ZTERCR21 remote) before the system's global key handler sees it. */
public class ButtonService extends AccessibilityService {
    private static final String TARGET = "io.gh.reisxd.tizentube.cobalt";

    @Override
    protected boolean onKeyEvent(KeyEvent event) {
        if (event.getKeyCode() != KeyEvent.KEYCODE_F1) return false;
        Intent launch = getPackageManager().getLeanbackLaunchIntentForPackage(TARGET);
        // Without TizenTube the button keeps its normal behaviour.
        if (launch == null) return false;
        if (event.getAction() == KeyEvent.ACTION_DOWN && event.getRepeatCount() == 0) {
            startActivity(launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
        }
        return true;
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {}

    @Override
    public void onInterrupt() {}
}

package id.web.ilham.tizentubebutton;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.Activity;
import android.app.SearchManager;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.provider.Settings;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

/** Launcher screen: shows whether the accessibility service and the search card are on. */
public class MainActivity extends Activity {
    private static final int ON = 1;
    private static final int OFF = 0;
    private static final int UNKNOWN = -1;

    private TextView accessibilityStatus;
    private TextView accessibilityDetail;
    private TextView searchStatus;
    private TextView searchDetail;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);

        accessibilityStatus = findViewById(R.id.accessibility_status);
        accessibilityDetail = findViewById(R.id.accessibility_detail);
        searchStatus = findViewById(R.id.search_status);
        searchDetail = findViewById(R.id.search_detail);

        Button openAccessibility = findViewById(R.id.open_accessibility);
        openAccessibility.setOnClickListener(v -> open(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        Button openSearch = findViewById(R.id.open_search);
        openSearch.setOnClickListener(v -> openSearchSettings());
        Button checkAgain = findViewById(R.id.check_again);
        checkAgain.setOnClickListener(v -> refresh());
    }

    @Override
    protected void onResume() {
        super.onResume();
        refresh();
    }

    /** Runs on resume too, so the screen updates after the user changes a setting. */
    private void refresh() {
        boolean accessibilityOn = isAccessibilityOn();
        show(accessibilityStatus, accessibilityDetail, accessibilityOn ? ON : OFF,
                accessibilityOn ? R.string.accessibility_detail_on : R.string.accessibility_detail_off);

        int search = searchStatus();
        show(searchStatus, searchDetail, search,
                search == ON ? R.string.search_detail_on
                        : search == OFF ? R.string.search_detail_off : R.string.search_detail_unknown);
    }

    private void show(TextView statusView, TextView detailView, int status, int detailText) {
        statusView.setText(status == ON ? R.string.status_on
                : status == OFF ? R.string.status_off : R.string.status_check);
        statusView.setTextColor(getColor(status == ON ? R.color.status_on
                : status == OFF ? R.color.status_off : R.color.status_check));
        detailView.setText(detailText);
    }

    private boolean isAccessibilityOn() {
        AccessibilityManager manager = (AccessibilityManager) getSystemService(ACCESSIBILITY_SERVICE);
        if (manager == null || !manager.isEnabled()) return false;
        List<AccessibilityServiceInfo> services =
                manager.getEnabledAccessibilityServiceList(AccessibilityServiceInfo.FEEDBACK_ALL_MASK);
        if (services == null) return false;
        ComponentName service = new ComponentName(this, ButtonService.class);
        for (AccessibilityServiceInfo info : services) {
            ResolveInfo resolve = info.getResolveInfo();
            if (resolve != null && resolve.serviceInfo != null
                    && service.getPackageName().equals(resolve.serviceInfo.packageName)
                    && service.getClassName().equals(resolve.serviceInfo.name)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Asks SearchManager for the apps in global search. Google TV keeps the final
     * "Searchable items" switch in the Google app, so the app can only show this list.
     */
    private int searchStatus() {
        SearchManager manager = (SearchManager) getSystemService(SEARCH_SERVICE);
        if (manager == null) return UNKNOWN;
        List<SearchableInfo> searchables;
        try {
            searchables = manager.getSearchablesInGlobalSearch();
        } catch (RuntimeException e) {
            return UNKNOWN;
        }
        if (searchables == null || searchables.isEmpty()) return UNKNOWN;
        ComponentName card = new ComponentName(this, SearchActivity.class);
        for (SearchableInfo info : searchables) {
            if (card.equals(info.getSearchActivity())) return ON;
        }
        return OFF;
    }

    private void open(Intent intent) {
        if (!tryStart(intent)) {
            Toast.makeText(this, R.string.settings_not_found, Toast.LENGTH_LONG).show();
        }
    }

    /** Prefers the search settings screen, then falls back to the main settings screen. */
    private void openSearchSettings() {
        if (tryStart(new Intent(Settings.ACTION_SEARCH_SETTINGS))) return;
        open(new Intent(Settings.ACTION_SETTINGS));
    }

    private boolean tryStart(Intent intent) {
        try {
            startActivity(intent);
            return true;
        } catch (ActivityNotFoundException | SecurityException e) {
            return false;
        }
    }
}

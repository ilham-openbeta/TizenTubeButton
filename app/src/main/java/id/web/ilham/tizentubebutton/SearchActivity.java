package id.web.ilham.tizentubebutton;

import android.app.Activity;
import android.app.SearchManager;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

/** Invisible: turns a selected search card into a TizenTube search. */
public class SearchActivity extends Activity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        Intent intent = getIntent();
        Uri data = intent.getData();
        String query = data != null && "tizentubebutton".equals(data.getScheme())
                ? data.getQueryParameter("q")
                : intent.getStringExtra(SearchManager.QUERY);
        if (query != null) {
            Uri results = Uri.parse("https://www.youtube.com/results").buildUpon()
                    .appendQueryParameter("search_query", query).build();
            try {
                startActivity(new Intent(Intent.ACTION_VIEW, results)
                        .setPackage(ButtonService.TARGET)
                        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
            } catch (ActivityNotFoundException e) {
                // TizenTube was removed: nothing to open.
            }
        }
        finish();
    }
}

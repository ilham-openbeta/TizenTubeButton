package id.web.ilham.tizentubebutton;

import android.app.SearchManager;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.provider.BaseColumns;
import android.util.Log;

/** Answers Assistant's global search with one card that repeats the search in TizenTube. */
public class SearchProvider extends ContentProvider {
    private static final String[] COLUMNS = {
        BaseColumns._ID,
        SearchManager.SUGGEST_COLUMN_TEXT_1,
        SearchManager.SUGGEST_COLUMN_TEXT_2,
        SearchManager.SUGGEST_COLUMN_RESULT_CARD_IMAGE,
        SearchManager.SUGGEST_COLUMN_CONTENT_TYPE,
        SearchManager.SUGGEST_COLUMN_PRODUCTION_YEAR,
        SearchManager.SUGGEST_COLUMN_DURATION,
        SearchManager.SUGGEST_COLUMN_INTENT_ACTION,
        SearchManager.SUGGEST_COLUMN_INTENT_DATA,
    };

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        String query = selectionArgs != null && selectionArgs.length > 0 ? selectionArgs[0] : uri.getLastPathSegment();
        MatrixCursor cursor = new MatrixCursor(COLUMNS);
        if (query == null || query.trim().isEmpty() || SearchManager.SUGGEST_URI_PATH_QUERY.equals(query)) {
            return cursor;
        }
        Log.i("TTButton", "global search received");
        cursor.addRow(new Object[] {
            1,
            getContext().getString(R.string.search_card, query),
            getContext().getString(R.string.search_card_detail),
            "android.resource://" + getContext().getPackageName() + "/" + R.drawable.card,
            "video/mp4",
            2026,
            0,
            android.content.Intent.ACTION_VIEW,
            new Uri.Builder().scheme("tizentubebutton").authority("search").appendQueryParameter("q", query).toString(),
        });
        return cursor;
    }

    @Override
    public boolean onCreate() {
        return true;
    }

    @Override
    public String getType(Uri uri) {
        return SearchManager.SUGGEST_MIME_TYPE;
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }
}

package S;

import android.view.Menu;
import android.view.MenuInflater;

public interface I {
    void onCreateMenu(Menu menu, MenuInflater menuInflater);

    void onMenuClosed(Menu menu);

    void onPrepareMenu(Menu menu);
}

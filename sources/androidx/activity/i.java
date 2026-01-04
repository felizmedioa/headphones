package androidx.activity;

import android.view.View;
import java.util.concurrent.Executor;

public interface i extends Executor {
    void activityDestroyed();

    void viewCreated(View view);
}

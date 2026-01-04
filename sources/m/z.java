package m;

import android.content.Context;
import android.os.Parcelable;

public interface z {
    boolean b(p pVar);

    boolean c();

    Parcelable d();

    boolean e(H h);

    boolean g(p pVar);

    int getId();

    void initForMenu(Context context, l lVar);

    void onCloseMenu(l lVar, boolean z2);

    void onRestoreInstanceState(Parcelable parcelable);

    void setCallback(y yVar);

    void updateMenuView(boolean z2);
}

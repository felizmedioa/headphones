package A1;

import H.C0084c;
import H.M;
import S.C0133g;
import S.C0137i;
import S.C0167x0;
import T.d;
import X.h;
import X.i;
import Y1.H;
import android.app.SharedElementCallback;
import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.widget.AutoCompleteTextView;
import com.google.android.material.search.SearchBar;
import n.A;

/* renamed from: A1.o  reason: case insensitive filesystem */
public final /* synthetic */ class C0030o implements d, M {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f158a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f159b;

    public /* synthetic */ C0030o(int i2, Object obj) {
        this.f158a = i2;
        this.f159b = obj;
    }

    public boolean a(i iVar, int i2, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 25 && (i2 & 1) != 0) {
            try {
                iVar.requestPermission();
                Parcelable parcelable = (Parcelable) iVar.f1844a.c();
                if (bundle == null) {
                    bundle = new Bundle();
                } else {
                    bundle = new Bundle(bundle);
                }
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e2) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e2);
                return false;
            }
        }
        ClipDescription b3 = iVar.f1844a.b();
        h hVar = iVar.f1844a;
        C0133g gVar = new C0133g(new ClipData(b3, new ClipData.Item(hVar.d())), 2);
        Uri a3 = hVar.a();
        C0137i iVar2 = gVar.f1626a;
        iVar2.setLinkUri(a3);
        iVar2.setExtras(bundle);
        if (C0167x0.l((A) this.f159b, iVar2.a()) == null) {
            return true;
        }
        return false;
    }

    public void onSharedElementsReady() {
        C0084c.a((SharedElementCallback.OnSharedElementsReadyListener) this.f159b);
    }

    public void onTouchExplorationStateChanged(boolean z2) {
        int i2;
        Object obj = this.f159b;
        switch (this.f158a) {
            case 0:
                q qVar = (q) obj;
                AutoCompleteTextView autoCompleteTextView = qVar.h;
                if (autoCompleteTextView != null && !H.y(autoCompleteTextView)) {
                    if (z2) {
                        i2 = 2;
                    } else {
                        i2 = 1;
                    }
                    C0167x0.setImportantForAccessibility(qVar.f205d, i2);
                    return;
                }
                return;
            default:
                int i3 = SearchBar.f4714m0;
                ((SearchBar) obj).setFocusableInTouchMode(z2);
                return;
        }
    }
}

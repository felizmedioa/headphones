package n;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;
import m.i;
import m.l;
import m.p;

/* renamed from: n.a1  reason: case insensitive filesystem */
public class C0529a1 extends W0 implements X0 {

    /* renamed from: K  reason: collision with root package name */
    public static final Method f6097K;

    /* renamed from: J  reason: collision with root package name */
    public X0 f6098J;

    /* renamed from: n.a1$a */
    public static class a extends G0 {

        /* renamed from: m  reason: collision with root package name */
        public final int f6099m;

        /* renamed from: n  reason: collision with root package name */
        public final int f6100n;

        /* renamed from: o  reason: collision with root package name */
        public X0 f6101o;

        /* renamed from: p  reason: collision with root package name */
        public p f6102p;

        public a(Context context, boolean z2) {
            super(context, z2);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f6099m = 21;
                this.f6100n = 22;
                return;
            }
            this.f6099m = 22;
            this.f6100n = 21;
        }

        public void clearSelection() {
            setSelection(-1);
        }

        public final boolean onHoverEvent(MotionEvent motionEvent) {
            int i2;
            i iVar;
            p pVar;
            int pointToPosition;
            int i3;
            if (this.f6101o != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i2 = headerViewListAdapter.getHeadersCount();
                    iVar = (i) headerViewListAdapter.getWrappedAdapter();
                } else {
                    iVar = (i) adapter;
                    i2 = 0;
                }
                if (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i3 = pointToPosition - i2) < 0 || i3 >= iVar.getCount()) {
                    pVar = null;
                } else {
                    pVar = iVar.getItem(i3);
                }
                p pVar2 = this.f6102p;
                if (pVar2 != pVar) {
                    l lVar = iVar.f5793a;
                    if (pVar2 != null) {
                        this.f6101o.onItemHoverExit(lVar, pVar2);
                    }
                    this.f6102p = pVar;
                    if (pVar != null) {
                        this.f6101o.onItemHoverEnter(lVar, pVar);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
            i iVar;
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i2 == this.f6099m) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            } else if (listMenuItemView == null || i2 != this.f6100n) {
                return super.onKeyDown(i2, keyEvent);
            } else {
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    iVar = (i) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    iVar = (i) adapter;
                }
                iVar.f5793a.close(false);
                return true;
            }
        }

        public void setHoverListener(X0 x02) {
            this.f6101o = x02;
        }

        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f6097K = PopupWindow.class.getDeclaredMethod("setTouchModal", new Class[]{Boolean.TYPE});
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public C0529a1(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
    }

    public final G0 g(Context context, boolean z2) {
        a aVar = new a(context, z2);
        aVar.setHoverListener(this);
        return aVar;
    }

    public void onItemHoverEnter(l lVar, MenuItem menuItem) {
        X0 x02 = this.f6098J;
        if (x02 != null) {
            x02.onItemHoverEnter(lVar, menuItem);
        }
    }

    public void onItemHoverExit(l lVar, MenuItem menuItem) {
        X0 x02 = this.f6098J;
        if (x02 != null) {
            x02.onItemHoverExit(lVar, menuItem);
        }
    }

    public void setEnterTransition(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            Y0.a(this.f6067F, (Transition) obj);
        }
    }

    public void setExitTransition(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            Y0.b(this.f6067F, (Transition) obj);
        }
    }

    public void setHoverListener(X0 x02) {
        this.f6098J = x02;
    }

    public void setTouchModal(boolean z2) {
        int i2 = Build.VERSION.SDK_INT;
        G g2 = this.f6067F;
        if (i2 <= 28) {
            Method method = f6097K;
            if (method != null) {
                try {
                    method.invoke(g2, new Object[]{Boolean.valueOf(z2)});
                } catch (Exception unused) {
                    Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                }
            }
        } else {
            Z0.a(g2, z2);
        }
    }
}

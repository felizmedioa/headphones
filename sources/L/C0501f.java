package l;

import M.b;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;
import m.C;
import m.l;
import m.u;
import s.C0709l;

/* renamed from: l.f  reason: case insensitive filesystem */
public class C0501f extends ActionMode {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5635a;

    /* renamed from: b  reason: collision with root package name */
    public final C0497b f5636b;

    /* renamed from: l.f$a */
    public static class a implements C0496a {

        /* renamed from: a  reason: collision with root package name */
        public final ActionMode.Callback f5637a;

        /* renamed from: b  reason: collision with root package name */
        public final Context f5638b;

        /* renamed from: c  reason: collision with root package name */
        public final ArrayList f5639c = new ArrayList();

        /* renamed from: d  reason: collision with root package name */
        public final C0709l f5640d = new C0709l();

        public a(Context context, ActionMode.Callback callback) {
            this.f5638b = context;
            this.f5637a = callback;
        }

        public final boolean a(C0497b bVar, l lVar) {
            C0501f d3 = d(bVar);
            C0709l lVar2 = this.f5640d;
            Menu menu = (Menu) lVar2.getOrDefault(lVar, (Object) null);
            if (menu == null) {
                menu = new C(this.f5638b, lVar);
                lVar2.put(lVar, menu);
            }
            return this.f5637a.onCreateActionMode(d3, menu);
        }

        public final boolean b(C0497b bVar, l lVar) {
            C0501f d3 = d(bVar);
            C0709l lVar2 = this.f5640d;
            Menu menu = (Menu) lVar2.getOrDefault(lVar, (Object) null);
            if (menu == null) {
                menu = new C(this.f5638b, lVar);
                lVar2.put(lVar, menu);
            }
            return this.f5637a.onPrepareActionMode(d3, menu);
        }

        public final boolean c(C0497b bVar, MenuItem menuItem) {
            return this.f5637a.onActionItemClicked(d(bVar), new u(this.f5638b, (b) menuItem));
        }

        public final C0501f d(C0497b bVar) {
            ArrayList arrayList = this.f5639c;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0501f fVar = (C0501f) arrayList.get(i2);
                if (fVar != null && fVar.f5636b == bVar) {
                    return fVar;
                }
            }
            C0501f fVar2 = new C0501f(this.f5638b, bVar);
            arrayList.add(fVar2);
            return fVar2;
        }

        public void onDestroyActionMode(C0497b bVar) {
            this.f5637a.onDestroyActionMode(d(bVar));
        }
    }

    public C0501f(Context context, C0497b bVar) {
        this.f5635a = context;
        this.f5636b = bVar;
    }

    public void finish() {
        this.f5636b.finish();
    }

    public final View getCustomView() {
        return this.f5636b.b();
    }

    public final Menu getMenu() {
        return new C(this.f5635a, this.f5636b.c());
    }

    public final MenuInflater getMenuInflater() {
        return this.f5636b.d();
    }

    public final CharSequence getSubtitle() {
        return this.f5636b.e();
    }

    public final Object getTag() {
        return this.f5636b.f5622a;
    }

    public final CharSequence getTitle() {
        return this.f5636b.f();
    }

    public final boolean getTitleOptionalHint() {
        return this.f5636b.f5623b;
    }

    public void invalidate() {
        this.f5636b.invalidate();
    }

    public final boolean isTitleOptional() {
        return this.f5636b.g();
    }

    public void setCustomView(View view) {
        this.f5636b.setCustomView(view);
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f5636b.setSubtitle(charSequence);
    }

    public void setTag(Object obj) {
        this.f5636b.setTag(obj);
    }

    public void setTitle(CharSequence charSequence) {
        this.f5636b.setTitle(charSequence);
    }

    public void setTitleOptionalHint(boolean z2) {
        this.f5636b.setTitleOptionalHint(z2);
    }

    public void setSubtitle(int i2) {
        this.f5636b.setSubtitle(i2);
    }

    public void setTitle(int i2) {
        this.f5636b.setTitle(i2);
    }
}

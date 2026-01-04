package androidx.viewpager2.adapter;

import I.c;
import R.g;
import S.C0167x0;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.C0248a;
import androidx.fragment.app.D;
import androidx.fragment.app.E;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.I;
import androidx.fragment.app.t0;
import androidx.lifecycle.C0301p;
import androidx.lifecycle.C0302q;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import s.C0700c;
import s.C0701d;
import s.C0702e;
import s.C0704g;

public abstract class h extends RecyclerView.a implements j {

    /* renamed from: c  reason: collision with root package name */
    public final C0302q f3945c;

    /* renamed from: d  reason: collision with root package name */
    public final FragmentManager f3946d;

    /* renamed from: e  reason: collision with root package name */
    public final C0702e f3947e;

    /* renamed from: f  reason: collision with root package name */
    public final C0702e f3948f;

    /* renamed from: g  reason: collision with root package name */
    public final C0702e f3949g;
    public g h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3950i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f3951j;

    public h(I i2) {
        this(i2.getSupportFragmentManager(), i2.getLifecycle());
    }

    public static void e(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        } else if (view.getParent() != frameLayout) {
            if (frameLayout.getChildCount() > 0) {
                frameLayout.removeAllViews();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            frameLayout.addView(view);
        }
    }

    public final long b(int i2) {
        return (long) i2;
    }

    public final RecyclerView.o c(ViewGroup viewGroup) {
        int i2 = i.f3952t;
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        Method method = C0167x0.f1675a;
        frameLayout.setId(View.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new RecyclerView.o(frameLayout);
    }

    public final /* bridge */ /* synthetic */ boolean d(RecyclerView.o oVar) {
        i iVar = (i) oVar;
        return true;
    }

    public final boolean f(long j2) {
        if (j2 < 0 || j2 >= ((long) a())) {
            return false;
        }
        return true;
    }

    public abstract D g();

    public final void h() {
        C0702e eVar;
        C0702e eVar2;
        D d3;
        View view;
        if (this.f3951j && !this.f3946d.J()) {
            C0700c cVar = new C0700c();
            int i2 = 0;
            while (true) {
                eVar = this.f3947e;
                int e2 = eVar.e();
                eVar2 = this.f3949g;
                if (i2 >= e2) {
                    break;
                }
                long d4 = eVar.d(i2);
                if (!f(d4)) {
                    cVar.add(Long.valueOf(d4));
                    eVar2.remove(d4);
                }
                i2++;
            }
            if (!this.f3950i) {
                this.f3951j = false;
                for (int i3 = 0; i3 < eVar.e(); i3++) {
                    long d5 = eVar.d(i3);
                    if (eVar2.f6834a) {
                        eVar2.b();
                    }
                    if (C0701d.b(eVar2.f6835b, eVar2.f6837d, d5) < 0 && ((d3 = (D) eVar.c(d5, (Long) null)) == null || (view = d3.f3082I) == null || view.getParent() == null)) {
                        cVar.add(Long.valueOf(d5));
                    }
                }
            }
            Iterator it = cVar.iterator();
            while (true) {
                C0704g gVar = (C0704g) it;
                if (gVar.hasNext()) {
                    k(((Long) gVar.next()).longValue());
                } else {
                    return;
                }
            }
        }
    }

    public final Long i(int i2) {
        Long l2 = null;
        int i3 = 0;
        while (true) {
            C0702e eVar = this.f3949g;
            if (i3 >= eVar.e()) {
                return l2;
            }
            if (((Integer) eVar.f(i3)).intValue() == i2) {
                if (l2 == null) {
                    l2 = Long.valueOf(eVar.d(i3));
                } else {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
            }
            i3++;
        }
    }

    public final void j(i iVar) {
        D d3 = (D) this.f3947e.c(iVar.f3704e, (Long) null);
        if (d3 != null) {
            FrameLayout frameLayout = (FrameLayout) iVar.f3700a;
            View view = d3.f3082I;
            if (d3.j() || view == null) {
                boolean j2 = d3.j();
                FragmentManager fragmentManager = this.f3946d;
                if (j2 && view == null) {
                    fragmentManager.registerFragmentLifecycleCallbacks(new b(this, d3, frameLayout), false);
                } else if (!d3.j() || view.getParent() == null) {
                    if (d3.j()) {
                        e(view, frameLayout);
                    } else if (!fragmentManager.J()) {
                        fragmentManager.registerFragmentLifecycleCallbacks(new b(this, d3, frameLayout), false);
                        C0248a aVar = new C0248a(fragmentManager);
                        aVar.c(0, d3, "f" + iVar.f3704e, 1);
                        aVar.g(d3, C0301p.f3487d);
                        aVar.commitNow();
                        this.h.b(false);
                    } else if (!fragmentManager.f3151J) {
                        this.f3945c.addObserver(new FragmentStateAdapter$2(this, iVar));
                    }
                } else if (view.getParent() != frameLayout) {
                    e(view, frameLayout);
                }
            } else {
                throw new IllegalStateException("Design assumption violated.");
            }
        } else {
            throw new IllegalStateException("Design assumption violated.");
        }
    }

    public final void k(long j2) {
        Bundle o2;
        ViewParent parent;
        C0702e eVar = this.f3947e;
        E e2 = null;
        D d3 = (D) eVar.c(j2, (Long) null);
        if (d3 != null) {
            View view = d3.f3082I;
            if (!(view == null || (parent = view.getParent()) == null)) {
                ((FrameLayout) parent).removeAllViews();
            }
            boolean f2 = f(j2);
            C0702e eVar2 = this.f3948f;
            if (!f2) {
                eVar2.remove(j2);
            }
            if (!d3.j()) {
                eVar.remove(j2);
                return;
            }
            FragmentManager fragmentManager = this.f3946d;
            if (fragmentManager.J()) {
                this.f3951j = true;
                return;
            }
            if (d3.j() && f(j2)) {
                t0 t0Var = (t0) ((HashMap) fragmentManager.f3160c.f3342b).get(d3.f3103f);
                if (t0Var != null) {
                    D d4 = t0Var.f3337c;
                    if (d4.equals(d3)) {
                        if (d4.f3098a > -1 && (o2 = t0Var.o()) != null) {
                            e2 = new E(o2);
                        }
                        eVar2.put(j2, e2);
                    }
                }
                fragmentManager.b0(new IllegalStateException(c.j("Fragment ", d3, " is not currently in the FragmentManager")));
                throw null;
            }
            C0248a aVar = new C0248a(fragmentManager);
            aVar.f(d3);
            aVar.commitNow();
            eVar.remove(j2);
        }
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        boolean z2;
        if (this.h == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        g.checkArgument(z2);
        g gVar = new g(this);
        this.h = gVar;
        gVar.f3942d = g.a(recyclerView);
        e eVar = new e(gVar);
        gVar.f3939a = eVar;
        gVar.f3942d.registerOnPageChangeCallback(eVar);
        f fVar = new f(gVar);
        gVar.f3940b = fVar;
        registerAdapterDataObserver(fVar);
        FragmentStateAdapter$FragmentMaxLifecycleEnforcer$3 fragmentStateAdapter$FragmentMaxLifecycleEnforcer$3 = new FragmentStateAdapter$FragmentMaxLifecycleEnforcer$3(gVar);
        gVar.f3941c = fragmentStateAdapter$FragmentMaxLifecycleEnforcer$3;
        this.f3945c.addObserver(fragmentStateAdapter$FragmentMaxLifecycleEnforcer$3);
    }

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        g gVar = this.h;
        gVar.getClass();
        g.a(recyclerView).unregisterOnPageChangeCallback(gVar.f3939a);
        f fVar = gVar.f3940b;
        h hVar = gVar.f3944f;
        hVar.unregisterAdapterDataObserver(fVar);
        hVar.f3945c.removeObserver(gVar.f3941c);
        gVar.f3942d = null;
        this.h = null;
    }

    public final void onViewRecycled(i iVar) {
        Long i2 = i(((FrameLayout) iVar.f3700a).getId());
        if (i2 != null) {
            k(i2.longValue());
            this.f3949g.remove(i2.longValue());
        }
    }

    public final void restoreState(Parcelable parcelable) {
        String next;
        C0702e eVar = this.f3948f;
        if (eVar.e() == 0) {
            C0702e eVar2 = this.f3947e;
            if (eVar2.e() == 0) {
                Bundle bundle = (Bundle) parcelable;
                if (bundle.getClassLoader() == null) {
                    bundle.setClassLoader(getClass().getClassLoader());
                }
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean z2 = true;
                    if (it.hasNext()) {
                        next = it.next();
                        if (!next.startsWith("f#") || next.length() <= 2) {
                            z2 = false;
                        }
                        if (z2) {
                            long parseLong = Long.parseLong(next.substring(2));
                            FragmentManager fragmentManager = this.f3946d;
                            fragmentManager.getClass();
                            String string = bundle.getString(next);
                            D d3 = null;
                            if (string != null) {
                                D b3 = fragmentManager.f3160c.b(string);
                                if (b3 != null) {
                                    d3 = b3;
                                } else {
                                    fragmentManager.b0(new IllegalStateException("Fragment no longer exists for key " + next + ": unique id " + string));
                                    throw null;
                                }
                            }
                            eVar2.put(parseLong, d3);
                        } else if (next.startsWith("s#") && next.length() > 2) {
                            long parseLong2 = Long.parseLong(next.substring(2));
                            E e2 = (E) bundle.getParcelable(next);
                            if (f(parseLong2)) {
                                eVar.put(parseLong2, e2);
                            }
                        }
                    } else if (eVar2.e() != 0) {
                        this.f3951j = true;
                        this.f3950i = true;
                        h();
                        Handler handler = new Handler(Looper.getMainLooper());
                        c cVar = new c(this);
                        this.f3945c.addObserver(new FragmentStateAdapter$5(handler, cVar));
                        handler.postDelayed(cVar, 10000);
                        return;
                    } else {
                        return;
                    }
                }
                throw new IllegalArgumentException("Unexpected key in savedState: ".concat(next));
            }
        }
        throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
    }

    public final void setHasStableIds(boolean z2) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    public h(D d3) {
        this(d3.d(), d3.f3090R);
    }

    public final void onBindViewHolder(i iVar, int i2) {
        long j2 = iVar.f3704e;
        FrameLayout frameLayout = (FrameLayout) iVar.f3700a;
        int id = frameLayout.getId();
        Long i3 = i(id);
        C0702e eVar = this.f3949g;
        if (!(i3 == null || i3.longValue() == j2)) {
            k(i3.longValue());
            eVar.remove(i3.longValue());
        }
        eVar.put(j2, Integer.valueOf(id));
        long j3 = (long) i2;
        C0702e eVar2 = this.f3947e;
        if (eVar2.f6834a) {
            eVar2.b();
        }
        if (C0701d.b(eVar2.f6835b, eVar2.f6837d, j3) < 0) {
            D g2 = g();
            g2.setInitialSavedState((E) this.f3948f.c(j3, (Long) null));
            eVar2.put(j3, g2);
        }
        Method method = C0167x0.f1675a;
        if (frameLayout.isAttachedToWindow()) {
            if (frameLayout.getParent() == null) {
                frameLayout.addOnLayoutChangeListener(new a(this, frameLayout, iVar));
            } else {
                throw new IllegalStateException("Design assumption violated.");
            }
        }
        h();
    }

    public final void onViewAttachedToWindow(i iVar) {
        j(iVar);
        h();
    }

    public h(FragmentManager fragmentManager, C0302q qVar) {
        this.f3947e = new C0702e();
        this.f3948f = new C0702e();
        this.f3949g = new C0702e();
        this.f3950i = false;
        this.f3951j = false;
        this.f3946d = fragmentManager;
        this.f3945c = qVar;
        super.setHasStableIds(true);
    }
}

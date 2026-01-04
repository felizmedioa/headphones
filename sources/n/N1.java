package n;

import B0.q;
import C0.g;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.syrstore.buds3prosamsung.R;
import z0.t;

public final class N1 {

    /* renamed from: a  reason: collision with root package name */
    public final Object f6016a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f6017b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f6018c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f6019d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f6020e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f6021f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f6022g;

    public N1(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f6019d = layoutParams;
        this.f6020e = new Rect();
        this.f6021f = new int[2];
        this.f6022g = new int[2];
        this.f6016a = context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        this.f6017b = inflate;
        this.f6018c = (TextView) inflate.findViewById(R.id.message);
        layoutParams.setTitle(N1.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131820548;
        layoutParams.flags = 24;
    }

    public N1(g gVar, g gVar2, g gVar3, g gVar4, t tVar, t tVar2) {
        this.f6022g = U0.g.a(150, new q(16, this));
        this.f6016a = gVar;
        this.f6017b = gVar2;
        this.f6018c = gVar3;
        this.f6019d = gVar4;
        this.f6020e = tVar;
        this.f6021f = tVar2;
    }
}

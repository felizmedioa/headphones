package q1;

import U.a;
import Y1.H;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.activity.C0231b;
import com.syrstore.buds3prosamsung.R;

/* renamed from: q1.a  reason: case insensitive filesystem */
public abstract class C0675a {

    /* renamed from: a  reason: collision with root package name */
    public final TimeInterpolator f6690a;

    /* renamed from: b  reason: collision with root package name */
    public final View f6691b;

    /* renamed from: c  reason: collision with root package name */
    public final int f6692c;

    /* renamed from: d  reason: collision with root package name */
    public final int f6693d;

    /* renamed from: e  reason: collision with root package name */
    public final int f6694e;

    /* renamed from: f  reason: collision with root package name */
    public C0231b f6695f;

    public C0675a(View view) {
        this.f6691b = view;
        Context context = view.getContext();
        this.f6690a = H.I(context, R.attr.motionEasingStandardDecelerateInterpolator, a.b(0.0f, 0.0f, 0.0f, 1.0f));
        this.f6692c = H.H(context, R.attr.motionDurationMedium2, 300);
        this.f6693d = H.H(context, R.attr.motionDurationShort3, 150);
        this.f6694e = H.H(context, R.attr.motionDurationShort2, 100);
    }

    public final C0231b a() {
        if (this.f6695f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        C0231b bVar = this.f6695f;
        this.f6695f = null;
        return bVar;
    }
}

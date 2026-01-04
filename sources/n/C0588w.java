package n;

import L.c;
import Y.C0179h;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;
import android.widget.TextView;

/* renamed from: n.w  reason: case insensitive filesystem */
public final class C0588w {

    /* renamed from: a  reason: collision with root package name */
    public ColorStateList f6235a = null;

    /* renamed from: b  reason: collision with root package name */
    public PorterDuff.Mode f6236b = null;

    /* renamed from: c  reason: collision with root package name */
    public boolean f6237c = false;

    /* renamed from: d  reason: collision with root package name */
    public boolean f6238d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f6239e;

    /* renamed from: f  reason: collision with root package name */
    public final TextView f6240f;

    public /* synthetic */ C0588w(TextView textView) {
        this.f6240f = textView;
    }

    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.f6240f;
        Drawable a3 = C0179h.a(compoundButton);
        if (a3 == null) {
            return;
        }
        if (this.f6237c || this.f6238d) {
            Drawable mutate = c.d(a3).mutate();
            if (this.f6237c) {
                c.setTintList(mutate, this.f6235a);
            }
            if (this.f6238d) {
                c.setTintMode(mutate, this.f6236b);
            }
            if (mutate.isStateful()) {
                mutate.setState(compoundButton.getDrawableState());
            }
            compoundButton.setButtonDrawable(mutate);
        }
    }

    public void b() {
        C0586v vVar = (C0586v) this.f6240f;
        Drawable checkMarkDrawable = vVar.getCheckMarkDrawable();
        if (checkMarkDrawable == null) {
            return;
        }
        if (this.f6237c || this.f6238d) {
            Drawable mutate = c.d(checkMarkDrawable).mutate();
            if (this.f6237c) {
                c.setTintList(mutate, this.f6235a);
            }
            if (this.f6238d) {
                c.setTintMode(mutate, this.f6236b);
            }
            if (mutate.isStateful()) {
                mutate.setState(vVar.getDrawableState());
            }
            vVar.setCheckMarkDrawable(mutate);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|(2:6|7)|10|11|(1:15)|16|(1:18)|19|(1:21)|22|23) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x003d */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(android.util.AttributeSet r12, int r13) {
        /*
            r11 = this;
            android.widget.TextView r0 = r11.f6240f
            android.widget.CompoundButton r0 = (android.widget.CompoundButton) r0
            android.content.Context r1 = r0.getContext()
            int[] r4 = f.C0412a.f5166m
            r9 = 0
            n.A1 r1 = n.A1.e(r1, r12, r4, r13, r9)
            android.content.res.TypedArray r10 = r1.f5931b
            android.widget.TextView r2 = r11.f6240f
            android.widget.CompoundButton r2 = (android.widget.CompoundButton) r2
            android.content.Context r3 = r2.getContext()
            r8 = 0
            android.content.res.TypedArray r6 = r1.f5931b
            r5 = r12
            r7 = r13
            S.C0167x0.saveAttributeDataForStyleable(r2, r3, r4, r5, r6, r7, r8)
            r12 = 1
            boolean r13 = r10.hasValue(r12)     // Catch:{ all -> 0x003a }
            if (r13 == 0) goto L_0x003d
            int r12 = r10.getResourceId(r12, r9)     // Catch:{ all -> 0x003a }
            if (r12 == 0) goto L_0x003d
            android.content.Context r13 = r0.getContext()     // Catch:{ NotFoundException -> 0x003d }
            android.graphics.drawable.Drawable r12 = Y1.H.q(r13, r12)     // Catch:{ NotFoundException -> 0x003d }
            r0.setButtonDrawable(r12)     // Catch:{ NotFoundException -> 0x003d }
            goto L_0x0054
        L_0x003a:
            r0 = move-exception
            r12 = r0
            goto L_0x007a
        L_0x003d:
            boolean r12 = r10.hasValue(r9)     // Catch:{ all -> 0x003a }
            if (r12 == 0) goto L_0x0054
            int r12 = r10.getResourceId(r9, r9)     // Catch:{ all -> 0x003a }
            if (r12 == 0) goto L_0x0054
            android.content.Context r13 = r0.getContext()     // Catch:{ all -> 0x003a }
            android.graphics.drawable.Drawable r12 = Y1.H.q(r13, r12)     // Catch:{ all -> 0x003a }
            r0.setButtonDrawable(r12)     // Catch:{ all -> 0x003a }
        L_0x0054:
            r12 = 2
            boolean r13 = r10.hasValue(r12)     // Catch:{ all -> 0x003a }
            if (r13 == 0) goto L_0x0062
            android.content.res.ColorStateList r12 = r1.a(r12)     // Catch:{ all -> 0x003a }
            Y.C0179h.setButtonTintList(r0, r12)     // Catch:{ all -> 0x003a }
        L_0x0062:
            r12 = 3
            boolean r13 = r10.hasValue(r12)     // Catch:{ all -> 0x003a }
            if (r13 == 0) goto L_0x0076
            r13 = -1
            int r12 = r10.getInt(r12, r13)     // Catch:{ all -> 0x003a }
            r13 = 0
            android.graphics.PorterDuff$Mode r12 = n.C0595z0.c(r12, r13)     // Catch:{ all -> 0x003a }
            Y.C0179h.setButtonTintMode(r0, r12)     // Catch:{ all -> 0x003a }
        L_0x0076:
            r1.recycle()
            return
        L_0x007a:
            r1.recycle()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: n.C0588w.c(android.util.AttributeSet, int):void");
    }
}

package C;

import C.J;
import D.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.g;
import com.syrstore.buds3prosamsung.R;
import java.util.ArrayList;
import java.util.Iterator;
import x.C0779f;

public final class Q {

    /* renamed from: a  reason: collision with root package name */
    public int f496a;

    /* renamed from: b  reason: collision with root package name */
    public int f497b = -1;

    /* renamed from: c  reason: collision with root package name */
    public boolean f498c = false;

    /* renamed from: d  reason: collision with root package name */
    public int f499d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f500e;

    /* renamed from: f  reason: collision with root package name */
    public final C0046i f501f;

    /* renamed from: g  reason: collision with root package name */
    public final g.a f502g;
    public int h = -1;

    /* renamed from: i  reason: collision with root package name */
    public int f503i = -1;

    /* renamed from: j  reason: collision with root package name */
    public int f504j;

    /* renamed from: k  reason: collision with root package name */
    public String f505k;

    /* renamed from: l  reason: collision with root package name */
    public int f506l = 0;

    /* renamed from: m  reason: collision with root package name */
    public String f507m = null;

    /* renamed from: n  reason: collision with root package name */
    public int f508n = -1;

    /* renamed from: o  reason: collision with root package name */
    public final Context f509o;

    /* renamed from: p  reason: collision with root package name */
    public int f510p = -1;

    /* renamed from: q  reason: collision with root package name */
    public int f511q = -1;

    /* renamed from: r  reason: collision with root package name */
    public int f512r = -1;

    /* renamed from: s  reason: collision with root package name */
    public int f513s = -1;

    /* renamed from: t  reason: collision with root package name */
    public int f514t = -1;

    /* renamed from: u  reason: collision with root package name */
    public int f515u = -1;

    /* renamed from: v  reason: collision with root package name */
    public int f516v = -1;

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Q(android.content.Context r11, android.content.res.XmlResourceParser r12) {
        /*
            r10 = this;
            java.lang.String r0 = "Error parsing XML resource"
            java.lang.String r1 = "ViewTransition"
            r10.<init>()
            r2 = -1
            r10.f497b = r2
            r3 = 0
            r10.f498c = r3
            r10.f499d = r3
            r10.h = r2
            r10.f503i = r2
            r10.f506l = r3
            r4 = 0
            r10.f507m = r4
            r10.f508n = r2
            r10.f510p = r2
            r10.f511q = r2
            r10.f512r = r2
            r10.f513s = r2
            r10.f514t = r2
            r10.f515u = r2
            r10.f516v = r2
            r10.f509o = r11
            int r4 = r12.getEventType()     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
        L_0x002e:
            r5 = 1
            if (r4 == r5) goto L_0x00ee
            r6 = 3
            r7 = 2
            if (r4 == r7) goto L_0x004b
            if (r4 == r6) goto L_0x0039
            goto L_0x00e1
        L_0x0039:
            java.lang.String r4 = r12.getName()     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            boolean r4 = r1.equals(r4)     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            if (r4 == 0) goto L_0x00e1
            goto L_0x00ee
        L_0x0045:
            r11 = move-exception
            goto L_0x00e7
        L_0x0048:
            r11 = move-exception
            goto L_0x00eb
        L_0x004b:
            java.lang.String r4 = r12.getName()     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            int r8 = r4.hashCode()     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            r9 = 4
            switch(r8) {
                case -1962203927: goto L_0x007e;
                case -1239391468: goto L_0x0074;
                case 61998586: goto L_0x006c;
                case 366511058: goto L_0x0062;
                case 1791837707: goto L_0x0058;
                default: goto L_0x0057;
            }     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
        L_0x0057:
            goto L_0x0088
        L_0x0058:
            java.lang.String r8 = "CustomAttribute"
            boolean r8 = r4.equals(r8)     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            if (r8 == 0) goto L_0x0088
            r8 = 3
            goto L_0x0089
        L_0x0062:
            java.lang.String r8 = "CustomMethod"
            boolean r8 = r4.equals(r8)     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            if (r8 == 0) goto L_0x0088
            r8 = 4
            goto L_0x0089
        L_0x006c:
            boolean r8 = r4.equals(r1)     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            if (r8 == 0) goto L_0x0088
            r8 = 0
            goto L_0x0089
        L_0x0074:
            java.lang.String r8 = "KeyFrameSet"
            boolean r8 = r4.equals(r8)     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            if (r8 == 0) goto L_0x0088
            r8 = 1
            goto L_0x0089
        L_0x007e:
            java.lang.String r8 = "ConstraintOverride"
            boolean r8 = r4.equals(r8)     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            if (r8 == 0) goto L_0x0088
            r8 = 2
            goto L_0x0089
        L_0x0088:
            r8 = -1
        L_0x0089:
            if (r8 == 0) goto L_0x00de
            if (r8 == r5) goto L_0x00d6
            if (r8 == r7) goto L_0x00cf
            if (r8 == r6) goto L_0x00c7
            if (r8 == r9) goto L_0x00c7
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            r5.<init>()     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            java.lang.String r6 = C.C0039b.a()     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            r5.append(r6)     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            java.lang.String r6 = " unknown tag "
            r5.append(r6)     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            r5.append(r4)     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            java.lang.String r4 = r5.toString()     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            android.util.Log.e(r1, r4)     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            r4.<init>()     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            java.lang.String r5 = ".xml:"
            r4.append(r5)     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            int r5 = r12.getLineNumber()     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            r4.append(r5)     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            java.lang.String r4 = r4.toString()     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            android.util.Log.e(r1, r4)     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            goto L_0x00e1
        L_0x00c7:
            androidx.constraintlayout.widget.g$a r4 = r10.f502g     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            java.util.HashMap r4 = r4.f2756g     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            D.b.parse(r11, r12, r4)     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            goto L_0x00e1
        L_0x00cf:
            androidx.constraintlayout.widget.g$a r4 = androidx.constraintlayout.widget.g.c(r11, r12)     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            r10.f502g = r4     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            goto L_0x00e1
        L_0x00d6:
            C.i r4 = new C.i     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            r4.<init>(r11, r12)     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            r10.f501f = r4     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            goto L_0x00e1
        L_0x00de:
            r10.d(r11, r12)     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
        L_0x00e1:
            int r4 = r12.next()     // Catch:{ XmlPullParserException -> 0x0048, IOException -> 0x0045 }
            goto L_0x002e
        L_0x00e7:
            android.util.Log.e(r1, r0, r11)
            goto L_0x00ee
        L_0x00eb:
            android.util.Log.e(r1, r0, r11)
        L_0x00ee:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C.Q.<init>(android.content.Context, android.content.res.XmlResourceParser):void");
    }

    public final void a(T t2, H h2, int i2, g gVar, View... viewArr) {
        C0054q qVar;
        Interpolator loadInterpolator;
        H h3 = h2;
        int i3 = i2;
        g gVar2 = gVar;
        View[] viewArr2 = viewArr;
        if (!this.f498c) {
            int i4 = this.f500e;
            C0046i iVar = this.f501f;
            if (i4 == 2) {
                View view = viewArr2[0];
                r rVar = new r(view);
                I i5 = rVar.f650f;
                i5.f394c = 0.0f;
                i5.f395d = 0.0f;
                rVar.f644H = true;
                i5.d(view.getX(), view.getY(), (float) view.getWidth(), (float) view.getHeight());
                rVar.f651g.d(view.getX(), view.getY(), (float) view.getWidth(), (float) view.getHeight());
                rVar.h.setState(view);
                rVar.f652i.setState(view);
                iVar.addAllFrames(rVar);
                rVar.setup(h3.getWidth(), h3.getHeight(), (float) this.h, System.nanoTime());
                int i6 = this.h;
                int i7 = this.f503i;
                int i8 = this.f497b;
                Context context = h3.getContext();
                int i9 = this.f506l;
                if (i9 == -2) {
                    loadInterpolator = AnimationUtils.loadInterpolator(context, this.f508n);
                } else if (i9 == -1) {
                    qVar = new C0054q(C0779f.c(this.f507m), 2);
                    new P(t2, rVar, i6, i7, i8, qVar, this.f510p, this.f511q);
                    return;
                } else if (i9 == 0) {
                    loadInterpolator = new AccelerateDecelerateInterpolator();
                } else if (i9 == 1) {
                    loadInterpolator = new AccelerateInterpolator();
                } else if (i9 == 2) {
                    loadInterpolator = new DecelerateInterpolator();
                } else if (i9 == 4) {
                    loadInterpolator = new BounceInterpolator();
                } else if (i9 == 5) {
                    loadInterpolator = new OvershootInterpolator();
                } else if (i9 != 6) {
                    loadInterpolator = null;
                } else {
                    loadInterpolator = new AnticipateInterpolator();
                }
                qVar = loadInterpolator;
                new P(t2, rVar, i6, i7, i8, qVar, this.f510p, this.f511q);
                return;
            }
            g.a aVar = this.f502g;
            if (i4 == 1) {
                int[] constraintSetIds = h3.getConstraintSetIds();
                for (int i10 : constraintSetIds) {
                    if (i10 != i3) {
                        g r2 = h3.r(i10);
                        for (View id : viewArr2) {
                            g.a h4 = r2.h(id.getId());
                            if (aVar != null) {
                                aVar.applyDelta(h4);
                                h4.f2756g.putAll(aVar.f2756g);
                            }
                        }
                    }
                }
            }
            g gVar3 = new g();
            gVar3.clone(gVar2);
            for (View id2 : viewArr2) {
                g.a h5 = gVar3.h(id2.getId());
                if (aVar != null) {
                    aVar.applyDelta(h5);
                    h5.f2756g.putAll(aVar.f2756g);
                }
            }
            h3.updateState(i3, gVar3);
            h3.updateState(R.id.view_transition, gVar2);
            h3.setState(R.id.view_transition, -1, -1);
            J.a aVar2 = new J.a(-1, h3.f375s, R.id.view_transition, i3);
            for (View view2 : viewArr2) {
                int i11 = this.h;
                if (i11 != -1) {
                    aVar2.setDuration(i11);
                }
                aVar2.setPathMotionArc(this.f499d);
                aVar2.setInterpolatorInfo(this.f506l, this.f507m, this.f508n);
                int id3 = view2.getId();
                if (iVar != null) {
                    C0046i iVar2 = new C0046i();
                    Iterator it = ((ArrayList) iVar.f571a.get(-1)).iterator();
                    while (it.hasNext()) {
                        C0041d a3 = ((C0041d) it.next()).clone();
                        a3.f533b = id3;
                        iVar2.addKey(a3);
                    }
                    aVar2.addKeyFrame(iVar2);
                }
            }
            h3.setTransition(aVar2);
            h3.transitionToEnd(new O(0, this, viewArr2));
        }
    }

    public final boolean b(View view) {
        boolean z2;
        boolean z3;
        int i2 = this.f512r;
        if (i2 != -1 && view.getTag(i2) == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        int i3 = this.f513s;
        if (i3 == -1 || view.getTag(i3) == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z2 || !z3) {
            return false;
        }
        return true;
    }

    public final boolean c(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f504j == -1 && this.f505k == null) || !b(view)) {
            return false;
        }
        if (view.getId() == this.f504j) {
            return true;
        }
        if (this.f505k != null && (view.getLayoutParams() instanceof ConstraintLayout.a) && (str = ((ConstraintLayout.a) view.getLayoutParams()).f2668Y) != null && str.matches(this.f505k)) {
            return true;
        }
        return false;
    }

    public final void d(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), h.f750y);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                this.f496a = obtainStyledAttributes.getResourceId(index, this.f496a);
            } else if (index == 8) {
                if (H.f320O0) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, this.f504j);
                    this.f504j = resourceId;
                    if (resourceId == -1) {
                        this.f505k = obtainStyledAttributes.getString(index);
                    }
                } else if (obtainStyledAttributes.peekValue(index).type == 3) {
                    this.f505k = obtainStyledAttributes.getString(index);
                } else {
                    this.f504j = obtainStyledAttributes.getResourceId(index, this.f504j);
                }
            } else if (index == 9) {
                this.f497b = obtainStyledAttributes.getInt(index, this.f497b);
            } else if (index == 12) {
                this.f498c = obtainStyledAttributes.getBoolean(index, this.f498c);
            } else if (index == 10) {
                this.f499d = obtainStyledAttributes.getInt(index, this.f499d);
            } else if (index == 4) {
                this.h = obtainStyledAttributes.getInt(index, this.h);
            } else if (index == 13) {
                this.f503i = obtainStyledAttributes.getInt(index, this.f503i);
            } else if (index == 14) {
                this.f500e = obtainStyledAttributes.getInt(index, this.f500e);
            } else if (index == 7) {
                int i3 = obtainStyledAttributes.peekValue(index).type;
                if (i3 == 1) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, -1);
                    this.f508n = resourceId2;
                    if (resourceId2 != -1) {
                        this.f506l = -2;
                    }
                } else if (i3 == 3) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f507m = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.f506l = -1;
                    } else {
                        this.f508n = obtainStyledAttributes.getResourceId(index, -1);
                        this.f506l = -2;
                    }
                } else {
                    this.f506l = obtainStyledAttributes.getInteger(index, this.f506l);
                }
            } else if (index == 11) {
                this.f510p = obtainStyledAttributes.getResourceId(index, this.f510p);
            } else if (index == 3) {
                this.f511q = obtainStyledAttributes.getResourceId(index, this.f511q);
            } else if (index == 6) {
                this.f512r = obtainStyledAttributes.getResourceId(index, this.f512r);
            } else if (index == 5) {
                this.f513s = obtainStyledAttributes.getResourceId(index, this.f513s);
            } else if (index == 2) {
                this.f515u = obtainStyledAttributes.getResourceId(index, this.f515u);
            } else if (index == 1) {
                this.f514t = obtainStyledAttributes.getInteger(index, this.f514t);
            }
        }
        obtainStyledAttributes.recycle();
    }

    public void setSharedValue(int i2) {
        this.f514t = i2;
    }

    public void setSharedValueCurrent(int i2) {
        this.f516v = i2;
    }

    public void setSharedValueID(int i2) {
        this.f515u = i2;
    }

    public void setStateTransition(int i2) {
        this.f497b = i2;
    }

    public final String toString() {
        return "ViewTransition(" + C0039b.c(this.f509o, this.f496a) + ")";
    }
}

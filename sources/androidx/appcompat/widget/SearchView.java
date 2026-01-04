package androidx.appcompat.widget;

import S.C0167x0;
import U0.d;
import Z.c;
import a0.C0213b;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import com.syrstore.buds3prosamsung.R;
import f.C0412a;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import l.C0498c;
import n.A1;
import n.C0553i1;
import n.C0556j1;
import n.C0559k1;
import n.C0562l1;
import n.C0565m1;
import n.C0568n1;
import n.C0571o1;
import n.C0574p1;
import n.C0577q1;
import n.C0579r1;
import n.C0580s;
import n.K1;
import n.s1;
import n.t1;

public class SearchView extends d implements C0498c {

    /* renamed from: g0  reason: collision with root package name */
    public static final d f2394g0;

    /* renamed from: A  reason: collision with root package name */
    public final Rect f2395A;

    /* renamed from: B  reason: collision with root package name */
    public final int[] f2396B;

    /* renamed from: C  reason: collision with root package name */
    public final int[] f2397C;

    /* renamed from: D  reason: collision with root package name */
    public final ImageView f2398D;

    /* renamed from: E  reason: collision with root package name */
    public final Drawable f2399E;

    /* renamed from: F  reason: collision with root package name */
    public final int f2400F;

    /* renamed from: G  reason: collision with root package name */
    public final int f2401G;

    /* renamed from: H  reason: collision with root package name */
    public final Intent f2402H;

    /* renamed from: I  reason: collision with root package name */
    public final Intent f2403I;

    /* renamed from: J  reason: collision with root package name */
    public final CharSequence f2404J;

    /* renamed from: K  reason: collision with root package name */
    public View.OnFocusChangeListener f2405K;

    /* renamed from: L  reason: collision with root package name */
    public View.OnClickListener f2406L;

    /* renamed from: M  reason: collision with root package name */
    public boolean f2407M;
    public boolean N;

    /* renamed from: O  reason: collision with root package name */
    public c f2408O;

    /* renamed from: P  reason: collision with root package name */
    public boolean f2409P;

    /* renamed from: Q  reason: collision with root package name */
    public CharSequence f2410Q;

    /* renamed from: R  reason: collision with root package name */
    public boolean f2411R;

    /* renamed from: S  reason: collision with root package name */
    public boolean f2412S;

    /* renamed from: T  reason: collision with root package name */
    public int f2413T;

    /* renamed from: U  reason: collision with root package name */
    public boolean f2414U;

    /* renamed from: V  reason: collision with root package name */
    public CharSequence f2415V;

    /* renamed from: W  reason: collision with root package name */
    public boolean f2416W;

    /* renamed from: a0  reason: collision with root package name */
    public int f2417a0;

    /* renamed from: b0  reason: collision with root package name */
    public SearchableInfo f2418b0;

    /* renamed from: c0  reason: collision with root package name */
    public Bundle f2419c0;

    /* renamed from: d0  reason: collision with root package name */
    public final C0556j1 f2420d0;

    /* renamed from: e0  reason: collision with root package name */
    public final C0559k1 f2421e0;

    /* renamed from: f0  reason: collision with root package name */
    public final WeakHashMap f2422f0;

    /* renamed from: p  reason: collision with root package name */
    public final SearchAutoComplete f2423p;

    /* renamed from: q  reason: collision with root package name */
    public final View f2424q;

    /* renamed from: r  reason: collision with root package name */
    public final View f2425r;

    /* renamed from: s  reason: collision with root package name */
    public final View f2426s;

    /* renamed from: t  reason: collision with root package name */
    public final ImageView f2427t;

    /* renamed from: u  reason: collision with root package name */
    public final ImageView f2428u;

    /* renamed from: v  reason: collision with root package name */
    public final ImageView f2429v;

    /* renamed from: w  reason: collision with root package name */
    public final ImageView f2430w;

    /* renamed from: x  reason: collision with root package name */
    public final View f2431x;

    /* renamed from: y  reason: collision with root package name */
    public b f2432y;

    /* renamed from: z  reason: collision with root package name */
    public final Rect f2433z;

    public static class SearchAutoComplete extends C0580s {

        /* renamed from: e  reason: collision with root package name */
        public int f2434e;

        /* renamed from: f  reason: collision with root package name */
        public SearchView f2435f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f2436g;
        public final l h;

        public SearchAutoComplete(Context context) {
            this(context, (AttributeSet) null);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i2 = configuration.screenWidthDp;
            int i3 = configuration.screenHeightDp;
            if (i2 >= 960 && i3 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i2 >= 600) {
                return 192;
            }
            if (i2 < 640 || i3 < 480) {
                return 160;
            }
            return 192;
        }

        public final void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                j.b(this, 1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            d dVar = SearchView.f2394g0;
            dVar.getClass();
            d.k();
            Method method = (Method) dVar.f1754c;
            if (method != null) {
                try {
                    method.invoke(this, new Object[]{Boolean.TRUE});
                } catch (Exception unused) {
                }
            }
        }

        public final boolean enoughToFilter() {
            if (this.f2434e <= 0 || super.enoughToFilter()) {
                return true;
            }
            return false;
        }

        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f2436g) {
                l lVar = this.h;
                removeCallbacks(lVar);
                post(lVar);
            }
            return onCreateInputConnection;
        }

        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, (float) getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        public final void onFocusChanged(boolean z2, int i2, Rect rect) {
            super.onFocusChanged(z2, i2, rect);
            SearchView searchView = this.f2435f;
            searchView.u(searchView.N);
            searchView.post(searchView.f2420d0);
            if (searchView.f2423p.hasFocus()) {
                searchView.j();
            }
        }

        public final boolean onKeyPreIme(int i2, KeyEvent keyEvent) {
            if (i2 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                } else if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f2435f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i2, keyEvent);
        }

        public void onWindowFocusChanged(boolean z2) {
            super.onWindowFocusChanged(z2);
            if (z2 && this.f2435f.hasFocus() && getVisibility() == 0) {
                this.f2436g = true;
                Context context = getContext();
                d dVar = SearchView.f2394g0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    a();
                }
            }
        }

        public void performCompletion() {
        }

        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z2) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            l lVar = this.h;
            if (!z2) {
                this.f2436g = false;
                removeCallbacks(lVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else if (inputMethodManager.isActive(this)) {
                this.f2436g = false;
                removeCallbacks(lVar);
                inputMethodManager.showSoftInput(this, 0);
            } else {
                this.f2436g = true;
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f2435f = searchView;
        }

        public void setThreshold(int i2) {
            super.setThreshold(i2);
            this.f2434e = i2;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i2) {
            super(context, attributeSet, i2);
            this.h = new l(this);
            this.f2434e = getThreshold();
        }
    }

    public static class a extends C0213b {
        public static final Parcelable.Creator<a> CREATOR = new Object();

        /* renamed from: c  reason: collision with root package name */
        public boolean f2437c;

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2437c = ((Boolean) parcel.readValue((ClassLoader) null)).booleanValue();
        }

        public final String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f2437c + "}";
        }

        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeValue(Boolean.valueOf(this.f2437c));
        }
    }

    public static class b extends TouchDelegate {

        /* renamed from: a  reason: collision with root package name */
        public final View f2438a;

        /* renamed from: b  reason: collision with root package name */
        public final Rect f2439b = new Rect();

        /* renamed from: c  reason: collision with root package name */
        public final Rect f2440c = new Rect();

        /* renamed from: d  reason: collision with root package name */
        public final Rect f2441d = new Rect();

        /* renamed from: e  reason: collision with root package name */
        public final int f2442e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f2443f;

        public b(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f2442e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            setBounds(rect, rect2);
            this.f2438a = view;
        }

        /* JADX WARNING: Removed duplicated region for block: B:19:0x0040  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x006c A[RETURN] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean onTouchEvent(android.view.MotionEvent r8) {
            /*
                r7 = this;
                float r0 = r8.getX()
                int r0 = (int) r0
                float r1 = r8.getY()
                int r1 = (int) r1
                int r2 = r8.getAction()
                r3 = 2
                r4 = 0
                r5 = 1
                if (r2 == 0) goto L_0x0031
                if (r2 == r5) goto L_0x0022
                if (r2 == r3) goto L_0x0022
                r6 = 3
                if (r2 == r6) goto L_0x001b
                goto L_0x003c
            L_0x001b:
                boolean r2 = r7.f2443f
                r7.f2443f = r4
            L_0x001f:
                r5 = r2
            L_0x0020:
                r2 = 1
                goto L_0x003e
            L_0x0022:
                boolean r2 = r7.f2443f
                if (r2 == 0) goto L_0x001f
                android.graphics.Rect r6 = r7.f2441d
                boolean r6 = r6.contains(r0, r1)
                if (r6 != 0) goto L_0x001f
                r5 = r2
                r2 = 0
                goto L_0x003e
            L_0x0031:
                android.graphics.Rect r2 = r7.f2439b
                boolean r2 = r2.contains(r0, r1)
                if (r2 == 0) goto L_0x003c
                r7.f2443f = r5
                goto L_0x0020
            L_0x003c:
                r2 = 1
                r5 = 0
            L_0x003e:
                if (r5 == 0) goto L_0x006c
                android.graphics.Rect r4 = r7.f2440c
                android.view.View r5 = r7.f2438a
                if (r2 == 0) goto L_0x005c
                boolean r2 = r4.contains(r0, r1)
                if (r2 != 0) goto L_0x005c
                int r0 = r5.getWidth()
                int r0 = r0 / r3
                float r0 = (float) r0
                int r1 = r5.getHeight()
                int r1 = r1 / r3
                float r1 = (float) r1
                r8.setLocation(r0, r1)
                goto L_0x0067
            L_0x005c:
                int r2 = r4.left
                int r0 = r0 - r2
                float r0 = (float) r0
                int r2 = r4.top
                int r1 = r1 - r2
                float r1 = (float) r1
                r8.setLocation(r0, r1)
            L_0x0067:
                boolean r8 = r5.dispatchTouchEvent(r8)
                return r8
            L_0x006c:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.b.onTouchEvent(android.view.MotionEvent):boolean");
        }

        public void setBounds(Rect rect, Rect rect2) {
            this.f2439b.set(rect);
            Rect rect3 = this.f2441d;
            rect3.set(rect);
            int i2 = this.f2442e;
            rect3.inset(-i2, -i2);
            this.f2440c.set(rect2);
        }
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [U0.d, java.lang.Object] */
    static {
        d dVar = null;
        if (Build.VERSION.SDK_INT < 29) {
            Class<AutoCompleteTextView> cls = AutoCompleteTextView.class;
            ? obj = new Object();
            obj.f1752a = null;
            obj.f1753b = null;
            obj.f1754c = null;
            d.k();
            try {
                Method declaredMethod = cls.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                obj.f1752a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = cls.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                obj.f1753b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = cls.getMethod("ensureImeVisible", new Class[]{Boolean.TYPE});
                obj.f1754c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
            dVar = obj;
        }
        f2394g0 = dVar;
    }

    public SearchView(Context context) {
        this(context, (AttributeSet) null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    public void clearFocus() {
        this.f2412S = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f2423p;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.f2412S = false;
    }

    public int getImeOptions() {
        return this.f2423p.getImeOptions();
    }

    public int getInputType() {
        return this.f2423p.getInputType();
    }

    public int getMaxWidth() {
        return this.f2413T;
    }

    public CharSequence getQuery() {
        return this.f2423p.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f2410Q;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f2418b0;
        if (searchableInfo == null || searchableInfo.getHintId() == 0) {
            return this.f2404J;
        }
        return getContext().getText(this.f2418b0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f2401G;
    }

    public int getSuggestionRowLayout() {
        return this.f2400F;
    }

    public c getSuggestionsAdapter() {
        return this.f2408O;
    }

    public final Intent h(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f2415V);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f2419c0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f2418b0.getSearchActivity());
        return intent;
    }

    public final Intent i(Intent intent, SearchableInfo searchableInfo) {
        String str;
        String str2;
        String str3;
        int i2;
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f2419c0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        if (searchableInfo.getVoiceLanguageModeId() != 0) {
            str = resources.getString(searchableInfo.getVoiceLanguageModeId());
        } else {
            str = "free_form";
        }
        String str4 = null;
        if (searchableInfo.getVoicePromptTextId() != 0) {
            str2 = resources.getString(searchableInfo.getVoicePromptTextId());
        } else {
            str2 = null;
        }
        if (searchableInfo.getVoiceLanguageId() != 0) {
            str3 = resources.getString(searchableInfo.getVoiceLanguageId());
        } else {
            str3 = null;
        }
        if (searchableInfo.getVoiceMaxResults() != 0) {
            i2 = searchableInfo.getVoiceMaxResults();
        } else {
            i2 = 1;
        }
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", str);
        intent3.putExtra("android.speech.extra.PROMPT", str2);
        intent3.putExtra("android.speech.extra.LANGUAGE", str3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", i2);
        if (searchActivity != null) {
            str4 = searchActivity.flattenToShortString();
        }
        intent3.putExtra("calling_package", str4);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void j() {
        int i2 = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.f2423p;
        if (i2 >= 29) {
            j.a(searchAutoComplete);
            return;
        }
        d dVar = f2394g0;
        dVar.getClass();
        d.k();
        Method method = (Method) dVar.f1752a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, new Object[0]);
            } catch (Exception unused) {
            }
        }
        dVar.getClass();
        d.k();
        Method method2 = (Method) dVar.f1753b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, new Object[0]);
            } catch (Exception unused2) {
            }
        }
    }

    public final void k() {
        SearchAutoComplete searchAutoComplete = this.f2423p;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.f2407M) {
            clearFocus();
            u(true);
        }
    }

    public final void l(int i2) {
        int i3;
        Uri uri;
        String i4;
        Cursor cursor = this.f2408O.f2030c;
        if (cursor != null && cursor.moveToPosition(i2)) {
            Intent intent = null;
            try {
                int i5 = t1.f6206A;
                String i6 = t1.i(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (i6 == null) {
                    i6 = this.f2418b0.getSuggestIntentAction();
                }
                if (i6 == null) {
                    i6 = "android.intent.action.SEARCH";
                }
                String i7 = t1.i(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (i7 == null) {
                    i7 = this.f2418b0.getSuggestIntentData();
                }
                if (!(i7 == null || (i4 = t1.i(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) == null)) {
                    i7 = i7 + "/" + Uri.encode(i4);
                }
                if (i7 == null) {
                    uri = null;
                } else {
                    uri = Uri.parse(i7);
                }
                intent = h(i6, uri, t1.i(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), t1.i(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e2) {
                try {
                    i3 = cursor.getPosition();
                } catch (RuntimeException unused) {
                    i3 = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + i3 + " returned exception.", e2);
            }
            if (intent != null) {
                try {
                    getContext().startActivity(intent);
                } catch (RuntimeException e3) {
                    Log.e("SearchView", "Failed launch activity: " + intent, e3);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f2423p;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void m(int i2) {
        Editable text = this.f2423p.getText();
        Cursor cursor = this.f2408O.f2030c;
        if (cursor != null) {
            if (cursor.moveToPosition(i2)) {
                String a3 = this.f2408O.a(cursor);
                if (a3 != null) {
                    setQuery(a3);
                } else {
                    setQuery(text);
                }
            } else {
                setQuery(text);
            }
        }
    }

    public final void n(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final void o() {
        SearchAutoComplete searchAutoComplete = this.f2423p;
        Editable text = searchAutoComplete.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            if (this.f2418b0 != null) {
                getContext().startActivity(h("android.intent.action.SEARCH", (Uri) null, (String) null, text.toString()));
            }
            searchAutoComplete.setImeVisibility(false);
            searchAutoComplete.dismissDropDown();
        }
    }

    public void onActionViewCollapsed() {
        setQuery("", false);
        clearFocus();
        u(true);
        this.f2423p.setImeOptions(this.f2417a0);
        this.f2416W = false;
    }

    public void onActionViewExpanded() {
        if (!this.f2416W) {
            this.f2416W = true;
            SearchAutoComplete searchAutoComplete = this.f2423p;
            int imeOptions = searchAutoComplete.getImeOptions();
            this.f2417a0 = imeOptions;
            searchAutoComplete.setImeOptions(imeOptions | 33554432);
            searchAutoComplete.setText("");
            setIconified(false);
        }
    }

    public final void onDetachedFromWindow() {
        removeCallbacks(this.f2420d0);
        post(this.f2421e0);
        super.onDetachedFromWindow();
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        boolean z3 = z2;
        if (z3) {
            SearchAutoComplete searchAutoComplete = this.f2423p;
            int[] iArr = this.f2396B;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.f2397C;
            getLocationInWindow(iArr2);
            int i6 = iArr[1] - iArr2[1];
            int i7 = iArr[0] - iArr2[0];
            Rect rect = this.f2433z;
            rect.set(i7, i6, searchAutoComplete.getWidth() + i7, searchAutoComplete.getHeight() + i6);
            int i8 = rect.left;
            int i9 = rect.right;
            int i10 = i5 - i3;
            Rect rect2 = this.f2395A;
            rect2.set(i8, 0, i9, i10);
            b bVar = this.f2432y;
            if (bVar == null) {
                b bVar2 = new b(rect2, rect, searchAutoComplete);
                this.f2432y = bVar2;
                setTouchDelegate(bVar2);
                return;
            }
            bVar.setBounds(rect2, rect);
        }
    }

    public final void onMeasure(int i2, int i3) {
        int i4;
        if (this.N) {
            super.onMeasure(i2, i3);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE) {
            int i5 = this.f2413T;
            size = i5 > 0 ? Math.min(i5, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f2413T;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i4 = this.f2413T) > 0) {
            size = Math.min(i4, size);
        }
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.f2075a);
        u(aVar.f2437c);
        requestLayout();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.os.Parcelable, androidx.appcompat.widget.SearchView$a, a0.b] */
    public final Parcelable onSaveInstanceState() {
        ? bVar = new C0213b(super.onSaveInstanceState());
        bVar.f2437c = this.N;
        return bVar;
    }

    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        post(this.f2420d0);
    }

    public final void p() {
        int i2;
        int[] iArr;
        boolean isEmpty = TextUtils.isEmpty(this.f2423p.getText());
        if (!isEmpty || (this.f2407M && !this.f2416W)) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        ImageView imageView = this.f2429v;
        imageView.setVisibility(i2);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            if (!isEmpty) {
                iArr = ViewGroup.ENABLED_STATE_SET;
            } else {
                iArr = ViewGroup.EMPTY_STATE_SET;
            }
            drawable.setState(iArr);
        }
    }

    public final void q() {
        int[] iArr;
        if (this.f2423p.hasFocus()) {
            iArr = ViewGroup.FOCUSED_STATE_SET;
        } else {
            iArr = ViewGroup.EMPTY_STATE_SET;
        }
        Drawable background = this.f2425r.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f2426s.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public final void r() {
        Drawable drawable;
        SpannableStringBuilder queryHint = getQueryHint();
        if (queryHint == null) {
            queryHint = "";
        }
        boolean z2 = this.f2407M;
        SearchAutoComplete searchAutoComplete = this.f2423p;
        if (z2 && (drawable = this.f2399E) != null) {
            int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
            drawable.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
            spannableStringBuilder.append(queryHint);
            queryHint = spannableStringBuilder;
        }
        searchAutoComplete.setHint(queryHint);
    }

    public final boolean requestFocus(int i2, Rect rect) {
        if (this.f2412S || !isFocusable()) {
            return false;
        }
        if (this.N) {
            return super.requestFocus(i2, rect);
        }
        boolean requestFocus = this.f2423p.requestFocus(i2, rect);
        if (requestFocus) {
            u(false);
        }
        return requestFocus;
    }

    public final void s() {
        int i2;
        if ((this.f2409P || this.f2414U) && !this.N && (this.f2428u.getVisibility() == 0 || this.f2430w.getVisibility() == 0)) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.f2426s.setVisibility(i2);
    }

    public void setAppSearchData(Bundle bundle) {
        this.f2419c0 = bundle;
    }

    public void setIconified(boolean z2) {
        if (z2) {
            k();
            return;
        }
        u(false);
        SearchAutoComplete searchAutoComplete = this.f2423p;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f2406L;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z2) {
        if (this.f2407M != z2) {
            this.f2407M = z2;
            u(z2);
            r();
        }
    }

    public void setImeOptions(int i2) {
        this.f2423p.setImeOptions(i2);
    }

    public void setInputType(int i2) {
        this.f2423p.setInputType(i2);
    }

    public void setMaxWidth(int i2) {
        this.f2413T = i2;
        requestLayout();
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f2405K = onFocusChangeListener;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f2406L = onClickListener;
    }

    public void setQuery(CharSequence charSequence, boolean z2) {
        SearchAutoComplete searchAutoComplete = this.f2423p;
        searchAutoComplete.setText(charSequence);
        if (charSequence != null) {
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f2415V = charSequence;
        }
        if (z2 && !TextUtils.isEmpty(charSequence)) {
            o();
        }
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f2410Q = charSequence;
        r();
    }

    public void setQueryRefinementEnabled(boolean z2) {
        int i2;
        this.f2411R = z2;
        c cVar = this.f2408O;
        if (cVar instanceof t1) {
            t1 t1Var = (t1) cVar;
            if (z2) {
                i2 = 2;
            } else {
                i2 = 1;
            }
            t1Var.setQueryRefinement(i2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0096, code lost:
        if (getContext().getPackageManager().resolveActivity(r0, 65536) != null) goto L_0x009a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setSearchableInfo(android.app.SearchableInfo r7) {
        /*
            r6 = this;
            r6.f2418b0 = r7
            r0 = 0
            r1 = 1
            androidx.appcompat.widget.SearchView$SearchAutoComplete r2 = r6.f2423p
            if (r7 == 0) goto L_0x0066
            int r7 = r7.getSuggestThreshold()
            r2.setThreshold(r7)
            android.app.SearchableInfo r7 = r6.f2418b0
            int r7 = r7.getImeOptions()
            r2.setImeOptions(r7)
            android.app.SearchableInfo r7 = r6.f2418b0
            int r7 = r7.getInputType()
            r3 = r7 & 15
            if (r3 != r1) goto L_0x0031
            r3 = -65537(0xfffffffffffeffff, float:NaN)
            r7 = r7 & r3
            android.app.SearchableInfo r3 = r6.f2418b0
            java.lang.String r3 = r3.getSuggestAuthority()
            if (r3 == 0) goto L_0x0031
            r3 = 589824(0x90000, float:8.2652E-40)
            r7 = r7 | r3
        L_0x0031:
            r2.setInputType(r7)
            Z.c r7 = r6.f2408O
            if (r7 == 0) goto L_0x003b
            r7.changeCursor(r0)
        L_0x003b:
            android.app.SearchableInfo r7 = r6.f2418b0
            java.lang.String r7 = r7.getSuggestAuthority()
            if (r7 == 0) goto L_0x0063
            n.t1 r7 = new n.t1
            android.content.Context r3 = r6.getContext()
            android.app.SearchableInfo r4 = r6.f2418b0
            java.util.WeakHashMap r5 = r6.f2422f0
            r7.<init>(r3, r6, r4, r5)
            r6.f2408O = r7
            r2.setAdapter(r7)
            Z.c r7 = r6.f2408O
            n.t1 r7 = (n.t1) r7
            boolean r3 = r6.f2411R
            if (r3 == 0) goto L_0x005f
            r3 = 2
            goto L_0x0060
        L_0x005f:
            r3 = 1
        L_0x0060:
            r7.setQueryRefinement(r3)
        L_0x0063:
            r6.r()
        L_0x0066:
            android.app.SearchableInfo r7 = r6.f2418b0
            r3 = 0
            if (r7 == 0) goto L_0x0099
            boolean r7 = r7.getVoiceSearchEnabled()
            if (r7 == 0) goto L_0x0099
            android.app.SearchableInfo r7 = r6.f2418b0
            boolean r7 = r7.getVoiceSearchLaunchWebSearch()
            if (r7 == 0) goto L_0x007c
            android.content.Intent r0 = r6.f2402H
            goto L_0x0086
        L_0x007c:
            android.app.SearchableInfo r7 = r6.f2418b0
            boolean r7 = r7.getVoiceSearchLaunchRecognizer()
            if (r7 == 0) goto L_0x0086
            android.content.Intent r0 = r6.f2403I
        L_0x0086:
            if (r0 == 0) goto L_0x0099
            android.content.Context r7 = r6.getContext()
            android.content.pm.PackageManager r7 = r7.getPackageManager()
            r4 = 65536(0x10000, float:9.18355E-41)
            android.content.pm.ResolveInfo r7 = r7.resolveActivity(r0, r4)
            if (r7 == 0) goto L_0x0099
            goto L_0x009a
        L_0x0099:
            r1 = 0
        L_0x009a:
            r6.f2414U = r1
            if (r1 == 0) goto L_0x00a3
            java.lang.String r7 = "nm"
            r2.setPrivateImeOptions(r7)
        L_0x00a3:
            boolean r7 = r6.N
            r6.u(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.setSearchableInfo(android.app.SearchableInfo):void");
    }

    public void setSubmitButtonEnabled(boolean z2) {
        this.f2409P = z2;
        u(this.N);
    }

    public void setSuggestionsAdapter(c cVar) {
        this.f2408O = cVar;
        this.f2423p.setAdapter(cVar);
    }

    public final void t(boolean z2) {
        int i2;
        boolean z3 = this.f2409P;
        if (!z3 || ((!z3 && !this.f2414U) || this.N || !hasFocus() || (!z2 && this.f2414U))) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        this.f2428u.setVisibility(i2);
    }

    public final void u(boolean z2) {
        int i2;
        int i3;
        int i4;
        this.N = z2;
        int i5 = 8;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        boolean isEmpty = TextUtils.isEmpty(this.f2423p.getText());
        this.f2427t.setVisibility(i2);
        t(!isEmpty);
        if (z2) {
            i3 = 8;
        } else {
            i3 = 0;
        }
        this.f2424q.setVisibility(i3);
        ImageView imageView = this.f2398D;
        if (imageView.getDrawable() == null || this.f2407M) {
            i4 = 8;
        } else {
            i4 = 0;
        }
        imageView.setVisibility(i4);
        p();
        if (this.f2414U && !this.N && isEmpty) {
            this.f2428u.setVisibility(8);
            i5 = 0;
        }
        this.f2430w.setVisibility(i5);
        s();
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SearchView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2433z = new Rect();
        this.f2395A = new Rect();
        this.f2396B = new int[2];
        this.f2397C = new int[2];
        this.f2420d0 = new C0556j1(this);
        this.f2421e0 = new C0559k1(this);
        this.f2422f0 = new WeakHashMap();
        h hVar = new h(this);
        i iVar = new i(this);
        C0568n1 n1Var = new C0568n1(this);
        C0571o1 o1Var = new C0571o1(this);
        C0574p1 p1Var = new C0574p1(this);
        C0553i1 i1Var = new C0553i1(this);
        int[] iArr = C0412a.f5175v;
        Context context2 = context;
        AttributeSet attributeSet2 = attributeSet;
        int i3 = i2;
        A1 e2 = A1.e(context2, attributeSet2, iArr, i3, 0);
        C0167x0.saveAttributeDataForStyleable(this, context2, iArr, attributeSet2, e2.f5931b, i3, 0);
        LayoutInflater from = LayoutInflater.from(context);
        TypedArray typedArray = e2.f5931b;
        from.inflate(typedArray.getResourceId(19, R.layout.abc_search_view), this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f2423p = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f2424q = findViewById(R.id.search_edit_frame);
        View findViewById = findViewById(R.id.search_plate);
        this.f2425r = findViewById;
        View findViewById2 = findViewById(R.id.submit_area);
        this.f2426s = findViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f2427t = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f2428u = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f2429v = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f2430w = imageView4;
        i iVar2 = iVar;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.f2398D = imageView5;
        C0167x0.setBackground(findViewById, e2.b(20));
        C0167x0.setBackground(findViewById2, e2.b(25));
        imageView.setImageDrawable(e2.b(23));
        imageView2.setImageDrawable(e2.b(15));
        imageView3.setImageDrawable(e2.b(12));
        imageView4.setImageDrawable(e2.b(28));
        imageView5.setImageDrawable(e2.b(23));
        this.f2399E = e2.b(22);
        K1.setTooltipText(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.f2400F = typedArray.getResourceId(26, R.layout.abc_search_dropdown_item_icons_2line);
        this.f2401G = typedArray.getResourceId(13, 0);
        imageView.setOnClickListener(hVar);
        imageView3.setOnClickListener(hVar);
        imageView2.setOnClickListener(hVar);
        imageView4.setOnClickListener(hVar);
        searchAutoComplete.setOnClickListener(hVar);
        searchAutoComplete.addTextChangedListener(i1Var);
        searchAutoComplete.setOnEditorActionListener(n1Var);
        searchAutoComplete.setOnItemClickListener(o1Var);
        searchAutoComplete.setOnItemSelectedListener(p1Var);
        searchAutoComplete.setOnKeyListener(iVar2);
        searchAutoComplete.setOnFocusChangeListener(new C0562l1(this));
        setIconifiedByDefault(typedArray.getBoolean(18, true));
        int dimensionPixelSize = typedArray.getDimensionPixelSize(2, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.f2404J = typedArray.getText(14);
        this.f2410Q = typedArray.getText(21);
        int i4 = typedArray.getInt(6, -1);
        if (i4 != -1) {
            setImeOptions(i4);
        }
        int i5 = typedArray.getInt(5, -1);
        if (i5 != -1) {
            setInputType(i5);
        }
        setFocusable(typedArray.getBoolean(1, true));
        e2.recycle();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f2402H = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f2403I = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f2431x = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new C0565m1(this));
        }
        u(this.f2407M);
        r();
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.f2423p;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    public void setOnCloseListener(C0577q1 q1Var) {
    }

    public void setOnQueryTextListener(C0579r1 r1Var) {
    }

    public void setOnSuggestionListener(s1 s1Var) {
    }
}

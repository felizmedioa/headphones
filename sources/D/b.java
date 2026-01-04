package D;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

public class b {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f704a;

    /* renamed from: b  reason: collision with root package name */
    public final String f705b;

    /* renamed from: c  reason: collision with root package name */
    public final a f706c;

    /* renamed from: d  reason: collision with root package name */
    public int f707d;

    /* renamed from: e  reason: collision with root package name */
    public float f708e;

    /* renamed from: f  reason: collision with root package name */
    public String f709f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f710g;
    public int h;

    public b(String str, a aVar) {
        this.f704a = false;
        this.f705b = str;
        this.f706c = aVar;
    }

    public static void parse(Context context, XmlPullParser xmlPullParser, HashMap<String, b> hashMap) {
        a aVar;
        Object valueOf;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.f732f);
        int indexCount = obtainStyledAttributes.getIndexCount();
        String str = null;
        Object obj = null;
        a aVar2 = null;
        boolean z2 = false;
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                str = obtainStyledAttributes.getString(index);
                if (str != null && str.length() > 0) {
                    str = Character.toUpperCase(str.charAt(0)) + str.substring(1);
                }
            } else if (index == 10) {
                str = obtainStyledAttributes.getString(index);
                z2 = true;
            } else if (index == 1) {
                obj = Boolean.valueOf(obtainStyledAttributes.getBoolean(index, false));
                aVar2 = a.f701f;
            } else {
                if (index == 3) {
                    aVar = a.f698c;
                    valueOf = Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                } else if (index == 2) {
                    aVar = a.f699d;
                    valueOf = Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                } else {
                    a aVar3 = a.f702g;
                    if (index == 7) {
                        obj = Float.valueOf(TypedValue.applyDimension(1, obtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                    } else if (index == 4) {
                        obj = Float.valueOf(obtainStyledAttributes.getDimension(index, 0.0f));
                    } else if (index == 5) {
                        aVar = a.f697b;
                        valueOf = Float.valueOf(obtainStyledAttributes.getFloat(index, Float.NaN));
                    } else if (index == 6) {
                        aVar = a.f696a;
                        valueOf = Integer.valueOf(obtainStyledAttributes.getInteger(index, -1));
                    } else if (index == 9) {
                        aVar = a.f700e;
                        valueOf = obtainStyledAttributes.getString(index);
                    } else if (index == 8) {
                        aVar = a.h;
                        int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                        if (resourceId == -1) {
                            resourceId = obtainStyledAttributes.getInt(index, -1);
                        }
                        valueOf = Integer.valueOf(resourceId);
                    }
                    aVar2 = aVar3;
                }
                Object obj2 = valueOf;
                aVar2 = aVar;
                obj = obj2;
            }
        }
        if (!(str == null || obj == null)) {
            hashMap.put(str, new b(str, aVar2, obj, z2));
        }
        obtainStyledAttributes.recycle();
    }

    public static void setAttributes(View view, HashMap<String, b> hashMap) {
        String str;
        Class<?> cls = view.getClass();
        for (String next : hashMap.keySet()) {
            b bVar = hashMap.get(next);
            if (!bVar.f704a) {
                str = "set" + next;
            } else {
                str = next;
            }
            try {
                int ordinal = bVar.f706c.ordinal();
                Class cls2 = Float.TYPE;
                Class cls3 = Integer.TYPE;
                switch (ordinal) {
                    case 0:
                        cls.getMethod(str, new Class[]{cls3}).invoke(view, new Object[]{Integer.valueOf(bVar.f707d)});
                        break;
                    case 1:
                        cls.getMethod(str, new Class[]{cls2}).invoke(view, new Object[]{Float.valueOf(bVar.f708e)});
                        break;
                    case 2:
                        cls.getMethod(str, new Class[]{cls3}).invoke(view, new Object[]{Integer.valueOf(bVar.h)});
                        break;
                    case 3:
                        Method method = cls.getMethod(str, new Class[]{Drawable.class});
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(bVar.h);
                        method.invoke(view, new Object[]{colorDrawable});
                        break;
                    case 4:
                        cls.getMethod(str, new Class[]{CharSequence.class}).invoke(view, new Object[]{bVar.f709f});
                        break;
                    case 5:
                        cls.getMethod(str, new Class[]{Boolean.TYPE}).invoke(view, new Object[]{Boolean.valueOf(bVar.f710g)});
                        break;
                    case 6:
                        cls.getMethod(str, new Class[]{cls2}).invoke(view, new Object[]{Float.valueOf(bVar.f708e)});
                        break;
                    case 7:
                        cls.getMethod(str, new Class[]{cls3}).invoke(view, new Object[]{Integer.valueOf(bVar.f707d)});
                        break;
                }
            } catch (NoSuchMethodException e2) {
                Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e2);
            } catch (IllegalAccessException e3) {
                Log.e("TransitionLayout", " Custom Attribute \"" + next + "\" not found on " + cls.getName(), e3);
            } catch (InvocationTargetException e4) {
                Log.e("TransitionLayout", " Custom Attribute \"" + next + "\" not found on " + cls.getName(), e4);
            }
        }
    }

    public final float a() {
        switch (this.f706c.ordinal()) {
            case 0:
                return (float) this.f707d;
            case 1:
            case 6:
                return this.f708e;
            case 2:
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
                throw new RuntimeException("Cannot interpolate String");
            case 5:
                if (this.f710g) {
                    return 1.0f;
                }
                return 0.0f;
            default:
                return Float.NaN;
        }
    }

    public void applyCustom(View view) {
        String str;
        Class<?> cls = view.getClass();
        boolean z2 = this.f704a;
        String str2 = this.f705b;
        if (!z2) {
            str = "set" + str2;
        } else {
            str = str2;
        }
        try {
            int ordinal = this.f706c.ordinal();
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            switch (ordinal) {
                case 0:
                case 7:
                    cls.getMethod(str, new Class[]{cls2}).invoke(view, new Object[]{Integer.valueOf(this.f707d)});
                    return;
                case 1:
                    cls.getMethod(str, new Class[]{cls3}).invoke(view, new Object[]{Float.valueOf(this.f708e)});
                    return;
                case 2:
                    cls.getMethod(str, new Class[]{cls2}).invoke(view, new Object[]{Integer.valueOf(this.h)});
                    return;
                case 3:
                    Method method = cls.getMethod(str, new Class[]{Drawable.class});
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(this.h);
                    method.invoke(view, new Object[]{colorDrawable});
                    return;
                case 4:
                    cls.getMethod(str, new Class[]{CharSequence.class}).invoke(view, new Object[]{this.f709f});
                    return;
                case 5:
                    cls.getMethod(str, new Class[]{Boolean.TYPE}).invoke(view, new Object[]{Boolean.valueOf(this.f710g)});
                    return;
                case 6:
                    cls.getMethod(str, new Class[]{cls3}).invoke(view, new Object[]{Float.valueOf(this.f708e)});
                    return;
                default:
                    return;
            }
        } catch (NoSuchMethodException e2) {
            Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e2);
        } catch (IllegalAccessException e3) {
            Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName(), e3);
        } catch (InvocationTargetException e4) {
            Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName(), e4);
        }
    }

    public final int b() {
        int ordinal = this.f706c.ordinal();
        if (ordinal == 2 || ordinal == 3) {
            return 4;
        }
        return 1;
    }

    public void getValuesToInterpolate(float[] fArr) {
        float f2;
        switch (this.f706c.ordinal()) {
            case 0:
                fArr[0] = (float) this.f707d;
                return;
            case 1:
                fArr[0] = this.f708e;
                return;
            case 2:
            case 3:
                int i2 = this.h;
                float pow = (float) Math.pow((double) (((float) ((i2 >> 16) & 255)) / 255.0f), 2.2d);
                float pow2 = (float) Math.pow((double) (((float) ((i2 >> 8) & 255)) / 255.0f), 2.2d);
                fArr[0] = pow;
                fArr[1] = pow2;
                fArr[2] = (float) Math.pow((double) (((float) (i2 & 255)) / 255.0f), 2.2d);
                fArr[3] = ((float) ((i2 >> 24) & 255)) / 255.0f;
                return;
            case 4:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 5:
                if (this.f710g) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                fArr[0] = f2;
                return;
            case 6:
                fArr[0] = this.f708e;
                return;
            default:
                return;
        }
    }

    public void setColorValue(int i2) {
        this.h = i2;
    }

    public void setFloatValue(float f2) {
        this.f708e = f2;
    }

    public void setIntValue(int i2) {
        this.f707d = i2;
    }

    public void setStringValue(String str) {
        this.f709f = str;
    }

    public void setValue(float[] fArr) {
        boolean z2 = false;
        switch (this.f706c.ordinal()) {
            case 0:
            case 7:
                this.f707d = (int) fArr[0];
                return;
            case 1:
                this.f708e = fArr[0];
                return;
            case 2:
            case 3:
                int HSVToColor = Color.HSVToColor(fArr);
                this.h = HSVToColor;
                int i2 = (int) (fArr[3] * 255.0f);
                int i3 = (i2 & (~(i2 >> 31))) - 255;
                this.h = (((i3 & (i3 >> 31)) + 255) << 24) | (HSVToColor & 16777215);
                return;
            case 4:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 5:
                if (((double) fArr[0]) > 0.5d) {
                    z2 = true;
                }
                this.f710g = z2;
                return;
            case 6:
                this.f708e = fArr[0];
                return;
            default:
                return;
        }
    }

    public b(String str, a aVar, Object obj, boolean z2) {
        this.f705b = str;
        this.f706c = aVar;
        this.f704a = z2;
        setValue(obj);
    }

    public void setValue(Object obj) {
        switch (this.f706c.ordinal()) {
            case 0:
            case 7:
                this.f707d = ((Integer) obj).intValue();
                return;
            case 1:
                this.f708e = ((Float) obj).floatValue();
                return;
            case 2:
            case 3:
                this.h = ((Integer) obj).intValue();
                return;
            case 4:
                this.f709f = (String) obj;
                return;
            case 5:
                this.f710g = ((Boolean) obj).booleanValue();
                return;
            case 6:
                this.f708e = ((Float) obj).floatValue();
                return;
            default:
                return;
        }
    }

    public b(b bVar, Object obj) {
        this.f704a = false;
        this.f705b = bVar.f705b;
        this.f706c = bVar.f706c;
        setValue(obj);
    }
}

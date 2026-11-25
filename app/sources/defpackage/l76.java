package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l76 {
    public boolean a = false;
    public String b;
    public k76 c;
    public int d;
    public float e;
    public String f;
    public boolean g;
    public int h;

    public l76(l76 l76Var, Object obj) {
        this.b = l76Var.b;
        this.c = l76Var.c;
        g(obj);
    }

    public static HashMap a(View view, HashMap map) {
        HashMap map2 = new HashMap();
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            l76 l76Var = (l76) map.get(str);
            try {
                if (str.equals("BackgroundColor")) {
                    map2.put(str, new l76(l76Var, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())));
                } else {
                    map2.put(str, new l76(l76Var, cls.getMethod("getMap" + str, null).invoke(view, null)));
                }
            } catch (IllegalAccessException e) {
                StringBuilder sbU = u.u(" Custom Attribute \"", str, "\" not found on ");
                sbU.append(cls.getName());
                Log.e("TransitionLayout", sbU.toString(), e);
            } catch (NoSuchMethodException e2) {
                Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e2);
            } catch (InvocationTargetException e3) {
                StringBuilder sbU2 = u.u(" Custom Attribute \"", str, "\" not found on ");
                sbU2.append(cls.getName());
                Log.e("TransitionLayout", sbU2.toString(), e3);
            }
        }
        return map2;
    }

    public static void e(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        k76 k76Var;
        Object objValueOf;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), dwr.d);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object objValueOf2 = null;
        k76 k76Var2 = null;
        boolean z = false;
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == 10) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z = true;
            } else if (index == 1) {
                objValueOf2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                k76Var2 = k76.BOOLEAN_TYPE;
            } else {
                if (index == 3) {
                    k76Var = k76.COLOR_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == 2) {
                    k76Var = k76.COLOR_DRAWABLE_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == 7) {
                    k76Var = k76.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == 4) {
                    k76Var = k76.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 5) {
                    k76Var = k76.FLOAT_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == 6) {
                    k76Var = k76.INT_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == 9) {
                    k76Var = k76.STRING_TYPE;
                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == 8) {
                    k76Var = k76.REFERENCE_TYPE;
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    objValueOf = Integer.valueOf(resourceId);
                }
                Object obj = objValueOf;
                k76Var2 = k76Var;
                objValueOf2 = obj;
            }
        }
        if (string != null && objValueOf2 != null) {
            l76 l76Var = new l76();
            l76Var.b = string;
            l76Var.c = k76Var2;
            l76Var.a = z;
            l76Var.g(objValueOf2);
            map.put(string, l76Var);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void f(View view, HashMap map) {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            l76 l76Var = (l76) map.get(str);
            String strL = !l76Var.a ? rr4.l("set", str) : str;
            try {
                int iOrdinal = l76Var.c.ordinal();
                Class cls2 = Float.TYPE;
                Class cls3 = Integer.TYPE;
                switch (iOrdinal) {
                    case 0:
                        cls.getMethod(strL, cls3).invoke(view, Integer.valueOf(l76Var.d));
                        break;
                    case 1:
                        cls.getMethod(strL, cls2).invoke(view, Float.valueOf(l76Var.e));
                        break;
                    case 2:
                        cls.getMethod(strL, cls3).invoke(view, Integer.valueOf(l76Var.h));
                        break;
                    case 3:
                        Method method = cls.getMethod(strL, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(l76Var.h);
                        method.invoke(view, colorDrawable);
                        break;
                    case 4:
                        cls.getMethod(strL, CharSequence.class).invoke(view, l76Var.f);
                        break;
                    case 5:
                        cls.getMethod(strL, Boolean.TYPE).invoke(view, Boolean.valueOf(l76Var.g));
                        break;
                    case 6:
                        cls.getMethod(strL, cls2).invoke(view, Float.valueOf(l76Var.e));
                        break;
                    case 7:
                        cls.getMethod(strL, cls3).invoke(view, Integer.valueOf(l76Var.d));
                        break;
                }
            } catch (IllegalAccessException e) {
                StringBuilder sbU = u.u(" Custom Attribute \"", str, "\" not found on ");
                sbU.append(cls.getName());
                Log.e("TransitionLayout", sbU.toString(), e);
            } catch (NoSuchMethodException e2) {
                Log.e("TransitionLayout", cls.getName() + " must have a method " + strL, e2);
            } catch (InvocationTargetException e3) {
                StringBuilder sbU2 = u.u(" Custom Attribute \"", str, "\" not found on ");
                sbU2.append(cls.getName());
                Log.e("TransitionLayout", sbU2.toString(), e3);
            }
        }
    }

    public final float b() {
        switch (this.c.ordinal()) {
            case 0:
                return this.d;
            case 1:
            case 6:
                return this.e;
            case 2:
            case 3:
                k530.m("Color does not have a single color to interpolate");
                return 0.0f;
            case 4:
                k530.m("Cannot interpolate String");
                return 0.0f;
            case 5:
                return this.g ? 1.0f : 0.0f;
            default:
                return Float.NaN;
        }
    }

    public final void c(float[] fArr) {
        switch (this.c.ordinal()) {
            case 0:
                fArr[0] = this.d;
                break;
            case 1:
                fArr[0] = this.e;
                break;
            case 2:
            case 3:
                int i = this.h;
                int i2 = (i >> 24) & 255;
                float fPow = (float) Math.pow(((i >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i2 / 255.0f;
                break;
            case 4:
                k530.m("Color does not have a single color to interpolate");
                break;
            case 5:
                fArr[0] = this.g ? 1.0f : 0.0f;
                break;
            case 6:
                fArr[0] = this.e;
                break;
        }
    }

    public final int d() {
        int iOrdinal = this.c.ordinal();
        return (iOrdinal == 2 || iOrdinal == 3) ? 4 : 1;
    }

    public final void g(Object obj) {
        switch (this.c.ordinal()) {
            case 0:
            case 7:
                this.d = ((Integer) obj).intValue();
                break;
            case 1:
                this.e = ((Float) obj).floatValue();
                break;
            case 2:
            case 3:
                this.h = ((Integer) obj).intValue();
                break;
            case 4:
                this.f = (String) obj;
                break;
            case 5:
                this.g = ((Boolean) obj).booleanValue();
                break;
            case 6:
                this.e = ((Float) obj).floatValue();
                break;
        }
    }
}

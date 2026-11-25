package defpackage;

import android.graphics.Rect;
import android.util.Log;
import io.netty.handler.codec.http.HttpConstants;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wal implements Comparable {
    public int d;
    public float b = 0.0f;
    public int c = 0;
    public final LinkedHashMap e = new LinkedHashMap();
    public float f = 1.0f;
    public float g = 0.0f;
    public float h = 0.0f;
    public float i = 0.0f;
    public float j = 1.0f;
    public float k = 1.0f;
    public float l = Float.NaN;
    public float m = Float.NaN;
    public float n = 0.0f;
    public float o = 0.0f;
    public float p = 0.0f;
    public float q = Float.NaN;
    public float r = Float.NaN;

    public static boolean b(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return Float.isNaN(f) != Float.isNaN(f2);
        }
        return Math.abs(f - f2) > 1.0E-6f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(HashMap map, int i) {
        for (String str : map.keySet()) {
            zm20 zm20Var = (zm20) map.get(str);
            if (zm20Var != null) {
                str.getClass();
                byte b = -1;
                switch (str.hashCode()) {
                    case -1249320806:
                        if (str.equals("rotationX")) {
                            b = 0;
                        }
                        break;
                    case -1249320805:
                        if (str.equals("rotationY")) {
                            b = 1;
                        }
                        break;
                    case -1225497657:
                        if (str.equals("translationX")) {
                            b = 2;
                        }
                        break;
                    case -1225497656:
                        if (str.equals("translationY")) {
                            b = 3;
                        }
                        break;
                    case -1225497655:
                        if (str.equals("translationZ")) {
                            b = 4;
                        }
                        break;
                    case -1001078227:
                        if (str.equals("progress")) {
                            b = 5;
                        }
                        break;
                    case -908189618:
                        if (str.equals("scaleX")) {
                            b = 6;
                        }
                        break;
                    case -908189617:
                        if (str.equals("scaleY")) {
                            b = 7;
                        }
                        break;
                    case -760884510:
                        if (str.equals("transformPivotX")) {
                            b = 8;
                        }
                        break;
                    case -760884509:
                        if (str.equals("transformPivotY")) {
                            b = 9;
                        }
                        break;
                    case -40300674:
                        if (str.equals("rotation")) {
                            b = 10;
                        }
                        break;
                    case -4379043:
                        if (str.equals("elevation")) {
                            b = 11;
                        }
                        break;
                    case 37232917:
                        if (str.equals("transitionPathRotate")) {
                            b = 12;
                        }
                        break;
                    case 92909918:
                        if (str.equals("alpha")) {
                            b = HttpConstants.CR;
                        }
                        break;
                }
                switch (b) {
                    case 0:
                        zm20Var.b(i, Float.isNaN(this.i) ? 0.0f : this.i);
                        break;
                    case 1:
                        zm20Var.b(i, Float.isNaN(this.b) ? 0.0f : this.b);
                        break;
                    case 2:
                        zm20Var.b(i, Float.isNaN(this.n) ? 0.0f : this.n);
                        break;
                    case 3:
                        zm20Var.b(i, Float.isNaN(this.o) ? 0.0f : this.o);
                        break;
                    case 4:
                        zm20Var.b(i, Float.isNaN(this.p) ? 0.0f : this.p);
                        break;
                    case 5:
                        zm20Var.b(i, Float.isNaN(this.r) ? 0.0f : this.r);
                        break;
                    case 6:
                        zm20Var.b(i, Float.isNaN(this.j) ? 1.0f : this.j);
                        break;
                    case 7:
                        zm20Var.b(i, Float.isNaN(this.k) ? 1.0f : this.k);
                        break;
                    case 8:
                        zm20Var.b(i, Float.isNaN(this.l) ? 0.0f : this.l);
                        break;
                    case 9:
                        zm20Var.b(i, Float.isNaN(this.m) ? 0.0f : this.m);
                        break;
                    case 10:
                        zm20Var.b(i, Float.isNaN(this.h) ? 0.0f : this.h);
                        break;
                    case 11:
                        zm20Var.b(i, Float.isNaN(this.g) ? 0.0f : this.g);
                        break;
                    case 12:
                        zm20Var.b(i, Float.isNaN(this.q) ? 0.0f : this.q);
                        break;
                    case 13:
                        zm20Var.b(i, Float.isNaN(this.f) ? 1.0f : this.f);
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                            String str2 = str.split(",")[1];
                            LinkedHashMap linkedHashMap = this.e;
                            if (linkedHashMap.containsKey(str2)) {
                                l76 l76Var = (l76) linkedHashMap.get(str2);
                                if (zm20Var instanceof wm20) {
                                    ((wm20) zm20Var).f.append(i, l76Var);
                                } else {
                                    Log.e("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i + ", value" + l76Var.b() + zm20Var);
                                }
                            }
                        } else {
                            Log.e("MotionPaths", "UNKNOWN spline ".concat(str));
                        }
                        break;
                }
            }
        }
    }

    public final void c(Rect rect, l86 l86Var, int i, int i2) {
        rect.width();
        rect.height();
        g86 g86VarI = l86Var.i(i2);
        j86 j86Var = g86VarI.c;
        i86 i86Var = g86VarI.d;
        int i3 = j86Var.c;
        this.c = i3;
        int i4 = j86Var.b;
        this.d = i4;
        this.f = (i4 == 0 || i3 != 0) ? j86Var.d : 0.0f;
        k86 k86Var = g86VarI.f;
        this.g = k86Var.n;
        this.h = k86Var.b;
        this.i = k86Var.c;
        this.b = k86Var.d;
        this.j = k86Var.e;
        this.k = k86Var.f;
        this.l = k86Var.g;
        this.m = k86Var.h;
        this.n = k86Var.j;
        this.o = k86Var.k;
        this.p = k86Var.l;
        tx9.e(i86Var.d);
        this.q = i86Var.h;
        this.r = g86VarI.c.e;
        for (String str : g86VarI.g.keySet()) {
            l76 l76Var = (l76) g86VarI.g.get(str);
            int iOrdinal = l76Var.c.ordinal();
            if (iOrdinal != 4 && iOrdinal != 5 && iOrdinal != 7) {
                this.e.put(str, l76Var);
            }
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return;
                    }
                }
            }
            float f = this.h + 90.0f;
            this.h = f;
            if (f > 180.0f) {
                this.h = f - 360.0f;
                return;
            }
            return;
        }
        this.h -= 90.0f;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ((wal) obj).getClass();
        return Float.compare(0.0f, 0.0f);
    }
}

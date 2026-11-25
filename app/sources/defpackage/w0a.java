package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class w0a {
    public static final DecimalFormat a;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setMaximumFractionDigits(1);
        a = decimalFormat;
    }

    public static final uoy a(float f, vok vokVar) {
        int i;
        int i2 = v0a.a[vokVar.ordinal()];
        if (i2 == 1) {
            i = R.string.line_graph_y_axis_feet;
        } else {
            if (i2 != 2) {
                k530.a();
                return null;
            }
            i = R.string.line_graph_y_axis_meters;
        }
        String str = a.format(Float.valueOf(f));
        str.getClass();
        return dpy.e(i, new apy(str));
    }

    public static final uoy b(float f, vok vokVar) {
        int i;
        vokVar.getClass();
        int i2 = v0a.a[vokVar.ordinal()];
        if (i2 == 1) {
            i = R.string.nav_elevation_scrub_indicator_distance_miles;
        } else {
            if (i2 != 2) {
                k530.a();
                return null;
            }
            i = R.string.nav_elevation_scrub_indicator_distance_kilometers;
        }
        String str = a.format(Float.valueOf(f));
        str.getClass();
        return dpy.e(i, new apy(str));
    }

    public static final uoy c(float f, vok vokVar) {
        int i;
        vokVar.getClass();
        int i2 = v0a.a[vokVar.ordinal()];
        if (i2 == 1) {
            i = R.string.nav_elevation_scrub_indicator_elevation_feet;
        } else {
            if (i2 != 2) {
                k530.a();
                return null;
            }
            i = R.string.nav_elevation_scrub_indicator_elevation_meters;
        }
        String str = a.format(Integer.valueOf((int) f));
        str.getClass();
        return dpy.e(i, new apy(str));
    }

    public static final tfg d(tfg tfgVar, vok vokVar) {
        Float fValueOf;
        Float fValueOf2;
        int i;
        vokVar.getClass();
        Iterator<E> it = tfgVar.iterator();
        if (it.hasNext()) {
            float fMax = ((t2a) it.next()).g;
            while (it.hasNext()) {
                fMax = Math.max(fMax, ((t2a) it.next()).g);
            }
            fValueOf = Float.valueOf(fMax);
        } else {
            fValueOf = null;
        }
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 0.0f;
        Iterator<E> it2 = tfgVar.iterator();
        if (it2.hasNext()) {
            float fMin = ((t2a) it2.next()).g;
            while (it2.hasNext()) {
                fMin = Math.min(fMin, ((t2a) it2.next()).g);
            }
            fValueOf2 = Float.valueOf(fMin);
        } else {
            fValueOf2 = null;
        }
        float fFloatValue2 = fValueOf2 != null ? fValueOf2.floatValue() : 0.0f;
        float f = fFloatValue / 2.0f;
        float[] fArr = new float[3];
        for (int i2 = 0; i2 < 3; i2++) {
            fArr[i2] = (i2 * f) + fFloatValue2;
        }
        ArrayList arrayList = new ArrayList(3);
        for (int i3 = 0; i3 < 3; i3++) {
            float f2 = fArr[i3];
            int i4 = v0a.a[vokVar.ordinal()];
            if (i4 == 1) {
                i = R.string.line_graph_x_axis_miles;
            } else {
                if (i4 != 2) {
                    k530.a();
                    return null;
                }
                i = R.string.line_graph_x_axis_kilometers;
            }
            String str = a.format(Float.valueOf(f2));
            str.getClass();
            arrayList.add(dpy.e(i, new apy(str)));
        }
        return isg.c0(arrayList);
    }

    public static final tfg e(zb30 zb30Var, vok vokVar) {
        vokVar.getClass();
        return isg.H(new xb30(a(zb30Var.b, vokVar)), new xb30(a(zb30Var.a, vokVar)));
    }
}

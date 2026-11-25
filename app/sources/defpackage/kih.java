package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class kih {
    public static yvw b;
    public static final LinearInterpolator a = new LinearInterpolator();
    public static final fzq c = fzq.O("t", "s", "e", "o", IntegerTokenConverter.CONVERTER_KEY, "h", "to", "ti");
    public static final fzq d = fzq.O("x", "y");

    public static Interpolator a(PointF pointF, PointF pointF2) {
        WeakReference weakReference;
        Interpolator pathInterpolator;
        pointF.x = t4l.b(pointF.x, -1.0f, 1.0f);
        pointF.y = t4l.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = t4l.b(pointF2.x, -1.0f, 1.0f);
        float fB = t4l.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fB;
        float f = pointF.x;
        float f2 = pointF.y;
        float f3 = pointF2.x;
        Matrix matrix = ib20.a;
        int i = f != 0.0f ? (int) (527.0f * f) : 17;
        if (f2 != 0.0f) {
            i = (int) (i * 31 * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (i * 31 * f3);
        }
        if (fB != 0.0f) {
            i = (int) (i * 31 * fB);
        }
        h82 h82Var = fnh.a;
        synchronized (kih.class) {
            yvw yvwVar = b;
            if (yvwVar == null) {
                yvwVar = new yvw(0);
                b = yvwVar;
            }
            weakReference = (WeakReference) ut3.h0(yvwVar, i);
        }
        Interpolator interpolator = weakReference != null ? (Interpolator) weakReference.get() : null;
        if (weakReference != null && interpolator != null) {
            return interpolator;
        }
        try {
            pathInterpolator = new PathInterpolator(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e) {
            pathInterpolator = "The Path cannot loop back on itself.".equals(e.getMessage()) ? new PathInterpolator(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        h82 h82Var2 = fnh.a;
        try {
            WeakReference weakReference2 = new WeakReference(pathInterpolator);
            synchronized (kih.class) {
                b.c(i, weakReference2);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return pathInterpolator;
    }

    /* JADX WARN: Code duplicated, block: B:96:0x0227  */
    public static iih b(mah mahVar, elj eljVar, float f, mc20 mc20Var, boolean z, boolean z2) {
        Object obj;
        Interpolator interpolatorA;
        Interpolator interpolatorA2;
        Interpolator interpolatorA3;
        Object obj2;
        iih iihVar;
        fzq fzqVar;
        LinearInterpolator linearInterpolator;
        fzq fzqVar2;
        PointF pointF;
        float f2;
        fzq fzqVar3 = c;
        LinearInterpolator linearInterpolator2 = a;
        if (!z || !z2) {
            fzq fzqVar4 = fzqVar3;
            if (!z) {
                return new iih(mc20Var.n(mahVar, f));
            }
            mahVar.b();
            PointF pointFB = null;
            PointF pointFB2 = null;
            PointF pointFB3 = null;
            PointF pointFB4 = null;
            boolean z3 = false;
            Object objN = null;
            float fI = 0.0f;
            Object objN2 = null;
            while (mahVar.g()) {
                fzqVar4 = fzqVar4;
                switch (mahVar.r(fzqVar4)) {
                    case 0:
                        fI = (float) mahVar.i();
                        continue;
                    case 1:
                        objN = mc20Var.n(mahVar, f);
                        break;
                    case 2:
                        objN2 = mc20Var.n(mahVar, f);
                        break;
                    case 3:
                        pointFB4 = xah.b(mahVar, 1.0f);
                        break;
                    case 4:
                        pointFB = xah.b(mahVar, 1.0f);
                        break;
                    case 5:
                        z3 = mahVar.j() == 1;
                        break;
                    case 6:
                        pointFB2 = xah.b(mahVar, f);
                        break;
                    case 7:
                        pointFB3 = xah.b(mahVar, f);
                        break;
                    default:
                        mahVar.y();
                        break;
                }
            }
            mahVar.e();
            if (!z3) {
                if (pointFB4 == null || pointFB == null) {
                    obj = objN2;
                } else {
                    interpolatorA = a(pointFB4, pointFB);
                    obj = objN2;
                }
                iih iihVar2 = new iih(eljVar, objN, obj, interpolatorA, fI, (Float) null);
                iihVar2.o = pointFB2;
                iihVar2.p = pointFB3;
                return iihVar2;
            }
            obj = objN;
            interpolatorA = linearInterpolator2;
            iih iihVar3 = new iih(eljVar, objN, obj, interpolatorA, fI, (Float) null);
            iihVar3.o = pointFB2;
            iihVar3.p = pointFB3;
            return iihVar3;
        }
        mahVar.b();
        PointF pointF2 = null;
        PointF pointFB5 = null;
        PointF pointFB6 = null;
        boolean z4 = false;
        PointF pointFB7 = null;
        PointF pointFB8 = null;
        PointF pointF3 = null;
        Object objN3 = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        float fI2 = 0.0f;
        Object objN4 = null;
        while (mahVar.g()) {
            int iR = mahVar.r(fzqVar3);
            fzq fzqVar5 = d;
            switch (iR) {
                case 0:
                    fzqVar = fzqVar3;
                    linearInterpolator = linearInterpolator2;
                    fI2 = (float) mahVar.i();
                    break;
                case 1:
                    objN3 = mc20Var.n(mahVar, f);
                    continue;
                case 2:
                    objN4 = mc20Var.n(mahVar, f);
                    continue;
                case 3:
                    fzq fzqVar6 = fzqVar3;
                    PointF pointF6 = pointFB5;
                    LinearInterpolator linearInterpolator3 = linearInterpolator2;
                    boolean z5 = z4;
                    Object obj3 = objN3;
                    if (mahVar.o() == lah.BEGIN_OBJECT) {
                        mahVar.b();
                        float fI3 = 0.0f;
                        float fI4 = 0.0f;
                        float fI5 = 0.0f;
                        float fI6 = 0.0f;
                        while (mahVar.g()) {
                            int iR2 = mahVar.r(fzqVar5);
                            if (iR2 == 0) {
                                lah lahVarO = mahVar.o();
                                lah lahVar = lah.NUMBER;
                                if (lahVarO == lahVar) {
                                    fI5 = (float) mahVar.i();
                                    fI3 = fI5;
                                } else {
                                    mahVar.a();
                                    fI3 = (float) mahVar.i();
                                    fI5 = mahVar.o() == lahVar ? (float) mahVar.i() : fI3;
                                    mahVar.c();
                                }
                            } else if (iR2 != 1) {
                                mahVar.y();
                            } else {
                                lah lahVarO2 = mahVar.o();
                                lah lahVar2 = lah.NUMBER;
                                if (lahVarO2 == lahVar2) {
                                    fI6 = (float) mahVar.i();
                                    fI4 = fI6;
                                } else {
                                    mahVar.a();
                                    fI4 = (float) mahVar.i();
                                    fI6 = mahVar.o() == lahVar2 ? (float) mahVar.i() : fI4;
                                    mahVar.c();
                                }
                            }
                        }
                        pointF3 = new PointF(fI3, fI4);
                        pointF4 = new PointF(fI5, fI6);
                        mahVar.e();
                    } else {
                        pointFB7 = xah.b(mahVar, f);
                    }
                    z4 = z5;
                    objN3 = obj3;
                    linearInterpolator2 = linearInterpolator3;
                    fzqVar3 = fzqVar6;
                    pointFB5 = pointF6;
                    continue;
                case 4:
                    linearInterpolator = linearInterpolator2;
                    boolean z6 = z4;
                    if (mahVar.o() == lah.BEGIN_OBJECT) {
                        mahVar.b();
                        float f3 = 0.0f;
                        float f4 = 0.0f;
                        float fI7 = 0.0f;
                        float fI8 = 0.0f;
                        while (mahVar.g()) {
                            objN3 = objN3;
                            int iR3 = mahVar.r(fzqVar5);
                            if (iR3 != 0) {
                                fzqVar2 = fzqVar3;
                                if (iR3 != 1) {
                                    mahVar.y();
                                    objN3 = objN3;
                                    fzqVar3 = fzqVar2;
                                } else {
                                    lah lahVarO3 = mahVar.o();
                                    lah lahVar3 = lah.NUMBER;
                                    if (lahVarO3 == lahVar3) {
                                        pointF = pointFB5;
                                        fI8 = (float) mahVar.i();
                                        pointFB6 = pointFB6;
                                        f4 = fI8;
                                    } else {
                                        pointF = pointFB5;
                                        PointF pointF7 = pointFB6;
                                        mahVar.a();
                                        float fI9 = (float) mahVar.i();
                                        if (mahVar.o() == lahVar3) {
                                            f4 = fI9;
                                            fI8 = (float) mahVar.i();
                                        } else {
                                            f4 = fI9;
                                            fI8 = f4;
                                        }
                                        mahVar.c();
                                        pointFB6 = pointF7;
                                    }
                                }
                            } else {
                                fzqVar2 = fzqVar3;
                                pointF = pointFB5;
                                PointF pointF8 = pointFB6;
                                lah lahVarO4 = mahVar.o();
                                lah lahVar4 = lah.NUMBER;
                                if (lahVarO4 == lahVar4) {
                                    fI7 = (float) mahVar.i();
                                    pointFB6 = pointF8;
                                    f3 = fI7;
                                } else {
                                    mahVar.a();
                                    pointFB6 = pointF8;
                                    float fI10 = (float) mahVar.i();
                                    if (mahVar.o() == lahVar4) {
                                        f2 = fI10;
                                        fI7 = (float) mahVar.i();
                                    } else {
                                        f2 = fI10;
                                        fI7 = f2;
                                    }
                                    mahVar.c();
                                    f3 = f2;
                                }
                            }
                            fzqVar3 = fzqVar2;
                            pointFB5 = pointF;
                        }
                        fzqVar = fzqVar3;
                        PointF pointF9 = new PointF(f3, f4);
                        pointF2 = new PointF(fI7, fI8);
                        mahVar.e();
                        z4 = z6;
                        pointF5 = pointF9;
                    } else {
                        pointFB8 = xah.b(mahVar, f);
                        z4 = z6;
                        linearInterpolator2 = linearInterpolator;
                    }
                    break;
                case 5:
                    if (mahVar.j() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                        continue;
                    }
                    break;
                case 6:
                    pointFB5 = xah.b(mahVar, f);
                    continue;
                case 7:
                    pointFB6 = xah.b(mahVar, f);
                    continue;
                default:
                    mahVar.y();
                    continue;
            }
            linearInterpolator2 = linearInterpolator;
            fzqVar3 = fzqVar;
        }
        PointF pointF10 = pointFB5;
        Interpolator interpolatorA4 = linearInterpolator2;
        boolean z7 = z4;
        Object obj4 = objN3;
        mahVar.e();
        if (z7) {
            obj2 = obj4;
        } else {
            if (pointFB7 == null || pointFB8 == null) {
                if (pointF3 != null && pointF4 != null && pointF5 != null && pointF2 != null) {
                    interpolatorA2 = a(pointF3, pointF5);
                    interpolatorA3 = a(pointF4, pointF2);
                    obj2 = objN4;
                    interpolatorA4 = null;
                }
                if (interpolatorA2 != null || interpolatorA3 == null) {
                    iihVar = new iih(eljVar, obj4, obj2, interpolatorA4, fI2, (Float) null);
                } else {
                    iihVar = new iih(eljVar, obj4, obj2, interpolatorA2, interpolatorA3, fI2);
                }
                iihVar.o = pointF10;
                iihVar.p = pointFB6;
                return iihVar;
            }
            interpolatorA4 = a(pointFB7, pointFB8);
            obj2 = objN4;
        }
        interpolatorA2 = null;
        interpolatorA3 = null;
        if (interpolatorA2 != null) {
            iihVar = new iih(eljVar, obj4, obj2, interpolatorA4, fI2, (Float) null);
        } else {
            iihVar = new iih(eljVar, obj4, obj2, interpolatorA4, fI2, (Float) null);
        }
        iihVar.o = pointF10;
        iihVar.p = pointFB6;
        return iihVar;
    }
}

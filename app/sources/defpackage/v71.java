package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v71 {
    public final Path a;
    public RectF b;
    public float[] c;
    public Matrix d;

    public v71(Path path) {
        this.a = path;
    }

    public static void a(v71 v71Var, v71 v71Var2) {
        Path path = v71Var.a;
        if (v71Var2 instanceof v71) {
            path.addPath(v71Var2.a, Float.intBitsToFloat(0), Float.intBitsToFloat(0));
        } else {
            k530.o("Unable to obtain android.graphics.Path");
        }
    }

    public static void b(v71 v71Var, zis zisVar) {
        Path.Direction direction;
        mqp mqpVar = mqp.CounterClockwise;
        float f = zisVar.a;
        float f2 = zisVar.d;
        float f3 = zisVar.c;
        float f4 = zisVar.b;
        if (Float.isNaN(f) || Float.isNaN(f4) || Float.isNaN(f3) || Float.isNaN(f2)) {
            z71.b("Invalid rectangle, make sure no value is NaN");
        }
        RectF rectF = v71Var.b;
        if (rectF == null) {
            rectF = new RectF();
            v71Var.b = rectF;
        }
        rectF.set(f, f4, f3, f2);
        Path path = v71Var.a;
        RectF rectF2 = v71Var.b;
        rectF2.getClass();
        int i = y71.a[mqpVar.ordinal()];
        if (i == 1) {
            direction = Path.Direction.CCW;
        } else {
            if (i != 2) {
                k530.a();
                return;
            }
            direction = Path.Direction.CW;
        }
        path.addRect(rectF2, direction);
    }

    public static void c(v71 v71Var, jwt jwtVar) {
        Path.Direction direction;
        mqp mqpVar = mqp.CounterClockwise;
        RectF rectF = v71Var.b;
        if (rectF == null) {
            rectF = new RectF();
            v71Var.b = rectF;
        }
        float f = jwtVar.a;
        long j = jwtVar.h;
        long j2 = jwtVar.g;
        long j3 = jwtVar.f;
        long j4 = jwtVar.e;
        rectF.set(f, jwtVar.b, jwtVar.c, jwtVar.d);
        float[] fArr = v71Var.c;
        if (fArr == null) {
            fArr = new float[8];
            v71Var.c = fArr;
        }
        fArr[0] = Float.intBitsToFloat((int) (j4 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j4 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j3 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j3 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j2 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j2 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j & 4294967295L));
        Path path = v71Var.a;
        RectF rectF2 = v71Var.b;
        rectF2.getClass();
        float[] fArr2 = v71Var.c;
        fArr2.getClass();
        int i = y71.a[mqpVar.ordinal()];
        if (i == 1) {
            direction = Path.Direction.CCW;
        } else {
            if (i != 2) {
                k530.a();
                return;
            }
            direction = Path.Direction.CW;
        }
        path.addRoundRect(rectF2, fArr2, direction);
    }

    public final void d() {
        this.a.close();
    }

    public final zis e() {
        RectF rectF = this.b;
        if (rectF == null) {
            rectF = new RectF();
            this.b = rectF;
        }
        this.a.computeBounds(rectF, true);
        return new zis(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final void f(float f, float f2) {
        this.a.lineTo(f, f2);
    }

    public final void g(float f, float f2) {
        this.a.moveTo(f, f2);
    }

    public final boolean h(v71 v71Var, v71 v71Var2, int i) {
        Path.Op op;
        if (iyi.r(i, 0)) {
            op = Path.Op.DIFFERENCE;
        } else if (iyi.r(i, 1)) {
            op = Path.Op.INTERSECT;
        } else if (iyi.r(i, 4)) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = iyi.r(i, 2) ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(v71Var instanceof v71)) {
            k530.o("Unable to obtain android.graphics.Path");
            return false;
        }
        Path path = v71Var.a;
        if (v71Var2 instanceof v71) {
            return this.a.op(path, v71Var2.a, op);
        }
        k530.o("Unable to obtain android.graphics.Path");
        return false;
    }

    public final void i(float f, float f2) {
        this.a.rLineTo(f, f2);
    }

    public final void j() {
        this.a.reset();
    }

    public final void k(int i) {
        this.a.setFillType(i == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    public final void l(long j) {
        Matrix matrix = this.d;
        if (matrix == null) {
            this.d = new Matrix();
        } else {
            matrix.reset();
        }
        Matrix matrix2 = this.d;
        matrix2.getClass();
        matrix2.setTranslate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        Matrix matrix3 = this.d;
        matrix3.getClass();
        this.a.transform(matrix3);
    }
}

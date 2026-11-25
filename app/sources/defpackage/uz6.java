package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uz6 implements ux9 {
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;

    public uz6(float f, float f2, float f3, float f4) {
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        if (Float.isNaN(f) || Float.isNaN(f2) || Float.isNaN(f3) || Float.isNaN(f4)) {
            StringBuilder sbU = rr4.u("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: ", f, ", ", f2, ", ");
            sbU.append(f3);
            sbU.append(", ");
            sbU.append(f4);
            sbU.append(CoreConstants.DOT);
            hyq.a(sbU.toString());
        }
        long jV = coj.v(f2, f4, new float[5]);
        this.f = Float.intBitsToFloat((int) (jV >> 32));
        this.g = Float.intBitsToFloat((int) (jV & 4294967295L));
    }

    @Override // defpackage.ux9
    public final float d(float f) {
        if (f <= 0.0f || f >= 1.0f) {
            return f;
        }
        float fMax = Math.max(f, 1.1920929E-7f);
        float f2 = this.b;
        float f3 = this.d;
        float fB = coj.B(0.0f - fMax, f2 - fMax, f3 - fMax, 1.0f - fMax);
        boolean zIsNaN = Float.isNaN(fB);
        float f4 = this.e;
        float f5 = this.c;
        if (!zIsNaN) {
            float fA = coj.A(f5, f4, fB);
            float f6 = this.f;
            if (fA < f6) {
                fA = f6;
            }
            float f7 = this.g;
            return fA > f7 ? f7 : fA;
        }
        StringBuilder sbU = rr4.u("The cubic curve with parameters (", f2, ", ", f5, ", ");
        sbU.append(f3);
        sbU.append(", ");
        sbU.append(f4);
        sbU.append(") has no solution at ");
        sbU.append(f);
        throw new IllegalArgumentException(sbU.toString());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof uz6)) {
            return false;
        }
        uz6 uz6Var = (uz6) obj;
        return this.b == uz6Var.b && this.c == uz6Var.c && this.d == uz6Var.d && this.e == uz6Var.e;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + h18.b(h18.b(Float.hashCode(this.b) * 31, this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CubicBezierEasing(a=");
        sb.append(this.b);
        sb.append(", b=");
        sb.append(this.c);
        sb.append(", c=");
        sb.append(this.d);
        sb.append(", d=");
        return cy3.m(sb, this.e, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}

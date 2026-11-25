package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jwt {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    static {
        float fIntBitsToFloat = Float.intBitsToFloat(0);
        float fIntBitsToFloat2 = Float.intBitsToFloat(0);
        Float.floatToRawIntBits(fIntBitsToFloat);
        Float.floatToRawIntBits(fIntBitsToFloat2);
    }

    public jwt(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jwt)) {
            return false;
        }
        jwt jwtVar = (jwt) obj;
        return Float.compare(this.a, jwtVar.a) == 0 && Float.compare(this.b, jwtVar.b) == 0 && Float.compare(this.c, jwtVar.c) == 0 && Float.compare(this.d, jwtVar.d) == 0 && oo3.I(this.e, jwtVar.e) && oo3.I(this.f, jwtVar.f) && oo3.I(this.g, jwtVar.g) && oo3.I(this.h, jwtVar.h);
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + u.b(u.b(u.b(h18.b(h18.b(h18.b(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        String str = eg4.W(this.a) + ", " + eg4.W(this.b) + ", " + eg4.W(this.c) + ", " + eg4.W(this.d);
        long j = this.e;
        long j2 = this.f;
        boolean zI = oo3.I(j, j2);
        long j3 = this.g;
        long j4 = this.h;
        if (!zI || !oo3.I(j2, j3) || !oo3.I(j3, j4)) {
            StringBuilder sbU = u.u("RoundRect(rect=", str, ", topLeft=");
            sbU.append((Object) oo3.W(j));
            sbU.append(", topRight=");
            sbU.append((Object) oo3.W(j2));
            sbU.append(", bottomRight=");
            sbU.append((Object) oo3.W(j3));
            sbU.append(", bottomLeft=");
            sbU.append((Object) oo3.W(j4));
            sbU.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
            return sbU.toString();
        }
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i) == Float.intBitsToFloat(i2)) {
            StringBuilder sbU2 = u.u("RoundRect(rect=", str, ", radius=");
            sbU2.append(eg4.W(Float.intBitsToFloat(i)));
            sbU2.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
            return sbU2.toString();
        }
        StringBuilder sbU3 = u.u("RoundRect(rect=", str, ", x=");
        sbU3.append(eg4.W(Float.intBitsToFloat(i)));
        sbU3.append(", y=");
        sbU3.append(eg4.W(Float.intBitsToFloat(i2)));
        sbU3.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sbU3.toString();
    }
}

package defpackage;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vz4 {
    public static final long b = uq50.c(4278190080L);
    public static final long c = uq50.c(4282664004L);
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final long h;
    public static final long i;
    public static final long j;
    public static final /* synthetic */ int k = 0;
    public final long a;

    static {
        uq50.c(4287137928L);
        d = uq50.c(4291611852L);
        e = uq50.c(4294967295L);
        f = uq50.c(4294901760L);
        uq50.c(4278255360L);
        g = uq50.c(4278190335L);
        uq50.c(4294967040L);
        uq50.c(4278255615L);
        h = uq50.c(4294902015L);
        i = uq50.b(0);
        j = uq50.a(0.0f, 0.0f, 0.0f, 0.0f, j05.u);
    }

    public /* synthetic */ vz4(long j2) {
        this.a = j2;
    }

    public static final /* synthetic */ vz4 a(long j2) {
        return new vz4(j2);
    }

    public static final long b(long j2, h05 h05Var) {
        o66 o66VarP;
        h05 h05VarF = f(j2);
        int i2 = h05VarF.c;
        int i3 = h05Var.c;
        if ((i2 | i3) < 0) {
            o66VarP = o41.p(h05VarF, h05Var);
        } else {
            jgl jglVarA = p66.a();
            int i4 = i2 | (i3 << 6);
            Object objB = jglVarA.b(i4);
            if (objB == null) {
                objB = o41.p(h05VarF, h05Var);
                jglVarA.i(i4, objB);
            }
            o66VarP = (o66) objB;
        }
        return o66VarP.a(j2);
    }

    public static long c(long j2, float f2) {
        return uq50.a(h(j2), g(j2), e(j2), f2, f(j2));
    }

    public static final float d(long j2) {
        float fD;
        float f2;
        long j3 = 63 & j2;
        k610 k610Var = l610.c;
        if (j3 == 0) {
            fD = (float) bty.d((j2 >>> 56) & 255);
            f2 = 255.0f;
        } else {
            fD = (float) bty.d((j2 >>> 6) & 1023);
            f2 = 1023.0f;
        }
        return fD / f2;
    }

    public static final float e(long j2) {
        int i2;
        int i3;
        int i4;
        long j3 = 63 & j2;
        k610 k610Var = l610.c;
        if (j3 == 0) {
            return ((float) bty.d((j2 >>> 32) & 255)) / 255.0f;
        }
        short s = (short) ((j2 >>> 16) & 65535);
        int i5 = Short.MIN_VALUE & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + SyslogConstants.LOG_ALERT;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - rbd.a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static final h05 f(long j2) {
        float[] fArr = j05.a;
        k610 k610Var = l610.c;
        return j05.y[(int) (j2 & 63)];
    }

    public static final float g(long j2) {
        int i2;
        int i3;
        int i4;
        long j3 = 63 & j2;
        k610 k610Var = l610.c;
        if (j3 == 0) {
            return ((float) bty.d((j2 >>> 40) & 255)) / 255.0f;
        }
        short s = (short) ((j2 >>> 32) & 65535);
        int i5 = Short.MIN_VALUE & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + SyslogConstants.LOG_ALERT;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - rbd.a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static final float h(long j2) {
        int i2;
        int i3;
        int i4;
        long j3 = 63 & j2;
        k610 k610Var = l610.c;
        if (j3 == 0) {
            return ((float) bty.d((j2 >>> 48) & 255)) / 255.0f;
        }
        short s = (short) ((j2 >>> 48) & 65535);
        int i5 = Short.MIN_VALUE & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + SyslogConstants.LOG_ALERT;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - rbd.a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static String i(long j2) {
        StringBuilder sb = new StringBuilder("Color(");
        sb.append(h(j2));
        sb.append(", ");
        sb.append(g(j2));
        sb.append(", ");
        sb.append(e(j2));
        sb.append(", ");
        sb.append(d(j2));
        sb.append(", ");
        return u.o(sb, f(j2).a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vz4) {
            return this.a == ((vz4) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        k610 k610Var = l610.c;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return i(this.a);
    }
}

package kotlin.text;

import defpackage.bty;
import defpackage.e610;
import defpackage.f610;
import defpackage.k610;
import defpackage.l610;
import defpackage.u610;
import defpackage.v510;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {
    public static final String a(long j) {
        return bty.e(CharsKt__CharJVMKt.checkRadix(16), j);
    }

    public static final String b(int i) {
        return bty.e(CharsKt__CharJVMKt.checkRadix(16), ((long) i) & 4294967295L);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public static final byte c(String str) {
        v510 v510Var;
        str.getClass();
        f610 f610VarE = e(str);
        if (f610VarE != null) {
            int i = f610VarE.b;
            if (Integer.compareUnsigned(i, 255) > 0) {
                v510Var = null;
            } else {
                v510Var = new v510((byte) i);
            }
        } else {
            v510Var = null;
        }
        if (v510Var != null) {
            return v510Var.b;
        }
        StringsKt__StringNumberConversionsKt.g(str);
        throw null;
    }

    public static final int d(String str) {
        str.getClass();
        f610 f610VarE = e(str);
        if (f610VarE != null) {
            return f610VarE.b;
        }
        StringsKt__StringNumberConversionsKt.g(str);
        throw null;
    }

    public static final f610 e(String str) {
        int i;
        str.getClass();
        CharsKt__CharJVMKt.checkRadix(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '0') {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i = 0;
        }
        e610 e610Var = f610.c;
        int iDivideUnsigned = 119304647;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i2, iDivideUnsigned) > 0) {
                if (iDivideUnsigned != 119304647) {
                    return null;
                }
                iDivideUnsigned = Integer.divideUnsigned(-1, 10);
                if (Integer.compareUnsigned(i2, iDivideUnsigned) > 0) {
                    return null;
                }
            }
            int i3 = i2 * 10;
            int i4 = iDigit + i3;
            if (Integer.compareUnsigned(i4, i3) < 0) {
                return null;
            }
            i++;
            i2 = i4;
        }
        return new f610(i2);
    }

    public static final long f(String str) {
        str.getClass();
        l610 l610VarG = g(str);
        if (l610VarG != null) {
            return l610VarG.b;
        }
        StringsKt__StringNumberConversionsKt.g(str);
        throw null;
    }

    public static final l610 g(String str) {
        str.getClass();
        str.getClass();
        CharsKt__CharJVMKt.checkRadix(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '0') {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        k610 k610Var = l610.c;
        long j = 0;
        long jDivideUnsigned = 512409557603043100L;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Long.compareUnsigned(j, jDivideUnsigned) > 0) {
                if (jDivideUnsigned != 512409557603043100L) {
                    return null;
                }
                jDivideUnsigned = Long.divideUnsigned(-1L, 10L);
                if (Long.compareUnsigned(j, jDivideUnsigned) > 0) {
                    return null;
                }
            }
            long j2 = j * 10;
            e610 e610Var = f610.c;
            long j3 = (((long) iDigit) & 4294967295L) + j2;
            if (Long.compareUnsigned(j3, j2) < 0) {
                return null;
            }
            i++;
            j = j3;
        }
        return new l610(j);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public static final short h(String str) {
        u610 u610Var;
        str.getClass();
        f610 f610VarE = e(str);
        if (f610VarE != null) {
            int i = f610VarE.b;
            if (Integer.compareUnsigned(i, 65535) > 0) {
                u610Var = null;
            } else {
                u610Var = new u610((short) i);
            }
        } else {
            u610Var = null;
        }
        if (u610Var != null) {
            return u610Var.b;
        }
        StringsKt__StringNumberConversionsKt.g(str);
        throw null;
    }
}

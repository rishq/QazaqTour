package defpackage;

import java.io.EOFException;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final byte[] a;
    public static final long[] b;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(Charsets.UTF_8);
        bytes.getClass();
        a = bytes;
        b = new long[]{-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};
    }

    public static final String a(fm3 fm3Var, long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (fm3Var.f(j2) == 13) {
                String strR = fm3Var.r(j2, Charsets.UTF_8);
                fm3Var.skip(2L);
                return strR;
            }
        }
        String strR2 = fm3Var.r(j, Charsets.UTF_8);
        fm3Var.skip(1L);
        return strR2;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a1 A[LOOP:0: B:8:0x001c->B:49:0x00a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0 A[SYNTHETIC] */
    public static final int b(fm3 fm3Var, cbo cboVar, boolean z) {
        int i;
        int i2;
        int i3;
        pbv pbvVar;
        int i4;
        cboVar.getClass();
        pbv pbvVar2 = fm3Var.b;
        if (pbvVar2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = pbvVar2.a;
        int i5 = pbvVar2.b;
        int i6 = pbvVar2.c;
        int[] iArr = cboVar.d;
        pbv pbvVar3 = pbvVar2;
        int i7 = -1;
        int i8 = 0;
        loop0: while (true) {
            int i9 = i8 + 1;
            int i10 = iArr[i8];
            int i11 = i8 + 2;
            int i12 = iArr[i9];
            if (i12 != -1) {
                i7 = i12;
            }
            if (pbvVar3 == null) {
                break;
            }
            if (i10 >= 0) {
                int i13 = i5 + 1;
                int i14 = bArr[i5] & 255;
                int i15 = i11 + i10;
                while (i11 != i15) {
                    if (i14 == iArr[i11]) {
                        i = iArr[i11 + i10];
                        if (i13 == i6) {
                            pbvVar3 = pbvVar3.f;
                            pbvVar3.getClass();
                            int i16 = pbvVar3.b;
                            byte[] bArr2 = pbvVar3.a;
                            i2 = pbvVar3.c;
                            if (pbvVar3 == pbvVar2) {
                                i3 = i16;
                                bArr = bArr2;
                                pbvVar3 = null;
                            } else {
                                i3 = i16;
                                bArr = bArr2;
                            }
                        } else {
                            i2 = i6;
                            i3 = i13;
                        }
                        if (i >= 0) {
                            return i;
                        }
                        int i17 = i2;
                        i8 = -i;
                        i5 = i3;
                        i6 = i17;
                    } else {
                        i11++;
                    }
                }
                return i7;
            }
            int i18 = (i10 * (-1)) + i11;
            while (true) {
                int i19 = i5 + 1;
                int i20 = i11 + 1;
                if ((bArr[i5] & 255) == iArr[i11]) {
                    boolean z2 = i20 == i18;
                    if (i19 == i6) {
                        pbvVar3.getClass();
                        pbv pbvVar4 = pbvVar3.f;
                        pbvVar4.getClass();
                        i3 = pbvVar4.b;
                        byte[] bArr3 = pbvVar4.a;
                        i4 = pbvVar4.c;
                        if (pbvVar4 != pbvVar2) {
                            pbvVar = pbvVar4;
                            bArr = bArr3;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr3;
                            pbvVar = null;
                        }
                    } else {
                        pbvVar = pbvVar3;
                        i4 = i6;
                        i3 = i19;
                    }
                    if (z2) {
                        i = iArr[i20];
                        int i21 = i4;
                        pbvVar3 = pbvVar;
                        i2 = i21;
                        break;
                    }
                    i5 = i3;
                    i6 = i4;
                    pbvVar3 = pbvVar;
                    i11 = i20;
                }
                return i7;
            }
            if (i >= 0) {
                return i;
            }
            int i110 = i2;
            i8 = -i;
            i5 = i3;
            i6 = i110;
        }
        if (z) {
            return -2;
        }
        return i7;
    }
}

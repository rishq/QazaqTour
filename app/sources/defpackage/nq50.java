package defpackage;

import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class nq50 {
    public static int a(byte[] bArr, int i, u42 u42Var) {
        int iH = h(bArr, i, u42Var);
        int i2 = u42Var.a;
        if (i2 < 0) {
            vf30.j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 > bArr.length - iH) {
            vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i2 == 0) {
            u42Var.c = bh60.c;
            return iH;
        }
        u42Var.c = bh60.A(bArr, iH, i2);
        return iH + i2;
    }

    public static void b(Context context, boolean z) {
        if (z) {
            zvz.V("This request is sent from a test device.");
            return;
        }
        sp50 sp50Var = ua40.f.a;
        zvz.V("Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList(\"" + sp50.o(context) + "\")) to get test ads on this device.");
    }

    public static int c(int i, byte[] bArr) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static void d(int i, String str, Throwable th) {
        zvz.V("Ad failed to load : " + i);
        zvz.O(str, th);
        if (i == 3) {
            return;
        }
        g470.A.g.g(str, th);
    }

    public static int e(xi60 xi60Var, int i, byte[] bArr, int i2, int i3, zh60 zh60Var, u42 u42Var) {
        rh60 rh60VarC = xi60Var.c();
        xi60 xi60Var2 = xi60Var;
        byte[] bArr2 = bArr;
        int i4 = i3;
        u42 u42Var2 = u42Var;
        int iM = m(rh60VarC, xi60Var2, bArr2, i2, i4, u42Var2);
        xi60Var2.a(rh60VarC);
        u42Var2.c = rh60VarC;
        zh60Var.add(rh60VarC);
        while (iM < i4) {
            u42 u42Var3 = u42Var2;
            int i5 = i4;
            int iH = h(bArr2, iM, u42Var3);
            if (i != u42Var3.a) {
                break;
            }
            byte[] bArr3 = bArr2;
            xi60 xi60Var3 = xi60Var2;
            rh60 rh60VarC2 = xi60Var3.c();
            iM = m(rh60VarC2, xi60Var3, bArr3, iH, i5, u42Var3);
            xi60Var2 = xi60Var3;
            bArr2 = bArr3;
            i4 = i5;
            u42Var2 = u42Var3;
            xi60Var2.a(rh60VarC2);
            u42Var2.c = rh60VarC2;
            zh60Var.add(rh60VarC2);
        }
        return iM;
    }

    public static int f(byte[] bArr, int i, zh60 zh60Var, u42 u42Var) {
        sh60 sh60Var = (sh60) zh60Var;
        int iH = h(bArr, i, u42Var);
        int i2 = u42Var.a + iH;
        while (iH < i2) {
            iH = h(bArr, iH, u42Var);
            sh60Var.n(u42Var.a);
        }
        if (iH == i2) {
            return iH;
        }
        vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int g(int i, byte[] bArr, int i2, int i3, zi60 zi60Var, u42 u42Var) {
        if ((i >>> 3) == 0) {
            vf30.j("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iK = k(bArr, i2, u42Var);
            zi60Var.c(i, Long.valueOf(u42Var.b));
            return iK;
        }
        if (i4 == 1) {
            zi60Var.c(i, Long.valueOf(n(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iH = h(bArr, i2, u42Var);
            int i5 = u42Var.a;
            if (i5 < 0) {
                vf30.j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i5 > bArr.length - iH) {
                vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i5 == 0) {
                zi60Var.c(i, bh60.c);
            } else {
                zi60Var.c(i, bh60.A(bArr, iH, i5));
            }
            return iH + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                zi60Var.c(i, Integer.valueOf(c(i2, bArr)));
                return i2 + 4;
            }
            vf30.j("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i6 = (i & (-8)) | 4;
        zi60 zi60VarB = zi60.b();
        int i7 = u42Var.d + 1;
        u42Var.d = i7;
        if (i7 >= 100) {
            vf30.j("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i8 = 0;
        while (i2 < i3) {
            int iH2 = h(bArr, i2, u42Var);
            int i9 = u42Var.a;
            if (i9 == i6) {
                i8 = i9;
                i2 = iH2;
                break;
            }
            i2 = g(i9, bArr, iH2, i3, zi60VarB, u42Var);
            i8 = i9;
        }
        u42Var.d--;
        if (i2 > i3 || i8 != i6) {
            vf30.j("Failed to parse the message.");
            return 0;
        }
        zi60Var.c(i, zi60VarB);
        return i2;
    }

    public static int h(byte[] bArr, int i, u42 u42Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return i(b, bArr, i2, u42Var);
        }
        u42Var.a = b;
        return i2;
    }

    public static int i(int i, byte[] bArr, int i2, u42 u42Var) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & ModuleDescriptor.MODULE_VERSION;
        if (b >= 0) {
            u42Var.a = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            u42Var.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            u42Var.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            u42Var.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                u42Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int j(int i, byte[] bArr, int i2, int i3, zh60 zh60Var, u42 u42Var) {
        sh60 sh60Var = (sh60) zh60Var;
        int iH = h(bArr, i2, u42Var);
        sh60Var.n(u42Var.a);
        while (iH < i3) {
            int iH2 = h(bArr, iH, u42Var);
            if (i != u42Var.a) {
                break;
            }
            iH = h(bArr, iH2, u42Var);
            sh60Var.n(u42Var.a);
        }
        return iH;
    }

    public static int k(byte[] bArr, int i, u42 u42Var) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            u42Var.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        u42Var.b = j2;
        return i3;
    }

    public static int l(Object obj, xi60 xi60Var, byte[] bArr, int i, int i2, int i3, u42 u42Var) {
        li60 li60Var = (li60) xi60Var;
        int i4 = u42Var.d + 1;
        u42Var.d = i4;
        if (i4 >= 100) {
            vf30.j("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int iA = li60Var.A(obj, bArr, i, i2, i3, u42Var);
        u42Var.d--;
        u42Var.c = obj;
        return iA;
    }

    public static int m(Object obj, xi60 xi60Var, byte[] bArr, int i, int i2, u42 u42Var) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = i(i4, bArr, i3, u42Var);
            i4 = u42Var.a;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i6 = u42Var.d + 1;
        u42Var.d = i6;
        if (i6 >= 100) {
            vf30.j("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i7 = i5 + i4;
        xi60Var.i(obj, bArr, i5, i7, u42Var);
        u42Var.d--;
        u42Var.c = obj;
        return i7;
    }

    public static long n(int i, byte[] bArr) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }
}

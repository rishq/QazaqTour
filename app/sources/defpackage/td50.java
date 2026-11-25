package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.ByteArrayInputStream;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class td50 {
    public static int a(byte[] bArr, int i, u42 u42Var) {
        int iG = g(bArr, i, u42Var);
        int i2 = u42Var.a;
        if (i2 < 0) {
            vf30.f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 > bArr.length - iG) {
            vf30.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i2 == 0) {
            u42Var.c = li50.d;
            return iG;
        }
        u42Var.c = li50.n(bArr, iG, i2);
        return iG + i2;
    }

    public static xd50 b(gfz gfzVar) {
        ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) gfzVar.c;
        try {
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            bf60 bf60VarD = bf60.D(byteArrayInputStream, jh60.c);
            byteArrayInputStream.close();
            if (bf60VarD.z() <= 0) {
                vf30.h("empty keyset");
                return null;
            }
            ArrayList arrayList = new ArrayList(bf60VarD.z());
            for (af60 af60Var : bf60VarD.E()) {
                af60Var.getClass();
                try {
                    sb60 sb60VarD = sb60.D(af60Var.A().D(), af60Var.A().C(), af60Var.A().A(), af60Var.C(), af60Var.C() == qf60.RAW ? null : Integer.valueOf(af60Var.z()));
                    fb60 fb60Var = fb60.b;
                    yb60 yb60Var = (yb60) fb60Var.a.get();
                    yb60Var.getClass();
                    ze50 ua60Var = !yb60Var.b.containsKey(new wb60(sb60.class, (qg60) sb60VarD.d)) ? new ua60(sb60VarD) : fb60Var.a(sb60VarD);
                    int iH = af60Var.H() - 2;
                    if (iH != 1 && iH != 2 && iH != 3) {
                        throw new GeneralSecurityException("Unknown key status");
                    }
                    arrayList.add(new a760(ua60Var));
                } catch (GeneralSecurityException unused) {
                    arrayList.add(null);
                }
            }
            return new xd50(bf60VarD, Collections.unmodifiableList(arrayList));
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    public static int c(int i, byte[] bArr) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static int d(zg60 zg60Var, int i, byte[] bArr, int i2, int i3, fw50 fw50Var, u42 u42Var) {
        ot50 ot50VarC = zg60Var.c();
        zg60 zg60Var2 = zg60Var;
        byte[] bArr2 = bArr;
        int i4 = i3;
        u42 u42Var2 = u42Var;
        int iL = l(ot50VarC, zg60Var2, bArr2, i2, i4, u42Var2);
        zg60Var2.a(ot50VarC);
        u42Var2.c = ot50VarC;
        fw50Var.add(ot50VarC);
        while (iL < i4) {
            u42 u42Var3 = u42Var2;
            int i5 = i4;
            int iG = g(bArr2, iL, u42Var3);
            if (i != u42Var3.a) {
                break;
            }
            byte[] bArr3 = bArr2;
            zg60 zg60Var3 = zg60Var2;
            ot50 ot50VarC2 = zg60Var3.c();
            iL = l(ot50VarC2, zg60Var3, bArr3, iG, i5, u42Var3);
            zg60Var2 = zg60Var3;
            bArr2 = bArr3;
            i4 = i5;
            u42Var2 = u42Var3;
            zg60Var2.a(ot50VarC2);
            u42Var2.c = ot50VarC2;
            fw50Var.add(ot50VarC2);
        }
        return iL;
    }

    public static int e(byte[] bArr, int i, fw50 fw50Var, u42 u42Var) {
        yt50 yt50Var = (yt50) fw50Var;
        int iG = g(bArr, i, u42Var);
        int i2 = u42Var.a + iG;
        while (iG < i2) {
            iG = g(bArr, iG, u42Var);
            yt50Var.k(u42Var.a);
        }
        if (iG == i2) {
            return iG;
        }
        vf30.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int f(int i, byte[] bArr, int i2, int i3, fm60 fm60Var, u42 u42Var) {
        if ((i >>> 3) == 0) {
            vf30.f("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iJ = j(bArr, i2, u42Var);
            fm60Var.c(i, Long.valueOf(u42Var.b));
            return iJ;
        }
        if (i4 == 1) {
            fm60Var.c(i, Long.valueOf(m(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iG = g(bArr, i2, u42Var);
            int i5 = u42Var.a;
            if (i5 < 0) {
                vf30.f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i5 > bArr.length - iG) {
                vf30.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i5 == 0) {
                fm60Var.c(i, li50.d);
            } else {
                fm60Var.c(i, li50.n(bArr, iG, i5));
            }
            return iG + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                fm60Var.c(i, Integer.valueOf(c(i2, bArr)));
                return i2 + 4;
            }
            vf30.f("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i6 = (i & (-8)) | 4;
        fm60 fm60VarB = fm60.b();
        int i7 = u42Var.d + 1;
        u42Var.d = i7;
        if (i7 >= 100) {
            vf30.f("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i8 = 0;
        while (i2 < i3) {
            int iG2 = g(bArr, i2, u42Var);
            int i9 = u42Var.a;
            if (i9 == i6) {
                i8 = i9;
                i2 = iG2;
                break;
            }
            i2 = f(i9, bArr, iG2, i3, fm60VarB, u42Var);
            i8 = i9;
        }
        u42Var.d--;
        if (i2 > i3 || i8 != i6) {
            vf30.f("Failed to parse the message.");
            return 0;
        }
        fm60Var.c(i, fm60VarB);
        return i2;
    }

    public static int g(byte[] bArr, int i, u42 u42Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return h(b, bArr, i2, u42Var);
        }
        u42Var.a = b;
        return i2;
    }

    public static int h(int i, byte[] bArr, int i2, u42 u42Var) {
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

    public static int i(int i, byte[] bArr, int i2, int i3, fw50 fw50Var, u42 u42Var) {
        yt50 yt50Var = (yt50) fw50Var;
        int iG = g(bArr, i2, u42Var);
        yt50Var.k(u42Var.a);
        while (iG < i3) {
            int iG2 = g(bArr, iG, u42Var);
            if (i != u42Var.a) {
                break;
            }
            iG = g(bArr, iG2, u42Var);
            yt50Var.k(u42Var.a);
        }
        return iG;
    }

    public static int j(byte[] bArr, int i, u42 u42Var) {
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

    public static int k(Object obj, zg60 zg60Var, byte[] bArr, int i, int i2, int i3, u42 u42Var) {
        pc60 pc60Var = (pc60) zg60Var;
        int i4 = u42Var.d + 1;
        u42Var.d = i4;
        if (i4 >= 100) {
            vf30.f("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int iR = pc60Var.r(obj, bArr, i, i2, i3, u42Var);
        u42Var.d--;
        u42Var.c = obj;
        return iR;
    }

    public static int l(Object obj, zg60 zg60Var, byte[] bArr, int i, int i2, u42 u42Var) {
        int iH = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iH = h(i3, bArr, iH, u42Var);
            i3 = u42Var.a;
        }
        int i4 = iH;
        if (i3 < 0 || i3 > i2 - i4) {
            vf30.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i5 = u42Var.d + 1;
        u42Var.d = i5;
        if (i5 >= 100) {
            vf30.f("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i6 = i4 + i3;
        zg60Var.h(obj, bArr, i4, i6, u42Var);
        u42Var.d--;
        u42Var.c = obj;
        return i6;
    }

    public static long m(int i, byte[] bArr) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }
}

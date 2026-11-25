package defpackage;

import android.os.Build;
import android.text.TextUtils;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.measurement.zzkb;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class jw50 {
    public static int a(int i, byte[] bArr, int i2, int i3, ks60 ks60Var, u42 u42Var) {
        jr60 jr60Var = (jr60) ks60Var;
        int iK = k(bArr, i2, u42Var);
        jr60Var.k(u42Var.a);
        while (iK < i3) {
            int iK2 = k(bArr, iK, u42Var);
            if (i != u42Var.a) {
                break;
            }
            iK = k(bArr, iK2, u42Var);
            jr60Var.k(u42Var.a);
        }
        return iK;
    }

    public static int b(int i, byte[] bArr, int i2, int i3, dv60 dv60Var, u42 u42Var) throws zzkb {
        if ((i >>> 3) == 0) {
            throw new zzkb("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iM = m(bArr, i2, u42Var);
            dv60Var.c(i, Long.valueOf(u42Var.b));
            return iM;
        }
        if (i4 == 1) {
            dv60Var.c(i, Long.valueOf(n(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iK = k(bArr, i2, u42Var);
            int i5 = u42Var.a;
            if (i5 < 0) {
                throw zzkb.b();
            }
            if (i5 > bArr.length - iK) {
                throw zzkb.d();
            }
            if (i5 == 0) {
                dv60Var.c(i, yo60.d);
            } else {
                dv60Var.c(i, yo60.k(bArr, iK, i5));
            }
            return iK + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zzkb("Protocol message contained an invalid tag (zero).");
            }
            dv60Var.c(i, Integer.valueOf(j(i2, bArr)));
            return i2 + 4;
        }
        dv60 dv60VarE = dv60.e();
        int i6 = (i & (-8)) | 4;
        int i7 = u42Var.d + 1;
        u42Var.d = i7;
        if (i7 >= 100) {
            throw new zzkb("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i8 = 0;
        while (i2 < i3) {
            int iK2 = k(bArr, i2, u42Var);
            int i9 = u42Var.a;
            if (i9 == i6) {
                i8 = i9;
                i2 = iK2;
                break;
            }
            i2 = b(i9, bArr, iK2, i3, dv60VarE, u42Var);
            i8 = i9;
        }
        u42Var.d--;
        if (i2 > i3 || i8 != i6) {
            throw zzkb.c();
        }
        dv60Var.c(i, dv60VarE);
        return i2;
    }

    public static int c(int i, byte[] bArr, int i2, u42 u42Var) {
        int i3 = i & ModuleDescriptor.MODULE_VERSION;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            u42Var.a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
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

    public static int d(Object obj, qu60 qu60Var, byte[] bArr, int i, int i2, int i3, u42 u42Var) throws zzkb {
        yt60 yt60Var = (yt60) qu60Var;
        int i4 = u42Var.d + 1;
        u42Var.d = i4;
        if (i4 >= 100) {
            throw new zzkb("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iK = yt60Var.k(obj, bArr, i, i2, i3, u42Var);
        u42Var.d--;
        u42Var.c = obj;
        return iK;
    }

    public static int e(Object obj, qu60 qu60Var, byte[] bArr, int i, int i2, u42 u42Var) throws zzkb {
        int iC = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iC = c(i3, bArr, iC, u42Var);
            i3 = u42Var.a;
        }
        int i4 = iC;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzkb.d();
        }
        int i5 = u42Var.d + 1;
        u42Var.d = i5;
        if (i5 >= 100) {
            throw new zzkb("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i6 = i4 + i3;
        qu60Var.e(obj, bArr, i4, i6, u42Var);
        u42Var.d--;
        u42Var.c = obj;
        return i6;
    }

    public static int f(byte[] bArr, int i, u42 u42Var) throws zzkb {
        int iK = k(bArr, i, u42Var);
        int i2 = u42Var.a;
        if (i2 < 0) {
            throw zzkb.b();
        }
        if (i2 > bArr.length - iK) {
            throw zzkb.d();
        }
        if (i2 == 0) {
            u42Var.c = yo60.d;
            return iK;
        }
        u42Var.c = yo60.k(bArr, iK, i2);
        return iK + i2;
    }

    public static void g(File file, boolean z) {
        if (z && file.exists() && !file.isDirectory()) {
            file.delete();
        }
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public static int h(qu60 qu60Var, int i, byte[] bArr, int i2, int i3, ks60 ks60Var, u42 u42Var) throws zzkb {
        dr60 dr60VarB = qu60Var.b();
        qu60 qu60Var2 = qu60Var;
        byte[] bArr2 = bArr;
        int i4 = i3;
        u42 u42Var2 = u42Var;
        int iE = e(dr60VarB, qu60Var2, bArr2, i2, i4, u42Var2);
        qu60Var2.d(dr60VarB);
        u42Var2.c = dr60VarB;
        ks60Var.add(dr60VarB);
        while (iE < i4) {
            u42 u42Var3 = u42Var2;
            int i5 = i4;
            int iK = k(bArr2, iE, u42Var3);
            if (i != u42Var3.a) {
                break;
            }
            byte[] bArr3 = bArr2;
            qu60 qu60Var3 = qu60Var2;
            dr60 dr60VarB2 = qu60Var3.b();
            iE = e(dr60VarB2, qu60Var3, bArr3, iK, i5, u42Var3);
            qu60Var2 = qu60Var3;
            bArr2 = bArr3;
            i4 = i5;
            u42Var2 = u42Var3;
            qu60Var2.d(dr60VarB2);
            u42Var2.c = dr60VarB2;
            ks60Var.add(dr60VarB2);
        }
        return iE;
    }

    public static File i(String str, String str2, File file) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return new File(l(file, str), str2);
    }

    public static int j(int i, byte[] bArr) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static int k(byte[] bArr, int i, u42 u42Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return c(b, bArr, i2, u42Var);
        }
        u42Var.a = b;
        return i2;
    }

    public static File l(File file, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file2 = new File(file, str);
        g(file2, false);
        return file2;
    }

    public static int m(byte[] bArr, int i, u42 u42Var) {
        int i2 = i + 1;
        long j = bArr[i];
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

    public static long n(int i, byte[] bArr) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public static boolean o(File file) {
        boolean z;
        if (!file.exists()) {
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            z = true;
            for (int i = 0; i < fileArrListFiles.length; i++) {
                File file2 = fileArrListFiles[i];
                z = file2 != null && o(file2) && z;
            }
        } else {
            z = true;
        }
        return file.delete() && z;
    }

    public static boolean p(File file, byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                if (Build.VERSION.SDK_INT >= 34) {
                    file.setReadOnly();
                }
                fileOutputStream2.write(bArr);
                fileOutputStream2.flush();
                kf60.w(fileOutputStream2);
                return true;
            } catch (IOException unused) {
                fileOutputStream = fileOutputStream2;
                kf60.w(fileOutputStream);
                return false;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                kf60.w(fileOutputStream);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }
}

package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class z570 {
    public static final e160 i = new e160(new yj30(17));
    public gr60 a;
    public o670 b;
    public final Object c;
    public final Context d;
    public final boolean e;
    public t570 f;
    public final u570 g;
    public if50 h;

    public z570(Context context) {
        int i2 = t570.t;
        t570 t570Var = new t570(new s570(context));
        this.c = new Object();
        this.d = context.getApplicationContext();
        this.f = t570Var;
        this.h = if50.b;
        boolean zE = vi50.e(context);
        this.e = zE;
        if (!zE && vi50.a >= 32) {
            this.g = u570.a(context);
        }
        boolean z = this.f.o;
    }

    public static int a(r670 r670Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(r670Var.d)) {
            return 4;
        }
        String strB = b(str);
        String strB2 = b(r670Var.d);
        if (strB2 == null || strB == null) {
            return (z && strB2 == null) ? 1 : 0;
        }
        if (strB2.startsWith(strB) || strB.startsWith(strB2)) {
            return 3;
        }
        int i2 = vi50.a;
        return strB2.split("-", 2)[0].equals(strB.split("-", 2)[0]) ? 2 : 0;
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static final Pair d(int i2, c670 c670Var, int[][][] iArr, w570 w570Var, Comparator comparator) {
        RandomAccess randomAccessV;
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < 2; i3++) {
            if (i2 == c670Var.a[i3]) {
                e570 e570Var = c670Var.b[i3];
                for (int i4 = 0; i4 < e570Var.a; i4++) {
                    ri40 ri40VarA = e570Var.a(i4);
                    g260 g260VarE = w570Var.e(i3, ri40VarA, iArr[i3][i4]);
                    int i5 = ri40VarA.a;
                    boolean[] zArr = new boolean[i5];
                    int i6 = 0;
                    while (i6 < i5) {
                        int i7 = i6 + 1;
                        x570 x570Var = (x570) g260VarE.get(i6);
                        int iA = x570Var.a();
                        if (!zArr[i6] && iA != 0) {
                            if (iA == 1) {
                                randomAccessV = o160.v(x570Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(x570Var);
                                for (int i8 = i7; i8 < i5; i8++) {
                                    x570 x570Var2 = (x570) g260VarE.get(i8);
                                    if (x570Var2.a() == 2 && x570Var.b(x570Var2)) {
                                        arrayList2.add(x570Var2);
                                        zArr[i8] = true;
                                    }
                                }
                                randomAccessV = arrayList2;
                            }
                            arrayList.add(randomAccessV);
                        }
                        i6 = i7;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i9 = 0; i9 < list.size(); i9++) {
            iArr2[i9] = ((x570) list.get(i9)).d;
        }
        x570 x570Var3 = (x570) list.get(0);
        return Pair.create(new a670(x570Var3.c, iArr2), Integer.valueOf(x570Var3.b));
    }

    public final void c() {
        boolean z;
        gr60 gr60Var;
        u570 u570Var;
        synchronized (this.c) {
            try {
                z = false;
                if (this.f.o && !this.e && vi50.a >= 32 && (u570Var = this.g) != null && u570Var.b) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z || (gr60Var = this.a) == null) {
            return;
        }
        gr60Var.i.c(10);
    }
}

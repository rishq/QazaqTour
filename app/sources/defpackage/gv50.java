package defpackage;

import android.graphics.Point;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gv50 implements lg60, u350, w570 {
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ gv50(boolean z) {
        this.b = null;
        this.c = null;
        this.d = null;
    }

    @Override // defpackage.u350
    /* JADX INFO: renamed from: a */
    public void mo566a(Object obj) {
        ((n370) obj).b(0, (z270) ((m370) this.b).a, (r270) this.c, (w270) this.d);
    }

    public g860 b() throws GeneralSecurityException {
        sk40 sk40Var;
        qg60 qg60VarB;
        j860 j860Var = (j860) this.b;
        if (j860Var == null || (sk40Var = (sk40) this.c) == null) {
            vf30.h("Cannot build without parameters and/or key material");
            return null;
        }
        if (j860Var.a != ((qg60) sk40Var.b).a.length) {
            vf30.h("Key size mismatch");
            return null;
        }
        if (j860Var.a() && ((Integer) this.d) == null) {
            vf30.h("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((j860) this.b).a() && ((Integer) this.d) != null) {
            vf30.h("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        i860 i860Var = ((j860) this.b).c;
        if (i860Var == i860.e) {
            qg60VarB = gb60.a;
        } else if (i860Var == i860.d) {
            qg60VarB = gb60.a(((Integer) this.d).intValue());
        } else {
            if (i860Var != i860.c) {
                k530.f("Unknown AesEaxParameters.Variant: ".concat(String.valueOf(i860Var)));
                return null;
            }
            qg60VarB = gb60.b(((Integer) this.d).intValue());
        }
        return new g860((j860) this.b, (sk40) this.c, qg60VarB, (Integer) this.d);
    }

    public hc60 c() throws GeneralSecurityException {
        sk40 sk40Var;
        qg60 qg60VarA;
        lc60 lc60Var = (lc60) this.b;
        if (lc60Var == null || (sk40Var = (sk40) this.c) == null) {
            vf30.h("Cannot build without parameters and/or key material");
            return null;
        }
        if (lc60Var.a != ((qg60) sk40Var.b).a.length) {
            vf30.h("Key size mismatch");
            return null;
        }
        if (lc60Var.a() && ((Integer) this.d) == null) {
            vf30.h("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((lc60) this.b).a() && ((Integer) this.d) != null) {
            vf30.h("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        kc60 kc60Var = ((lc60) this.b).c;
        if (kc60Var == kc60.e) {
            qg60VarA = gb60.a;
        } else if (kc60Var == kc60.d || kc60Var == kc60.c) {
            qg60VarA = gb60.a(((Integer) this.d).intValue());
        } else {
            if (kc60Var != kc60.b) {
                k530.f("Unknown HmacParameters.Variant: ".concat(String.valueOf(kc60Var)));
                return null;
            }
            qg60VarA = gb60.b(((Integer) this.d).intValue());
        }
        return new hc60((lc60) this.b, (sk40) this.c, qg60VarA, (Integer) this.d);
    }

    @Override // defpackage.w570
    public g260 e(int i, ri40 ri40Var, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        Point point;
        ri40 ri40Var2 = ri40Var;
        t570 t570Var = (t570) this.b;
        int i6 = ((int[]) this.d)[i];
        int i7 = t570Var.a;
        int i8 = t570Var.b;
        if (i7 == Integer.MAX_VALUE || i8 == Integer.MAX_VALUE) {
            i2 = Integer.MAX_VALUE;
        } else {
            int i9 = Integer.MAX_VALUE;
            for (int i10 = 0; i10 < ri40Var2.a; i10++) {
                r670 r670Var = ri40Var2.d[i10];
                int i11 = r670Var.t;
                int i12 = r670Var.u;
                if (i11 > 0 && i12 > 0) {
                    if ((i11 > i12) != (i7 > i8)) {
                        i5 = i7;
                        i4 = i8;
                    } else {
                        i4 = i7;
                        i5 = i8;
                    }
                    int i13 = i11 * i5;
                    int i14 = i12 * i4;
                    if (i13 >= i14) {
                        int i15 = vi50.a;
                        point = new Point(i4, ((i14 + i11) - 1) / i11);
                    } else {
                        int i16 = vi50.a;
                        point = new Point(((i13 + i12) - 1) / i12, i5);
                    }
                    int i17 = r670Var.t;
                    int i18 = i17 * i12;
                    if (i17 >= ((int) (point.x * 0.98f)) && i12 >= ((int) (point.y * 0.98f)) && i18 < i9) {
                        i9 = i18;
                    }
                }
            }
            i2 = i9;
        }
        m160 m160Var = o160.c;
        v060.a(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i19 = 0;
        int i20 = 0;
        while (i19 < ri40Var2.a) {
            r670 r670Var2 = ri40Var2.d[i19];
            int i21 = r670Var2.t;
            int i22 = (i21 == -1 || (i3 = r670Var2.u) == -1) ? -1 : i21 * i3;
            y570 y570Var = new y570(i, ri40Var2, i19, t570Var, iArr[i19], (String) this.c, i2 == Integer.MAX_VALUE || (i22 != -1 && i22 <= i2));
            int length = objArrCopyOf.length;
            int i23 = i20 + 1;
            int iD = i160.d(length, i23);
            if (iD > length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
            }
            objArrCopyOf[i20] = y570Var;
            i19++;
            i20 = i23;
            ri40Var2 = ri40Var;
        }
        return o160.s(i20, objArrCopyOf);
    }

    @Override // defpackage.lg60
    public void i(String str, int i, Throwable th, byte[] bArr, Map map) {
        ((ax60) this.d).r((String) this.b, i, th, bArr, (n35) this.c);
    }

    public /* synthetic */ gv50(Object obj, Object obj2, Object obj3) {
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}

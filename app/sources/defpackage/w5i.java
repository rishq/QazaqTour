package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w5i {
    public final ef20 a;

    public w5i() {
        new ArrayList();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        hf20 hf20Var = new hf20(0.0d, 0.0d);
        ef20 ef20Var = new ef20();
        ef20Var.a = arrayList;
        ef20Var.b = 0;
        ef20Var.c = 0.0d;
        ef20Var.d = arrayList2;
        ef20Var.e = 0;
        ef20Var.f = hf20Var;
        ef20Var.g = 0.0d;
        ef20Var.h = 0.0d;
        ef20Var.i = false;
        ef20Var.j = 0.0d;
        ef20Var.k = 0.0d;
        this.a = ef20Var;
    }

    public static double a(double d, double d2, double d3, double d4) {
        double d5 = d * 0.01745329252d;
        double d6 = (d2 - d4) * 0.01745329252d;
        double d7 = d3 * 0.01745329252d;
        double dCos = (Math.cos(d5) * Math.cos(d6)) - Math.cos(d7);
        double dCos2 = Math.cos(d5) * Math.sin(d6);
        double dSin = Math.sin(d5) - Math.sin(d7);
        return Math.asin(Math.sqrt((dSin * dSin) + ((dCos2 * dCos2) + (dCos * dCos))) / 2.0d) * 2.0d * 6371200.0d;
    }

    public static double b(hf20 hf20Var, hf20 hf20Var2, hf20 hf20Var3) {
        double d = hf20Var.a;
        double d2 = hf20Var2.a;
        double d3 = hf20Var.b;
        double d4 = hf20Var2.b;
        double d5 = hf20Var3.a;
        double d6 = d5 - d2;
        double d7 = hf20Var3.b;
        double d8 = d7 - d4;
        double d9 = (d8 * d8) + (d6 * d6);
        double d10 = d9 == 0.0d ? 0.0d : (((d3 - d4) * d8) + ((d - d2) * d6)) / d9;
        if (d10 > 0.0d) {
            if (d10 > 1.0d) {
                d4 = d7;
                d2 = d5;
            } else {
                d2 += d6 * d10;
                d4 += d10 * d8;
            }
        }
        return Math.sqrt(Math.pow(hf20Var.b - d4, 2.0d) + Math.pow(d - d2, 2.0d));
    }

    public final ef20 c() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b8  */
    public final ff20 d(hf20 hf20Var, int i) {
        boolean z;
        boolean z2;
        ff20 ff20Var = new ff20();
        int i2 = 0;
        ff20Var.a = false;
        ff20Var.b = false;
        ef20 ef20Var = this.a;
        hf20 hf20Var2 = ef20Var.f;
        boolean z3 = true;
        int i3 = ef20Var.b - 1;
        int i4 = 0;
        while (true) {
            if (i4 >= i3) {
                z = true;
                break;
            }
            gf20 gf20Var = (gf20) ef20Var.a.get(i4);
            i4++;
            gf20 gf20Var2 = (gf20) ef20Var.a.get(i4);
            if (gf20Var.d == gf20Var2.d && b(hf20Var, new hf20(gf20Var.a, gf20Var.b), new hf20(gf20Var2.a, gf20Var2.b)) <= ef20Var.k) {
                z = false;
                break;
            }
        }
        ff20Var.a = z;
        ff20Var.b = false;
        if (ef20Var.e == i) {
            int i5 = ef20Var.b;
            boolean z4 = false;
            while (i2 < i5) {
                gf20 gf20Var3 = (gf20) ef20Var.a.get(i2);
                if (!gf20Var3.e && b(new hf20(gf20Var3.a, gf20Var3.b), hf20Var2, hf20Var) <= ef20Var.j) {
                    gf20Var3.e = z3;
                    if (i2 > 0) {
                        gf20 gf20Var4 = (gf20) ef20Var.a.get(i2 - 1);
                        if (gf20Var4.e && gf20Var4.d == gf20Var3.d) {
                            z2 = z3;
                            ef20Var.g += a(gf20Var4.a, gf20Var4.b, gf20Var3.a, gf20Var3.b);
                            z4 = z2;
                        } else {
                            z2 = z3;
                        }
                    } else {
                        z2 = z3;
                    }
                    if (i2 < ef20Var.b - 1) {
                        gf20 gf20Var5 = (gf20) ef20Var.a.get(i2 + 1);
                        if (gf20Var5.e && gf20Var3.d == gf20Var5.d) {
                            ef20Var.g += a(gf20Var3.a, gf20Var3.b, gf20Var5.a, gf20Var5.b);
                            z4 = z2;
                        }
                    }
                } else {
                    i5 = i5;
                    z2 = z3;
                }
                i2++;
                z3 = z2;
                i5 = i5;
            }
            boolean z5 = z3;
            if (z4 && !ef20Var.i && ef20Var.g >= ef20Var.h) {
                ef20Var.i = z5;
            }
            System.out.println((Object) d6e.p("returning verify_state_changed ", z4));
            ff20Var.b = z4;
        }
        hf20Var2.a = hf20Var.a;
        hf20Var2.b = hf20Var.b;
        ef20Var.e = i;
        return ff20Var;
    }

    public final void e() {
        ArrayList arrayList = new ArrayList();
        ef20 ef20Var = this.a;
        ef20Var.a = arrayList;
        ef20Var.d = new ArrayList();
    }

    public final if20 f() {
        new ArrayList();
        if20 if20Var = new if20();
        if20Var.c = 0.0d;
        if20Var.d = false;
        ef20 ef20Var = this.a;
        if20Var.a = ef20Var.a;
        if20Var.b = ef20Var.b;
        double d = ef20Var.c;
        if (d > 0.0d) {
            if20Var.c = ef20Var.g / d;
        } else {
            if20Var.c = -1.0d;
        }
        if20Var.d = ef20Var.i;
        return if20Var;
    }

    public final void g(int i, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ef20 ef20Var = this.a;
        ef20Var.a = arrayList2;
        ef20Var.d = new ArrayList();
        ef20Var.c = 0.0d;
        for (int i2 = 0; i2 < i; i2++) {
            gf20 gf20Var = new gf20(0.0d, 0.0d, 0.0d, 0, false);
            gf20Var.a = ((gf20) arrayList.get(i2)).a;
            gf20Var.b = ((gf20) arrayList.get(i2)).b;
            gf20Var.d = ((gf20) arrayList.get(i2)).d;
            gf20Var.c = ((gf20) arrayList.get(i2)).c;
            gf20Var.e = false;
            ef20Var.a.add(gf20Var);
            if (i2 < i - 1) {
                int i3 = i2 + 1;
                double dA = a(((gf20) arrayList.get(i2)).a, ((gf20) arrayList.get(i2)).b, ((gf20) arrayList.get(i3)).a, ((gf20) arrayList.get(i3)).b);
                ef20Var.d.add(Double.valueOf(dA));
                ef20Var.c += dA;
            }
        }
        ef20Var.b = i;
        ef20Var.g = 0.0d;
        ef20Var.h = ef20Var.c * 0.75d;
        ef20Var.i = false;
        ef20Var.e = -1;
        hf20 hf20Var = ef20Var.f;
        hf20Var.a = 0.0d;
        hf20Var.b = 0.0d;
        ef20Var.j = 3.5E-4d;
        ef20Var.k = 5.0E-4d;
    }
}

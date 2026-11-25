package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xci {
    public static boolean q = false;
    public final p5r d;
    public final rt60 m;
    public n52 p;
    public int a = 1000;
    public boolean b = false;
    public int c = 0;
    public int e = 32;
    public int f = 32;
    public boolean h = false;
    public boolean[] i = new boolean[32];
    public int j = 1;
    public int k = 0;
    public int l = 32;
    public zrw[] n = new zrw[1000];
    public int o = 0;
    public n52[] g = new n52[32];

    public xci() {
        s();
        rt60 rt60Var = new rt60();
        rt60Var.b = new svq();
        rt60Var.c = new svq();
        rt60Var.d = new zrw[32];
        this.m = rt60Var;
        p5r p5rVar = new p5r(rt60Var);
        p5rVar.f = new zrw[128];
        p5rVar.g = 0;
        p5rVar.h = new fzq(p5rVar);
        this.d = p5rVar;
        this.p = new n52(rt60Var);
    }

    public static int n(Object obj) {
        zrw zrwVar = ((j76) obj).i;
        if (zrwVar != null) {
            return (int) (zrwVar.f + 0.5f);
        }
        return 0;
    }

    public final zrw a(yrw yrwVar) {
        svq svqVar = (svq) this.m.c;
        int i = svqVar.c;
        Object obj = null;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = svqVar.b;
            Object obj2 = objArr[i2];
            objArr[i2] = null;
            svqVar.c = i2;
            obj = obj2;
        }
        zrw zrwVar = (zrw) obj;
        if (zrwVar == null) {
            zrwVar = new zrw(yrwVar);
            zrwVar.j = yrwVar;
        } else {
            zrwVar.c();
            zrwVar.j = yrwVar;
        }
        int i3 = this.o;
        int i4 = this.a;
        if (i3 >= i4) {
            int i5 = i4 * 2;
            this.a = i5;
            this.n = (zrw[]) Arrays.copyOf(this.n, i5);
        }
        zrw[] zrwVarArr = this.n;
        int i6 = this.o;
        this.o = i6 + 1;
        zrwVarArr[i6] = zrwVar;
        return zrwVar;
    }

    public final void b(zrw zrwVar, zrw zrwVar2, int i, float f, zrw zrwVar3, zrw zrwVar4, int i2, int i3) {
        n52 n52VarL = l();
        if (zrwVar2 == zrwVar3) {
            n52VarL.d.g(zrwVar, 1.0f);
            n52VarL.d.g(zrwVar4, 1.0f);
            n52VarL.d.g(zrwVar2, -2.0f);
        } else {
            y42 y42Var = n52VarL.d;
            if (f == 0.5f) {
                y42Var.g(zrwVar, 1.0f);
                n52VarL.d.g(zrwVar2, -1.0f);
                n52VarL.d.g(zrwVar3, -1.0f);
                n52VarL.d.g(zrwVar4, 1.0f);
                if (i > 0 || i2 > 0) {
                    n52VarL.b = (-i) + i2;
                }
            } else if (f <= 0.0f) {
                y42Var.g(zrwVar, -1.0f);
                n52VarL.d.g(zrwVar2, 1.0f);
                n52VarL.b = i;
            } else if (f >= 1.0f) {
                y42Var.g(zrwVar4, -1.0f);
                n52VarL.d.g(zrwVar3, 1.0f);
                n52VarL.b = -i2;
            } else {
                float f2 = 1.0f - f;
                y42Var.g(zrwVar, f2 * 1.0f);
                n52VarL.d.g(zrwVar2, f2 * (-1.0f));
                n52VarL.d.g(zrwVar3, (-1.0f) * f);
                n52VarL.d.g(zrwVar4, 1.0f * f);
                if (i > 0 || i2 > 0) {
                    n52VarL.b = (i2 * f) + ((-i) * f2);
                }
            }
        }
        if (i3 != 8) {
            n52VarL.a(this, i3);
        }
        c(n52VarL);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01af  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f7  */
    public final void c(n52 n52Var) {
        boolean z;
        boolean z2;
        zrw zrwVarF;
        boolean z3 = true;
        if (this.k + 1 >= this.l || this.j + 1 >= this.f) {
            o();
        }
        if (n52Var.e) {
            z = false;
        } else {
            ArrayList arrayList = n52Var.c;
            if (this.g.length != 0) {
                boolean z4 = false;
                while (!z4) {
                    int iD = n52Var.d.d();
                    for (int i = 0; i < iD; i++) {
                        zrw zrwVarE = n52Var.d.e(i);
                        if (zrwVarE.d != -1 || zrwVarE.g) {
                            arrayList.add(zrwVarE);
                        }
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i2 = 0; i2 < size; i2++) {
                            zrw zrwVar = (zrw) arrayList.get(i2);
                            if (zrwVar.g) {
                                n52Var.h(this, zrwVar, true);
                            } else {
                                n52Var.i(this, this.g[zrwVar.d], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z4 = true;
                    }
                }
                if (n52Var.a != null && n52Var.d.d() == 0) {
                    n52Var.e = true;
                    this.b = true;
                }
            }
            if (n52Var.e()) {
                return;
            }
            float f = n52Var.b;
            float f2 = 0.0f;
            if (f < 0.0f) {
                n52Var.b = f * (-1.0f);
                y42 y42Var = n52Var.d;
                int i3 = y42Var.h;
                for (int i4 = 0; i3 != -1 && i4 < y42Var.a; i4++) {
                    float[] fArr = y42Var.g;
                    fArr[i3] = fArr[i3] * (-1.0f);
                    i3 = y42Var.f[i3];
                }
            }
            int iD2 = n52Var.d.d();
            float f3 = 0.0f;
            float f4 = 0.0f;
            zrw zrwVar2 = null;
            zrw zrwVar3 = null;
            int i5 = 0;
            boolean z5 = false;
            boolean z6 = false;
            while (i5 < iD2) {
                float f5 = n52Var.d.f(i5);
                zrw zrwVarE2 = n52Var.d.e(i5);
                float f6 = f2;
                if (zrwVarE2.j == yrw.UNRESTRICTED) {
                    if (zrwVar2 == null) {
                        if (zrwVarE2.m <= 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        zrwVar2 = zrwVarE2;
                        f3 = f5;
                    } else {
                        if (f3 > f5) {
                            if (zrwVarE2.m > 1) {
                                z5 = false;
                            }
                            zrwVar2 = zrwVarE2;
                            f3 = f5;
                        } else if (z5 || zrwVarE2.m > 1) {
                        }
                        z5 = true;
                        zrwVar2 = zrwVarE2;
                        f3 = f5;
                    }
                } else if (zrwVar2 == null && f5 < f6) {
                    if (zrwVar3 == null) {
                        if (zrwVarE2.m <= 1) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        zrwVar3 = zrwVarE2;
                        f4 = f5;
                    } else {
                        if (f4 > f5) {
                            if (zrwVarE2.m > 1) {
                                z6 = false;
                            }
                            zrwVar3 = zrwVarE2;
                            f4 = f5;
                        } else if (z6 || zrwVarE2.m > 1) {
                        }
                        z6 = true;
                        zrwVar3 = zrwVarE2;
                        f4 = f5;
                    }
                }
                i5++;
                f2 = f6;
            }
            float f7 = f2;
            if (zrwVar2 == null) {
                zrwVar2 = zrwVar3;
            }
            if (zrwVar2 == null) {
                z2 = true;
            } else {
                n52Var.g(zrwVar2);
                z2 = false;
            }
            if (n52Var.d.d() == 0) {
                n52Var.e = true;
            }
            if (z2) {
                if (this.j + 1 >= this.f) {
                    o();
                }
                zrw zrwVarA = a(yrw.SLACK);
                int i6 = this.c + 1;
                this.c = i6;
                this.j++;
                zrwVarA.c = i6;
                rt60 rt60Var = this.m;
                ((zrw[]) rt60Var.d)[i6] = zrwVarA;
                n52Var.a = zrwVarA;
                int i7 = this.k;
                h(n52Var);
                if (this.k == i7 + 1) {
                    n52 n52Var2 = this.p;
                    n52Var2.a = null;
                    n52Var2.d.b();
                    for (int i8 = 0; i8 < n52Var.d.d(); i8++) {
                        n52Var2.d.a(n52Var.d.e(i8), n52Var.d.f(i8), true);
                    }
                    r(this.p);
                    if (zrwVarA.d == -1) {
                        if (n52Var.a == zrwVarA && (zrwVarF = n52Var.f(null, zrwVarA)) != null) {
                            n52Var.g(zrwVarF);
                        }
                        if (!n52Var.e) {
                            n52Var.a.e(this, n52Var);
                        }
                        ((svq) rt60Var.b).b(n52Var);
                        this.k--;
                    }
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            zrw zrwVar4 = n52Var.a;
            if (zrwVar4 == null) {
                return;
            }
            if (zrwVar4.j != yrw.UNRESTRICTED && n52Var.b < f7) {
                return;
            } else {
                z = z3;
            }
        }
        if (z) {
            return;
        }
        h(n52Var);
    }

    public final void d(zrw zrwVar, int i) {
        int i2 = zrwVar.d;
        if (i2 == -1) {
            zrwVar.d(this, i);
            for (int i3 = 0; i3 < this.c + 1; i3++) {
                zrw zrwVar2 = ((zrw[]) this.m.d)[i3];
            }
            return;
        }
        if (i2 == -1) {
            n52 n52VarL = l();
            n52VarL.a = zrwVar;
            float f = i;
            zrwVar.f = f;
            n52VarL.b = f;
            n52VarL.e = true;
            c(n52VarL);
            return;
        }
        n52 n52Var = this.g[i2];
        if (n52Var.e) {
            n52Var.b = i;
            return;
        }
        if (n52Var.d.d() == 0) {
            n52Var.e = true;
            n52Var.b = i;
            return;
        }
        n52 n52VarL2 = l();
        if (i < 0) {
            n52VarL2.b = i * (-1);
            n52VarL2.d.g(zrwVar, 1.0f);
        } else {
            n52VarL2.b = i;
            n52VarL2.d.g(zrwVar, -1.0f);
        }
        c(n52VarL2);
    }

    public final void e(zrw zrwVar, zrw zrwVar2, int i, int i2) {
        if (i2 == 8 && zrwVar2.g && zrwVar.d == -1) {
            zrwVar.d(this, zrwVar2.f + i);
            return;
        }
        n52 n52VarL = l();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            n52VarL.b = i;
        }
        y42 y42Var = n52VarL.d;
        if (z) {
            y42Var.g(zrwVar, 1.0f);
            n52VarL.d.g(zrwVar2, -1.0f);
        } else {
            y42Var.g(zrwVar, -1.0f);
            n52VarL.d.g(zrwVar2, 1.0f);
        }
        if (i2 != 8) {
            n52VarL.a(this, i2);
        }
        c(n52VarL);
    }

    public final void f(zrw zrwVar, zrw zrwVar2, int i, int i2) {
        n52 n52VarL = l();
        zrw zrwVarM = m();
        zrwVarM.e = 0;
        n52VarL.b(zrwVar, zrwVar2, zrwVarM, i);
        if (i2 != 8) {
            n52VarL.d.g(j(i2), (int) (n52VarL.d.c(zrwVarM) * (-1.0f)));
        }
        c(n52VarL);
    }

    public final void g(zrw zrwVar, zrw zrwVar2, int i, int i2) {
        n52 n52VarL = l();
        zrw zrwVarM = m();
        zrwVarM.e = 0;
        n52VarL.c(zrwVar, zrwVar2, zrwVarM, i);
        if (i2 != 8) {
            n52VarL.d.g(j(i2), (int) (n52VarL.d.c(zrwVarM) * (-1.0f)));
        }
        c(n52VarL);
    }

    public final void h(n52 n52Var) {
        int i;
        if (n52Var.e) {
            n52Var.a.d(this, n52Var.b);
        } else {
            n52[] n52VarArr = this.g;
            int i2 = this.k;
            n52VarArr[i2] = n52Var;
            zrw zrwVar = n52Var.a;
            zrwVar.d = i2;
            this.k = i2 + 1;
            zrwVar.e(this, n52Var);
        }
        if (this.b) {
            int i3 = 0;
            while (i3 < this.k) {
                if (this.g[i3] == null) {
                    System.out.println("WTF");
                }
                n52 n52Var2 = this.g[i3];
                if (n52Var2 != null && n52Var2.e) {
                    n52Var2.a.d(this, n52Var2.b);
                    ((svq) this.m.b).b(n52Var2);
                    this.g[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.k;
                        if (i4 >= i) {
                            break;
                        }
                        n52[] n52VarArr2 = this.g;
                        int i6 = i4 - 1;
                        n52 n52Var3 = n52VarArr2[i4];
                        n52VarArr2[i6] = n52Var3;
                        zrw zrwVar2 = n52Var3.a;
                        if (zrwVar2.d == i4) {
                            zrwVar2.d = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.g[i5] = null;
                    }
                    this.k = i - 1;
                    i3--;
                }
                i3++;
            }
            this.b = false;
        }
    }

    public final void i() {
        for (int i = 0; i < this.k; i++) {
            n52 n52Var = this.g[i];
            n52Var.a.f = n52Var.b;
        }
    }

    public final zrw j(int i) {
        if (this.j + 1 >= this.f) {
            o();
        }
        zrw zrwVarA = a(yrw.ERROR);
        float[] fArr = zrwVarA.i;
        int i2 = this.c + 1;
        this.c = i2;
        this.j++;
        zrwVarA.c = i2;
        zrwVarA.e = i;
        ((zrw[]) this.m.d)[i2] = zrwVarA;
        p5r p5rVar = this.d;
        p5rVar.h.c = zrwVarA;
        Arrays.fill(fArr, 0.0f);
        fArr[zrwVarA.e] = 1.0f;
        p5rVar.j(zrwVarA);
        return zrwVarA;
    }

    public final zrw k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.j + 1 >= this.f) {
            o();
        }
        if (!(obj instanceof j76)) {
            return null;
        }
        j76 j76Var = (j76) obj;
        zrw zrwVar = j76Var.i;
        if (zrwVar == null) {
            j76Var.k();
            zrwVar = j76Var.i;
        }
        int i = zrwVar.c;
        rt60 rt60Var = this.m;
        if (i != -1 && i <= this.c && ((zrw[]) rt60Var.d)[i] != null) {
            return zrwVar;
        }
        if (i != -1) {
            zrwVar.c();
        }
        int i2 = this.c + 1;
        this.c = i2;
        this.j++;
        zrwVar.c = i2;
        zrwVar.j = yrw.UNRESTRICTED;
        ((zrw[]) rt60Var.d)[i2] = zrwVar;
        return zrwVar;
    }

    public final n52 l() {
        Object obj;
        rt60 rt60Var = this.m;
        svq svqVar = (svq) rt60Var.b;
        int i = svqVar.c;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = svqVar.b;
            obj = objArr[i2];
            objArr[i2] = null;
            svqVar.c = i2;
        } else {
            obj = null;
        }
        n52 n52Var = (n52) obj;
        if (n52Var == null) {
            return new n52(rt60Var);
        }
        n52Var.a = null;
        n52Var.d.b();
        n52Var.b = 0.0f;
        n52Var.e = false;
        return n52Var;
    }

    public final zrw m() {
        if (this.j + 1 >= this.f) {
            o();
        }
        zrw zrwVarA = a(yrw.SLACK);
        int i = this.c + 1;
        this.c = i;
        this.j++;
        zrwVarA.c = i;
        ((zrw[]) this.m.d)[i] = zrwVarA;
        return zrwVarA;
    }

    public final void o() {
        int i = this.e * 2;
        this.e = i;
        this.g = (n52[]) Arrays.copyOf(this.g, i);
        rt60 rt60Var = this.m;
        rt60Var.d = (zrw[]) Arrays.copyOf((zrw[]) rt60Var.d, this.e);
        int i2 = this.e;
        this.i = new boolean[i2];
        this.f = i2;
        this.l = i2;
    }

    public final void p() {
        p5r p5rVar = this.d;
        if (p5rVar.e()) {
            i();
            return;
        }
        if (!this.h) {
            q(p5rVar);
            return;
        }
        for (int i = 0; i < this.k; i++) {
            if (!this.g[i].e) {
                q(p5rVar);
                return;
            }
        }
        i();
    }

    public final void q(p5r p5rVar) {
        for (int i = 0; i < this.k; i++) {
            n52 n52Var = this.g[i];
            if (n52Var.a.j != yrw.UNRESTRICTED) {
                float f = 0.0f;
                if (n52Var.b < 0.0f) {
                    boolean z = false;
                    int i2 = 0;
                    while (!z) {
                        i2++;
                        float f2 = Float.MAX_VALUE;
                        int i3 = -1;
                        int i4 = -1;
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < this.k) {
                            n52 n52Var2 = this.g[i5];
                            if (n52Var2.a.j != yrw.UNRESTRICTED && !n52Var2.e && n52Var2.b < f) {
                                int iD = n52Var2.d.d();
                                int i7 = 0;
                                while (i7 < iD) {
                                    zrw zrwVarE = n52Var2.d.e(i7);
                                    float fC = n52Var2.d.c(zrwVarE);
                                    if (fC > f) {
                                        for (int i8 = 0; i8 < 9; i8++) {
                                            float f3 = zrwVarE.h[i8] / fC;
                                            if ((f3 < f2 && i8 == i6) || i8 > i6) {
                                                i6 = i8;
                                                i4 = zrwVarE.c;
                                                i3 = i5;
                                                f2 = f3;
                                            }
                                        }
                                    }
                                    i7++;
                                    f = 0.0f;
                                }
                            }
                            i5++;
                            f = 0.0f;
                        }
                        if (i3 != -1) {
                            n52 n52Var3 = this.g[i3];
                            n52Var3.a.d = -1;
                            n52Var3.g(((zrw[]) this.m.d)[i4]);
                            zrw zrwVar = n52Var3.a;
                            zrwVar.d = i3;
                            zrwVar.e(this, n52Var3);
                        } else {
                            z = true;
                        }
                        if (i2 > this.j / 2) {
                            z = true;
                        }
                        f = 0.0f;
                    }
                    break;
                }
            }
        }
        r(p5rVar);
        i();
    }

    public final void r(n52 n52Var) {
        boolean z;
        int i = 0;
        for (int i2 = 0; i2 < this.j; i2++) {
            this.i[i2] = false;
        }
        boolean z2 = false;
        int i3 = 0;
        while (!z2) {
            i3++;
            if (i3 >= this.j * 2) {
                return;
            }
            zrw zrwVar = n52Var.a;
            if (zrwVar != null) {
                this.i[zrwVar.c] = true;
            }
            zrw zrwVarD = n52Var.d(this.i);
            if (zrwVarD != null) {
                boolean[] zArr = this.i;
                int i4 = zrwVarD.c;
                if (zArr[i4]) {
                    return;
                } else {
                    zArr[i4] = true;
                }
            }
            if (zrwVarD != null) {
                float f = Float.MAX_VALUE;
                int i5 = i;
                int i6 = -1;
                while (i5 < this.k) {
                    n52 n52Var2 = this.g[i5];
                    if (n52Var2.a.j != yrw.UNRESTRICTED && !n52Var2.e) {
                        y42 y42Var = n52Var2.d;
                        int i7 = y42Var.h;
                        if (i7 == -1) {
                            z = false;
                            break;
                        }
                        int i8 = i;
                        while (true) {
                            if (i7 == -1 || i8 >= y42Var.a) {
                                z = false;
                                break;
                            } else if (y42Var.e[i7] == zrwVarD.c) {
                                z = true;
                                break;
                            } else {
                                i7 = y42Var.f[i7];
                                i8++;
                            }
                        }
                        if (z) {
                            float fC = n52Var2.d.c(zrwVarD);
                            if (fC < 0.0f) {
                                float f2 = (-n52Var2.b) / fC;
                                if (f2 < f) {
                                    i6 = i5;
                                    f = f2;
                                }
                            }
                        }
                    }
                    i5++;
                    i = 0;
                }
                if (i6 > -1) {
                    n52 n52Var3 = this.g[i6];
                    n52Var3.a.d = -1;
                    n52Var3.g(zrwVarD);
                    zrw zrwVar2 = n52Var3.a;
                    zrwVar2.d = i6;
                    zrwVar2.e(this, n52Var3);
                }
            } else {
                z2 = true;
            }
            i = 0;
        }
    }

    public final void s() {
        for (int i = 0; i < this.k; i++) {
            n52 n52Var = this.g[i];
            if (n52Var != null) {
                ((svq) this.m.b).b(n52Var);
            }
            this.g[i] = null;
        }
    }

    public final void t() {
        rt60 rt60Var;
        int i = 0;
        while (true) {
            rt60Var = this.m;
            zrw[] zrwVarArr = (zrw[]) rt60Var.d;
            if (i >= zrwVarArr.length) {
                break;
            }
            zrw zrwVar = zrwVarArr[i];
            if (zrwVar != null) {
                zrwVar.c();
            }
            i++;
        }
        svq svqVar = (svq) rt60Var.c;
        zrw[] zrwVarArr2 = this.n;
        int length = this.o;
        svqVar.getClass();
        if (length > zrwVarArr2.length) {
            length = zrwVarArr2.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            zrw zrwVar2 = zrwVarArr2[i2];
            int i3 = svqVar.c;
            Object[] objArr = svqVar.b;
            if (i3 < objArr.length) {
                objArr[i3] = zrwVar2;
                svqVar.c = i3 + 1;
            }
        }
        this.o = 0;
        Arrays.fill((zrw[]) rt60Var.d, (Object) null);
        this.c = 0;
        p5r p5rVar = this.d;
        p5rVar.g = 0;
        p5rVar.b = 0.0f;
        this.j = 1;
        for (int i4 = 0; i4 < this.k; i4++) {
            n52 n52Var = this.g[i4];
        }
        s();
        this.k = 0;
        this.p = new n52(rt60Var);
    }
}

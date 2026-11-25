package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f7x implements z6g {
    public final int a;
    public zh1 b;
    public jd20 c = jd20.e;
    public xkk d;
    public boolean e;
    public double f;
    public int g;
    public double h;
    public double i;

    public f7x(int i) {
        this.a = i;
        double[] dArr = new double[16];
        dArr[0] = 1.0d;
        dArr[5] = 1.0d;
        dArr[10] = 1.0d;
        dArr[15] = 1.0d;
        this.d = new xkk(dArr);
        this.h = Double.NaN;
        this.i = Double.NaN;
    }

    public static void i(xkk xkkVar) {
        for (int i = 0; i < 4; i++) {
            for (int i2 = 0; i2 < i; i2++) {
                double dC = (xkkVar.c(i2, i) + xkkVar.c(i, i2)) * 0.5d;
                xkkVar.d(dC, i, i2);
                xkkVar.d(dC, i2, i);
            }
        }
    }

    @Override // defpackage.z6g
    public final double a() {
        return this.h;
    }

    @Override // defpackage.z6g
    public final xkk b() {
        return this.d.b();
    }

    @Override // defpackage.z6g
    public final jd20 d() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003e  */
    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    @Override // defpackage.e7e
    public final w6e e(d7e d7eVar) {
        u6e u6eVar;
        double d;
        gd20 gd20Var;
        l8j l8jVar;
        d7e d7eVar2 = d7eVar;
        double d2 = d7eVar2.c;
        int i = this.g + 1;
        this.g = i;
        this.h = Double.NaN;
        this.i = Double.NaN;
        if (i <= this.a && d2 >= 8.0d) {
            u6eVar = new u6e(d7eVar2, d7eVar2.b, y6e.underLocationCountReceivedThreshold, null);
        } else if (this.e) {
            double d3 = d7eVar2.b;
            if (d3 <= this.f) {
                u6eVar = new u6e(d7eVar2, d3, y6e.outOfOrder, null);
            } else if (d2 > 0.0d) {
                d = d7eVar2.d;
                if (d > 0.0d || d > 1000.0d) {
                    u6eVar = new u6e(d7eVar2, d7eVar2.b, y6e.invalidAccuracy, null);
                } else {
                    u6eVar = null;
                }
            } else {
                u6eVar = new u6e(d7eVar2, d7eVar2.b, y6e.invalidAccuracy, null);
            }
        } else if (d2 > 0.0d) {
            d = d7eVar2.d;
            if (d > 0.0d) {
                u6eVar = new u6e(d7eVar2, d7eVar2.b, y6e.invalidAccuracy, null);
            } else {
                u6eVar = new u6e(d7eVar2, d7eVar2.b, y6e.invalidAccuracy, null);
            }
        } else {
            u6eVar = new u6e(d7eVar2, d7eVar2.b, y6e.invalidAccuracy, null);
        }
        double d4 = d7eVar2.b;
        l8j l8jVar2 = d7eVar2.a;
        double d5 = l8jVar2.b;
        double d6 = l8jVar2.a;
        if (u6eVar != null) {
            return u6eVar;
        }
        if (!this.e) {
            zh1 zh1Var = new zh1(d6);
            this.b = zh1Var;
            gd20 gd20VarE = zh1Var.e(d6, d5);
            this.c = new jd20(gd20VarE.a, gd20VarE.b, 0.0d, 0.0d);
            double dMax = Math.max(1.0d, d2) / 111320.0d;
            double d7 = dMax * dMax;
            double[] dArr = new double[16];
            dArr[0] = d7;
            dArr[5] = d7;
            dArr[10] = 0.0d;
            dArr[15] = 0.0d;
            this.d = new xkk(dArr);
            this.e = true;
            this.f = d4;
            return new p6e(d7eVar2, l8jVar2, d4);
        }
        double dMax2 = Math.max(0.0d, d4 - this.f);
        this.c = jd20.a(this.c, 0.0d, 0.0d, 3);
        xkk xkkVar = new xkk(new double[16]);
        xkkVar.d(this.d.c(0, 0), 0, 0);
        xkkVar.d(this.d.c(1, 0), 1, 0);
        xkkVar.d(this.d.c(0, 1), 0, 1);
        xkkVar.d(this.d.c(1, 1), 1, 1);
        double dMax3 = Math.max(0.0d, dMax2) * 8.069629671137414E-14d;
        xkkVar.d(xkkVar.c(0, 0) + dMax3, 0, 0);
        xkkVar.d(xkkVar.c(1, 1) + dMax3, 1, 1);
        this.d = xkkVar;
        zh1 zh1Var2 = this.b;
        if (zh1Var2 == null) {
            gd20Var = gd20.c;
        } else {
            gd20 gd20VarE2 = zh1Var2.e(d6, d5);
            double d8 = gd20VarE2.a;
            jd20 jd20Var = this.c;
            double d9 = d8 - jd20Var.a;
            double d10 = gd20VarE2.b - jd20Var.b;
            gd20 gd20Var2 = new gd20(d9, d10);
            double d11 = d2 / 111320.0d;
            double d12 = d11 * d11;
            double dC = this.d.c(0, 0) + d12;
            double dC2 = this.d.c(1, 1) + d12;
            double dC3 = this.d.c(1, 0);
            double d13 = (dC * dC2) - (dC3 * dC3);
            if (d13 > 1.0E-30d) {
                double d14 = 1.0d / d13;
                double d15 = dC2 * d14;
                double d16 = dC * d14;
                this.h = (((d10 * d10) * d16) + ((d9 * d9) * d15)) - ((dC3 * d14) * ((2.0d * d9) * d10));
                this.i = Math.log(d13);
                double d17 = (-dC3) * d14;
                jd20 jd20VarE = this.d.a(0).f(d15).e(this.d.a(1).f(d17));
                jd20 jd20VarE2 = this.d.a(0).f(d17).e(this.d.a(1).f(d16));
                this.c = this.c.e(jd20VarE.f(d9).e(jd20VarE2.f(d10)));
                xkk xkkVarB = this.d.b();
                for (int i2 = 0; i2 < 4; i2++) {
                    jd20 jd20VarA = this.d.a(i2);
                    xkkVarB.e(i2, xkkVarB.a(i2).d(jd20VarE.f(jd20VarA.a).e(jd20VarE2.f(jd20VarA.b))));
                }
                i(xkkVarB);
                this.d = xkkVarB;
                d7eVar2 = d7eVar;
            }
            gd20Var = gd20Var2;
        }
        double d18 = d7eVar2.b;
        this.f = d18;
        double d19 = l8jVar2.c;
        zh1 zh1Var3 = this.b;
        if (zh1Var3 == null) {
            l8jVar = new l8j(0.0d, 0.0d, d19);
        } else {
            jd20 jd20Var2 = this.c;
            double d20 = jd20Var2.a;
            double d21 = jd20Var2.b;
            double d22 = zh1Var3.b;
            l8jVar = new l8j(d21, d22 != 0.0d ? d20 / d22 : 0.0d, d19);
        }
        return new n6e(d7eVar2, l8jVar, d18, gd20Var);
    }

    @Override // defpackage.z6g
    public final void f(jd20 jd20Var, xkk xkkVar) {
        this.c = jd20Var;
        xkk xkkVarB = xkkVar.b();
        i(xkkVarB);
        this.d = xkkVarB;
    }

    @Override // defpackage.z6g
    public final double g() {
        return this.i;
    }

    @Override // defpackage.z6g
    public final boolean h() {
        return this.e;
    }
}

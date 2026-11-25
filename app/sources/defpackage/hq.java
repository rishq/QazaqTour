package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hq implements z6g {
    public final gq a;
    public zh1 b;
    public jd20 c;
    public xkk d;
    public boolean e;
    public double f;
    public double g;
    public int h;
    public boolean i;
    public int j;
    public gd20 k;
    public dgn l;
    public ArrayList m;
    public double n;
    public double o;
    public final d4f p;
    public final d4f q;

    public hq(gq gqVar) {
        gqVar.getClass();
        this.a = gqVar;
        this.c = jd20.e;
        double[] dArr = new double[16];
        dArr[0] = 1.0d;
        dArr[5] = 1.0d;
        dArr[10] = 1.0d;
        dArr[15] = 1.0d;
        this.d = new xkk(dArr);
        this.n = Double.NaN;
        this.o = Double.NaN;
        this.p = new d4f();
        this.q = new d4f();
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
        return this.n;
    }

    @Override // defpackage.z6g
    public final xkk b() {
        return this.d.b();
    }

    @Override // defpackage.e7e
    public final void c(dgn dgnVar) {
        this.l = dgnVar;
        this.m = null;
    }

    @Override // defpackage.z6g
    public final jd20 d() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0053  */
    /* JADX WARN: Code duplicated, block: B:14:0x0057  */
    /* JADX WARN: Code duplicated, block: B:208:0x086f  */
    /* JADX WARN: Code duplicated, block: B:20:0x006a  */
    /* JADX WARN: Code duplicated, block: B:211:0x089d  */
    /* JADX WARN: Code duplicated, block: B:213:0x08f9 A[LOOP:6: B:212:0x08f7->B:213:0x08f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x092c  */
    /* JADX WARN: Code duplicated, block: B:220:0x093e  */
    /* JADX WARN: Code duplicated, block: B:222:0x094b  */
    /* JADX WARN: Code duplicated, block: B:224:0x0959  */
    /* JADX WARN: Code duplicated, block: B:225:0x095c  */
    /* JADX WARN: Code duplicated, block: B:58:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x03d5  */
    @Override // defpackage.e7e
    public final w6e e(d7e d7eVar) {
        double d;
        double d2;
        u6e u6eVar;
        double d3;
        double d4;
        double d5;
        double d6;
        gd20 gd20Var;
        gd20 gd20Var2;
        d4f d4fVar;
        double d7;
        gd20 gd20Var3;
        double d8;
        double d9;
        int i;
        boolean z;
        int i2;
        l8j l8jVar;
        gd20 gd20Var4;
        double d10;
        double d11;
        zh1 zh1Var;
        double d12;
        double d13;
        double d14;
        l8j l8jVar2;
        double d15;
        double d16;
        double dC;
        double dC2;
        double dC3;
        double d17;
        jd20 jd20VarE;
        jd20 jd20VarE2;
        xkk xkkVarB;
        int i3;
        zh1 zh1Var2;
        dgn dgnVar;
        bvm bvmVar;
        Pair pair;
        int i4;
        int i5;
        Double d18 = d7eVar.f;
        Double d19 = d7eVar.e;
        double d20 = d7eVar.c;
        int i6 = this.h + 1;
        this.h = i6;
        this.n = Double.NaN;
        this.o = Double.NaN;
        gq gqVar = this.a;
        gqVar.getClass();
        if (i6 > 10 || d20 < 8.0d) {
            d = 8.0d;
            d2 = 0.0d;
            if (this.e) {
                double d21 = d7eVar.b;
                if (d21 <= this.g) {
                    u6eVar = new u6e(d7eVar, d21, y6e.outOfOrder, null);
                } else if (d20 > 0.0d) {
                    d3 = d7eVar.d;
                    if (d3 > 0.0d || d3 > 1000.0d) {
                        u6eVar = new u6e(d7eVar, d7eVar.b, y6e.invalidAccuracy, null);
                    } else {
                        u6eVar = null;
                    }
                } else {
                    u6eVar = new u6e(d7eVar, d7eVar.b, y6e.invalidAccuracy, null);
                }
            } else if (d20 > 0.0d) {
                d3 = d7eVar.d;
                if (d3 > 0.0d) {
                    u6eVar = new u6e(d7eVar, d7eVar.b, y6e.invalidAccuracy, null);
                } else {
                    u6eVar = new u6e(d7eVar, d7eVar.b, y6e.invalidAccuracy, null);
                }
            } else {
                u6eVar = new u6e(d7eVar, d7eVar.b, y6e.invalidAccuracy, null);
            }
        } else {
            d = 8.0d;
            d2 = 0.0d;
            u6eVar = new u6e(d7eVar, d7eVar.b, y6e.underLocationCountReceivedThreshold, null);
        }
        double d22 = d7eVar.b;
        l8j l8jVar3 = d7eVar.a;
        double d23 = d2;
        double d24 = l8jVar3.b;
        double d25 = l8jVar3.a;
        if (u6eVar != null) {
            return u6eVar;
        }
        if (!this.e) {
            zh1 zh1Var3 = new zh1(d25);
            this.b = zh1Var3;
            gd20 gd20VarE = zh1Var3.e(d25, d24);
            this.c = new jd20(gd20VarE.a, gd20VarE.b, 0.0d, 0.0d);
            double dMax = Math.max(1.0d, d20 / 5.0d) / 111320.0d;
            double d26 = dMax * dMax;
            double[] dArr = new double[16];
            dArr[0] = d26;
            dArr[5] = d26;
            dArr[10] = 8.069629671137413E-9d;
            dArr[15] = 8.069629671137413E-9d;
            this.d = new xkk(dArr);
            this.e = true;
            this.f = d22;
            this.g = d22;
            this.k = gd20VarE;
            this.i = false;
            this.j = 0;
            return new p6e(d7eVar, l8jVar3, d22);
        }
        double d27 = 1.0d;
        double d28 = d22 - this.f;
        if (d28 > d23) {
            jd20 jd20Var = this.c;
            this.c = jd20.a(jd20Var, (jd20Var.c * d28) + jd20Var.a, (jd20Var.d * d28) + jd20Var.b, 12);
            double[] dArr2 = new double[16];
            dArr2[0] = 1.0d;
            dArr2[5] = 1.0d;
            dArr2[10] = 1.0d;
            dArr2[15] = 1.0d;
            xkk xkkVar = new xkk(dArr2);
            xkkVar.d(d28, 2, 0);
            xkkVar.d(d28, 3, 1);
            xkk xkkVarF = xkkVar.f(this.d);
            double[] dArr3 = new double[16];
            int i7 = 0;
            while (true) {
                if (i7 >= 4) {
                    break;
                }
                double d29 = d28;
                int i8 = 0;
                for (int i9 = 4; i8 < i9; i9 = 4) {
                    dArr3[(i7 * 4) + i8] = xkkVar.a[(i8 * 4) + i7];
                    i8++;
                }
                i7++;
                d28 = d29;
            }
            double d30 = d28;
            xkk xkkVarF2 = xkkVarF.f(new xkk(dArr3));
            double d31 = gqVar.a / 1.23921424E10d;
            double d32 = d30 * d30;
            double d33 = ((d32 * d30) * d31) / 3.0d;
            double d34 = (d32 * d31) / 2.0d;
            double d35 = d31 * d30;
            xkkVarF2.d(xkkVarF2.c(0, 0) + d33, 0, 0);
            xkkVarF2.d(xkkVarF2.c(1, 1) + d33, 1, 1);
            xkkVarF2.d(xkkVarF2.c(2, 2) + d35, 2, 2);
            xkkVarF2.d(xkkVarF2.c(3, 3) + d35, 3, 3);
            xkkVarF2.d(xkkVarF2.c(2, 0) + d34, 2, 0);
            xkkVarF2.d(xkkVarF2.c(0, 2) + d34, 0, 2);
            xkkVarF2.d(xkkVarF2.c(3, 1) + d34, 3, 1);
            xkkVarF2.d(xkkVarF2.c(1, 3) + d34, 1, 3);
            this.d = xkkVarF2;
        }
        zh1 zh1Var4 = this.b;
        if (zh1Var4 == null) {
            gd20Var = gd20.c;
            d5 = d22;
            d6 = d25;
            d4 = 1.0E-30d;
        } else {
            gd20 gd20VarE2 = zh1Var4.e(d25, d24);
            d4 = 1.0E-30d;
            double d36 = gd20VarE2.a;
            jd20 jd20Var2 = this.c;
            double d37 = d36 - jd20Var2.a;
            d5 = d22;
            double d38 = gd20VarE2.b - jd20Var2.b;
            gd20 gd20Var5 = new gd20(d37, d38);
            double d39 = d20 / 111320.0d;
            double d40 = d39 * d39;
            double dC4 = this.d.c(0, 0) + d40;
            double dC5 = this.d.c(1, 1) + d40;
            d6 = d25;
            double dC6 = this.d.c(1, 0);
            double d41 = (dC4 * dC5) - (dC6 * dC6);
            if (d41 <= 1.0E-30d) {
                gd20Var = gd20Var5;
            } else {
                double d42 = 1.0d / d41;
                double d43 = dC5 * d42;
                double d44 = dC4 * d42;
                this.n = (((d38 * d38) * d44) + ((d37 * d37) * d43)) - ((dC6 * d42) * ((2.0d * d37) * d38));
                this.o = Math.log(d41);
                double d45 = (-dC6) * d42;
                jd20 jd20VarE3 = this.d.a(0).f(d43).e(this.d.a(1).f(d45));
                jd20 jd20VarE4 = this.d.a(0).f(d45).e(this.d.a(1).f(d44));
                this.c = this.c.e(jd20VarE3.f(d37).e(jd20VarE4.f(d38)));
                xkk xkkVarB2 = this.d.b();
                for (int i10 = 0; i10 < 4; i10++) {
                    jd20 jd20VarA = this.d.a(i10);
                    xkkVarB2.e(i10, xkkVarB2.a(i10).d(jd20VarE3.f(jd20VarA.a).e(jd20VarE4.f(jd20VarA.b))));
                }
                i(xkkVarB2);
                this.d = xkkVarB2;
                gd20Var = gd20Var5;
            }
        }
        d4f d4fVar2 = this.p;
        if (d19 != null) {
            double dDoubleValue = d19.doubleValue();
            if (d18 != null) {
                double dDoubleValue2 = d18.doubleValue();
                if (dDoubleValue < d23 || dDoubleValue2 < d23) {
                    gd20Var2 = gd20Var;
                    d4fVar = d4fVar2;
                } else {
                    d4fVar2.b(dDoubleValue2);
                    if (dDoubleValue2 > d4fVar2.c()) {
                        gd20Var2 = gd20Var;
                        d4fVar = d4fVar2;
                    } else {
                        jd20 jd20Var3 = this.c;
                        double d46 = jd20Var3.c;
                        double d47 = jd20Var3.d;
                        double dSqrt = Math.sqrt((d47 * d47) + (d46 * d46));
                        if (dSqrt <= 8.983111749910169E-8d) {
                            gd20Var2 = gd20Var;
                            d4fVar = d4fVar2;
                        } else {
                            double d48 = d46 / dSqrt;
                            double d49 = d47 / dSqrt;
                            double d50 = dDoubleValue / 111320.0d;
                            gd20Var2 = gd20Var;
                            d4fVar = d4fVar2;
                            double dMax2 = Math.max(dDoubleValue2, 0.1d) / 111320.0d;
                            double dC7 = (d49 * d49 * this.d.c(3, 3)) + (2.0d * d48 * d49 * this.d.c(3, 2)) + (d48 * d48 * this.d.c(2, 2)) + (dMax2 * dMax2);
                            if (dC7 > d4) {
                                jd20 jd20VarB = this.d.a(2).f(d48).e(this.d.a(3).f(d49)).b(dC7);
                                this.c = this.c.e(jd20VarB.f(d50 - dSqrt));
                                xkk xkkVarB3 = this.d.b();
                                for (int i11 = 0; i11 < 4; i11++) {
                                    jd20 jd20VarA2 = this.d.a(i11);
                                    xkkVarB3.e(i11, xkkVarB3.a(i11).d(jd20VarB.f((jd20VarA2.d * d49) + (jd20VarA2.c * d48))));
                                }
                                i(xkkVarB3);
                                this.d = xkkVarB3;
                            }
                        }
                    }
                }
            } else {
                gd20Var2 = gd20Var;
                d4fVar = d4fVar2;
            }
        } else {
            gd20Var2 = gd20Var;
            d4fVar = d4fVar2;
        }
        Double d51 = d7eVar.g;
        if (d51 != null) {
            double dDoubleValue3 = d51.doubleValue();
            Double d52 = d7eVar.h;
            if (d52 != null) {
                double dDoubleValue4 = d52.doubleValue();
                if (dDoubleValue4 < d23 || dDoubleValue3 < d23) {
                    d7 = 2.0174074177843536E-13d;
                } else {
                    d4f d4fVar3 = this.q;
                    d4fVar3.b(dDoubleValue4);
                    if (dDoubleValue4 > d4fVar3.c()) {
                        d7 = 2.0174074177843536E-13d;
                    } else {
                        jd20 jd20Var4 = this.c;
                        double d53 = jd20Var4.c;
                        double d54 = jd20Var4.d;
                        double d55 = (d54 * d54) + (d53 * d53);
                        if (d55 <= 2.0174074177843536E-13d) {
                            d7 = 2.0174074177843536E-13d;
                        } else {
                            d7 = 2.0174074177843536E-13d;
                            double d56 = (-d54) / d55;
                            double d57 = d53 / d55;
                            double dAtan2 = (1.5707963267948966d - ((dDoubleValue3 * 3.141592653589793d) / 180.0d)) - Math.atan2(d54, d53);
                            double dAtan3 = Math.atan2(Math.sin(dAtan2), Math.cos(dAtan2));
                            double dMax3 = (Math.max(dDoubleValue4, 5.0d) * 3.141592653589793d) / 180.0d;
                            double dC8 = (d57 * d57 * this.d.c(3, 3)) + (2.0d * d56 * d57 * this.d.c(3, 2)) + (d56 * d56 * this.d.c(2, 2)) + (dMax3 * dMax3);
                            if (dC8 > d4) {
                                jd20 jd20VarB2 = this.d.a(2).f(d56).e(this.d.a(3).f(d57)).b(dC8);
                                this.c = this.c.e(jd20VarB2.f(dAtan3));
                                xkk xkkVarB4 = this.d.b();
                                int i12 = 0;
                                while (i12 < 4) {
                                    jd20 jd20VarA3 = this.d.a(i12);
                                    xkkVarB4.e(i12, xkkVarB4.a(i12).d(jd20VarB2.f((jd20VarA3.d * d57) + (jd20VarA3.c * d56))));
                                    i12++;
                                    d56 = d56;
                                }
                                i(xkkVarB4);
                                this.d = xkkVarB4;
                            }
                        }
                    }
                }
            } else {
                d7 = 2.0174074177843536E-13d;
            }
        } else {
            d7 = 2.0174074177843536E-13d;
        }
        if (d19 == null || d19.doubleValue() <= d23 || d18 == null || d18.doubleValue() < d23 || d18.doubleValue() > d4fVar.c()) {
            zh1 zh1Var5 = this.b;
            if (zh1Var5 == null || (gd20Var3 = this.k) == null) {
                d8 = d6;
                d9 = d24;
            } else {
                d8 = d6;
                d9 = d24;
                gd20 gd20VarE3 = zh1Var5.e(d8, d9);
                double d58 = gd20VarE3.a - gd20Var3.a;
                double d59 = gd20VarE3.b - gd20Var3.b;
                i = Math.sqrt((d59 * d59) + (d58 * d58)) * 111320.0d < 0.3d ? 1 : 0;
            }
        } else {
            if (d19.doubleValue() < 0.3d) {
                d8 = d6;
                d9 = d24;
            }
            d8 = d6;
            d9 = d24;
        }
        if (this.i) {
            zh1 zh1Var6 = this.b;
            if (zh1Var6 != null) {
                gd20 gd20VarE4 = zh1Var6.e(d8, d9);
                double d60 = gd20VarE4.a;
                jd20 jd20Var5 = this.c;
                double d61 = d60 - jd20Var5.a;
                double d62 = gd20VarE4.b - jd20Var5.b;
                if (Math.sqrt((d62 * d62) + (d61 * d61)) * 111320.0d > d) {
                    this.i = false;
                    this.j = i;
                }
            }
        } else {
            if (i != 0) {
                z = true;
                i2 = this.j + 1;
                this.j = i2;
            } else {
                z = true;
                this.j = 0;
                i2 = 0;
            }
            if (i2 >= 5) {
                this.i = z;
            }
        }
        if (!this.i && (zh1Var2 = this.b) != null && (dgnVar = this.l) != null && this.h > 10) {
            ArrayList arrayList = this.m;
            if (arrayList == null) {
                ArrayList arrayList2 = (ArrayList) dgnVar.c;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                for (Iterator it = arrayList2.iterator(); it.hasNext(); it = it) {
                    pig pigVar = (pig) it.next();
                    arrayList3.add(zh1Var2.e(pigVar.b, pigVar.c));
                    l8jVar3 = l8jVar3;
                }
                l8jVar = l8jVar3;
                this.m = arrayList3;
                arrayList = arrayList3;
            } else {
                l8jVar = l8jVar3;
            }
            jd20 jd20Var6 = this.c;
            double d63 = jd20Var6.a;
            double d64 = jd20Var6.b;
            double d65 = zh1Var2.b;
            double d66 = d65 == d23 ? d23 : d63 / d65;
            zeh zehVar = (zeh) dgnVar.d;
            ArrayList arrayList4 = zehVar.b;
            double d67 = d66;
            double d68 = zehVar.c;
            p510 p510Var = zehVar.a;
            els elsVar = new els();
            als alsVar = new als();
            alsVar.b = Double.MAX_VALUE;
            p510.W(d67 * d68, d64, alsVar, elsVar, p510Var);
            veh vehVar = (veh) elsVar.b;
            weh wehVar = vehVar != null ? new weh(vehVar, alsVar.b) : null;
            if (wehVar == null) {
                gd20Var4 = gd20Var2;
                bvmVar = new bvm(d64, d67, 0.0d, 0, 0);
            } else {
                veh vehVar2 = wehVar.a;
                double d69 = vehVar2.c;
                ArrayList arrayList5 = vehVar2.e;
                double d70 = vehVar2.d;
                double d71 = wehVar.b;
                yeh yehVar = (yeh) arrayList4.get(((Number) arrayList5.get(0)).intValue());
                int i13 = yehVar.e;
                int i14 = yehVar.f;
                Iterator it2 = arrayList5.iterator();
                int i15 = i14;
                int i16 = i13;
                double d72 = d71;
                double d73 = d69;
                double d74 = d70;
                while (it2.hasNext()) {
                    yeh yehVar2 = (yeh) arrayList4.get(((Number) it2.next()).intValue());
                    double d75 = yehVar2.a;
                    it2 = it2;
                    double d76 = yehVar2.b;
                    double d77 = yehVar2.c;
                    double d78 = yehVar2.d - d76;
                    double d79 = d78 * d68;
                    double d80 = d77 - d75;
                    double d81 = (d80 * d80) + (d79 * d79);
                    if (d81 <= d23) {
                        pair = new Pair(Double.valueOf(d75), Double.valueOf(d76));
                    } else {
                        double dMax4 = Math.max(d23, Math.min(d27, (((d64 - d75) * d80) + (((d67 - d76) * d68) * d79)) / d81));
                        pair = new Pair(Double.valueOf((d80 * dMax4) + d75), Double.valueOf((dMax4 * d78) + d76));
                    }
                    double dDoubleValue5 = ((Number) pair.b).doubleValue();
                    double dDoubleValue6 = ((Number) pair.c).doubleValue();
                    double d82 = (dDoubleValue6 - d67) * d68;
                    double d83 = dDoubleValue5 - d64;
                    double d84 = (d83 * d83) + (d82 * d82);
                    if (d84 < d72) {
                        int i17 = yehVar2.e;
                        i15 = yehVar2.f;
                        i16 = i17;
                        d72 = d84;
                        d73 = dDoubleValue5;
                        d74 = dDoubleValue6;
                    }
                    d23 = 0.0d;
                    d27 = 1.0d;
                }
                gd20Var4 = gd20Var2;
                bvmVar = new bvm(d73, d74, d72, i16, i15);
            }
            if (Math.sqrt(bvmVar.c) * 111320.0d <= 10.0d && (i4 = bvmVar.d) >= 0 && i4 < arrayList.size() && (i5 = bvmVar.e) >= 0 && i5 < arrayList.size()) {
                gd20 gd20Var6 = (gd20) arrayList.get(i4);
                gd20 gd20Var7 = (gd20) arrayList.get(i5);
                gd20Var7.getClass();
                gd20Var6.getClass();
                double d85 = gd20Var7.a - gd20Var6.a;
                double d86 = gd20Var7.b - gd20Var6.b;
                double d87 = (d86 * d86) + (d85 * d85);
                if (d87 > 1.0E-20d) {
                    double dSqrt2 = Math.sqrt(d87);
                    double d88 = d85 / dSqrt2;
                    double d89 = -(d86 / dSqrt2);
                    gd20 gd20VarE5 = zh1Var2.e(bvmVar.a, bvmVar.b);
                    double d90 = gd20VarE5.a;
                    jd20 jd20Var7 = this.c;
                    double d91 = ((gd20VarE5.b - jd20Var7.b) * d88) + (d89 * (d90 - jd20Var7.a));
                    double dAbs = Math.abs(d91) * 111320.0d;
                    double dMax5 = Math.max(2.0d, 0.001d);
                    double dMax6 = Math.max(1.0d, dAbs / (Math.max(4.0d, 0.0d) * dMax5));
                    double d92 = 0.5d * d20;
                    gd20 gd20VarE6 = zh1Var2.e(d8, d9);
                    double d93 = gd20VarE6.a;
                    jd20 jd20Var8 = this.c;
                    double d94 = d93 - jd20Var8.a;
                    double d95 = gd20VarE6.b - jd20Var8.b;
                    double dMax7 = (Math.max(dMax5 * dMax6, d92) * (Math.sqrt((d95 * d95) + (d94 * d94)) * 111320.0d <= 5.0d ? 1.0d : 3.0d)) / 111320.0d;
                    jd20 jd20VarE5 = this.d.a(0).f(d89).e(this.d.a(1).f(d88));
                    double dC9 = (jd20VarE5.c(1) * d88) + (jd20VarE5.c(0) * d89) + (dMax7 * dMax7);
                    if (dC9 > d4) {
                        jd20 jd20VarB3 = jd20VarE5.b(dC9);
                        this.c = this.c.e(jd20VarB3.f(d91));
                        xkk xkkVarB5 = this.d.b();
                        int i18 = 0;
                        while (i18 < 4) {
                            jd20 jd20VarA4 = this.d.a(i18);
                            xkkVarB5.e(i18, xkkVarB5.a(i18).d(jd20VarB3.f((jd20VarA4.b * d88) + (jd20VarA4.a * d89))));
                            i18++;
                            d9 = d9;
                        }
                        d10 = d9;
                        i(xkkVarB5);
                        this.d = xkkVarB5;
                    }
                }
            }
            if (this.i) {
                jd20 jd20Var9 = this.c;
                d15 = -jd20Var9.c;
                d16 = -jd20Var9.d;
                dC = this.d.c(2, 2) + d7;
                dC2 = this.d.c(3, 3) + d7;
                dC3 = this.d.c(3, 2);
                d17 = (dC * dC2) - (dC3 * dC3);
                if (d17 > d4) {
                    double d96 = 1.0d / d17;
                    double d97 = dC2 * d96;
                    double d98 = dC * d96;
                    double d99 = (-dC3) * d96;
                    jd20VarE = this.d.a(2).f(d97).e(this.d.a(3).f(d99));
                    jd20VarE2 = this.d.a(2).f(d99).e(this.d.a(3).f(d98));
                    this.c = this.c.e(jd20VarE.f(d15).e(jd20VarE2.f(d16)));
                    xkkVarB = this.d.b();
                    for (i3 = 0; i3 < 4; i3++) {
                        jd20 jd20VarA5 = this.d.a(i3);
                        xkkVarB.e(i3, xkkVarB.a(i3).d(jd20VarE.f(jd20VarA5.c).e(jd20VarE2.f(jd20VarA5.d))));
                    }
                    i(xkkVarB);
                    this.d = xkkVarB;
                }
            }
            double d100 = d5;
            this.f = d100;
            this.g = d100;
            zh1 zh1Var7 = this.b;
            this.k = zh1Var7 != null ? zh1Var7.e(d8, d10) : null;
            d11 = l8jVar.c;
            zh1Var = this.b;
            if (zh1Var == null) {
                l8jVar2 = new l8j(0.0d, 0.0d, d11);
            } else {
                jd20 jd20Var10 = this.c;
                d12 = jd20Var10.a;
                double d101 = jd20Var10.b;
                d13 = zh1Var.b;
                if (d13 == 0.0d) {
                    d14 = 0.0d;
                } else {
                    d14 = d12 / d13;
                }
                l8jVar2 = new l8j(d101, d14, d11);
            }
            return new n6e(d7eVar, l8jVar2, d7eVar.b, gd20Var4);
        }
        l8jVar = l8jVar3;
        gd20Var4 = gd20Var2;
        d10 = d9;
        if (this.i) {
            jd20 jd20Var11 = this.c;
            d15 = -jd20Var11.c;
            d16 = -jd20Var11.d;
            dC = this.d.c(2, 2) + d7;
            dC2 = this.d.c(3, 3) + d7;
            dC3 = this.d.c(3, 2);
            d17 = (dC * dC2) - (dC3 * dC3);
            if (d17 > d4) {
                double d910 = 1.0d / d17;
                double d911 = dC2 * d910;
                double d912 = dC * d910;
                double d913 = (-dC3) * d910;
                jd20VarE = this.d.a(2).f(d911).e(this.d.a(3).f(d913));
                jd20VarE2 = this.d.a(2).f(d913).e(this.d.a(3).f(d912));
                this.c = this.c.e(jd20VarE.f(d15).e(jd20VarE2.f(d16)));
                xkkVarB = this.d.b();
                while (i3 < 4) {
                    jd20 jd20VarA6 = this.d.a(i3);
                    xkkVarB.e(i3, xkkVarB.a(i3).d(jd20VarE.f(jd20VarA6.c).e(jd20VarE2.f(jd20VarA6.d))));
                }
                i(xkkVarB);
                this.d = xkkVarB;
            }
        }
        double d102 = d5;
        this.f = d102;
        this.g = d102;
        zh1 zh1Var8 = this.b;
        this.k = zh1Var8 != null ? zh1Var8.e(d8, d10) : null;
        d11 = l8jVar.c;
        zh1Var = this.b;
        if (zh1Var == null) {
            l8jVar2 = new l8j(0.0d, 0.0d, d11);
        } else {
            jd20 jd20Var12 = this.c;
            d12 = jd20Var12.a;
            double d103 = jd20Var12.b;
            d13 = zh1Var.b;
            if (d13 == 0.0d) {
                d14 = 0.0d;
            } else {
                d14 = d12 / d13;
            }
            l8jVar2 = new l8j(d103, d14, d11);
        }
        return new n6e(d7eVar, l8jVar2, d7eVar.b, gd20Var4);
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
        return this.o;
    }

    @Override // defpackage.z6g
    public final boolean h() {
        return this.e;
    }
}

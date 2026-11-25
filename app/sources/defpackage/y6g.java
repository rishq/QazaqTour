package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y6g implements e7e {
    public final ArrayList a;
    public double[] b;
    public final double c;
    public zh1 d;
    public final ArrayList e = new ArrayList();
    public final int f;

    public y6g(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new f7x(10));
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(new hq((gq) it.next()));
        }
        arrayList2.addAll(arrayList3);
        this.a = arrayList2;
        double size = 1.0d / ((double) arrayList2.size());
        int size2 = arrayList2.size();
        double[] dArr = new double[size2];
        for (int i = 0; i < size2; i++) {
            dArr[i] = size;
        }
        this.b = dArr;
        this.c = Math.max(0.0d, Math.min(1.0d, 0.5d));
        this.f = Math.max(2, 15);
    }

    @Override // defpackage.e7e
    public final void c(dgn dgnVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((z6g) it.next()).c(dgnVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0066  */
    /* JADX WARN: Code duplicated, block: B:21:0x0070  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079  */
    /* JADX WARN: Code duplicated, block: B:257:0x017d A[EDGE_INSN: B:257:0x017d->B:59:0x017d BREAK  A[LOOP:27: B:56:0x0148->B:58:0x014d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa A[LOOP:22: B:32:0x00a4->B:34:0x00aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00cb A[LOOP:23: B:36:0x00c5->B:38:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x00de  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:51:0x0122  */
    /* JADX WARN: Code duplicated, block: B:53:0x0126  */
    /* JADX WARN: Code duplicated, block: B:54:0x0129  */
    /* JADX WARN: Code duplicated, block: B:58:0x014d A[LOOP:27: B:56:0x0148->B:58:0x014d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0191 A[LOOP:28: B:60:0x018f->B:61:0x0191, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x019f A[LOOP:29: B:63:0x019d->B:64:0x019f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x0200  */
    @Override // defpackage.e7e
    public final w6e e(d7e d7eVar) {
        gd20 gd20Var;
        int size;
        double d;
        double d2;
        double d3;
        double[] dArr;
        int i;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        Iterator it2;
        int i2;
        int i3;
        double[] dArr2;
        int i4;
        double d4;
        jd20 jd20VarE;
        int i5;
        int i6;
        xkk xkkVar;
        int i7;
        int i8;
        double d5;
        double d6;
        jd20 jd20VarD;
        double[] dArr3;
        int i9;
        double[] dArr4;
        double[] dArr5;
        double[] dArr6;
        int i10;
        int i11;
        double d7;
        int i12;
        double d8;
        double d9;
        double d10;
        double d11;
        ArrayList arrayList3;
        ArrayList arrayList4;
        double[] dArr7;
        int i13;
        Double dValueOf;
        double[] dArr8;
        double dMax;
        l8j l8jVar = d7eVar.a;
        ArrayList arrayList5 = this.a;
        int i14 = 0;
        if (((z6g) arrayList5.get(0)).h()) {
            jd20 jd20VarD2 = ((z6g) arrayList5.get(0)).d();
            gd20Var = new gd20(jd20VarD2.a, jd20VarD2.b);
        } else {
            gd20Var = null;
        }
        if (this.d == null) {
            this.d = new zh1(l8jVar.a);
        }
        if (arrayList5.isEmpty()) {
            size = arrayList5.size();
            d = this.c;
            if (size > 1) {
                d2 = 0.0d;
                d3 = (1.0d - d) / ((double) (size - 1));
            } else {
                d2 = 0.0d;
                d3 = 0.0d;
            }
            dArr = new double[size];
            for (i = 0; i < size; i++) {
                d8 = d2;
                for (i12 = 0; i12 < size; i12++) {
                    if (i12 == i) {
                        d9 = d;
                    } else {
                        d9 = d3;
                    }
                    d8 = (d9 * this.b[i12]) + d8;
                }
                dArr[i] = d8;
            }
            arrayList = new ArrayList(jz4.q(10, arrayList5));
            it = arrayList5.iterator();
            while (it.hasNext()) {
                arrayList.add(((z6g) it.next()).d());
            }
            arrayList2 = new ArrayList(jz4.q(10, arrayList5));
            it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((z6g) it2.next()).b());
            }
            i2 = 0;
            while (i2 < size) {
                if (dArr[i2] > d2) {
                    jd20VarE = jd20.e;
                    i5 = i14;
                    while (i5 < size) {
                        if (i5 == i2) {
                            d7 = d;
                        } else {
                            d7 = d3;
                        }
                        jd20VarE = jd20VarE.e(((jd20) arrayList.get(i5)).f((d7 * this.b[i5]) / dArr[i2]));
                        i5++;
                        i2 = i2;
                    }
                    i6 = i2;
                    xkkVar = new xkk(new double[16]);
                    i7 = 0;
                    while (i7 < size) {
                        i8 = i6;
                        if (i7 == i8) {
                            d5 = d;
                        } else {
                            d5 = d3;
                        }
                        d6 = (d5 * this.b[i7]) / dArr[i8];
                        jd20VarD = ((jd20) arrayList.get(i7)).d(jd20VarE);
                        int i15 = size;
                        double[] dArr9 = dArr;
                        dArr3 = new double[16];
                        i9 = 0;
                        while (true) {
                            dArr4 = dArr3;
                            if (i9 < 4) {
                                break;
                            }
                            double d12 = d;
                            jd20 jd20VarF = jd20VarD.f(jd20VarD.c(i9));
                            int i16 = i9 * 4;
                            dArr4[i16] = jd20VarF.a;
                            dArr4[i16 + 1] = jd20VarF.b;
                            dArr4[i16 + 2] = jd20VarF.c;
                            dArr4[i16 + 3] = jd20VarF.d;
                            i9++;
                            dArr3 = dArr4;
                            d = d12;
                        }
                        double d13 = d;
                        xkk xkkVar2 = (xkk) arrayList2.get(i7);
                        xkkVar2.getClass();
                        dArr5 = xkkVar2.a;
                        dArr6 = new double[16];
                        for (i10 = 0; i10 < 16; i10++) {
                            dArr6[i10] = dArr5[i10] + dArr4[i10];
                        }
                        i11 = 0;
                        while (i11 < 4) {
                            jd20 jd20VarA = xkkVar.a(i11);
                            int i17 = i11 * 4;
                            xkkVar.e(i11, new jd20(jd20VarA.a + (dArr6[i17] * d6), jd20VarA.b + (dArr6[i17 + 1] * d6), jd20VarA.c + (dArr6[i17 + 2] * d6), jd20VarA.d + (dArr6[i17 + 3] * d6)));
                            i11++;
                            i7 = i7;
                        }
                        i7++;
                        i6 = i8;
                        size = i15;
                        dArr = dArr9;
                        d = d13;
                    }
                    i3 = size;
                    dArr2 = dArr;
                    d4 = d;
                    i4 = i6;
                    ((z6g) arrayList5.get(i4)).f(jd20VarE, xkkVar);
                } else {
                    i3 = size;
                    dArr2 = dArr;
                    i4 = i2;
                    d4 = d;
                }
                i2 = i4 + 1;
                size = i3;
                dArr = dArr2;
                d = d4;
                i14 = 0;
            }
        } else {
            Iterator it3 = arrayList5.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    size = arrayList5.size();
                    d = this.c;
                    if (size > 1) {
                        d2 = 0.0d;
                        d3 = (1.0d - d) / ((double) (size - 1));
                    } else {
                        d2 = 0.0d;
                        d3 = 0.0d;
                    }
                    dArr = new double[size];
                    while (i < size) {
                        d8 = d2;
                        while (i12 < size) {
                            if (i12 == i) {
                                d9 = d;
                            } else {
                                d9 = d3;
                            }
                            d8 = (d9 * this.b[i12]) + d8;
                        }
                        dArr[i] = d8;
                    }
                    arrayList = new ArrayList(jz4.q(10, arrayList5));
                    it = arrayList5.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((z6g) it.next()).d());
                    }
                    arrayList2 = new ArrayList(jz4.q(10, arrayList5));
                    it2 = arrayList5.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((z6g) it2.next()).b());
                    }
                    i2 = 0;
                    while (i2 < size) {
                        if (dArr[i2] > d2) {
                            jd20VarE = jd20.e;
                            i5 = i14;
                            while (i5 < size) {
                                if (i5 == i2) {
                                    d7 = d;
                                } else {
                                    d7 = d3;
                                }
                                jd20VarE = jd20VarE.e(((jd20) arrayList.get(i5)).f((d7 * this.b[i5]) / dArr[i2]));
                                i5++;
                                i2 = i2;
                            }
                            i6 = i2;
                            xkkVar = new xkk(new double[16]);
                            i7 = 0;
                            while (i7 < size) {
                                i8 = i6;
                                if (i7 == i8) {
                                    d5 = d;
                                } else {
                                    d5 = d3;
                                }
                                d6 = (d5 * this.b[i7]) / dArr[i8];
                                jd20VarD = ((jd20) arrayList.get(i7)).d(jd20VarE);
                                int i18 = size;
                                double[] dArr10 = dArr;
                                dArr3 = new double[16];
                                i9 = 0;
                                while (true) {
                                    dArr4 = dArr3;
                                    if (i9 < 4) {
                                        break;
                                        break;
                                    }
                                    double d14 = d;
                                    jd20 jd20VarF2 = jd20VarD.f(jd20VarD.c(i9));
                                    int i19 = i9 * 4;
                                    dArr4[i19] = jd20VarF2.a;
                                    dArr4[i19 + 1] = jd20VarF2.b;
                                    dArr4[i19 + 2] = jd20VarF2.c;
                                    dArr4[i19 + 3] = jd20VarF2.d;
                                    i9++;
                                    dArr3 = dArr4;
                                    d = d14;
                                }
                                double d15 = d;
                                xkk xkkVar3 = (xkk) arrayList2.get(i7);
                                xkkVar3.getClass();
                                dArr5 = xkkVar3.a;
                                dArr6 = new double[16];
                                while (i10 < 16) {
                                    dArr6[i10] = dArr5[i10] + dArr4[i10];
                                }
                                i11 = 0;
                                while (i11 < 4) {
                                    jd20 jd20VarA2 = xkkVar.a(i11);
                                    int i110 = i11 * 4;
                                    xkkVar.e(i11, new jd20(jd20VarA2.a + (dArr6[i110] * d6), jd20VarA2.b + (dArr6[i110 + 1] * d6), jd20VarA2.c + (dArr6[i110 + 2] * d6), jd20VarA2.d + (dArr6[i110 + 3] * d6)));
                                    i11++;
                                    i7 = i7;
                                }
                                i7++;
                                i6 = i8;
                                size = i18;
                                dArr = dArr10;
                                d = d15;
                            }
                            i3 = size;
                            dArr2 = dArr;
                            d4 = d;
                            i4 = i6;
                            ((z6g) arrayList5.get(i4)).f(jd20VarE, xkkVar);
                        } else {
                            i3 = size;
                            dArr2 = dArr;
                            i4 = i2;
                            d4 = d;
                        }
                        i2 = i4 + 1;
                        size = i3;
                        dArr = dArr2;
                        d = d4;
                        i14 = 0;
                    }
                } else if (!((z6g) it3.next()).h()) {
                    dArr = null;
                    d2 = 0.0d;
                }
            }
        }
        ArrayList<w6e> arrayList6 = new ArrayList(jz4.q(10, arrayList5));
        Iterator it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((z6g) it4.next()).e(d7eVar));
        }
        if (arrayList6.get(0) instanceof p6e) {
            return (w6e) arrayList6.get(0);
        }
        ArrayList arrayList7 = new ArrayList(arrayList5.size());
        int i20 = 0;
        for (w6e w6eVar : arrayList6) {
            int i21 = i20 + 1;
            if (w6eVar instanceof n6e) {
                arrayList7.add(new Pair(Integer.valueOf(i20), w6eVar));
            }
            i20 = i21;
        }
        if (arrayList7.isEmpty()) {
            return (w6e) arrayList6.get(0);
        }
        int size2 = arrayList5.size();
        double[] dArr11 = new double[size2];
        int i22 = 0;
        while (true) {
            d10 = Double.NEGATIVE_INFINITY;
            if (i22 >= size2) {
                break;
            }
            dArr11[i22] = Double.NEGATIVE_INFINITY;
            i22++;
        }
        Iterator it5 = arrayList7.iterator();
        it5.getClass();
        while (it5.hasNext()) {
            Object next = it5.next();
            next.getClass();
            Object obj = ((Pair) next).b;
            double dA = ((z6g) arrayList5.get(((Number) obj).intValue())).a();
            Number number = (Number) obj;
            double d16 = d10;
            double dG = ((z6g) arrayList5.get(number.intValue())).g();
            if (Math.abs(dA) <= Double.MAX_VALUE && Math.abs(dG) <= Double.MAX_VALUE) {
                dArr11[number.intValue()] = (dA + dG) * (-0.5d);
            }
            d10 = d16;
        }
        double d17 = d10;
        zh1 zh1Var = this.d;
        ArrayList arrayList8 = this.e;
        if (zh1Var != null) {
            gd20 gd20VarE = zh1Var.e(l8jVar.a, l8jVar.b);
            d11 = Double.MAX_VALUE;
            arrayList8.add(new x6g(gd20VarE.a, gd20VarE.b, d7eVar.c));
            int size3 = arrayList8.size() - this.f;
            if (size3 > 0) {
                for (int i23 = 0; i23 < size3; i23++) {
                    arrayList8.remove(0);
                }
            }
        } else {
            d11 = Double.MAX_VALUE;
        }
        if (gd20Var == null || Math.abs(dArr11[0]) > d11) {
            arrayList3 = arrayList5;
            arrayList4 = arrayList7;
            dArr7 = dArr;
        } else {
            double d18 = dArr11[0];
            if (arrayList8.size() < 2) {
                arrayList3 = arrayList5;
                arrayList4 = arrayList7;
                dArr7 = dArr;
                dMax = d2;
            } else {
                Iterator it6 = arrayList8.iterator();
                double d19 = d2;
                double d20 = d19;
                double d21 = d20;
                while (it6.hasNext()) {
                    x6g x6gVar = (x6g) it6.next();
                    Iterator it7 = it6;
                    d19 += x6gVar.a;
                    d20 += x6gVar.b;
                    double dMax2 = Math.max(1.0d, x6gVar.c);
                    d21 = (dMax2 * dMax2) + d21;
                    arrayList5 = arrayList5;
                    it6 = it7;
                    arrayList7 = arrayList7;
                }
                arrayList3 = arrayList5;
                arrayList4 = arrayList7;
                double size4 = arrayList8.size();
                double d22 = (d19 / size4) - gd20Var.a;
                double d23 = (d20 / size4) - gd20Var.b;
                double d24 = (d21 / size4) / 1.23921424E10d;
                double d25 = d24 > d2 ? (((d23 * d23) + (d22 * d22)) * size4) / d24 : d2;
                int size5 = arrayList8.size();
                double d26 = d2;
                double d27 = d26;
                int i24 = 0;
                int i25 = 1;
                while (i25 < size5) {
                    double[] dArr12 = dArr;
                    int i26 = i25 - 1;
                    int i27 = size5;
                    double d28 = ((x6g) arrayList8.get(i25)).a - ((x6g) arrayList8.get(i26)).a;
                    int i28 = i25;
                    double d29 = ((x6g) arrayList8.get(i25)).b - ((x6g) arrayList8.get(i26)).b;
                    double dSqrt = Math.sqrt((d29 * d29) + (d28 * d28));
                    if (dSqrt > 1.0E-30d) {
                        d26 = (d28 / dSqrt) + d26;
                        d27 = (d29 / dSqrt) + d27;
                        i24++;
                    }
                    i25 = i28 + 1;
                    dArr = dArr12;
                    size5 = i27;
                }
                dArr7 = dArr;
                dMax = Math.max(-4.0d, Math.min(4.0d, ((1.0d - (i24 > 0 ? Math.sqrt((d27 * d27) + (d26 * d26)) / ((double) i24) : d2)) * 6.0d) - (0.002d * d25)));
            }
            dArr11[0] = d18 + dMax;
        }
        if (dArr7 != null) {
            int size6 = arrayList3.size();
            double[] dArr13 = new double[size6];
            for (int i29 = 0; i29 < size6; i29++) {
                dArr13[i29] = d17;
            }
            int size7 = arrayList3.size();
            for (int i30 = 0; i30 < size7; i30++) {
                if (Math.abs(dArr11[i30]) <= d11) {
                    double d30 = dArr7[i30];
                    if (d30 > d2) {
                        dArr13[i30] = Math.log(d30) + dArr11[i30];
                    }
                }
            }
            if (size6 == 0) {
                dValueOf = null;
                i13 = 0;
            } else {
                i13 = 0;
                double dMax3 = dArr13[0];
                int i31 = size6 - 1;
                if (1 <= i31) {
                    int i32 = 1;
                    while (true) {
                        dMax3 = Math.max(dMax3, dArr13[i32]);
                        if (i32 == i31) {
                            break;
                        }
                        i32++;
                    }
                }
                dValueOf = Double.valueOf(dMax3);
            }
            double dDoubleValue = dValueOf != null ? dValueOf.doubleValue() : d2;
            if (Math.abs(dDoubleValue) <= d11) {
                dArr8 = new double[size6];
                double d31 = d2;
                for (int i33 = i13; i33 < size6; i33++) {
                    if (Math.abs(dArr13[i33]) <= d11) {
                        double dExp = Math.exp(dArr13[i33] - dDoubleValue);
                        dArr8[i33] = dExp;
                        d31 += dExp;
                    }
                }
                if (d31 <= d2) {
                    double d32 = 1.0d / ((double) size6);
                    dArr8 = new double[size6];
                    for (int i34 = i13; i34 < size6; i34++) {
                        dArr8[i34] = d32;
                    }
                } else {
                    for (int i35 = i13; i35 < size6; i35++) {
                        dArr8[i35] = dArr8[i35] / d31;
                    }
                }
            } else {
                double d33 = 1.0d / ((double) size6);
                dArr8 = new double[size6];
                for (int i36 = i13; i36 < size6; i36++) {
                    dArr8[i36] = d33;
                }
            }
            int length = dArr8.length;
            double[] dArr14 = new double[length];
            for (int i37 = i13; i37 < length; i37++) {
                dArr14[i37] = Math.max(dArr8[i37], 0.001d);
            }
            double d34 = d2;
            for (int i38 = i13; i38 < length; i38++) {
                d34 += dArr14[i38];
            }
            if (d34 > d2) {
                for (int i39 = i13; i39 < length; i39++) {
                    dArr14[i39] = dArr14[i39] / d34;
                }
            }
            this.b = dArr14;
        }
        Iterator it8 = arrayList4.iterator();
        it8.getClass();
        double d35 = d2;
        while (it8.hasNext()) {
            Object next2 = it8.next();
            next2.getClass();
            d35 += this.b[((Number) ((Pair) next2).b).intValue()];
        }
        double size8 = 1.0d / ((double) arrayList4.size());
        Iterator it9 = arrayList4.iterator();
        it9.getClass();
        gd20 gd20Var2 = gd20.c;
        double d36 = d2;
        double d37 = d36;
        double d38 = d37;
        while (it9.hasNext()) {
            Object next3 = it9.next();
            next3.getClass();
            Pair pair = (Pair) next3;
            double d39 = d35 > d2 ? this.b[((Number) pair.b).intValue()] / d35 : size8;
            n6e n6eVar = (n6e) pair.c;
            l8j l8jVar2 = n6eVar.b;
            Iterator it10 = it9;
            d36 += l8jVar2.a * d39;
            d37 += l8jVar2.b * d39;
            d38 = (l8jVar2.c * d39) + d38;
            gd20 gd20Var3 = n6eVar.d;
            gd20Var2 = new gd20(gd20Var2.a + (gd20Var3.a * d39), gd20Var2.b + (gd20Var3.b * d39));
            it9 = it10;
            d35 = d35;
        }
        return new n6e(d7eVar, new l8j(d36, d37, d38), d7eVar.b, gd20Var2);
    }
}

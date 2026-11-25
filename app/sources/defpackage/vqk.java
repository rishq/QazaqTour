package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vqk {
    public final skk a;
    public final Object b;
    public final rgu[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public wqk g;
    public final boolean[] h;
    public final boolean[] i;
    public final f63[] j;
    public final ds8 k;
    public final ork l;
    public vqk m;
    public hbz n;
    public zez o;
    public long p;

    public vqk(f63[] f63VarArr, long j, ds8 ds8Var, mq50 mq50Var, ork orkVar, wqk wqkVar, zez zezVar) {
        this.j = f63VarArr;
        this.p = j;
        this.k = ds8Var;
        this.l = orkVar;
        ark arkVar = wqkVar.a;
        Object obj = arkVar.a;
        this.b = obj;
        this.g = wqkVar;
        this.n = hbz.d;
        this.o = zezVar;
        this.c = new rgu[f63VarArr.length];
        this.h = new boolean[f63VarArr.length];
        this.i = new boolean[f63VarArr.length];
        long j2 = wqkVar.b;
        orkVar.getClass();
        int i = kjq.k;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        ark arkVarA = arkVar.a(pair.second);
        nrk nrkVar = (nrk) ((HashMap) orkVar.g).get(obj2);
        nrkVar.getClass();
        ((HashSet) orkVar.j).add(nrkVar);
        mrk mrkVar = (mrk) ((HashMap) orkVar.h).get(nrkVar);
        if (mrkVar != null) {
            mrkVar.a.d(mrkVar.b);
        }
        nrkVar.c.add(arkVarA);
        skk skkVarA = nrkVar.a.a(arkVarA, mq50Var, j2);
        ((IdentityHashMap) orkVar.f).put(skkVarA, nrkVar);
        orkVar.c();
        this.a = skkVarA;
    }

    public final long a(zez zezVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        f63[] f63VarArr;
        boolean[] zArr3;
        rgu[] rguVarArr;
        x2b[] x2bVarArr = (x2b[]) zezVar.f;
        int i = 0;
        while (true) {
            int i2 = zezVar.c;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !zezVar.w(this.o, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        int i3 = 0;
        while (true) {
            f63VarArr = this.j;
            int length = f63VarArr.length;
            zArr3 = zArr2;
            rguVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (f63VarArr[i3].c == -2) {
                rguVarArr[i3] = null;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = zezVar;
        c();
        long jA = this.a.a(x2bVarArr, zArr3, rguVarArr, zArr, j);
        for (int i4 = 0; i4 < f63VarArr.length; i4++) {
            if (f63VarArr[i4].c == -2 && this.o.x(i4)) {
                rguVarArr[i4] = new gaa();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < rguVarArr.length; i5++) {
            if (rguVarArr[i5] != null) {
                ln1.F(zezVar.x(i5));
                if (f63VarArr[i5].c != -2) {
                    this.f = true;
                }
            } else {
                ln1.F(x2bVarArr[i5] == null);
            }
        }
        return jA;
    }

    public final void b() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            zez zezVar = this.o;
            if (i >= zezVar.c) {
                return;
            }
            boolean zX = zezVar.x(i);
            x2b x2bVar = ((x2b[]) this.o.f)[i];
            if (zX && x2bVar != null) {
                x2bVar.g();
            }
            i++;
        }
    }

    public final void c() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            zez zezVar = this.o;
            if (i >= zezVar.c) {
                return;
            }
            boolean zX = zezVar.x(i);
            x2b x2bVar = ((x2b[]) this.o.f)[i];
            if (zX && x2bVar != null) {
                x2bVar.p();
            }
            i++;
        }
    }

    public final long d() {
        if (!this.e) {
            return this.g.b;
        }
        long jR = this.f ? this.a.r() : Long.MIN_VALUE;
        return jR == Long.MIN_VALUE ? this.g.e : jR;
    }

    public final long e() {
        return this.g.b + this.p;
    }

    public final void f(float f, avy avyVar, boolean z) {
        this.e = true;
        this.n = this.a.o();
        zez zezVarJ = j(f, avyVar, z);
        wqk wqkVar = this.g;
        long jMax = wqkVar.b;
        long j = wqkVar.e;
        if (j != -9223372036854775807L && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jA = a(zezVarJ, jMax, false, new boolean[this.j.length]);
        long j2 = this.p;
        wqk wqkVar2 = this.g;
        this.p = (wqkVar2.b - jA) + j2;
        this.g = wqkVar2.b(jA, wqkVar2.c);
    }

    public final boolean g() {
        if (this.e) {
            return !this.f || this.a.r() == Long.MIN_VALUE;
        }
        return false;
    }

    public final boolean h() {
        if (this.e) {
            return g() || d() - this.g.b >= -9223372036854775807L;
        }
        return false;
    }

    public final void i() {
        b();
        ork orkVar = this.l;
        skk skkVar = this.a;
        try {
            IdentityHashMap identityHashMap = (IdentityHashMap) orkVar.f;
            nrk nrkVar = (nrk) identityHashMap.remove(skkVar);
            nrkVar.getClass();
            nrkVar.a.m(skkVar);
            nrkVar.c.remove(skkVar.b);
            if (!identityHashMap.isEmpty()) {
                orkVar.c();
            }
            orkVar.d(nrkVar);
        } catch (RuntimeException e) {
            sm30.u("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x02fe  */
    /* JADX WARN: Type inference failed for: r12v0, types: [int[], java.io.Serializable] */
    public final zez j(float f, avy avyVar, boolean z) {
        String str;
        String str2;
        cqs cqsVarG;
        cqs cqsVarZ;
        int[] iArr;
        int i;
        int i2;
        int[] iArr2;
        String languageTag;
        CaptioningManager captioningManager;
        Locale locale;
        Pair pairK;
        boolean z2;
        Context context;
        int[] iArr3;
        ds8 ds8Var = this.k;
        f63[] f63VarArr = this.j;
        hbz hbzVar = this.n;
        ds8Var.getClass();
        int i3 = 1;
        int[] iArr4 = new int[f63VarArr.length + 1];
        int length = f63VarArr.length + 1;
        gbz[][] gbzVarArr = new gbz[length][];
        int[][][] iArr5 = new int[f63VarArr.length + 1][][];
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = hbzVar.a;
            gbzVarArr[i4] = new gbz[i5];
            iArr5[i4] = new int[i5][];
        }
        int length2 = f63VarArr.length;
        ?? r12 = new int[length2];
        for (int i6 = 0; i6 < length2; i6++) {
            r12[i6] = f63VarArr[i6].E();
        }
        int i7 = 0;
        while (i7 < hbzVar.a) {
            gbz gbzVarA = hbzVar.a(i7);
            int i8 = gbzVarA.c == 5 ? i3 : 0;
            int length3 = f63VarArr.length;
            int i9 = i3;
            int i10 = 0;
            int i11 = 0;
            while (i10 < f63VarArr.length) {
                f63 f63Var = f63VarArr[i10];
                hbz hbzVar2 = hbzVar;
                int[] iArr6 = iArr4;
                int i12 = i3;
                int iMax = 0;
                for (int i13 = 0; i13 < gbzVarA.a; i13++) {
                    iMax = Math.max(iMax, f63Var.D(gbzVarA.d[i13]) & 7);
                }
                int i14 = iArr6[i10] == 0 ? i12 : 0;
                if (iMax > i11 || (iMax == i11 && i8 != 0 && i9 == 0 && i14 != 0)) {
                    i11 = iMax;
                    i9 = i14;
                    length3 = i10;
                }
                i10++;
                hbzVar = hbzVar2;
                iArr4 = iArr6;
                i3 = i12;
            }
            hbz hbzVar3 = hbzVar;
            int[] iArr7 = iArr4;
            int i15 = i3;
            if (length3 == f63VarArr.length) {
                iArr3 = new int[gbzVarA.a];
            } else {
                f63 f63Var2 = f63VarArr[length3];
                int[] iArr8 = new int[gbzVarA.a];
                for (int i16 = 0; i16 < gbzVarA.a; i16++) {
                    iArr8[i16] = f63Var2.D(gbzVarA.d[i16]);
                }
                iArr3 = iArr8;
            }
            int i17 = iArr7[length3];
            gbzVarArr[length3][i17] = gbzVarA;
            iArr5[length3][i17] = iArr3;
            iArr7[length3] = i17 + 1;
            i7++;
            hbzVar = hbzVar3;
            iArr4 = iArr7;
            i3 = i15;
        }
        int[] iArr9 = iArr4;
        int i18 = i3;
        hbz[] hbzVarArr = new hbz[f63VarArr.length];
        String[] strArr = new String[f63VarArr.length];
        int[] iArr10 = new int[f63VarArr.length];
        for (int i19 = 0; i19 < f63VarArr.length; i19++) {
            int i20 = iArr9[i19];
            hbzVarArr[i19] = new hbz((gbz[]) va20.S(i20, gbzVarArr[i19]));
            iArr5[i19] = (int[][]) va20.S(i20, iArr5[i19]);
            strArr[i19] = f63VarArr[i19].k();
            iArr10[i19] = f63VarArr[i19].c;
        }
        int[] iArr11 = iArr10;
        ojk ojkVar = new ojk(iArr11, hbzVarArr, r12, iArr5, new hbz((gbz[]) va20.S(iArr9[f63VarArr.length], gbzVarArr[f63VarArr.length])));
        ds8Var.g = Thread.currentThread();
        Boolean boolValueOf = ds8Var.j;
        if (boolValueOf == null && (context = ds8Var.c) != null) {
            boolValueOf = Boolean.valueOf(va20.P(context));
            ds8Var.j = boolValueOf;
        }
        if (ds8Var.f.B && Build.VERSION.SDK_INT >= 32 && ds8Var.h == null) {
            ds8Var.h = new fww(ds8Var.c, new ig5(ds8Var, (byte) 15), boolValueOf);
        }
        int i21 = ojkVar.a;
        w2b[] w2bVarArr = new w2b[i21];
        ds8.c(ojkVar, ds8Var.f, w2bVarArr);
        ds8.a(ojkVar, ds8Var.f, w2bVarArr);
        ds8.b(ojkVar, ds8Var.f, w2bVarArr);
        yr8 yr8Var = ds8Var.f;
        Context context2 = ds8Var.c;
        int i22 = ojkVar.a;
        Pair pairE = ds8.e(w2bVarArr, i18);
        if (pairE == null) {
            int i23 = 0;
            while (true) {
                if (i23 >= i22) {
                    z2 = false;
                    break;
                }
                if (2 == iArr11[i23] && hbzVarArr[i23].a > 0) {
                    z2 = true;
                    break;
                }
                i23++;
            }
            pairE = ds8.k(1, ojkVar, iArr5, new tr8(ds8Var, yr8Var, z2, (int[]) r12), new p((byte) 11));
            if (pairE != null) {
                w2bVarArr[((Integer) pairE.second).intValue()] = (w2b) pairE.first;
            }
        }
        if (pairE == null) {
            str = null;
        } else {
            w2b w2bVar = (w2b) pairE.first;
            str = w2bVar.a.d[w2bVar.b[0]].d;
        }
        Pair pairE2 = ds8.e(w2bVarArr, 2);
        Pair pairE3 = ds8.e(w2bVarArr, 4);
        if (pairE2 == null && pairE3 == null) {
            yr8Var.q.getClass();
            str2 = str;
            Pair pairK2 = ds8.k(2, ojkVar, iArr5, new s82((Object) yr8Var, str, (Serializable) r12, (Object) ((!yr8Var.g || context2 == null) ? null : va20.w(context2)), (byte) 1), new p((byte) 10));
            if (pairK2 == null) {
                yr8Var.q.getClass();
                pairK = ds8.k(4, ojkVar, iArr5, new au6(yr8Var, (byte) 8), new p((byte) 9));
            } else {
                pairK = null;
            }
            if (pairK != null) {
                w2bVarArr[((Integer) pairK.second).intValue()] = (w2b) pairK.first;
            } else if (pairK2 != null) {
                w2bVarArr[((Integer) pairK2.second).intValue()] = (w2b) pairK2.first;
            }
        } else {
            str2 = str;
        }
        if (ds8.e(w2bVarArr, 3) == null) {
            yr8Var.q.getClass();
            if (!yr8Var.t || context2 == null || (captioningManager = (CaptioningManager) context2.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                languageTag = null;
            } else {
                String str3 = va20.a;
                languageTag = locale.toLanguageTag();
            }
            Pair pairK3 = ds8.k(3, ojkVar, iArr5, new v90(yr8Var, str2, languageTag, (byte) 7), new p((byte) 12));
            if (pairK3 != null) {
                w2bVarArr[((Integer) pairK3.second).intValue()] = (w2b) pairK3.first;
            }
        }
        yr8Var.q.getClass();
        int i24 = cgg.d;
        zfg zfgVar = new zfg(4);
        int iB = f63.b(0, 0, 0, 0);
        int i25 = 0;
        while (i25 < i21) {
            w2b w2bVar2 = w2bVarArr[i25];
            if (w2bVar2 != null) {
                gbz gbzVar = w2bVar2.a;
                if (yr8Var.F.get(i25)) {
                    i2 = i25;
                } else {
                    i2 = i25;
                    if (!yr8Var.w.contains(Integer.valueOf(gbzVar.c))) {
                        zfgVar.g(gbzVar.b);
                        int i26 = 0;
                        while (true) {
                            int[] iArr12 = w2bVar2.b;
                            iArr2 = iArr11;
                            if (i26 < iArr12.length) {
                                String str4 = gbzVar.d[iArr12[i26]].n;
                                if (str4 != null) {
                                    zfgVar.g(str4);
                                }
                                i26++;
                                iArr11 = iArr2;
                            }
                        }
                    }
                }
                iArr2 = iArr11;
            } else {
                i2 = i25;
                iArr2 = iArr11;
            }
            i25 = i2 + 1;
            iArr11 = iArr2;
        }
        int[] iArr13 = iArr11;
        cgg cggVarI = zfgVar.i();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i27 = 0;
        while (i27 < i22) {
            if (iArr13[i27] != 5) {
                i = i27;
            } else {
                hbz hbzVar4 = hbzVarArr[i27];
                i = i27;
                int i28 = 0;
                while (i28 < hbzVar4.a) {
                    gbz gbzVarA2 = hbzVar4.a(i28);
                    arrayList.add(gbzVarA2);
                    hbz[] hbzVarArr2 = hbzVarArr;
                    int[] iArr14 = (int[]) iArr5[i][i28].clone();
                    hbz hbzVar5 = hbzVar4;
                    int[][][] iArr15 = iArr5;
                    for (int i29 = 0; i29 < iArr14.length; i29++) {
                        String str5 = gbzVarA2.d[i29].n;
                        if (str5 != null && !cggVarI.contains(str5)) {
                            iArr14[i29] = iB;
                        }
                    }
                    arrayList2.add(iArr14);
                    i28++;
                    hbzVar4 = hbzVar5;
                    hbzVarArr = hbzVarArr2;
                    iArr5 = iArr15;
                }
            }
            i27 = i + 1;
            hbzVarArr = hbzVarArr;
            iArr5 = iArr5;
        }
        hbz[] hbzVarArr3 = hbzVarArr;
        int[][][] iArr16 = iArr5;
        int size = arrayList.size();
        gbz[] gbzVarArr2 = new gbz[size];
        ln1.F(arrayList.size() == size);
        arrayList.toArray(gbzVarArr2);
        hbz hbzVar6 = new hbz(gbzVarArr2);
        int size2 = arrayList2.size();
        int[][] iArr17 = new int[size2][];
        ln1.F(arrayList2.size() == size2);
        arrayList2.toArray(iArr17);
        for (int i30 = 0; i30 < i22; i30++) {
            if (iArr13[i30] == 5) {
                w2b w2bVarJ = ds8.j(hbzVar6, iArr17, yr8Var);
                w2bVarArr[i30] = w2bVarJ;
                if (w2bVarJ == null) {
                    break;
                }
                Arrays.fill(iArr17[hbzVar6.b(w2bVarJ.a)], iB);
            }
        }
        for (int i31 = 0; i31 < i22; i31++) {
            int i32 = iArr13[i31];
            if (i32 != 2 && i32 != 1) {
                if (i32 != 3 && i32 != 4) {
                    if (i32 != 5 && w2bVarArr[i31] == null) {
                        w2bVarArr[i31] = ds8.j(hbzVarArr3[i31], iArr16[i31], yr8Var);
                    }
                }
            }
        }
        ds8.c(ojkVar, ds8Var.f, w2bVarArr);
        ds8.a(ojkVar, ds8Var.f, w2bVarArr);
        ds8.b(ojkVar, ds8Var.f, w2bVarArr);
        e0t e0tVar = ds8Var.d;
        nl8 nl8Var = ds8Var.b;
        nl8Var.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (w2b w2bVar3 : w2bVarArr) {
            if (w2bVar3 == null || w2bVar3.b.length <= 1) {
                arrayList3.add(null);
            } else {
                nfg nfgVarS = sfg.s();
                nfgVarS.b(new ls(0L, 0L));
                arrayList3.add(nfgVarS);
            }
        }
        int length4 = w2bVarArr.length;
        long[][] jArr = new long[length4][];
        for (int i33 = 0; i33 < w2bVarArr.length; i33++) {
            w2b w2bVar4 = w2bVarArr[i33];
            if (w2bVar4 == null) {
                jArr[i33] = new long[0];
            } else {
                int[] iArr18 = w2bVar4.b;
                jArr[i33] = new long[iArr18.length];
                for (int i34 = 0; i34 < iArr18.length; i34++) {
                    long j = w2bVar4.a.d[iArr18[i34]].k;
                    long[] jArr2 = jArr[i33];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i34] = j;
                }
                Arrays.sort(jArr[i33]);
            }
        }
        int[] iArr19 = new int[length4];
        long[] jArr3 = new long[length4];
        for (int i35 = 0; i35 < length4; i35++) {
            long[] jArr4 = jArr[i35];
            jArr3[i35] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        ms.v(arrayList3, jArr3);
        szr.m(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(jml.b);
        vfl vflVar = new vfl();
        szr.m(2, "expectedValuesPerKey");
        wfl wflVar = new wfl(treeMap);
        wflVar.g = vflVar;
        int i36 = 0;
        loop19: while (true) {
            if (i36 >= length4) {
                int[] iArr20 = iArr19;
                long[][] jArr5 = jArr;
                Collection t4Var = wflVar.c;
                if (t4Var == null) {
                    t4Var = new t4(wflVar, (byte) 0);
                    wflVar.c = t4Var;
                }
                sfg sfgVarU = sfg.u(t4Var);
                for (int i37 = 0; i37 < sfgVarU.size(); i37++) {
                    int iIntValue = ((Integer) sfgVarU.get(i37)).intValue();
                    int i38 = iArr20[iIntValue] + 1;
                    iArr20[iIntValue] = i38;
                    jArr3[iIntValue] = jArr5[iIntValue][i38];
                    ms.v(arrayList3, jArr3);
                }
                for (int i39 = 0; i39 < w2bVarArr.length; i39++) {
                    if (arrayList3.get(i39) != null) {
                        jArr3[i39] = jArr3[i39] * 2;
                    }
                }
                ms.v(arrayList3, jArr3);
                nfg nfgVarS2 = sfg.s();
                for (int i40 = 0; i40 < arrayList3.size(); i40++) {
                    nfg nfgVar = (nfg) arrayList3.get(i40);
                    nfgVarS2.b(nfgVar == null ? cqs.f : nfgVar.g());
                }
                cqsVarG = nfgVarS2.g();
                break;
            }
            long[] jArr6 = jArr[i36];
            if (jArr6.length <= 1) {
                iArr = iArr19;
            } else {
                int length5 = jArr6.length;
                double[] dArr = new double[length5];
                int i41 = 0;
                while (true) {
                    long[] jArr7 = jArr[i36];
                    iArr = iArr19;
                    double dLog = 0.0d;
                    if (i41 >= jArr7.length) {
                        break;
                    }
                    long j2 = jArr7[i41];
                    if (j2 != -1) {
                        dLog = Math.log(j2);
                    }
                    dArr[i41] = dLog;
                    i41++;
                    iArr19 = iArr;
                }
                int i42 = length5 - 1;
                double d = dArr[i42] - dArr[0];
                int i43 = 0;
                while (i43 < i42) {
                    double d2 = dArr[i43];
                    i43++;
                    double d3 = d;
                    Double dValueOf = Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i43]) * 0.5d) - dArr[0]) / d);
                    Integer numValueOf = Integer.valueOf(i36);
                    long[][] jArr8 = jArr;
                    Collection collection = (Collection) wflVar.e.get(dValueOf);
                    if (collection == null) {
                        Collection collectionE = wflVar.e();
                        if (!collectionE.add(numValueOf)) {
                            k530.h("New Collection violated the Collection spec");
                            cqsVarG = null;
                            break loop19;
                        }
                        wflVar.f++;
                        wflVar.e.put(dValueOf, collectionE);
                    } else if (collection.add(numValueOf)) {
                        wflVar.f++;
                    }
                    jArr = jArr8;
                    d = d3;
                }
            }
            i36++;
            length4 = length4;
            iArr19 = iArr;
            jArr = jArr;
        }
        x2b[] x2bVarArr = new x2b[w2bVarArr.length];
        for (int i44 = 0; i44 < w2bVarArr.length; i44++) {
            w2b w2bVar5 = w2bVarArr[i44];
            if (w2bVar5 != null) {
                int[] iArr21 = w2bVar5.b;
                if (iArr21.length != 0) {
                    int length6 = iArr21.length;
                    gbz gbzVar2 = w2bVar5.a;
                    x2bVarArr[i44] = length6 == 1 ? new n5d(0, gbzVar2, new int[]{iArr21[0]}) : new ms(gbzVar2, iArr21, nl8Var, (sfg) cqsVarG.get(i44));
                }
            }
        }
        x1t[] x1tVarArr = new x1t[i21];
        for (int i45 = 0; i45 < i21; i45++) {
            x1tVarArr[i45] = (ds8Var.f.F.get(i45) || ds8Var.f.w.contains(Integer.valueOf(ojkVar.b[i45])) || (ojkVar.b[i45] != -2 && x2bVarArr[i45] == null)) ? null : x1t.c;
        }
        ds8Var.f.getClass();
        ds8Var.f.q.getClass();
        Pair pairCreate = Pair.create(x1tVarArr, x2bVarArr);
        x2b[] x2bVarArr2 = (x2b[]) pairCreate.second;
        int length7 = x2bVarArr2.length;
        List[] listArr = new List[length7];
        for (int i46 = 0; i46 < x2bVarArr2.length; i46++) {
            x2b x2bVar = x2bVarArr2[i46];
            if (x2bVar != null) {
                cqsVarZ = sfg.z(x2bVar);
            } else {
                ofg ofgVar = sfg.c;
                cqsVarZ = cqs.f;
            }
            listArr[i46] = cqsVarZ;
        }
        nfg nfgVar2 = new nfg(4);
        int i47 = 0;
        while (true) {
            int i48 = ojkVar.a;
            hbz[] hbzVarArr4 = ojkVar.c;
            if (i47 >= i48) {
                break;
            }
            hbz hbzVar7 = hbzVarArr4[i47];
            int i49 = 0;
            while (i49 < hbzVar7.a) {
                gbz gbzVarA3 = hbzVar7.a(i49);
                int i50 = hbzVarArr4[i47].a(i49).a;
                int[] iArr22 = new int[i50];
                int i51 = 0;
                int i52 = 0;
                while (i51 < i50) {
                    List[] listArr2 = listArr;
                    if ((ojkVar.e[i47][i49][i51] & 7) == 4) {
                        iArr22[i52] = i51;
                        i52++;
                    }
                    i51++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] iArrCopyOf = Arrays.copyOf(iArr22, i52);
                hbz hbzVar8 = hbzVar7;
                int iMin = 16;
                String str6 = null;
                int i53 = 0;
                boolean z3 = false;
                int i54 = 0;
                while (i53 < iArrCopyOf.length) {
                    int[] iArr23 = iArrCopyOf;
                    String str7 = hbzVarArr4[i47].a(i49).d[iArrCopyOf[i53]].p;
                    int i55 = i54 + 1;
                    if (i54 == 0) {
                        str6 = str7;
                    } else {
                        z3 = (!Objects.equals(str6, str7)) | z3;
                    }
                    iMin = Math.min(iMin, ojkVar.e[i47][i49][i53] & 24);
                    i53++;
                    i54 = i55;
                    iArrCopyOf = iArr23;
                }
                if (z3) {
                    iMin = Math.min(iMin, ojkVar.d[i47]);
                }
                boolean z4 = iMin != 0;
                int i56 = gbzVarA3.a;
                int[] iArr24 = new int[i56];
                boolean[] zArr = new boolean[i56];
                for (int i57 = 0; i57 < gbzVarA3.a; i57++) {
                    iArr24[i57] = ojkVar.e[i47][i49][i57] & 7;
                    int i58 = 0;
                    boolean z5 = false;
                    while (i58 < length7) {
                        List list = listArr3[i58];
                        int i59 = length7;
                        int i60 = i47;
                        int i61 = 0;
                        while (i61 < list.size()) {
                            x2b x2bVar2 = (x2b) list.get(i61);
                            int i62 = i61;
                            if (x2bVar2.n().equals(gbzVarA3) && x2bVar2.l(i57) != -1) {
                                z5 = true;
                                break;
                            }
                            i61 = i62 + 1;
                        }
                        i58++;
                        length7 = i59;
                        i47 = i60;
                    }
                    zArr[i57] = z5;
                }
                nfgVar2.b(new kfz(gbzVarA3, z4, iArr24, zArr));
                i49++;
                listArr = listArr3;
                hbzVar7 = hbzVar8;
                length7 = length7;
            }
            i47++;
        }
        hbz hbzVar9 = ojkVar.f;
        for (int i63 = 0; i63 < hbzVar9.a; i63++) {
            gbz gbzVarA4 = hbzVar9.a(i63);
            int[] iArr25 = new int[gbzVarA4.a];
            Arrays.fill(iArr25, 0);
            nfgVar2.b(new kfz(gbzVarA4, false, iArr25, new boolean[gbzVarA4.a]));
        }
        zez zezVar = new zez((x1t[]) pairCreate.first, (x2b[]) pairCreate.second, new lfz(nfgVar2.g()), ojkVar);
        for (int i64 = 0; i64 < zezVar.c; i64++) {
            boolean zX = zezVar.x(i64);
            x2b[] x2bVarArr3 = (x2b[]) zezVar.f;
            if (zX) {
                ln1.F(x2bVarArr3[i64] != null || this.j[i64].c == -2);
            } else {
                ln1.F(x2bVarArr3[i64] == null);
            }
        }
        for (x2b x2bVar3 : (x2b[]) zezVar.f) {
            if (x2bVar3 != null) {
                x2bVar3.i(f);
                x2bVar3.o(z);
            }
        }
        return zezVar;
    }
}

package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.a;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gvf {
    public final in8 a;
    public final d98 b;
    public final d98 c;
    public final qvy d;
    public final ewf[] e;
    public final a[] f;
    public final mn8 g;
    public final ivf h;
    public final gbz i;
    public final List j;
    public final tiq l;
    public boolean m;
    public BehindLiveWindowException o;
    public Uri p;
    public Uri q;
    public boolean r;
    public x2b s;
    public final z340 k = new z340((byte) 26);
    public byte[] n = va20.b;
    public long t = -9223372036854775807L;

    public gvf(in8 in8Var, mn8 mn8Var, ewf[] ewfVarArr, a[] aVarArr, kx50 kx50Var, nl8 nl8Var, qvy qvyVar, List list, tiq tiqVar) {
        this.a = in8Var;
        this.g = mn8Var;
        this.h = mn8Var.n;
        this.e = ewfVarArr;
        this.f = aVarArr;
        this.d = qvyVar;
        this.j = list;
        this.l = tiqVar;
        a98 a98Var = (a98) kx50Var.c;
        d98 d98VarA = a98Var.a();
        this.b = d98VarA;
        if (nl8Var != null) {
            d98VarA.n(nl8Var);
        }
        this.c = a98Var.a();
        this.i = new gbz("", aVarArr);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (int i2 = 0; i2 < ewfVarArr.length; i2++) {
            if ((aVarArr[i2].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        gbz gbzVar = this.i;
        int[] iArrW = j62.W(arrayList);
        evf evfVar = new evf(0, gbzVar, iArrW);
        a aVar = gbzVar.d[iArrW[0]];
        while (i < evfVar.b) {
            if (evfVar.d[i] == aVar) {
                evfVar.h = i;
                this.s = evfVar;
            }
            i++;
        }
        i = -1;
        evfVar.h = i;
        this.s = evfVar;
    }

    public static fvf f(uvf uvfVar, long j, int i) {
        long j2 = uvfVar.k;
        sfg sfgVar = uvfVar.s;
        int i2 = (int) (j - j2);
        sfg sfgVar2 = uvfVar.r;
        if (i2 == sfgVar2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < sfgVar.size()) {
                return new fvf((svf) sfgVar.get(i), j, i);
            }
            return null;
        }
        rvf rvfVar = (rvf) sfgVar2.get(i2);
        if (i == -1) {
            return new fvf(rvfVar, j, -1);
        }
        if (i < rvfVar.n.size()) {
            return new fvf((svf) rvfVar.n.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < sfgVar2.size()) {
            return new fvf((svf) sfgVar2.get(i3), j + 1, -1);
        }
        if (sfgVar.isEmpty()) {
            return null;
        }
        return new fvf((svf) sfgVar.get(0), j + 1, 0);
    }

    public final vzi a(Uri uri) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        mn8 mn8Var = this.g;
        ln8 ln8Var = (ln8) mn8Var.e.get(uri);
        ewf ewfVar = ln8Var != null ? ln8Var.a : null;
        ewfVar.getClass();
        HashMap map = ewfVar.b;
        int size = map.size();
        oc10 it = cgg.t(map.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (mn8Var.h((Uri) it.next(), jElapsedRealtime)) {
                i++;
            }
        }
        int length = this.s.length();
        ivf ivfVar = this.h;
        if (ivfVar != null && ivfVar.c) {
            z = true;
        }
        boolean z2 = z;
        return new vzi(size, i, length, d(jElapsedRealtime, z2), z2);
    }

    public final dpk[] b(jvf jvfVar, long j) {
        List listUnmodifiableList;
        gvf gvfVar = this;
        jvf jvfVar2 = jvfVar;
        int iA = jvfVar2 == null ? -1 : gvfVar.i.a(jvfVar2.d);
        int length = gvfVar.s.length();
        dpk[] dpkVarArr = new dpk[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int iF = gvfVar.s.f(i);
            Uri uriB = gvfVar.e[iF].b();
            mn8 mn8Var = gvfVar.g;
            if (mn8Var.i(uriB)) {
                uvf uvfVarC = mn8Var.c(z, uriB);
                uvfVarC.getClass();
                long j2 = uvfVarC.h - mn8Var.w;
                Pair pairE = gvfVar.e(jvfVar2, iF != iA ? true : z, uvfVarC, j2, j);
                long jLongValue = ((Long) pairE.first).longValue();
                int iIntValue = ((Integer) pairE.second).intValue();
                long j3 = uvfVarC.k;
                sfg sfgVar = uvfVarC.s;
                sfg sfgVar2 = uvfVarC.r;
                int i2 = (int) (jLongValue - j3);
                if (i2 < 0 || sfgVar2.size() < i2) {
                    ofg ofgVar = sfg.c;
                    listUnmodifiableList = cqs.f;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < sfgVar2.size()) {
                        if (iIntValue != -1) {
                            rvf rvfVar = (rvf) sfgVar2.get(i2);
                            if (iIntValue == 0) {
                                arrayList.add(rvfVar);
                            } else if (iIntValue < rvfVar.n.size()) {
                                sfg sfgVar3 = rvfVar.n;
                                arrayList.addAll(sfgVar3.subList(iIntValue, sfgVar3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(sfgVar2.subList(i2, sfgVar2.size()));
                        iIntValue = 0;
                    }
                    if (uvfVarC.n != -9223372036854775807L) {
                        if (iIntValue == -1) {
                            iIntValue = 0;
                        }
                        if (iIntValue < sfgVar.size()) {
                            arrayList.addAll(sfgVar.subList(iIntValue, sfgVar.size()));
                        }
                    }
                    listUnmodifiableList = Collections.unmodifiableList(arrayList);
                }
                dpkVarArr[i] = new dvf(listUnmodifiableList, j2);
            } else {
                dpkVarArr[i] = dpk.M0;
            }
            i++;
            gvfVar = this;
            jvfVar2 = jvfVar;
            z = false;
        }
        return dpkVarArr;
    }

    public final int c(jvf jvfVar) {
        int i = jvfVar.o;
        if (i == -1) {
            return 1;
        }
        uvf uvfVarC = this.g.c(false, jvfVar.m);
        uvfVarC.getClass();
        sfg sfgVar = uvfVarC.r;
        int i2 = (int) (jvfVar.j - uvfVarC.k);
        if (i2 < 0) {
            return 1;
        }
        sfg sfgVar2 = i2 < sfgVar.size() ? ((rvf) sfgVar.get(i2)).n : uvfVarC.s;
        if (i >= sfgVar2.size()) {
            return 2;
        }
        pvf pvfVar = (pvf) sfgVar2.get(i);
        if (pvfVar.n) {
            return 0;
        }
        return Objects.equals(Uri.parse(t2j.Z(uvfVarC.a, pvfVar.b)), jvfVar.b.a) ? 1 : 2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0035  */
    public final int d(long j, boolean z) {
        x2b x2bVar = this.s;
        int length = x2bVar.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int iF = x2bVar.f(i2);
            ewf[] ewfVarArr = this.e;
            mn8 mn8Var = this.g;
            if (z) {
                if (x2bVar.a(i2, j) || mn8Var.h(ewfVarArr[iF].b(), j)) {
                    i++;
                }
            } else if (x2bVar.a(i2, j) || mn8Var.f(ewfVarArr[iF], j)) {
                i++;
            }
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00b4  */
    public final Pair e(jvf jvfVar, boolean z, uvf uvfVar, long j, long j2) {
        int i;
        sfg sfgVar;
        boolean z2 = true;
        if (jvfVar != null) {
            long j3 = jvfVar.j;
            int i2 = jvfVar.o;
            if (!z) {
                if (!jvfVar.H) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i2));
                }
                if (i2 == -1) {
                    j3 = j3 != -1 ? j3 + 1 : -1L;
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i2 != -1 ? i2 + 1 : -1));
            }
        }
        long j4 = uvfVar.u;
        long j5 = uvfVar.k;
        sfg sfgVar2 = uvfVar.s;
        sfg sfgVar3 = uvfVar.r;
        long j6 = j + j4;
        long j7 = (jvfVar == null || this.r) ? j2 : jvfVar.g;
        if (!uvfVar.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + ((long) sfgVar3.size())), -1);
        }
        long j8 = j7 - j;
        Long lValueOf = Long.valueOf(j8);
        mn8 mn8Var = this.g;
        if (mn8Var.v && jvfVar != null) {
            z2 = false;
        }
        int iD = va20.d(sfgVar3, lValueOf, z2);
        long j9 = ((long) iD) + j5;
        if (!mn8Var.v) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (iD < 0) {
            i = -1;
        } else {
            if (sfgVar3.isEmpty()) {
                sfgVar = sfgVar2;
            } else {
                rvf rvfVar = (rvf) sfgVar3.get(iD);
                if (j8 < rvfVar.f + rvfVar.d) {
                    sfgVar = rvfVar.n;
                } else {
                    sfgVar = sfgVar2;
                }
            }
            for (int i3 = 0; i3 < sfgVar.size(); i3++) {
                pvf pvfVar = (pvf) sfgVar.get(i3);
                if (j8 < pvfVar.f + pvfVar.d) {
                    if (pvfVar.m) {
                        j9 += (sfgVar != sfgVar2 || sfgVar3.isEmpty()) ? 0L : 1L;
                        i = i3;
                    }
                }
            }
            i = -1;
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final cvf g(Uri uri, int i, boolean z) {
        c3e c3eVar = (c3e) this.k.c;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) c3eVar.remove(uri);
        if (bArr != null) {
            return null;
        }
        j98 j98Var = new j98(uri, 0L, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        a aVar = this.f[i];
        int iS = this.s.s();
        Object objJ = this.s.j();
        byte[] bArr2 = this.n;
        cvf cvfVar = new cvf(this.c, j98Var, 3, aVar, iS, objJ, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = va20.b;
        }
        cvfVar.j = bArr2;
        return cvfVar;
    }
}

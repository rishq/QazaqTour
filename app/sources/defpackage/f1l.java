package defpackage;

import androidx.media3.common.a;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f1l implements uqk, tqk {
    public final uqk[] b;
    public final boolean[] c;
    public final IdentityHashMap d;
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public tqk g;
    public hbz h;
    public uqk[] i;
    public nl5 j;

    public f1l(vs5 vs5Var, long[] jArr, uqk... uqkVarArr) {
        this.b = uqkVarArr;
        ofg ofgVar = sfg.c;
        cqs cqsVar = cqs.f;
        this.j = new nl5(cqsVar, cqsVar);
        this.d = new IdentityHashMap();
        this.i = new uqk[0];
        this.c = new boolean[uqkVarArr.length];
        for (int i = 0; i < uqkVarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.c[i] = true;
                this.b[i] = new iuy(uqkVarArr[i], j);
            }
        }
    }

    @Override // defpackage.uqk
    public final long a(x2b[] x2bVarArr, boolean[] zArr, rgu[] rguVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        int[] iArr = new int[x2bVarArr.length];
        int[] iArr2 = new int[x2bVarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = x2bVarArr.length;
            identityHashMap = this.d;
            if (i2 >= length) {
                break;
            }
            rgu rguVar = rguVarArr[i2];
            Integer num = rguVar == null ? null : (Integer) identityHashMap.get(rguVar);
            iArr[i2] = num == null ? -1 : num.intValue();
            x2b x2bVar = x2bVarArr[i2];
            if (x2bVar != null) {
                String str = x2bVar.n().b;
                iArr2[i2] = Integer.parseInt(str.substring(0, str.indexOf(ServerSentEventKt.COLON)));
            } else {
                iArr2[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = x2bVarArr.length;
        rgu[] rguVarArr2 = new rgu[length2];
        rgu[] rguVarArr3 = new rgu[x2bVarArr.length];
        x2b[] x2bVarArr2 = new x2b[x2bVarArr.length];
        uqk[] uqkVarArr = this.b;
        ArrayList arrayList = new ArrayList(uqkVarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < uqkVarArr.length) {
            int i4 = i;
            while (i4 < x2bVarArr.length) {
                rguVarArr3[i4] = iArr[i4] == i3 ? rguVarArr[i4] : null;
                if (iArr2[i4] == i3) {
                    x2b x2bVar2 = x2bVarArr[i4];
                    x2bVar2.getClass();
                    gbz gbzVar = (gbz) this.f.get(x2bVar2.n());
                    gbzVar.getClass();
                    x2bVarArr2[i4] = new e1l(x2bVar2, gbzVar);
                } else {
                    x2bVarArr2[i4] = null;
                }
                i4++;
                iArr = iArr;
            }
            int[] iArr3 = iArr;
            uqk[] uqkVarArr2 = uqkVarArr;
            int i5 = i3;
            long jA = uqkVarArr2[i3].a(x2bVarArr2, zArr, rguVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = jA;
            } else if (jA != j2) {
                k530.f("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < x2bVarArr.length; i6++) {
                if (iArr2[i6] == i5) {
                    rgu rguVar2 = rguVarArr3[i6];
                    rguVar2.getClass();
                    rguVarArr2[i6] = rguVarArr3[i6];
                    identityHashMap.put(rguVar2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr3[i6] == i5) {
                    ln1.F(rguVarArr3[i6] == null);
                }
            }
            if (z) {
                arrayList.add(uqkVarArr2[i5]);
            }
            i3 = i5 + 1;
            uqkVarArr = uqkVarArr2;
            iArr = iArr3;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(rguVarArr2, i7, rguVarArr, i7, length2);
        this.i = (uqk[]) arrayList.toArray(new uqk[i7]);
        this.j = new nl5(arrayList, cn1.s0(arrayList, new rqk((byte) 9)));
        return j2;
    }

    @Override // defpackage.qlv
    public final void b(rlv rlvVar) {
        tqk tqkVar = this.g;
        tqkVar.getClass();
        tqkVar.b(this);
    }

    @Override // defpackage.rlv
    public final long c() {
        return this.j.c();
    }

    @Override // defpackage.uqk
    public final long d(long j, wav wavVar) {
        uqk[] uqkVarArr = this.i;
        return (uqkVarArr.length > 0 ? uqkVarArr[0] : this.b[0]).d(j, wavVar);
    }

    @Override // defpackage.uqk
    public final long e(long j) {
        long jE = this.i[0].e(j);
        int i = 1;
        while (true) {
            uqk[] uqkVarArr = this.i;
            if (i >= uqkVarArr.length) {
                return jE;
            }
            if (uqkVarArr[i].e(jE) != jE) {
                k530.f("Unexpected child seekToUs result.");
                return 0L;
            }
            i++;
        }
    }

    @Override // defpackage.rlv
    public final boolean f() {
        return this.j.f();
    }

    @Override // defpackage.uqk
    public final long h() {
        long j;
        uqk uqkVar;
        uqk[] uqkVarArr = this.i;
        int length = uqkVarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            uqk uqkVar2 = uqkVarArr[i];
            long jH = uqkVar2.h();
            if (jH == j2) {
                j = j2;
                if (j3 != j && uqkVar2.e(j3) != j3) {
                    k530.f("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else if (j3 == j2) {
                uqk[] uqkVarArr2 = this.i;
                int length2 = uqkVarArr2.length;
                int i2 = 0;
                while (true) {
                    j = j2;
                    if (i2 >= length2 || (uqkVar = uqkVarArr2[i2]) == uqkVar2) {
                        break;
                    }
                    if (uqkVar.e(jH) != jH) {
                        k530.f("Unexpected child seekToUs result.");
                        return 0L;
                    }
                    i2++;
                    j2 = j;
                }
                j3 = jH;
            } else {
                j = j2;
                if (jH != j3) {
                    k530.f("Conflicting discontinuities.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override // defpackage.tqk
    public final void i(uqk uqkVar) {
        ArrayList arrayList = this.e;
        arrayList.remove(uqkVar);
        if (arrayList.isEmpty()) {
            uqk[] uqkVarArr = this.b;
            int i = 0;
            for (uqk uqkVar2 : uqkVarArr) {
                i += uqkVar2.o().a;
            }
            gbz[] gbzVarArr = new gbz[i];
            int i2 = 0;
            for (int i3 = 0; i3 < uqkVarArr.length; i3++) {
                hbz hbzVarO = uqkVarArr[i3].o();
                int i4 = hbzVarO.a;
                int i5 = 0;
                while (i5 < i4) {
                    gbz gbzVarA = hbzVarO.a(i5);
                    int i6 = gbzVarA.a;
                    a[] aVarArr = new a[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        a aVar = gbzVarA.d[i7];
                        nud nudVarA = aVar.a();
                        String str = aVar.n;
                        uqk[] uqkVarArr2 = uqkVarArr;
                        StringBuilder sb = new StringBuilder();
                        sb.append(i3);
                        sb.append(ServerSentEventKt.COLON);
                        String str2 = aVar.a;
                        if (str2 == null) {
                            str2 = "";
                        }
                        sb.append(str2);
                        nudVarA.a = sb.toString();
                        if (str != null) {
                            nudVarA.m = i3 + ServerSentEventKt.COLON + str;
                        }
                        aVarArr[i7] = new a(nudVarA);
                        i7++;
                        uqkVarArr = uqkVarArr2;
                    }
                    uqk[] uqkVarArr3 = uqkVarArr;
                    gbz gbzVar = new gbz(i3 + ServerSentEventKt.COLON + gbzVarA.b, aVarArr);
                    this.f.put(gbzVar, gbzVarA);
                    gbzVarArr[i2] = gbzVar;
                    i5++;
                    i2++;
                    uqkVarArr = uqkVarArr3;
                }
            }
            this.h = new hbz(gbzVarArr);
            tqk tqkVar = this.g;
            tqkVar.getClass();
            tqkVar.i(this);
        }
    }

    @Override // defpackage.uqk
    public final void j() {
        for (uqk uqkVar : this.b) {
            uqkVar.j();
        }
    }

    @Override // defpackage.uqk
    public final void k() {
        for (uqk uqkVar : this.b) {
            uqkVar.k();
        }
    }

    @Override // defpackage.uqk
    public final void l(long j) {
        for (uqk uqkVar : this.i) {
            uqkVar.l(j);
        }
    }

    @Override // defpackage.uqk
    public final void n(tqk tqkVar, long j) {
        this.g = tqkVar;
        ArrayList arrayList = this.e;
        uqk[] uqkVarArr = this.b;
        Collections.addAll(arrayList, uqkVarArr);
        for (uqk uqkVar : uqkVarArr) {
            uqkVar.n(this, j);
        }
    }

    @Override // defpackage.uqk
    public final hbz o() {
        hbz hbzVar = this.h;
        hbzVar.getClass();
        return hbzVar;
    }

    @Override // defpackage.rlv
    public final boolean q(m2j m2jVar) {
        ArrayList arrayList = this.e;
        if (arrayList.isEmpty()) {
            return this.j.q(m2jVar);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((uqk) arrayList.get(i)).q(m2jVar);
        }
        return false;
    }

    @Override // defpackage.rlv
    public final long r() {
        return this.j.r();
    }

    @Override // defpackage.rlv
    public final void t(long j) {
        this.j.t(j);
    }
}

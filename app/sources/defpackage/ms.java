package defpackage;

import android.os.SystemClock;
import androidx.media3.common.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ms extends w63 {
    public final nl8 h;
    public final long i;
    public final long j;
    public final long k;
    public final short l;
    public final short m;
    public final float n;
    public final float o;
    public final sfg p;
    public final h3y q;
    public float r;
    public int s;
    public int t;
    public long u;
    public jvf v;

    public ms(gbz gbzVar, int[] iArr, nl8 nl8Var, sfg sfgVar) {
        super(0, gbzVar, iArr);
        this.h = nl8Var;
        this.i = 10000000L;
        this.j = 25000000L;
        this.k = 25000000L;
        this.l = (short) 1279;
        this.m = (short) 719;
        this.n = 0.7f;
        this.o = 0.75f;
        this.p = sfg.u(sfgVar);
        this.q = h3y.a;
        this.r = 1.0f;
        this.t = 0;
        this.u = -9223372036854775807L;
    }

    public static void v(ArrayList arrayList, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            nfg nfgVar = (nfg) arrayList.get(i);
            if (nfgVar != null) {
                nfgVar.b(new ls(j, jArr[i]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            jvf jvfVar = (jvf) si3.C(list);
            long j = jvfVar.g;
            if (j != -9223372036854775807L) {
                long j2 = jvfVar.h;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.x2b
    public final int b() {
        return this.s;
    }

    @Override // defpackage.w63, defpackage.x2b
    public final void g() {
        this.v = null;
    }

    @Override // defpackage.w63, defpackage.x2b
    public final void i(float f) {
        this.r = f;
    }

    @Override // defpackage.x2b
    public final Object j() {
        return null;
    }

    @Override // defpackage.x2b
    public final void m(long j, long j2, long j3, List list, dpk[] dpkVarArr) {
        long jY;
        this.q.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.s;
        int i2 = 0;
        if (i >= dpkVarArr.length || !dpkVarArr[i].next()) {
            int length = dpkVarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    jY = y(list);
                    break;
                }
                dpk dpkVar = dpkVarArr[i3];
                if (dpkVar.next()) {
                    jY = dpkVar.c() - dpkVar.b();
                    break;
                }
                i3++;
            }
        } else {
            dpk dpkVar2 = dpkVarArr[this.s];
            jY = dpkVar2.c() - dpkVar2.b();
        }
        long jX = x();
        int i4 = this.t;
        if (i4 == 0) {
            this.t = 1;
            this.s = w(jElapsedRealtime, jX);
            return;
        }
        int i5 = this.s;
        if (!list.isEmpty()) {
            a aVar = ((jvf) si3.C(list)).d;
            while (true) {
                if (i2 >= this.b) {
                    i2 = -1;
                    break;
                } else if (this.d[i2] == aVar) {
                    break;
                } else {
                    i2++;
                }
            }
        } else {
            i2 = -1;
            break;
        }
        if (i2 != -1) {
            i4 = ((jvf) si3.C(list)).e;
            i5 = i2;
        }
        int iW = w(jElapsedRealtime, jX);
        if (iW != i5 && !a(i5, jElapsedRealtime)) {
            long jMin = this.i;
            if (j3 != -9223372036854775807L) {
                jMin = Math.min((long) ((jY != -9223372036854775807L ? j3 - jY : j3) * this.o), jMin);
            }
            if ((iW < i5 && j2 < jMin) || (iW > i5 && j2 >= this.j)) {
                iW = i5;
            }
        }
        if (iW != i5) {
            i4 = 3;
        }
        this.t = i4;
        this.s = iW;
    }

    @Override // defpackage.w63, defpackage.x2b
    public final void p() {
        this.u = -9223372036854775807L;
        this.v = null;
    }

    @Override // defpackage.x2b
    public final int s() {
        return this.t;
    }

    @Override // defpackage.w63, defpackage.x2b
    public final int u(List list, long j) {
        int i;
        int i2;
        this.q.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.u;
        if (j2 != -9223372036854775807L && jElapsedRealtime - j2 < 1000 && (list.isEmpty() || ((jvf) si3.C(list)).equals(this.v))) {
            return list.size();
        }
        this.u = jElapsedRealtime;
        this.v = list.isEmpty() ? null : (jvf) si3.C(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jE = va20.E(((jvf) list.get(size - 1)).g - j, this.r);
        long j3 = this.k;
        if (jE >= j3) {
            y(list);
            a aVar = this.d[w(jElapsedRealtime, x())];
            for (int i3 = 0; i3 < size; i3++) {
                jvf jvfVar = (jvf) list.get(i3);
                a aVar2 = jvfVar.d;
                if (va20.E(jvfVar.g - j, this.r) >= j3 && aVar2.k < aVar.k && (i = aVar2.x) != -1 && i <= this.m && (i2 = aVar2.w) != -1 && i2 <= this.l && i < aVar.x) {
                    return i3;
                }
            }
        }
        return size;
    }

    public final int w(long j, long j2) {
        int i = 0;
        for (int i2 = 0; i2 < this.b; i2++) {
            if (j == Long.MIN_VALUE || !a(i2, j)) {
                if (this.d[i2].k <= j2) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }

    public final long x() {
        long jB = (long) (((long) (this.h.b() * this.n)) / this.r);
        sfg sfgVar = this.p;
        if (sfgVar.isEmpty()) {
            return jB;
        }
        int i = 1;
        while (i < sfgVar.size() - 1 && ((ls) sfgVar.get(i)).a < jB) {
            i++;
        }
        ls lsVar = (ls) sfgVar.get(i - 1);
        ls lsVar2 = (ls) sfgVar.get(i);
        long j = lsVar.a;
        float f = (jB - j) / (lsVar2.a - j);
        long j2 = lsVar.b;
        return j2 + ((long) (f * (lsVar2.b - j2)));
    }
}

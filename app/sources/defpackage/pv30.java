package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pv30 implements sv30 {
    public final long[] a;
    public final long[] b;
    public final long c;

    public pv30(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? vi50.t(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair a(long j, long[] jArr, long[] jArr2) {
        int iK = vi50.k(jArr, j, true);
        long j2 = jArr[iK];
        long j3 = jArr2[iK];
        int i = iK + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // defpackage.rs30
    public final long b() {
        return this.c;
    }

    @Override // defpackage.sv30
    public final long c(long j) {
        return vi50.t(((Long) a(j, this.a, this.b).second).longValue());
    }

    @Override // defpackage.rs30
    public final boolean h() {
        return true;
    }

    @Override // defpackage.sv30
    public final int i() {
        return -2147483647;
    }

    @Override // defpackage.rs30
    public final qs30 j(long j) {
        int i = vi50.a;
        Pair pairA = a(vi50.w(Math.max(0L, Math.min(j, this.c))), this.b, this.a);
        ss30 ss30Var = new ss30(vi50.t(((Long) pairA.first).longValue()), ((Long) pairA.second).longValue());
        return new qs30(ss30Var, ss30Var);
    }

    @Override // defpackage.sv30
    public final long k() {
        return -1L;
    }
}

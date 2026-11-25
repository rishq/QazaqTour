package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v4l implements ibv {
    public final long[] a;
    public final long[] b;
    public final long c;

    public v4l(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? va20.Q(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair h(long j, long[] jArr, long[] jArr2) {
        int iF = va20.f(jArr, j, true);
        long j2 = jArr[iF];
        long j3 = jArr2[iF];
        int i = iF + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // defpackage.vav
    public final uav b(long j) {
        Pair pairH = h(va20.c0(va20.k(j, 0L, this.c)), this.b, this.a);
        xav xavVar = new xav(va20.Q(((Long) pairH.first).longValue()), ((Long) pairH.second).longValue());
        return new uav(xavVar, xavVar);
    }

    @Override // defpackage.ibv
    public final long c() {
        return -1L;
    }

    @Override // defpackage.vav
    public final boolean d() {
        return true;
    }

    @Override // defpackage.ibv
    public final long e(long j) {
        return va20.Q(((Long) h(j, this.a, this.b).second).longValue());
    }

    @Override // defpackage.ibv
    public final int f() {
        return -2147483647;
    }

    @Override // defpackage.vav
    public final long g() {
        return this.c;
    }
}

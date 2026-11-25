package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ed20 implements ibv {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final int e;

    public ed20(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j3;
        this.e = z7j.x(j3 - j2, j);
    }

    @Override // defpackage.vav
    public final uav b(long j) {
        long[] jArr = this.a;
        int iF = va20.f(jArr, j, true);
        long j2 = jArr[iF];
        long[] jArr2 = this.b;
        xav xavVar = new xav(j2, jArr2[iF]);
        if (j2 >= j || iF == jArr.length - 1) {
            return new uav(xavVar, xavVar);
        }
        int i = iF + 1;
        return new uav(xavVar, new xav(jArr[i], jArr2[i]));
    }

    @Override // defpackage.ibv
    public final long c() {
        return this.d;
    }

    @Override // defpackage.vav
    public final boolean d() {
        return true;
    }

    @Override // defpackage.ibv
    public final long e(long j) {
        return this.a[va20.f(this.b, j, true)];
    }

    @Override // defpackage.ibv
    public final int f() {
        return this.e;
    }

    @Override // defpackage.vav
    public final long g() {
        return this.c;
    }
}

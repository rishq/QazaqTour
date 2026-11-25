package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tv30 implements sv30 {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final int e;

    public tv30(long[] jArr, long[] jArr2, long j, long j2, int i) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    @Override // defpackage.rs30
    public final long b() {
        return this.c;
    }

    @Override // defpackage.sv30
    public final long c(long j) {
        return this.a[vi50.k(this.b, j, true)];
    }

    @Override // defpackage.rs30
    public final boolean h() {
        return true;
    }

    @Override // defpackage.sv30
    public final int i() {
        return this.e;
    }

    @Override // defpackage.rs30
    public final qs30 j(long j) {
        long[] jArr = this.a;
        int iK = vi50.k(jArr, j, true);
        long j2 = jArr[iK];
        long[] jArr2 = this.b;
        ss30 ss30Var = new ss30(j2, jArr2[iK]);
        if (j2 >= j || iK == jArr.length - 1) {
            return new qs30(ss30Var, ss30Var);
        }
        int i = iK + 1;
        return new qs30(ss30Var, new ss30(jArr[i], jArr2[i]));
    }

    @Override // defpackage.sv30
    public final long k() {
        return this.d;
    }
}

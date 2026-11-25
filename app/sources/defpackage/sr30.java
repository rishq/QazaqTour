package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sr30 implements rs30 {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    public final long f;

    public sr30(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.b = iArr;
        this.c = jArr;
        this.d = jArr2;
        this.e = jArr3;
        int length = iArr.length;
        this.a = length;
        if (length <= 0) {
            this.f = 0L;
        } else {
            int i = length - 1;
            this.f = jArr2[i] + jArr3[i];
        }
    }

    @Override // defpackage.rs30
    public final long b() {
        return this.f;
    }

    @Override // defpackage.rs30
    public final boolean h() {
        return true;
    }

    @Override // defpackage.rs30
    public final qs30 j(long j) {
        long[] jArr = this.e;
        int iK = vi50.k(jArr, j, true);
        long j2 = jArr[iK];
        long[] jArr2 = this.c;
        ss30 ss30Var = new ss30(j2, jArr2[iK]);
        if (j2 >= j || iK == this.a - 1) {
            return new qs30(ss30Var, ss30Var);
        }
        int i = iK + 1;
        return new qs30(ss30Var, new ss30(jArr[i], jArr2[i]));
    }

    public final String toString() {
        String string = Arrays.toString(this.b);
        String string2 = Arrays.toString(this.c);
        String string3 = Arrays.toString(this.e);
        String string4 = Arrays.toString(this.d);
        StringBuilder sb = new StringBuilder("ChunkIndex(length=");
        jwo.n(this.a, ", sizes=", string, ", offsets=", sb);
        rr4.B(sb, string2, ", timeUs=", string3, ", durationsUs=");
        return u.p(sb, string4, ")");
    }
}

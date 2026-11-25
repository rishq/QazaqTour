package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class gs30 implements rs30 {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;

    public gs30(long j, long j2) {
        this.a = (byte) 1;
        this.b = j;
        ss30 ss30Var = j2 == 0 ? ss30.c : new ss30(0L, j2);
        this.c = new qs30(ss30Var, ss30Var);
    }

    @Override // defpackage.rs30
    public final long b() {
        switch (this.a) {
            case 0:
                return ((u5d) this.c).e();
            case 1:
                return this.b;
            default:
                return this.b;
        }
    }

    @Override // defpackage.rs30
    public final boolean h() {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                return false;
            default:
                return true;
        }
    }

    @Override // defpackage.rs30
    public final qs30 j(long j) {
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                u5d u5dVar = (u5d) obj;
                i150.c((g620) u5dVar.k);
                g620 g620Var = (g620) u5dVar.k;
                long[] jArr = (long[]) g620Var.c;
                long[] jArr2 = (long[]) g620Var.d;
                int i2 = vi50.a;
                int iK = vi50.k(jArr, Math.max(0L, Math.min((((long) u5dVar.e) * j) / 1000000, u5dVar.j - 1)), false);
                long j2 = iK == -1 ? 0L : jArr[iK];
                long j3 = iK != -1 ? jArr2[iK] : 0L;
                int i3 = u5dVar.e;
                long j4 = (j2 * 1000000) / ((long) i3);
                long j5 = this.b;
                ss30 ss30Var = new ss30(j4, j3 + j5);
                if (j4 == j || iK == jArr.length - 1) {
                    return new qs30(ss30Var, ss30Var);
                }
                int i4 = iK + 1;
                return new qs30(ss30Var, new ss30((jArr[i4] * 1000000) / ((long) i3), j5 + jArr2[i4]));
            case 1:
                return (qs30) obj;
            default:
                it30 it30Var = (it30) obj;
                qs30 qs30VarA = it30Var.i[0].a(j);
                while (true) {
                    lt30[] lt30VarArr = it30Var.i;
                    if (i >= lt30VarArr.length) {
                        return qs30VarA;
                    }
                    qs30 qs30VarA2 = lt30VarArr[i].a(j);
                    if (qs30VarA2.a.b < qs30VarA.a.b) {
                        qs30VarA = qs30VarA2;
                    }
                    i++;
                }
                break;
        }
    }

    public /* synthetic */ gs30(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}

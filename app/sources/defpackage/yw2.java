package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class yw2 implements vav {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;

    public yw2(long j, long j2) {
        this.a = (byte) 2;
        this.b = j;
        xav xavVar = j2 == 0 ? xav.c : new xav(0L, j2);
        this.c = new uav(xavVar, xavVar);
    }

    @Override // defpackage.vav
    public final uav b(long j) {
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                zw2 zw2Var = (zw2) obj;
                uav uavVarB = zw2Var.i[0].b(j);
                while (true) {
                    ql4[] ql4VarArr = zw2Var.i;
                    if (i >= ql4VarArr.length) {
                        return uavVarB;
                    }
                    uav uavVarB2 = ql4VarArr[i].b(j);
                    if (uavVarB2.a.b < uavVarB.a.b) {
                        uavVarB = uavVarB2;
                    }
                    i++;
                }
                break;
            case 1:
                u5d u5dVar = (u5d) obj;
                ((p9b) u5dVar.k).getClass();
                p9b p9bVar = (p9b) u5dVar.k;
                long[] jArr = (long[]) p9bVar.c;
                long[] jArr2 = (long[]) p9bVar.d;
                int iF = va20.f(jArr, va20.k((((long) u5dVar.e) * j) / 1000000, 0L, u5dVar.j - 1), false);
                long j2 = iF == -1 ? 0L : jArr[iF];
                long j3 = iF != -1 ? jArr2[iF] : 0L;
                int i2 = u5dVar.e;
                long j4 = (j2 * 1000000) / ((long) i2);
                long j5 = this.b;
                xav xavVar = new xav(j4, j3 + j5);
                if (j4 == j || iF == jArr.length - 1) {
                    return new uav(xavVar, xavVar);
                }
                int i3 = iF + 1;
                return new uav(xavVar, new xav((jArr[i3] * 1000000) / ((long) i2), j5 + jArr2[i3]));
            default:
                return (uav) obj;
        }
    }

    @Override // defpackage.vav
    public final boolean d() {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.vav
    public final long g() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((u5d) this.c).b();
            default:
                return this.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public yw2(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public /* synthetic */ yw2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}

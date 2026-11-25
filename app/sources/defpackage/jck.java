package defpackage;

import com.mapbox.common.MapboxServices;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jck implements wb {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lvw c;
    public final /* synthetic */ ihn d;
    public final /* synthetic */ long e;
    public final /* synthetic */ v63 f;

    public /* synthetic */ jck(v63 v63Var, lvw lvwVar, ihn ihnVar, long j, byte b) {
        this.b = b;
        this.f = v63Var;
        this.c = lvwVar;
        this.d = ihnVar;
        this.e = j;
    }

    @Override // defpackage.wb
    public final void run() {
        long j;
        byte b = this.b;
        ihn ihnVar = this.d;
        v63 v63Var = this.f;
        switch (b) {
            case 0:
                ock ockVar = (ock) v63Var;
                rz1 rz1Var = ockVar.n.n;
                long j2 = this.e;
                x0y x0yVarW = rz1Var.w(j2, MapboxServices.MAPS);
                j = x0yVarW != null ? x0yVarW.b : -1L;
                long j3 = j < 0 ? 0L : j;
                lvw lvwVar = this.c;
                lck lckVar = new lck(ockVar, lvwVar, j3, (byte) 1);
                vnh vnhVar = new vnh(new k63(ockVar, lvwVar, j2, (byte) 1), new ick(ockVar, lvwVar, ihnVar, (byte) 1), new kck(ihnVar, (byte) 0));
                try {
                    ihn ihnVar2 = new ihn(vnhVar);
                    vnhVar.c(ihnVar2);
                    try {
                        lckVar.f(ihnVar2);
                        return;
                    } catch (Throwable th) {
                        hvo.K(th);
                        ihnVar2.b(th);
                        return;
                    }
                } catch (NullPointerException e) {
                    throw e;
                } catch (Throwable th2) {
                    hvo.K(th2);
                    eo1.E(th2);
                    NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                    nullPointerException.initCause(th2);
                    throw nullPointerException;
                }
            default:
                kqt kqtVar = (kqt) v63Var;
                rz1 rz1Var2 = kqtVar.o.n;
                long j4 = this.e;
                x0y x0yVarW2 = rz1Var2.w(j4, "reviews");
                j = x0yVarW2 != null ? x0yVarW2.b : -1L;
                long j5 = j >= 0 ? j : 0L;
                lvw lvwVar2 = this.c;
                cn1.j0(new vf3(new q8k(kqtVar, lvwVar2, j5, j4), (byte) 2), new jqt(kqtVar, lvwVar2, ihnVar, (byte) 1), new cfk(ihnVar, (byte) 1), new x32(kqtVar, lvwVar2, j4, (byte) 16));
                return;
        }
    }
}

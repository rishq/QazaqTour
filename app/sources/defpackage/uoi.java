package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uoi implements pe5, uin {
    public final /* synthetic */ byte b = 2;
    public final /* synthetic */ long c;
    public final /* synthetic */ jpi d;
    public final /* synthetic */ long e;

    public /* synthetic */ uoi(long j, long j2, jpi jpiVar) {
        this.c = j;
        this.e = j2;
        this.d = jpiVar;
    }

    @Override // defpackage.pe5
    public void d(ee5 ee5Var) {
        jpi jpiVar = this.d;
        fy10 fy10VarC = jpiVar.s.m.c(this.c, this.e);
        if (fy10VarC != null) {
            cn1.i0(new de5(new toi(jpiVar, fy10VarC.getLocalId(), (byte) 11), (byte) 1).k(jpiVar.z), new woi(ee5Var, (byte) 0), new rog(ee5Var, (byte) 18));
        } else {
            ee5Var.a();
        }
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        byte b = 2;
        byte b2 = 1;
        switch (this.b) {
            case 1:
                long j = this.c;
                hvp hvpVar = new hvp("ListWorker", d6e.i(j, "getUserListWithItemsByRemoteId - "));
                jpi jpiVar = this.d;
                jpiVar.g0(j, this.e, false).s(new api(new roi(hvpVar, jpiVar, b2), b), Integer.MAX_VALUE).b(new yuf(ihnVar, (byte) 22));
                break;
            default:
                long j2 = this.c;
                if (j2 != 0) {
                    long j3 = this.e;
                    StringBuilder sbP = fbu.p(j3, "retrieveListItemsByRemoteId - ", ", ");
                    sbP.append(j2);
                    hvp hvpVar2 = new hvp("ListWorker", sbP.toString());
                    jpi jpiVar2 = this.d;
                    if (j2 == 1001 && j3 != jpiVar2.w.k.p()) {
                        y.c("ListWorker", "Attempting to use retrieveListItemsByRemoteId for non-authenticated user", true);
                    } else {
                        jpiVar2.Z();
                        cn1.j0(new qin(new vf3(new toi(jpiVar2, j2, (byte) 0), b), new qni(new lb8((byte) 3, j3, j2), HttpConstants.CR), (byte) 1).E(jpiVar2.x).w(jpiVar2.y), new soi(j2, jpiVar2, ihnVar, hvpVar2), new rog(jpiVar2, (byte) 17), new w1a(hvpVar2, j2, jpiVar2, j3, ihnVar, (byte) 1));
                    }
                } else {
                    y.c("ListWorker", "Unable to retrieve a list with a remoteId of 0", true);
                    ihnVar.a();
                }
                break;
        }
    }

    public /* synthetic */ uoi(long j, jpi jpiVar, long j2) {
        this.c = j;
        this.d = jpiVar;
        this.e = j2;
    }

    public /* synthetic */ uoi(jpi jpiVar, long j, long j2) {
        this.d = jpiVar;
        this.c = j;
        this.e = j2;
    }
}

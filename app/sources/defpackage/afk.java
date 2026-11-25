package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class afk implements uin {
    public final /* synthetic */ byte b;
    public final /* synthetic */ b40 c;
    public final /* synthetic */ sfk d;

    public /* synthetic */ afk(sfk sfkVar, b40 b40Var) {
        this.b = (byte) 0;
        this.d = sfkVar;
        this.c = b40Var;
    }

    @Override // defpackage.uin
    public final void f(ihn ihnVar) {
        byte b = this.b;
        sfk sfkVar = this.d;
        b40 b40Var = this.c;
        switch (b) {
            case 0:
                tfj.c(sfkVar.F, "MapWorker", d6e.i(b40Var.getRemoteId(), "Map Delete: remoteId "), null, 12);
                sfkVar.u.deleteMap(b40Var.getRemoteId(), syx.a).E(tvu.b).w(tvu.c).b(new vnh(new moi(new voi((Object) sfkVar, (Object) ihnVar, (Object) b40Var, (byte) 6), (byte) 21), new moi(new jfk(sfkVar, ihnVar, (byte) 0), (byte) 24), cn1.e));
                return;
            case 1:
                hvp hvpVar = new hvp("MapWorker", d6e.i(b40Var.getRemoteId(), "saveMapByRemoteId "));
                long localId = b40Var.getLocalId();
                s5k s5kVar = sfkVar.z;
                s5kVar.a(hvpVar, localId);
                try {
                    long jB = sfkVar.t.b(b40Var);
                    s5kVar.c(hvpVar, localId);
                    b40 b40VarS = ((v78) sfkVar.s).s(jB, true);
                    if (b40VarS != null) {
                        ihnVar.c(b40VarS);
                    }
                    hvpVar.b("");
                    ihnVar.a();
                    return;
                } catch (Throwable th) {
                    s5kVar.c(hvpVar, localId);
                    throw th;
                }
            default:
                long localId2 = b40Var.getLocalId();
                hvp hvpVar2 = new hvp("MapWorker", d6e.i(localId2, "saveMapByLocalId "));
                s5k s5kVar2 = sfkVar.z;
                s5kVar2.a(hvpVar2, localId2);
                try {
                    long jA = sfkVar.t.a(b40Var);
                    s5kVar2.c(hvpVar2, localId2);
                    b40 b40VarS2 = ((v78) sfkVar.s).s(jA, true);
                    if (b40VarS2 != null) {
                        ihnVar.c(b40VarS2);
                    }
                    hvpVar2.b("");
                    ihnVar.a();
                    return;
                } catch (Throwable th2) {
                    s5kVar2.c(hvpVar2, localId2);
                    throw th2;
                }
        }
    }

    public /* synthetic */ afk(b40 b40Var, sfk sfkVar, byte b) {
        this.b = b;
        this.c = b40Var;
        this.d = sfkVar;
    }
}

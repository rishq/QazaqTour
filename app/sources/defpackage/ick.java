package defpackage;

import com.qazaqtour.model.rpc.response.SyncStatusResponse;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ick implements r96 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ock c;
    public final /* synthetic */ lvw d;
    public final /* synthetic */ ihn e;

    public /* synthetic */ ick(ock ockVar, lvw lvwVar, ihn ihnVar, byte b) {
        this.b = b;
        this.c = ockVar;
        this.d = lvwVar;
        this.e = ihnVar;
    }

    @Override // defpackage.r96
    public final void accept(Object obj) {
        byte b = this.b;
        ihn ihnVar = this.e;
        lvw lvwVar = this.d;
        ock ockVar = this.c;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                mbj.j0(lvwVar, th);
                ockVar.A(th);
                ihnVar.b(th);
                return;
            case 1:
                Throwable th2 = (Throwable) obj;
                mbj.j0(lvwVar, th2);
                ockVar.A(th2);
                ihnVar.b(th2);
                return;
            default:
                voi voiVar = new voi(ockVar, ihnVar, (SyncStatusResponse) obj, (byte) 4);
                ofy ofyVar = lvwVar.a;
                eaz eazVar = lvwVar.b;
                ruw ruwVar = new ruw("handleSyncStatusResponse", lvwVar.c);
                lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
                phd.r("handleSyncStatusResponse", ofyVar.o(), eazVar, ruwVar);
                try {
                    voiVar.invoke(lvwVar2);
                    phd.k("handleSyncStatusResponse", ofyVar.o(), eazVar, ruwVar);
                    return;
                } catch (Throwable th3) {
                    phd.k("handleSyncStatusResponse", ofyVar.o(), eazVar, lvwVar2.c);
                    throw th3;
                }
        }
    }
}

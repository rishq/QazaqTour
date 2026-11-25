package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lck implements uin {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ock c;
    public final /* synthetic */ lvw d;
    public final /* synthetic */ long e;

    public /* synthetic */ lck(ock ockVar, lvw lvwVar, long j, byte b) {
        this.b = b;
        this.c = ockVar;
        this.d = lvwVar;
        this.e = j;
    }

    @Override // defpackage.uin
    public final void f(ihn ihnVar) {
        byte b = this.b;
        lvw lvwVar = this.d;
        switch (b) {
            case 0:
                hck hckVar = new hck(this.c, this.e, ihnVar, (byte) 1);
                ofy ofyVar = lvwVar.a;
                eaz eazVar = lvwVar.b;
                ruw ruwVar = new ruw("syncMapsDeviceToServer", lvwVar.c);
                lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
                phd.r("syncMapsDeviceToServer", ofyVar.o(), eazVar, ruwVar);
                try {
                    hckVar.invoke(lvwVar2);
                    phd.k("syncMapsDeviceToServer", ofyVar.o(), eazVar, ruwVar);
                    return;
                } catch (Throwable th) {
                    phd.k("syncMapsDeviceToServer", ofyVar.o(), eazVar, lvwVar2.c);
                    throw th;
                }
            default:
                hck hckVar2 = new hck(this.c, this.e, ihnVar, (byte) 2);
                ofy ofyVar2 = lvwVar.a;
                eaz eazVar2 = lvwVar.b;
                ruw ruwVar2 = new ruw("syncServerToDevice", lvwVar.c);
                lvw lvwVar3 = new lvw(ofyVar2, eazVar2, ruwVar2);
                phd.r("syncServerToDevice", ofyVar2.o(), eazVar2, ruwVar2);
                try {
                    hckVar2.invoke(lvwVar3);
                    phd.k("syncServerToDevice", ofyVar2.o(), eazVar2, ruwVar2);
                    return;
                } catch (Throwable th2) {
                    phd.k("syncServerToDevice", ofyVar2.o(), eazVar2, lvwVar3.c);
                    throw th2;
                }
        }
    }
}

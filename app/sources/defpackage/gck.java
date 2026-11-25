package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gck implements x3e, uin {
    public final /* synthetic */ ock b;
    public final /* synthetic */ lvw c;

    public /* synthetic */ gck(ock ockVar, lvw lvwVar) {
        this.b = ockVar;
        this.c = lvwVar;
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        Throwable th = (Throwable) obj;
        this.b.t = false;
        lvw lvwVar = this.c;
        lvwVar.getClass();
        th.getClass();
        tfj.k(lvwVar.d, pck.a, "Error retrieving maps", th, null, null, 24);
        return whn.b;
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        v5k v5kVar = new v5k(this.b, ihnVar, (byte) 8);
        lvw lvwVar = this.c;
        ofy ofyVar = lvwVar.a;
        eaz eazVar = lvwVar.b;
        ruw ruwVar = new ruw("syncWaypointsDeviceToServer", lvwVar.c);
        lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("syncWaypointsDeviceToServer", ofyVar.o(), eazVar, ruwVar);
        try {
            v5kVar.invoke(lvwVar2);
            phd.k("syncWaypointsDeviceToServer", ofyVar.o(), eazVar, ruwVar);
        } catch (Throwable th) {
            phd.k("syncWaypointsDeviceToServer", ofyVar.o(), eazVar, lvwVar2.c);
            throw th;
        }
    }
}

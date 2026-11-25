package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ge00 implements uin, x3e {
    public final /* synthetic */ je00 b;
    public final /* synthetic */ lvw c;

    public /* synthetic */ ge00(je00 je00Var, lvw lvwVar) {
        this.b = je00Var;
        this.c = lvwVar;
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        Throwable th = (Throwable) obj;
        String str = ke00.a;
        th.getClass();
        tfj.k(this.c.d, ke00.a, "Error uploading photo", th, null, null, 24);
        this.b.C(th);
        return qgn.u(pd00.NONE);
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        je00 je00Var = this.b;
        String str = ke00.a;
        lvw lvwVar = this.c;
        ofy ofyVar = lvwVar.a;
        eaz eazVar = lvwVar.b;
        ruw ruwVar = new ruw("syncDeviceToServer", lvwVar.c);
        lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("syncDeviceToServer", ofyVar.o(), eazVar, ruwVar);
        try {
            try {
                tfj.i(lvwVar2.d, ke00.a, "syncDeviceToServer", null, 12);
                ke00.f(lvwVar2, new tc00(je00Var, (byte) 1));
                ihnVar.a();
            } catch (Exception e) {
                tfj.k(lvwVar2.d, ke00.a, "Error syncing to server", e, null, null, 24);
                ihnVar.b(e);
            }
            phd.k("syncDeviceToServer", ofyVar.o(), eazVar, ruwVar);
        } catch (Throwable th) {
            phd.k("syncDeviceToServer", ofyVar.o(), eazVar, lvwVar2.c);
            throw th;
        }
    }
}

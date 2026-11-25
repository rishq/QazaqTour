package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pa3 implements ho8 {
    public final mgq b;

    public pa3(mgq mgqVar) {
        mgqVar.getClass();
        this.b = mgqVar;
    }

    @Override // defpackage.ho8
    public final void onDestroy(l8i l8iVar) {
        mgq mgqVar = this.b;
        ofy ofyVar = mgqVar.e;
        tfj.b(ofyVar.a(), "PlayBillingClientManager", "closeConnection", null, 12);
        try {
            mgqVar.g().b();
        } catch (Exception e) {
            tfj.k(ofyVar.a(), "PlayBillingClientManager", "Error closing connection", e, null, null, 24);
        }
    }
}

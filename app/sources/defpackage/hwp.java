package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hwp implements jwp {
    public static final /* synthetic */ dgh[] d = {new khl(hwp.class, "permissionPrompted", "getPermissionPrompted()Z", 0)};
    public final uvp b;
    public final v0s c;

    public hwp(ozq ozqVar) {
        ozqVar.getClass();
        uvp uvpVar = uvp.READ_EXTERNAL_STORAGE;
        this.b = uvpVar;
        this.c = ozqVar.c(new ewp(uvpVar.getPermissionString()), Boolean.FALSE, kzq.Commit);
    }

    @Override // defpackage.jwp
    public final boolean a() {
        return ((Boolean) this.c.getValue(this, d[0])).booleanValue();
    }

    @Override // defpackage.jwp
    public final uvp b() {
        return this.b;
    }

    @Override // defpackage.jwp
    public final void d(boolean z) {
        this.c.setValue(this, d[0], Boolean.valueOf(z));
    }
}

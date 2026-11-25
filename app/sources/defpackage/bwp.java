package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bwp implements jwp, ywp {
    public static final /* synthetic */ dgh[] f = {new khl(bwp.class, "permissionPrompted", "getPermissionPrompted()Z", 0), new khl(bwp.class, "hasPermissionPromptPreviouslyOptedOut", "getHasPermissionPromptPreviouslyOptedOut()Z", 0), new khl(bwp.class, "permissionPromptAttemptsRequest", "getPermissionPromptAttemptsRequest()I", 0)};
    public final uvp b;
    public final v0s c;
    public final v0s d;
    public final v0s e;

    public bwp(ozq ozqVar) {
        ozqVar.getClass();
        uvp uvpVar = uvp.ACCESS_FINE_LOCATION;
        this.b = uvpVar;
        ewp ewpVar = new ewp(uvpVar.getPermissionString());
        Boolean bool = Boolean.FALSE;
        kzq kzqVar = kzq.Apply;
        this.c = ozqVar.c(ewpVar, bool, kzqVar);
        this.d = ozqVar.c(new dwp(uvpVar.getPermissionString()), bool, kzqVar);
        this.e = ozqVar.c(new cwp(uvpVar.getPermissionString()), 0, kzqVar);
    }

    @Override // defpackage.jwp
    public final boolean a() {
        return ((Boolean) this.c.getValue(this, f[0])).booleanValue();
    }

    @Override // defpackage.jwp
    public final uvp b() {
        return this.b;
    }

    @Override // defpackage.jwp
    public final void c(boolean z) {
        this.d.setValue(this, f[1], Boolean.valueOf(z));
    }

    @Override // defpackage.jwp
    public final void d(boolean z) {
        this.c.setValue(this, f[0], Boolean.valueOf(z));
    }

    public final int e() {
        return ((Number) this.e.getValue(this, f[2])).intValue();
    }

    @Override // defpackage.ywp
    public final Unit n() {
        int iE = e() + 1;
        this.e.setValue(this, f[2], Integer.valueOf(iE));
        return Unit.a;
    }
}

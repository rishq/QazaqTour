package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zvp implements jwp, ywp {
    public static final /* synthetic */ dgh[] e = {new khl(zvp.class, "permissionPrompted", "getPermissionPrompted()Z", 0), new khl(zvp.class, "permissionPromptAttemptsRequest", "getPermissionPromptAttemptsRequest()I", 0)};
    public final uvp b;
    public final v0s c;
    public final v0s d;

    public zvp(ozq ozqVar) {
        ozqVar.getClass();
        uvp uvpVar = uvp.ACTIVITY_RECOGNITION;
        this.b = uvpVar;
        ewp ewpVar = new ewp(uvpVar.getPermissionString());
        Boolean bool = Boolean.FALSE;
        kzq kzqVar = kzq.Apply;
        this.c = ozqVar.c(ewpVar, bool, kzqVar);
        this.d = ozqVar.c(new cwp(uvpVar.getPermissionString()), 0, kzqVar);
    }

    @Override // defpackage.jwp
    public final boolean a() {
        return ((Boolean) this.c.getValue(this, e[0])).booleanValue();
    }

    @Override // defpackage.jwp
    public final uvp b() {
        return this.b;
    }

    @Override // defpackage.jwp
    public final void d(boolean z) {
        this.c.setValue(this, e[0], Boolean.valueOf(z));
    }

    @Override // defpackage.ywp
    public final Unit n() {
        dgh[] dghVarArr = e;
        dgh dghVar = dghVarArr[1];
        v0s v0sVar = this.d;
        v0sVar.setValue(this, dghVarArr[1], Integer.valueOf(((Number) v0sVar.getValue(this, dghVar)).intValue() + 1));
        return Unit.a;
    }
}

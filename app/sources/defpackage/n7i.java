package defpackage;

import com.qazaqtour.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n7i implements ho8, azj {
    public final al5 b;
    public final zyj c;
    public final v2y d;

    public n7i(l8i l8iVar, hm2 hm2Var, sfk sfkVar, cgn cgnVar, v1k v1kVar, j1k j1kVar, xi50 xi50Var) {
        sfkVar.getClass();
        cgnVar.getClass();
        v1kVar.getClass();
        j1kVar.getClass();
        al5 al5Var = new al5();
        this.b = al5Var;
        this.c = new zyj(hm2Var, sfkVar, cgnVar, v1kVar, j1kVar, al5Var, null, xi50Var);
        l8iVar.getLifecycle().a(this);
        this.d = myh.b(new rog(this, (byte) 12));
    }

    @Override // defpackage.azj
    public final qin b(MapIdentifier mapIdentifier) {
        mapIdentifier.getClass();
        return ((jb6) this.d.getValue()).b(mapIdentifier);
    }

    @Override // defpackage.ho8
    public final void onPause(l8i l8iVar) {
        this.b.d();
        this.c.a();
    }

    @Override // defpackage.ho8
    public final void onResume(l8i l8iVar) {
        l8iVar.getClass();
        this.c.b(this.b);
    }
}

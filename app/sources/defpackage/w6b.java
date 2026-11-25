package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w6b implements i2v {
    public final /* synthetic */ vhi b;
    public final /* synthetic */ uhl c;

    public w6b(vhi vhiVar, uhl uhlVar) {
        this.b = vhiVar;
        this.c = uhlVar;
    }

    @Override // defpackage.i2v
    public final void C5() {
        this.b.j((String) this.c.getValue());
    }

    @Override // defpackage.i2v
    public final void M1() {
        e6x e6xVar = (e6x) this.b.j;
        Boolean boolValueOf = Boolean.valueOf(!((Boolean) e6xVar.getValue()).booleanValue());
        e6xVar.getClass();
        e6xVar.m(null, boolValueOf);
    }

    @Override // defpackage.i2v
    public final void z0() {
        uhl uhlVar = this.c;
        uhlVar.setValue("");
        this.b.j((String) uhlVar.getValue());
    }

    @Override // defpackage.i2v
    public final void z2(String str) {
        uhl uhlVar = this.c;
        uhlVar.setValue(str);
        this.b.j((String) uhlVar.getValue());
    }

    @Override // defpackage.i2v
    public final void T(boolean z) {
    }
}

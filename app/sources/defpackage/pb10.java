package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pb10 implements egh {
    public static final pb10 b = new pb10();
    public final /* synthetic */ mgn a = new mgn("kotlin.Unit", Unit.a);

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        this.a.deserialize(xh8Var);
        return Unit.a;
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return this.a.getDescriptor();
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        Unit unit = (Unit) obj;
        unit.getClass();
        this.a.serialize(taaVar, unit);
    }
}

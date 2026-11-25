package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ob20 implements egh {
    public static final ob20 a = new ob20();
    public static final i5r b = new i5r("kotlin.uuid.Uuid", e5r.C);

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        return lwi.e0(xh8Var.B());
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mb20 mb20Var = (mb20) obj;
        mb20Var.getClass();
        taaVar.G(mb20Var.toString());
    }
}

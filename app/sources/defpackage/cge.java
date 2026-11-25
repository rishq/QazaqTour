package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cge implements egh {
    public static final cge a = new cge();
    public static final i5r b = ut3.P("GatedAppFeature", e5r.C);

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strB = xh8Var.B();
        bge.Companion.getClass();
        bge bgeVarA = see.a(strB);
        return bgeVarA == null ? afe.b : bgeVarA;
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        bge bgeVar = (bge) obj;
        bgeVar.getClass();
        taaVar.G(bgeVar.getSerializedName());
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class om2 implements egh {
    public static final om2 a = new om2();
    public static final i5r b = ut3.P("AuthenticationMethod", e5r.C);

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strB = xh8Var.B();
        nm2.Companion.getClass();
        return im2.a(strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        nm2 nm2Var = (nm2) obj;
        taaVar.G(nm2Var != null ? nm2Var.getValue() : "UNKNOWN");
    }
}

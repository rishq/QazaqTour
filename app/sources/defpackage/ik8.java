package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ik8 implements egh {
    public static final ik8 a = new ik8();
    public static final i5r b = ut3.P("DeeplinkUri", e5r.C);

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strB = xh8Var.B();
        hk8.Companion.getClass();
        hk8 hk8VarA = ek8.a(strB);
        if (hk8VarA != null) {
            return hk8VarA;
        }
        lr6.h("Failed to parse DeeplinkUri from: ".concat(strB));
        return null;
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        hk8 hk8Var = (hk8) obj;
        hk8Var.getClass();
        taaVar.G(hk8Var.a());
    }
}

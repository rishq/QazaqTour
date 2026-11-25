package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ql9 implements egh {
    public static final ql9 a = new ql9();
    public static final i5r b = new i5r("kotlin.Double", e5r.x);

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        return Double.valueOf(xh8Var.s());
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        taaVar.f(((Number) obj).doubleValue());
    }
}

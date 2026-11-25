package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o9h implements egh {
    public static final o9h a = new o9h();
    public static final gmv b = ut3.V("kotlinx.serialization.json.JsonElement", vuq.u, new emv[0], new j0b(10));

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        return oo3.p(xh8Var).h();
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        k9h k9hVar = (k9h) obj;
        k9hVar.getClass();
        oo3.q(taaVar);
        if (k9hVar instanceof hah) {
            taaVar.v(kah.a, k9hVar);
            return;
        }
        if (k9hVar instanceof bah) {
            taaVar.v(dah.a, k9hVar);
        } else if (k9hVar instanceof w8h) {
            taaVar.v(y8h.a, k9hVar);
        } else {
            k530.a();
        }
    }
}

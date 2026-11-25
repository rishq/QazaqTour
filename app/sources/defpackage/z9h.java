package defpackage;

import kotlinx.serialization.json.JsonDecodingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z9h implements egh {
    public static final z9h a = new z9h();
    public static final gmv b = ut3.W("kotlinx.serialization.json.JsonNull", kmv.u, new emv[0]);

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        oo3.p(xh8Var);
        if (xh8Var.D()) {
            throw new JsonDecodingException(ut3.p0(-1, "Expected 'null' literal", null, null, null), "Expected 'null' literal");
        }
        return y9h.INSTANCE;
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ((y9h) obj).getClass();
        oo3.q(taaVar);
        taaVar.u();
    }
}

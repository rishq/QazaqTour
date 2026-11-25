package defpackage;

import kotlinx.serialization.json.JsonDecodingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kah implements egh {
    public static final kah a = new kah();
    public static final gmv b = ut3.W("kotlinx.serialization.json.JsonPrimitive", e5r.C, new emv[0]);

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        h9h h9hVarP = oo3.p(xh8Var);
        k9h k9hVarH = h9hVarP.h();
        if (k9hVarH instanceof hah) {
            return (hah) k9hVarH;
        }
        String strG = fbu.g(tos.a, k9hVarH.getClass(), new StringBuilder("Unexpected JSON element, expected JsonPrimitive, had "));
        throw new JsonDecodingException(ut3.p0(-1, strG, null, null, h9hVarP.d().a.m ? ut3.C0(-1, k9hVarH.toString()).toString() : null), strG);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        hah hahVar = (hah) obj;
        hahVar.getClass();
        oo3.q(taaVar);
        if (hahVar instanceof y9h) {
            taaVar.v(z9h.a, y9h.INSTANCE);
        } else {
            taaVar.v(w9h.a, (v9h) hahVar);
        }
    }
}

package defpackage;

import io.ktor.http.LinkHeader;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lka implements egh {
    public static final lka a = new lka();
    public static final emv b = nla.Companion.serializer().getDescriptor();

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strK = null;
        h9h h9hVar = xh8Var instanceof h9h ? (h9h) xh8Var : null;
        if (h9hVar == null) {
            return (nla) nla.Companion.serializer().deserialize(xh8Var);
        }
        k9h k9hVarH = h9hVar.h();
        try {
            return (nla) h9hVar.d().a(nla.Companion.serializer(), k9hVarH);
        } catch (SerializationException e) {
            bah bahVar = k9hVarH instanceof bah ? (bah) k9hVarH : null;
            k9h k9hVar = bahVar != null ? (k9h) bahVar.get(LinkHeader.Parameters.Type) : null;
            hah hahVar = k9hVar instanceof hah ? (hah) k9hVar : null;
            if (hahVar != null) {
                cmg cmgVar = l9h.a;
                if (!(hahVar instanceof y9h)) {
                    strK = hahVar.k();
                }
            }
            return new mla(strK, e);
        }
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        nla nlaVar = (nla) obj;
        nlaVar.getClass();
        taaVar.v(nla.Companion.serializer(), nlaVar);
    }
}

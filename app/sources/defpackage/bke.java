package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bke implements egh {
    public static final bke a = new bke();
    public static final egh b;
    public static final emv c;

    static {
        egh eghVarSerializer = txb.Companion.serializer();
        b = eghVarSerializer;
        c = eghVarSerializer.getDescriptor();
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        h9h h9hVar = (h9h) xh8Var;
        k9h k9hVarH = h9hVar.h();
        if (k9hVarH instanceof bah) {
            return (txb) h9hVar.d().a(b, k9hVarH);
        }
        return null;
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return c;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        txb txbVar = (txb) obj;
        if (txbVar != null) {
            taaVar.v(b, txbVar);
        } else {
            taaVar.u();
        }
    }
}

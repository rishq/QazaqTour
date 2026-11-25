package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dah implements egh {
    public static final dah a = new dah();
    public static final cah b = cah.b;

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        oo3.p(xh8Var);
        cn3.q0(adx.a);
        return new bah((Map) cn3.j(gdx.a, o9h.a).deserialize(xh8Var));
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        bah bahVar = (bah) obj;
        bahVar.getClass();
        oo3.q(taaVar);
        cn3.q0(adx.a);
        cn3.j(gdx.a, o9h.a).serialize(taaVar, bahVar);
    }
}

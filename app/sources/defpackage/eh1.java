package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class eh1 implements egh {
    public static final eh1 a = new eh1();
    public static final egh b = k9h.Companion.serializer();

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        return wva.a((k9h) xh8Var.f(b));
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return ut3.Q("Any", b.getDescriptor());
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        taaVar.v(b, wva.c(obj));
    }
}

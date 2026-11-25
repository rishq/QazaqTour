package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b8w implements egh {
    public static final b8w a = new b8w();
    public static final i5r b = new i5r("kotlin.Short", e5r.B);

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        return Short.valueOf(xh8Var.p());
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        taaVar.w(((Number) obj).shortValue());
    }
}

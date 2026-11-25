package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j610 implements egh {
    public static final j610 a = new j610();
    public static final cmg b;

    static {
        dug.a.getClass();
        b = isg.j(sug.a, "kotlin.UInt");
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        return new f610(xh8Var.m(b).k());
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        taaVar.i(b).E(((f610) obj).b);
    }
}

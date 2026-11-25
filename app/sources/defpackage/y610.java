package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y610 implements egh {
    public static final y610 a = new y610();
    public static final cmg b;

    static {
        a8w.a.getClass();
        b = isg.j(b8w.a, "kotlin.UShort");
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        return new u610(xh8Var.m(b).p());
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        taaVar.i(b).w(((u610) obj).b);
    }
}

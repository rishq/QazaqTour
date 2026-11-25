package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p610 implements egh {
    public static final p610 a = new p610();
    public static final cmg b;

    static {
        uij.a.getClass();
        b = isg.j(ojj.a, "kotlin.ULong");
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        return new l610(xh8Var.m(b).o());
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        taaVar.i(b).r(((l610) obj).b);
    }
}

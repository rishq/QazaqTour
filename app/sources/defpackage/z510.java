package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z510 implements egh {
    public static final z510 a = new z510();
    public static final cmg b;

    static {
        jr3.a.getClass();
        b = isg.j(lr3.a, "kotlin.UByte");
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        return new v510(xh8Var.m(b).F());
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        taaVar.i(b).h(((v510) obj).b);
    }
}

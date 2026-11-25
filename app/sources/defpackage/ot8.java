package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ot8 implements zhe {
    public static final ot8 a;
    private static final emv descriptor;

    static {
        ot8 ot8Var = new ot8();
        a = ot8Var;
        cmg cmgVar = new cmg("com.qazaqtour.base.units.Degrees", ot8Var);
        cmgVar.k("value", false);
        descriptor = cmgVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ql9.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        return new qt8(xh8Var.m(descriptor).s());
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        double d = ((qt8) obj).a;
        taa taaVarI = taaVar.i(descriptor);
        if (taaVarI == null) {
            return;
        }
        taaVarI.f(d);
    }
}

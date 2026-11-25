package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cr10 implements zhe {
    public static final cr10 a;
    private static final emv descriptor;

    static {
        cr10 cr10Var = new cr10();
        a = cr10Var;
        cmg cmgVar = new cmg("com.qazaqtour.infra.auth.qazaqtour.data.UserAuth.UserRemoteId", cr10Var);
        cmgVar.k("value", false);
        descriptor = cmgVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ojj.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        return new er10(xh8Var.m(descriptor).o());
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        long j = ((er10) obj).a;
        taa taaVarI = taaVar.i(descriptor);
        if (taaVarI == null) {
            return;
        }
        taaVarI.r(j);
    }
}

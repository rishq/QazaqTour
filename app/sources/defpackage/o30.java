package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o30 implements zhe {
    public static final o30 a;
    private static final emv descriptor;

    static {
        o30 o30Var = new o30();
        a = o30Var;
        cmg cmgVar = new cmg("com.alltrails.base.ids.AlltrailsIdentity.Challenge.ChallengeId", o30Var);
        cmgVar.k("id", false);
        descriptor = cmgVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ojj.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        return new q30(xh8Var.m(descriptor).o());
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        long j = ((q30) obj).a;
        taa taaVarI = taaVar.i(descriptor);
        if (taaVarI == null) {
            return;
        }
        taaVarI.r(j);
    }
}

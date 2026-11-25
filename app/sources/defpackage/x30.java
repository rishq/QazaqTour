package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x30 implements zhe {
    public static final x30 a;
    private static final emv descriptor;

    static {
        x30 x30Var = new x30();
        a = x30Var;
        cmg cmgVar = new cmg("com.alltrails.base.ids.AlltrailsIdentity.User.CanonicalUuid", x30Var);
        cmgVar.k("id", false);
        descriptor = cmgVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ob20.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        mb20 mb20Var = (mb20) xh8Var.m(descriptor).f(ob20.a);
        mb20Var.getClass();
        return new z30(mb20Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mb20 mb20Var = ((z30) obj).a;
        mb20Var.getClass();
        taa taaVarI = taaVar.i(descriptor);
        if (taaVarI == null) {
            return;
        }
        taaVarI.v(ob20.a, mb20Var);
    }
}

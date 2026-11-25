package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f20 implements zhe {
    public static final f20 a;
    private static final emv descriptor;

    static {
        f20 f20Var = new f20();
        a = f20Var;
        cmg cmgVar = new cmg("com.qazaqtour.infra.purchases.domain.subscription.QazaqTourSubscription.OfferId", f20Var);
        cmgVar.k("value", false);
        descriptor = cmgVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{gdx.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strB = xh8Var.m(descriptor).B();
        strB.getClass();
        return new h20(strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        String str = ((h20) obj).a;
        str.getClass();
        taa taaVarI = taaVar.i(descriptor);
        if (taaVarI == null) {
            return;
        }
        taaVarI.G(str);
    }
}

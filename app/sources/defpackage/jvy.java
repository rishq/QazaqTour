package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jvy implements zhe {
    public static final jvy a;
    private static final emv descriptor;

    static {
        jvy jvyVar = new jvy();
        a = jvyVar;
        cmg cmgVar = new cmg("com.qazaqtour.base.time.Timestamp", jvyVar);
        cmgVar.k("millis", false);
        descriptor = cmgVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ojj.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        return new ovy(xh8Var.m(descriptor).o());
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        long j = ((ovy) obj).b;
        taa taaVarI = taaVar.i(descriptor);
        if (taaVarI == null) {
            return;
        }
        taaVarI.r(j);
    }
}

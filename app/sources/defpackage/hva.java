package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hva implements zhe {
    public static final hva a;
    private static final /* synthetic */ qjq descriptor;

    static {
        hva hvaVar = new hva();
        a = hvaVar;
        descriptor = new qjq("com.amplitude.experiment.evaluation.EvaluationContext", hvaVar, 0);
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[0];
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int iY;
        qjq qjqVar = descriptor;
        zk5 zk5VarB = xh8Var.b(qjqVar);
        if ((zk5VarB instanceof q78) || (iY = zk5VarB.y(qjqVar)) == -1) {
            zk5VarB.a(qjqVar);
            return new jva(0);
        }
        lr6.g(iY);
        return null;
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ((jva) obj).getClass();
        qjq qjqVar = descriptor;
        taaVar.b(qjqVar).a(qjqVar);
    }

    @Override // defpackage.zhe
    public final egh[] typeParametersSerializers() {
        return isg.f;
    }
}

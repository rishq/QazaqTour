package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ky00 implements zhe {
    public static final ky00 a;
    private static final emv descriptor;

    static {
        ky00 ky00Var = new ky00();
        a = ky00Var;
        qjq qjqVar = new qjq("com.qazaqtour.feature.trip.assistant.data.model.TripPlannerTaskResponse.Completed.Error.Result", ky00Var, 1);
        qjqVar.k("error", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(hy00.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        jy00 jy00Var;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            jy00Var = (jy00) ((ut3) zk5VarB).l(emvVar, 0, hy00.a);
        } else {
            jy00 jy00Var2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    jy00Var2 = (jy00) zk5VarB.l(emvVar, 0, hy00.a);
                    i2 = 1;
                }
            }
            jy00Var = jy00Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new my00(i, jy00Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        my00 my00Var = (my00) obj;
        my00Var.getClass();
        jy00 jy00Var = my00Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || jy00Var != null) {
            bl5VarB.q(emvVar, 0, hy00.a, jy00Var);
        }
        bl5VarB.a(emvVar);
    }
}

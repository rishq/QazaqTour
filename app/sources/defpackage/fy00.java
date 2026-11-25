package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fy00 implements zhe {
    public static final fy00 a;
    private static final emv descriptor;

    static {
        fy00 fy00Var = new fy00();
        a = fy00Var;
        qjq qjqVar = new qjq("com.alltrails.feature.trip.assistant.data.model.TripPlannerTaskResponse.Completed.Error", fy00Var, 2);
        qjqVar.k("task_id", false);
        qjqVar.k("result", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{gdx.a, cn3.V(ky00.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        my00 my00Var;
        int i;
        String strB;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            my00Var = (my00) ut3Var.l(emvVar, 1, ky00.a);
            i = 3;
        } else {
            int i2 = 0;
            boolean z = true;
            my00 my00Var2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    my00Var2 = (my00) zk5VarB.l(emvVar, 1, ky00.a);
                    i2 |= 2;
                }
            }
            my00Var = my00Var2;
            i = i2;
            strB = strJ;
        }
        zk5VarB.a(emvVar);
        return new ny00(i, strB, my00Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ny00 ny00Var = (ny00) obj;
        ny00Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = ny00Var.a;
        my00 my00Var = ny00Var.b;
        bl5VarB.p(emvVar, 0, str);
        if (bl5VarB.e(emvVar) || my00Var != null) {
            bl5VarB.q(emvVar, 1, ky00.a, my00Var);
        }
        bl5VarB.a(emvVar);
    }
}

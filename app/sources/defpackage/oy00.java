package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class oy00 implements zhe {
    public static final oy00 a;
    private static final emv descriptor;

    static {
        oy00 oy00Var = new oy00();
        a = oy00Var;
        qjq qjqVar = new qjq("com.alltrails.feature.trip.assistant.data.model.TripPlannerTaskResponse.Completed.Success", oy00Var, 2);
        qjqVar.k("task_id", false);
        qjqVar.k("result", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{gdx.a, cn3.V(ty00.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        vy00 vy00Var;
        int i;
        String strB;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            vy00Var = (vy00) ut3Var.l(emvVar, 1, ty00.a);
            i = 3;
        } else {
            int i2 = 0;
            boolean z = true;
            vy00 vy00Var2 = null;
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
                    vy00Var2 = (vy00) zk5VarB.l(emvVar, 1, ty00.a);
                    i2 |= 2;
                }
            }
            vy00Var = vy00Var2;
            i = i2;
            strB = strJ;
        }
        zk5VarB.a(emvVar);
        return new zy00(i, strB, vy00Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        zy00 zy00Var = (zy00) obj;
        zy00Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = zy00Var.a;
        vy00 vy00Var = zy00Var.b;
        bl5VarB.p(emvVar, 0, str);
        if (bl5VarB.e(emvVar) || vy00Var != null) {
            bl5VarB.q(emvVar, 1, ty00.a, vy00Var);
        }
        bl5VarB.a(emvVar);
    }
}

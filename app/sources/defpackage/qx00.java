package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qx00 implements zhe {
    public static final qx00 a;
    private static final emv descriptor;

    static {
        qx00 qx00Var = new qx00();
        a = qx00Var;
        qjq qjqVar = new qjq("com.qazaqtour.feature.trip.assistant.data.model.TripPlannerItinerariesResponse.Itinerary", qx00Var, 3);
        qjqVar.k("task_id", false);
        qjqVar.k("trip_name", true);
        qjqVar.k("created_at", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, cn3.V(gdxVar), gdxVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strB;
        String str;
        String strB2;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB2 = ut3Var.B();
            str = (String) ut3Var.l(emvVar, 1, gdx.a);
            strB = ut3Var.B();
            i = 7;
        } else {
            int i2 = 0;
            boolean z = true;
            String strJ = null;
            String str2 = null;
            String strJ2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ2 = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    str2 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    strJ = zk5VarB.j(emvVar, 2);
                    i2 |= 4;
                }
            }
            strB = strJ;
            str = str2;
            strB2 = strJ2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new sx00(strB2, i, str, strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        sx00 sx00Var = (sx00) obj;
        sx00Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = sx00Var.a;
        String str2 = sx00Var.b;
        bl5VarB.p(emvVar, 0, str);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str2);
        }
        bl5VarB.p(emvVar, 2, sx00Var.c);
        bl5VarB.a(emvVar);
    }
}

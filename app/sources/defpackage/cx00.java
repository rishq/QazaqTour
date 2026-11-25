package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cx00 implements zhe {
    public static final cx00 a;
    private static final emv descriptor;

    static {
        cx00 cx00Var = new cx00();
        a = cx00Var;
        qjq qjqVar = new qjq("com.alltrails.feature.trip.assistant.data.model.TripPlannerCreateRequest", cx00Var, 4);
        qjqVar.k("prompt_params", true);
        qjqVar.k("thinking", true);
        qjqVar.k("model", true);
        qjqVar.k("planner_instructions", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V(vx00.a);
        gdx gdxVar = gdx.a;
        return new egh[]{eghVarV, ig3.a, cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        xx00 xx00Var;
        String str;
        String str2;
        boolean z;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            xx00 xx00Var2 = (xx00) ut3Var.l(emvVar, 0, vx00.a);
            boolean zV = ut3Var.v();
            gdx gdxVar = gdx.a;
            String str3 = (String) ut3Var.l(emvVar, 2, gdxVar);
            xx00Var = xx00Var2;
            str = (String) ut3Var.l(emvVar, 3, gdxVar);
            str2 = str3;
            z = zV;
            i = 15;
        } else {
            boolean z2 = true;
            boolean zE = false;
            int i2 = 0;
            xx00 xx00Var3 = null;
            String str4 = null;
            String str5 = null;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z2 = false;
                } else if (iY == 0) {
                    xx00Var3 = (xx00) zk5VarB.l(emvVar, 0, vx00.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    zE = zk5VarB.E(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    str5 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    str4 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                    i2 |= 8;
                }
            }
            xx00Var = xx00Var3;
            str = str4;
            str2 = str5;
            z = zE;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new ex00(i, xx00Var, z, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ex00 ex00Var = (ex00) obj;
        ex00Var.getClass();
        String str = ex00Var.d;
        String str2 = ex00Var.c;
        boolean z = ex00Var.b;
        xx00 xx00Var = ex00Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || xx00Var != null) {
            bl5VarB.q(emvVar, 0, vx00.a, xx00Var);
        }
        if (bl5VarB.e(emvVar) || z) {
            bl5VarB.j(emvVar, 1, z);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}

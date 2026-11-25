package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qh00 implements zhe {
    public static final qh00 a;
    private static final emv descriptor;

    static {
        qh00 qh00Var = new qh00();
        a = qh00Var;
        qjq qjqVar = new qjq("com.qazaqtour.explore.search.data.model.response.TrailRecommendationResponseApiModel", qh00Var, 2);
        qjqVar.k("meta", true);
        qjqVar.k("recommendation", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(sh00.a), cn3.V(vi00.a.INSTANCE)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        uh00 uh00Var;
        vi00 vi00Var;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            uh00Var = (uh00) ut3Var.l(emvVar, 0, sh00.a);
            vi00Var = (vi00) ut3Var.l(emvVar, 1, vi00.a.INSTANCE);
            i = 3;
        } else {
            uh00 uh00Var2 = null;
            vi00 vi00Var2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    uh00Var2 = (uh00) zk5VarB.l(emvVar, 0, sh00.a);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    vi00Var2 = (vi00) zk5VarB.l(emvVar, 1, vi00.a.INSTANCE);
                    i2 |= 2;
                }
            }
            uh00Var = uh00Var2;
            vi00Var = vi00Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new vh00(i, uh00Var, vi00Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        vh00 vh00Var = (vh00) obj;
        vh00Var.getClass();
        vi00 vi00Var = vh00Var.b;
        uh00 uh00Var = vh00Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || uh00Var != null) {
            bl5VarB.q(emvVar, 0, sh00.a, uh00Var);
        }
        if (bl5VarB.e(emvVar) || vi00Var != null) {
            bl5VarB.q(emvVar, 1, vi00.a.INSTANCE, vi00Var);
        }
        bl5VarB.a(emvVar);
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jln implements zhe {
    public static final jln a;
    private static final emv descriptor;

    static {
        jln jlnVar = new jln();
        a = jlnVar;
        qjq qjqVar = new qjq("com.qazaqtour.observations.data.models.ObservationApiResponse.Trail", jlnVar, 5);
        qjqVar.k("trailId", true);
        qjqVar.k("name", true);
        qjqVar.k("rating", true);
        qjqVar.k("difficulty", true);
        qjqVar.k("distance", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V(ojj.a);
        egh eghVarV2 = cn3.V(gdx.a);
        ql9 ql9Var = ql9.a;
        return new egh[]{eghVarV, eghVarV2, cn3.V(ql9Var), cn3.V(sug.a), cn3.V(ql9Var)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Long l;
        Integer num;
        Double d;
        Double d2;
        String str;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            Long l2 = (Long) ut3Var.l(emvVar, 0, ojj.a);
            String str2 = (String) ut3Var.l(emvVar, 1, gdx.a);
            ql9 ql9Var = ql9.a;
            Double d3 = (Double) ut3Var.l(emvVar, 2, ql9Var);
            l = l2;
            num = (Integer) ut3Var.l(emvVar, 3, sug.a);
            d = (Double) ut3Var.l(emvVar, 4, ql9Var);
            d2 = d3;
            str = str2;
            i = 31;
        } else {
            boolean z = true;
            int i2 = 0;
            Long l3 = null;
            Integer num2 = null;
            Double d4 = null;
            Double d5 = null;
            String str3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    l3 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    str3 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    d5 = (Double) zk5VarB.l(emvVar, 2, ql9.a);
                    i2 |= 4;
                } else if (iY == 3) {
                    num2 = (Integer) zk5VarB.l(emvVar, 3, sug.a);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return null;
                    }
                    d4 = (Double) zk5VarB.l(emvVar, 4, ql9.a);
                    i2 |= 16;
                }
            }
            l = l3;
            num = num2;
            d = d4;
            d2 = d5;
            str = str3;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new lln(i, l, str, d2, num, d);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        lln llnVar = (lln) obj;
        llnVar.getClass();
        Double d = llnVar.e;
        Integer num = llnVar.d;
        Double d2 = llnVar.c;
        String str = llnVar.b;
        Long l = llnVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 0, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || d2 != null) {
            bl5VarB.q(emvVar, 2, ql9.a, d2);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 3, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 4, ql9.a, d);
        }
        bl5VarB.a(emvVar);
    }
}

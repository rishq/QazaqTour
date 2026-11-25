package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hkn implements zhe {
    public static final hkn a;
    private static final emv descriptor;

    static {
        hkn hknVar = new hkn();
        a = hknVar;
        qjq qjqVar = new qjq("com.qazaqtour.observations.data.models.ObservationApiRequest", hknVar, 6);
        qjqVar.k("latitude", true);
        qjqVar.k("longitude", true);
        qjqVar.k("elevation", true);
        qjqVar.k("datetime", true);
        qjqVar.k("trailId", true);
        qjqVar.k("maxFree", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ql9 ql9Var = ql9.a;
        egh eghVarV = cn3.V(ql9Var);
        egh eghVarV2 = cn3.V(ql9Var);
        egh eghVarV3 = cn3.V(ql9Var);
        ojj ojjVar = ojj.a;
        return new egh[]{eghVarV, eghVarV2, eghVarV3, cn3.V(ojjVar), cn3.V(ojjVar), cn3.V(sug.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Double d;
        Integer num;
        Long l;
        Long l2;
        int i;
        Double d2;
        Double d3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ql9 ql9Var = ql9.a;
            ut3 ut3Var = (ut3) zk5VarB;
            Double d4 = (Double) ut3Var.l(emvVar, 0, ql9Var);
            Double d5 = (Double) ut3Var.l(emvVar, 1, ql9Var);
            Double d6 = (Double) ut3Var.l(emvVar, 2, ql9Var);
            ojj ojjVar = ojj.a;
            Long l3 = (Long) ut3Var.l(emvVar, 3, ojjVar);
            Long l4 = (Long) ut3Var.l(emvVar, 4, ojjVar);
            d = d6;
            num = (Integer) ut3Var.l(emvVar, 5, sug.a);
            l = l3;
            l2 = l4;
            i = 63;
            d2 = d5;
            d3 = d4;
        } else {
            Double d7 = null;
            Integer num2 = null;
            Long l5 = null;
            Long l6 = null;
            Double d8 = null;
            Double d9 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        d9 = (Double) zk5VarB.l(emvVar, 0, ql9.a);
                        i2 |= 1;
                        break;
                    case 1:
                        d8 = (Double) zk5VarB.l(emvVar, 1, ql9.a);
                        i2 |= 2;
                        break;
                    case 2:
                        d7 = (Double) zk5VarB.l(emvVar, 2, ql9.a);
                        i2 |= 4;
                        break;
                    case 3:
                        l5 = (Long) zk5VarB.l(emvVar, 3, ojj.a);
                        i2 |= 8;
                        break;
                    case 4:
                        l6 = (Long) zk5VarB.l(emvVar, 4, ojj.a);
                        i2 |= 16;
                        break;
                    case 5:
                        num2 = (Integer) zk5VarB.l(emvVar, 5, sug.a);
                        i2 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            d = d7;
            num = num2;
            l = l5;
            l2 = l6;
            i = i2;
            d2 = d8;
            d3 = d9;
        }
        zk5VarB.a(emvVar);
        return new jkn(i, d3, d2, d, l, l2, num);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        jkn jknVar = (jkn) obj;
        jknVar.getClass();
        Integer num = jknVar.f;
        Long l = jknVar.e;
        Long l2 = jknVar.d;
        Double d = jknVar.c;
        Double d2 = jknVar.b;
        Double d3 = jknVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || d3 != null) {
            bl5VarB.q(emvVar, 0, ql9.a, d3);
        }
        if (bl5VarB.e(emvVar) || d2 != null) {
            bl5VarB.q(emvVar, 1, ql9.a, d2);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 2, ql9.a, d);
        }
        if (bl5VarB.e(emvVar) || l2 != null) {
            bl5VarB.q(emvVar, 3, ojj.a, l2);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 4, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 5, sug.a, num);
        }
        bl5VarB.a(emvVar);
    }
}

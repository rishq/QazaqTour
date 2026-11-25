package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class nr00 implements zhe {
    public static final nr00 a;
    private static final emv descriptor;

    static {
        nr00 nr00Var = new nr00();
        a = nr00Var;
        qjq qjqVar = new qjq("com.alltrails.shared.page.ui.data.envelope.TrendingTopSightPhotosEventPropertiesDto", nr00Var, 3);
        qjqVar.k("pageSlug", true);
        qjqVar.k("photoCount", true);
        qjqVar.k("trailCount", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V(gdx.a);
        ojj ojjVar = ojj.a;
        return new egh[]{eghVarV, cn3.V(ojjVar), cn3.V(ojjVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        Long l;
        Long l2;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            str = (String) ut3Var.l(emvVar, 0, gdx.a);
            ojj ojjVar = ojj.a;
            l2 = (Long) ut3Var.l(emvVar, 1, ojjVar);
            l = (Long) ut3Var.l(emvVar, 2, ojjVar);
            i = 7;
        } else {
            String str2 = null;
            Long l3 = null;
            Long l4 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str2 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    l4 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    l3 = (Long) zk5VarB.l(emvVar, 2, ojj.a);
                    i2 |= 4;
                }
            }
            str = str2;
            l = l3;
            l2 = l4;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new pr00(i, l2, l, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        pr00 pr00Var = (pr00) obj;
        pr00Var.getClass();
        Long l = pr00Var.c;
        Long l2 = pr00Var.b;
        String str = pr00Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || l2 != null) {
            bl5VarB.q(emvVar, 1, ojj.a, l2);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 2, ojj.a, l);
        }
        bl5VarB.a(emvVar);
    }
}

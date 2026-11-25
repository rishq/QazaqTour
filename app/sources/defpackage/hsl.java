package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hsl implements zhe {
    public static final hsl a;
    private static final emv descriptor;

    static {
        hsl hslVar = new hsl();
        a = hslVar;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.NavigationEntry.Navigator", hslVar, 5);
        qjqVar.k("actionType", false);
        qjqVar.k("trailId", false);
        qjqVar.k("entryPoint", false);
        qjqVar.k("tooltipId", false);
        qjqVar.k("mapRemoteId", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = ksl.g;
        ojj ojjVar = ojj.a;
        return new egh[]{cn3.V((egh) xvhVarArr[0].getValue()), cn3.V(ojjVar), xvhVarArr[2].getValue(), cn3.V(gdx.a), cn3.V(ojjVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        mm0 mm0Var;
        jsl jslVar;
        String str;
        Long l;
        int i;
        Long l2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = ksl.g;
        int i2 = 0;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            jsl jslVar2 = (jsl) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            ojj ojjVar = ojj.a;
            Long l3 = (Long) ut3Var.l(emvVar, 1, ojjVar);
            mm0Var = (mm0) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            jslVar = jslVar2;
            str = (String) ut3Var.l(emvVar, 3, gdx.a);
            l = (Long) ut3Var.l(emvVar, 4, ojjVar);
            i = 31;
            l2 = l3;
        } else {
            int i3 = 1;
            int i4 = 0;
            mm0 mm0Var2 = null;
            jsl jslVar3 = null;
            String str2 = null;
            Long l4 = null;
            Long l5 = null;
            while (i3 != 0) {
                obj = obj;
                int iY = zk5VarB.y(emvVar);
                int i5 = i2;
                if (iY == -1) {
                    i2 = i5;
                    i3 = i2;
                } else if (iY != 0) {
                    if (iY == 1) {
                        l5 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                        i4 |= 2;
                    } else if (iY == 2) {
                        mm0Var2 = (mm0) zk5VarB.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), mm0Var2);
                        i4 |= 4;
                    } else if (iY == 3) {
                        str2 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i4 |= 8;
                    } else {
                        if (iY != 4) {
                            lr6.g(iY);
                            return obj;
                        }
                        l4 = (Long) zk5VarB.l(emvVar, 4, ojj.a);
                        i4 |= 16;
                    }
                    i2 = i5;
                } else {
                    jslVar3 = (jsl) zk5VarB.l(emvVar, i5, (egh) xvhVarArr[i5].getValue());
                    i4 |= 1;
                    i2 = i5;
                }
            }
            mm0Var = mm0Var2;
            jslVar = jslVar3;
            str = str2;
            l = l4;
            i = i4;
            l2 = l5;
        }
        zk5VarB.a(emvVar);
        return new ksl(i, jslVar, l2, mm0Var, str, l);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ksl kslVar = (ksl) obj;
        kslVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = ksl.g;
        egh eghVar = (egh) xvhVarArr[0].getValue();
        jsl jslVar = kslVar.b;
        Long l = kslVar.f;
        bl5VarB.q(emvVar, 0, eghVar, jslVar);
        ojj ojjVar = ojj.a;
        bl5VarB.q(emvVar, 1, ojjVar, kslVar.c);
        bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), kslVar.d);
        bl5VarB.q(emvVar, 3, gdx.a, kslVar.e);
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 4, ojjVar, l);
        }
        bl5VarB.a(emvVar);
    }
}

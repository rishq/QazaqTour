package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class usl implements zhe {
    public static final usl a;
    private static final emv descriptor;

    static {
        usl uslVar = new usl();
        a = uslVar;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.NavigationEntry.Profile", uslVar, 4);
        qjqVar.k("userRemoteId", false);
        qjqVar.k("selectedTab", false);
        qjqVar.k("child", false);
        qjqVar.k("userUuid", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = btl.f;
        return new egh[]{cn3.V(ojj.a), xvhVarArr[1].getValue(), cn3.V((egh) xvhVarArr[2].getValue()), cn3.V(x30.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        zsl zslVar;
        Long l;
        int i;
        jer jerVar;
        mb20 mb20Var;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = btl.f;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            Long l2 = (Long) ut3Var.l(emvVar, 0, ojj.a);
            jer jerVar2 = (jer) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            zsl zslVar2 = (zsl) ut3Var.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
            z30 z30Var = (z30) ut3Var.l(emvVar, 3, x30.a);
            zslVar = zslVar2;
            l = l2;
            i = 15;
            jerVar = jerVar2;
            mb20Var = z30Var != null ? z30Var.a : null;
        } else {
            boolean z = true;
            int i2 = 0;
            zsl zslVar3 = null;
            Long l3 = null;
            jer jerVar3 = null;
            mb20 mb20Var2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    l3 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    jerVar3 = (jer) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), jerVar3);
                    i2 |= 2;
                } else if (iY == 2) {
                    zslVar3 = (zsl) zk5VarB.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    z30 z30Var2 = (z30) zk5VarB.l(emvVar, 3, x30.a);
                    mb20Var2 = z30Var2 != null ? z30Var2.a : null;
                    i2 |= 8;
                }
            }
            zslVar = zslVar3;
            l = l3;
            i = i2;
            jerVar = jerVar3;
            mb20Var = mb20Var2;
        }
        zk5VarB.a(emvVar);
        return new btl(i, l, jerVar, zslVar, mb20Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        btl btlVar = (btl) obj;
        btlVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = btl.f;
        ojj ojjVar = ojj.a;
        Long l = btlVar.b;
        mb20 mb20Var = btlVar.e;
        bl5VarB.q(emvVar, 0, ojjVar, l);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), btlVar.c);
        bl5VarB.q(emvVar, 2, (egh) xvhVarArr[2].getValue(), btlVar.d);
        if (bl5VarB.e(emvVar) || mb20Var != null) {
            bl5VarB.q(emvVar, 3, x30.a, mb20Var != null ? new z30(mb20Var) : null);
        }
        bl5VarB.a(emvVar);
    }
}

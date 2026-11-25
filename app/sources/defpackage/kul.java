package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kul implements zhe {
    public static final kul a;
    private static final emv descriptor;

    static {
        kul kulVar = new kul();
        a = kulVar;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.NavigationEntry.UserStats", kulVar, 3);
        qjqVar.k("userRemoteId", false);
        qjqVar.k("achievementKey", false);
        qjqVar.k("userUuid", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ojj.a, cn3.V(gdx.a), cn3.V(x30.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        String str;
        mb20 mb20Var;
        long j;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            String str2 = (String) ut3Var.l(emvVar, 1, gdx.a);
            z30 z30Var = (z30) ut3Var.l(emvVar, 2, x30.a);
            i = 7;
            str = str2;
            mb20Var = z30Var != null ? z30Var.a : null;
            j = jO;
        } else {
            boolean z = true;
            mb20 mb20Var2 = null;
            long jR = 0;
            int i2 = 0;
            String str3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    str3 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    z30 z30Var2 = (z30) zk5VarB.l(emvVar, 2, x30.a);
                    mb20Var2 = z30Var2 != null ? z30Var2.a : null;
                    i2 |= 4;
                }
            }
            i = i2;
            str = str3;
            mb20Var = mb20Var2;
            j = jR;
        }
        zk5VarB.a(emvVar);
        return new mul(i, j, str, mb20Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mul mulVar = (mul) obj;
        mulVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        long j = mulVar.b;
        mb20 mb20Var = mulVar.d;
        bl5VarB.g(emvVar, 0, j);
        bl5VarB.q(emvVar, 1, gdx.a, mulVar.c);
        if (bl5VarB.e(emvVar) || mb20Var != null) {
            bl5VarB.q(emvVar, 2, x30.a, mb20Var != null ? new z30(mb20Var) : null);
        }
        bl5VarB.a(emvVar);
    }
}

package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mb0 implements zhe {
    public static final mb0 a;
    private static final emv descriptor;

    static {
        mb0 mb0Var = new mb0();
        a = mb0Var;
        qjq qjqVar = new qjq("header", mb0Var, 4);
        qjqVar.k(LinkHeader.Parameters.Type, true);
        qjqVar.k("full_price", true);
        qjqVar.k("trial_eligible", true);
        qjqVar.k("promo", true);
        qjqVar.l(new kb0((byte) 0));
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V(gdx.a);
        ob0 ob0Var = ob0.a;
        return new egh[]{eghVarV, cn3.V(ob0Var), cn3.V(ob0Var), cn3.V(ob0Var)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        qb0 qb0Var;
        qb0 qb0Var2;
        qb0 qb0Var3;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String str2 = (String) ut3Var.l(emvVar, 0, gdx.a);
            ob0 ob0Var = ob0.a;
            qb0 qb0Var4 = (qb0) ut3Var.l(emvVar, 1, ob0Var);
            qb0 qb0Var5 = (qb0) ut3Var.l(emvVar, 2, ob0Var);
            str = str2;
            qb0Var = (qb0) ut3Var.l(emvVar, 3, ob0Var);
            qb0Var2 = qb0Var5;
            qb0Var3 = qb0Var4;
            i = 15;
        } else {
            String str3 = null;
            qb0 qb0Var6 = null;
            qb0 qb0Var7 = null;
            qb0 qb0Var8 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str3 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    qb0Var8 = (qb0) zk5VarB.l(emvVar, 1, ob0.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    qb0Var7 = (qb0) zk5VarB.l(emvVar, 2, ob0.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    qb0Var6 = (qb0) zk5VarB.l(emvVar, 3, ob0.a);
                    i2 |= 8;
                }
            }
            str = str3;
            qb0Var = qb0Var6;
            qb0Var2 = qb0Var7;
            qb0Var3 = qb0Var8;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new rb0(i, str, qb0Var3, qb0Var2, qb0Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        rb0 rb0Var = (rb0) obj;
        rb0Var.getClass();
        qb0 qb0Var = rb0Var.d;
        qb0 qb0Var2 = rb0Var.c;
        qb0 qb0Var3 = rb0Var.b;
        String str = rb0Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || qb0Var3 != null) {
            bl5VarB.q(emvVar, 1, ob0.a, qb0Var3);
        }
        if (bl5VarB.e(emvVar) || qb0Var2 != null) {
            bl5VarB.q(emvVar, 2, ob0.a, qb0Var2);
        }
        if (bl5VarB.e(emvVar) || qb0Var != null) {
            bl5VarB.q(emvVar, 3, ob0.a, qb0Var);
        }
        bl5VarB.a(emvVar);
    }
}

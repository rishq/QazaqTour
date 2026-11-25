package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g2t implements zhe {
    public static final g2t a;
    private static final emv descriptor;

    static {
        g2t g2tVar = new g2t();
        a = g2tVar;
        qjq qjqVar = new qjq("com.alltrails.infra.purchases.domain.subscription.RenewalOffer", g2tVar, 2);
        qjqVar.k(LinkHeader.Parameters.Type, false);
        qjqVar.k("contextArea", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = j2t.c;
        return new egh[]{xvhVarArr[0].getValue(), xvhVarArr[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        f2t f2tVar;
        i2t i2tVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = j2t.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            i2tVar = (i2t) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            f2tVar = (f2t) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            f2t f2tVar2 = null;
            i2t i2tVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    i2tVar2 = (i2t) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), i2tVar2);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    f2tVar2 = (f2t) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), f2tVar2);
                    i2 |= 2;
                }
            }
            f2tVar = f2tVar2;
            i2tVar = i2tVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new j2t(i, i2tVar, f2tVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        j2t j2tVar = (j2t) obj;
        j2tVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = j2t.c;
        bl5VarB.k(emvVar, 0, (egh) xvhVarArr[0].getValue(), j2tVar.a);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), j2tVar.b);
        bl5VarB.a(emvVar);
    }
}

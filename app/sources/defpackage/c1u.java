package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c1u implements zhe {
    public static final c1u a;
    private static final emv descriptor;

    static {
        c1u c1uVar = new c1u();
        a = c1uVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.domain.draft.RouteHandleDraft", c1uVar, 4);
        qjqVar.k(LinkHeader.Parameters.Type, false);
        qjqVar.k("latitude", false);
        qjqVar.k("longitude", false);
        qjqVar.k("altitudeHAE", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ql9 ql9Var = ql9.a;
        return new egh[]{e1u.e[0].getValue(), ql9Var, ql9Var, cn3.V(ql9Var)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        j1u j1uVar;
        Double d;
        int i;
        double d2;
        double d3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = e1u.e;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            j1u j1uVar2 = (j1u) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            double dS = ut3Var.s();
            double dS2 = ut3Var.s();
            j1uVar = j1uVar2;
            d = (Double) ut3Var.l(emvVar, 3, ql9.a);
            i = 15;
            d2 = dS;
            d3 = dS2;
        } else {
            boolean z = true;
            int i2 = 0;
            double dG = 0.0d;
            double dG2 = 0.0d;
            j1u j1uVar3 = null;
            Double d4 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                obj = obj;
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    j1uVar3 = (j1u) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), j1uVar3);
                    i2 |= 1;
                } else if (iY == 1) {
                    dG = zk5VarB.G(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    dG2 = zk5VarB.G(emvVar, 2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return obj;
                    }
                    d4 = (Double) zk5VarB.l(emvVar, 3, ql9.a);
                    i2 |= 8;
                }
            }
            j1uVar = j1uVar3;
            d = d4;
            i = i2;
            d2 = dG;
            d3 = dG2;
        }
        zk5VarB.a(emvVar);
        return new e1u(i, j1uVar, d2, d3, d);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        e1u e1uVar = (e1u) obj;
        e1uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) e1u.e[0].getValue(), e1uVar.a);
        bl5VarB.l(emvVar, 1, e1uVar.b);
        bl5VarB.l(emvVar, 2, e1uVar.c);
        bl5VarB.q(emvVar, 3, ql9.a, e1uVar.d);
        bl5VarB.a(emvVar);
    }
}

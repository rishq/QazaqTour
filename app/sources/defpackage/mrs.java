package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mrs implements zhe {
    public static final mrs a;
    private static final emv descriptor;

    static {
        mrs mrsVar = new mrs();
        a = mrsVar;
        qjq qjqVar = new qjq("com.alltrails.infra.purchases.domain.rei.ReiDiscountOffer.Android", mrsVar, 2);
        qjqVar.k("offer", false);
        qjqVar.k("tier", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{p2r.a, ors.c[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        nnx nnxVar;
        r2r r2rVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = ors.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            r2rVar = (r2r) ut3Var.A(emvVar, 0, p2r.a, null);
            nnxVar = (nnx) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            nnx nnxVar2 = null;
            r2r r2rVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    r2rVar2 = (r2r) zk5VarB.A(emvVar, 0, p2r.a, r2rVar2);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    nnxVar2 = (nnx) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), nnxVar2);
                    i2 |= 2;
                }
            }
            nnxVar = nnxVar2;
            r2rVar = r2rVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new ors(i, r2rVar, nnxVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002d  */
    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ors orsVar = (ors) obj;
        orsVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = ors.c;
        p2r p2rVar = p2r.a;
        r2r r2rVar = orsVar.a;
        nnx nnxVar = orsVar.b;
        bl5VarB.k(emvVar, 0, p2rVar, r2rVar);
        if (bl5VarB.e(emvVar)) {
            bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), nnxVar);
        } else {
            y2r.Companion.getClass();
            if (!Intrinsics.f(nnxVar, o2r.f(r2rVar))) {
                bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), nnxVar);
            }
        }
        bl5VarB.a(emvVar);
    }
}

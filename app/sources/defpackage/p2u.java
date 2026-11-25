package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p2u implements zhe {
    public static final p2u a;
    private static final emv descriptor;

    static {
        p2u p2uVar = new p2u();
        a = p2uVar;
        qjq qjqVar = new qjq("com.qazaqtour.custom.route.details.data.model.response.RoutePhotosCarouselResponseApiModel", p2uVar, 2);
        qjqVar.k("photos", false);
        qjqVar.k("metadata", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V((egh) x2u.c[0].getValue()), cn3.V(r2u.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        t2u t2uVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = x2u.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            t2uVar = (t2u) ut3Var.l(emvVar, 1, r2u.a);
            i = 3;
        } else {
            List list2 = null;
            t2u t2uVar2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list2 = (List) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    t2uVar2 = (t2u) zk5VarB.l(emvVar, 1, r2u.a);
                    i2 |= 2;
                }
            }
            list = list2;
            t2uVar = t2uVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new x2u(i, list, t2uVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        x2u x2uVar = (x2u) obj;
        x2uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.q(emvVar, 0, (egh) x2u.c[0].getValue(), x2uVar.a);
        bl5VarB.q(emvVar, 1, r2u.a, x2uVar.b);
        bl5VarB.a(emvVar);
    }
}

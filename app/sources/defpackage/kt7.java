package defpackage;

import io.ktor.http.ContentDisposition;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kt7 implements zhe {
    public static final kt7 a;
    private static final emv descriptor;

    static {
        kt7 kt7Var = new kt7();
        a = kt7Var;
        qjq qjqVar = new qjq("com.alltrails.byot.data.model.request.CustomRouteStaticMapImageRequestApiModel", kt7Var, 2);
        qjqVar.k("paths", false);
        qjqVar.k(ContentDisposition.Parameters.Size, false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{pt7.c[0].getValue(), gdx.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        String strB;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = pt7.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            strB = ut3Var.B();
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list2 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list2);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    strJ = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                }
            }
            list = list2;
            strB = strJ;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new pt7(i, strB, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        pt7 pt7Var = (pt7) obj;
        pt7Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) pt7.c[0].getValue(), pt7Var.a);
        bl5VarB.p(emvVar, 1, pt7Var.b);
        bl5VarB.a(emvVar);
    }
}

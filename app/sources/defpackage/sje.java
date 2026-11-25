package defpackage;

import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class sje implements zhe {
    public static final sje a;
    private static final emv descriptor;

    static {
        sje sjeVar = new sje();
        a = sjeVar;
        qjq qjqVar = new qjq("com.alltrails.shared.landmark.lens.domain.GeoJsonPolygon", sjeVar, 2);
        qjqVar.k(LinkHeader.Parameters.Type, true);
        qjqVar.k("coordinates", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{gdx.a, uje.c[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        String strB;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = uje.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            list = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            int i2 = 0;
            boolean z = true;
            List list2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    list2 = (List) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), list2);
                    i2 |= 2;
                }
            }
            list = list2;
            i = i2;
            strB = strJ;
        }
        zk5VarB.a(emvVar);
        return new uje(i, strB, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        uje ujeVar = (uje) obj;
        ujeVar.getClass();
        String str = ujeVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = uje.c;
        if (bl5VarB.e(emvVar) || !Intrinsics.f(str, "Polygon")) {
            bl5VarB.p(emvVar, 0, str);
        }
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), ujeVar.b);
        bl5VarB.a(emvVar);
    }
}

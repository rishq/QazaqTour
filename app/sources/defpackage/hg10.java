package defpackage;

import com.mapbox.common.MapboxServices;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hg10 implements zhe {
    public static final hg10 a;
    private static final emv descriptor;

    static {
        hg10 hg10Var = new hg10();
        a = hg10Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.exports.model.UploadApiResponse", hg10Var, 1);
        qjqVar.k(MapboxServices.MAPS, false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{mg10.b[0].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = mg10.b;
        int i = 1;
        if (zk5VarB instanceof q78) {
            list = (List) ((ut3) zk5VarB).A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    list2 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list2);
                    i2 = 1;
                }
            }
            list = list2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new mg10(i, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mg10 mg10Var = (mg10) obj;
        mg10Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) mg10.b[0].getValue(), mg10Var.a);
        bl5VarB.a(emvVar);
    }
}

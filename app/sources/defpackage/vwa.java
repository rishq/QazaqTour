package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vwa implements zhe {
    public static final vwa a;
    private static final emv descriptor;

    static {
        vwa vwaVar = new vwa();
        a = vwaVar;
        qjq qjqVar = new qjq("com.alltrails.feature.hike.together.data.model.EventAttendeesResponse", vwaVar, 1);
        qjqVar.k("attendees", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V((egh) xwa.b[0].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = xwa.b;
        int i = 1;
        if (zk5VarB instanceof q78) {
            list = (List) ((ut3) zk5VarB).l(emvVar, 0, (egh) xvhVarArr[0].getValue());
        } else {
            List list2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    list2 = (List) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 = 1;
                }
            }
            list = list2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new xwa(i, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        xwa xwaVar = (xwa) obj;
        xwaVar.getClass();
        List list = xwaVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = xwa.b;
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}

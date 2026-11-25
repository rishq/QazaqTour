package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i6u implements zhe {
    public static final i6u a;
    private static final emv descriptor;

    static {
        i6u i6uVar = new i6u();
        a = i6uVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.nigel.model.RouteSummaryResultApiModel", i6uVar, 2);
        qjqVar.k("itinerary", false);
        qjqVar.k("split_result", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{q6u.c[0].getValue(), cn3.V(rxw.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        wxw wxwVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = q6u.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            wxwVar = (wxw) ut3Var.l(emvVar, 1, rxw.a);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            wxw wxwVar2 = null;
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
                    wxwVar2 = (wxw) zk5VarB.l(emvVar, 1, rxw.a);
                    i2 |= 2;
                }
            }
            list = list2;
            wxwVar = wxwVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new q6u(i, list, wxwVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        q6u q6uVar = (q6u) obj;
        q6uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        egh eghVar = (egh) q6u.c[0].getValue();
        List list = q6uVar.a;
        wxw wxwVar = q6uVar.b;
        bl5VarB.k(emvVar, 0, eghVar, list);
        if (bl5VarB.e(emvVar) || wxwVar != null) {
            bl5VarB.q(emvVar, 1, rxw.a, wxwVar);
        }
        bl5VarB.a(emvVar);
    }
}

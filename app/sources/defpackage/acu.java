package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class acu implements zhe {
    public static final acu a;
    private static final emv descriptor;

    static {
        acu acuVar = new acu();
        a = acuVar;
        qjq qjqVar = new qjq("com.alltrails.byot.data.model.request.RoutingRouteRequestApiModelLegacy", acuVar, 3);
        qjqVar.k("routingMode", false);
        qjqVar.k("locations", false);
        qjqVar.k("costings", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = fcu.d;
        return new egh[]{xvhVarArr[0].getValue(), xvhVarArr[1].getValue(), lov.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        tov tovVar;
        nov novVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = fcu.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            tovVar = (tov) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            list = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            novVar = (nov) ut3Var.A(emvVar, 2, lov.a, null);
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            tov tovVar2 = null;
            nov novVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    tovVar2 = (tov) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), tovVar2);
                    i2 |= 1;
                } else if (iY == 1) {
                    list2 = (List) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), list2);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    novVar2 = (nov) zk5VarB.A(emvVar, 2, lov.a, novVar2);
                    i2 |= 4;
                }
            }
            list = list2;
            tovVar = tovVar2;
            novVar = novVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new fcu(i, tovVar, list, novVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        fcu fcuVar = (fcu) obj;
        fcuVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = fcu.d;
        int i = 0;
        egh eghVar = (egh) xvhVarArr[0].getValue();
        tov tovVar = fcuVar.a;
        nov novVar = fcuVar.c;
        bl5VarB.k(emvVar, 0, eghVar, tovVar);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), fcuVar.b);
        if (bl5VarB.e(emvVar) || !Intrinsics.f(novVar, new nov(i, i, i, ModuleDescriptor.MODULE_VERSION))) {
            bl5VarB.k(emvVar, 2, lov.a, novVar);
        }
        bl5VarB.a(emvVar);
    }
}

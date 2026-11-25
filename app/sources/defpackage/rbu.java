package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rbu implements zhe {
    public static final rbu a;
    private static final emv descriptor;

    static {
        rbu rbuVar = new rbu();
        a = rbuVar;
        qjq qjqVar = new qjq("com.alltrails.byot.data.model.request.RoutingRouteRequestApiModel", rbuVar, 4);
        qjqVar.k("routingMode", false);
        qjqVar.k("routes", false);
        qjqVar.k("costings", true);
        qjqVar.k("activityTypeChange", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = zbu.e;
        return new egh[]{xvhVarArr[0].getValue(), xvhVarArr[1].getValue(), lov.a, ig3.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        tov tovVar;
        nov novVar;
        boolean zV;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = zbu.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            tov tovVar2 = (tov) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            list = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            tovVar = tovVar2;
            novVar = (nov) ut3Var.A(emvVar, 2, lov.a, null);
            zV = ut3Var.v();
            i = 15;
        } else {
            boolean z = true;
            boolean zE = false;
            int i2 = 0;
            List list2 = null;
            tov tovVar3 = null;
            nov novVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    tovVar3 = (tov) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), tovVar3);
                    i2 |= 1;
                } else if (iY == 1) {
                    list2 = (List) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), list2);
                    i2 |= 2;
                } else if (iY == 2) {
                    novVar2 = (nov) zk5VarB.A(emvVar, 2, lov.a, novVar2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    zE = zk5VarB.E(emvVar, 3);
                    i2 |= 8;
                }
            }
            list = list2;
            tovVar = tovVar3;
            novVar = novVar2;
            zV = zE;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new zbu(i, tovVar, list, novVar, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        zbu zbuVar = (zbu) obj;
        zbuVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = zbu.e;
        int i = 0;
        egh eghVar = (egh) xvhVarArr[0].getValue();
        tov tovVar = zbuVar.a;
        nov novVar = zbuVar.c;
        bl5VarB.k(emvVar, 0, eghVar, tovVar);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), zbuVar.b);
        if (bl5VarB.e(emvVar) || !Intrinsics.f(novVar, new nov(i, i, i, ModuleDescriptor.MODULE_VERSION))) {
            bl5VarB.k(emvVar, 2, lov.a, novVar);
        }
        bl5VarB.j(emvVar, 3, zbuVar.d);
        bl5VarB.a(emvVar);
    }
}

package defpackage;

import com.mapbox.common.MapboxServices;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vs implements zhe {
    public static final vs a;
    private static final emv descriptor;

    static {
        vs vsVar = new vs();
        a = vsVar;
        qjq qjqVar = new qjq("com.alltrails.byot.data.model.response.AddMapRouteResponseApiModel", vsVar, 2);
        qjqVar.k(MapboxServices.MAPS, false);
        qjqVar.k("routeIds", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = dt.c;
        return new egh[]{xvhVarArr[0].getValue(), xvhVarArr[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        List list2;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = dt.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list2 = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            list = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            List list3 = null;
            List list4 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list4 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list4);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    list3 = (List) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), list3);
                    i2 |= 2;
                }
            }
            list = list3;
            list2 = list4;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new dt(list2, list, i);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0061  */
    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        dt dtVar = (dt) obj;
        dtVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = dt.c;
        egh eghVar = (egh) xvhVarArr[0].getValue();
        List list = dtVar.a;
        List list2 = dtVar.b;
        bl5VarB.k(emvVar, 0, eghVar, list);
        if (bl5VarB.e(emvVar)) {
            bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), list2);
        } else {
            zs zsVar = (zs) CollectionsKt.firstOrNull(list);
            List list3 = zsVar != null ? zsVar.a : null;
            if (list3 == null) {
                list3 = y9a.b;
            }
            List list4 = list3;
            ArrayList arrayList = new ArrayList(jz4.q(10, list4));
            Iterator it = list4.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((ct) it.next()).a));
            }
            if (!Intrinsics.f(list2, arrayList)) {
                bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), list2);
            }
        }
        bl5VarB.a(emvVar);
    }
}

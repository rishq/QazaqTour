package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class iej implements zhe {
    public static final iej a;
    private static final emv descriptor;

    static {
        iej iejVar = new iej();
        a = iejVar;
        qjq qjqVar = new qjq("com.qazaqtour.qazaqtour.util.telemetry.export.LogManifest", iejVar, 6);
        qjqVar.k("userID", true);
        qjqVar.k("deviceModel", true);
        qjqVar.k("deviceMemory", true);
        qjqVar.k("sessions", true);
        qjqVar.k("navigatorRecordingFileNames", true);
        qjqVar.k("dbDumpBytes", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = nej.g;
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), xvhVarArr[3].getValue(), xvhVarArr[4].getValue(), cn3.V(sug.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Map map;
        String str;
        Integer num;
        List list;
        int i;
        String str2;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = nej.g;
        int i2 = 5;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str4 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str5 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 2, gdxVar);
            List list2 = (List) ut3Var.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), null);
            map = (Map) ut3Var.A(emvVar, 4, (egh) xvhVarArr[4].getValue(), null);
            str = str6;
            num = (Integer) ut3Var.l(emvVar, 5, sug.a);
            list = list2;
            i = 63;
            str2 = str5;
            str3 = str4;
        } else {
            boolean z = true;
            int i3 = 0;
            Map map2 = null;
            String str7 = null;
            Integer num2 = null;
            List list3 = null;
            String str8 = null;
            String str9 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        str9 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i3 |= 1;
                        break;
                    case 1:
                        str8 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i3 |= 2;
                        break;
                    case 2:
                        str7 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i3 |= 4;
                        break;
                    case 3:
                        list3 = (List) zk5VarB.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), list3);
                        i3 |= 8;
                        break;
                    case 4:
                        map2 = (Map) zk5VarB.A(emvVar, 4, (egh) xvhVarArr[4].getValue(), map2);
                        i3 |= 16;
                        break;
                    case 5:
                        num2 = (Integer) zk5VarB.l(emvVar, i2, sug.a);
                        i3 |= 32;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 5;
            }
            map = map2;
            str = str7;
            num = num2;
            list = list3;
            i = i3;
            str2 = str8;
            str3 = str9;
        }
        zk5VarB.a(emvVar);
        return new nej(i, str3, str2, str, list, map, num);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        nej nejVar = (nej) obj;
        nejVar.getClass();
        Integer num = nejVar.f;
        Map map = nejVar.e;
        List list = nejVar.d;
        String str = nejVar.c;
        String str2 = nejVar.b;
        String str3 = nejVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = nej.g;
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 3, (egh) xvhVarArr[3].getValue(), list);
        }
        if (bl5VarB.e(emvVar)) {
            bl5VarB.k(emvVar, 4, (egh) xvhVarArr[4].getValue(), map);
        } else {
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            if (!Intrinsics.f(map, aaaVar)) {
                bl5VarB.k(emvVar, 4, (egh) xvhVarArr[4].getValue(), map);
            }
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 5, sug.a, num);
        }
        bl5VarB.a(emvVar);
    }
}

package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class pcj implements zhe {
    public static final pcj a;
    private static final emv descriptor;

    static {
        pcj pcjVar = new pcj();
        a = pcjVar;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.payload.Log", pcjVar, 7);
        qjqVar.k("time_unix_nano", true);
        qjqVar.k("severity_number", true);
        qjqVar.k("severity_text", true);
        qjqVar.k("body", true);
        qjqVar.k("attributes", true);
        qjqVar.k("trace_id", true);
        qjqVar.k("span_id", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = rcj.h;
        egh eghVarV = cn3.V(ojj.a);
        egh eghVarV2 = cn3.V(sug.a);
        gdx gdxVar = gdx.a;
        return new egh[]{eghVarV, eghVarV2, cn3.V(gdxVar), cn3.V(gdxVar), cn3.V((egh) xvhVarArr[4].getValue()), cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        Long l;
        String str;
        String str2;
        String str3;
        String str4;
        int i;
        Integer num;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = rcj.h;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            Long l2 = (Long) ut3Var.l(emvVar, 0, ojj.a);
            Integer num2 = (Integer) ut3Var.l(emvVar, 1, sug.a);
            gdx gdxVar = gdx.a;
            String str5 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 3, gdxVar);
            List list2 = (List) ut3Var.l(emvVar, 4, (egh) xvhVarArr[4].getValue());
            String str7 = (String) ut3Var.l(emvVar, 5, gdxVar);
            list = list2;
            l = l2;
            str = (String) ut3Var.l(emvVar, 6, gdxVar);
            str2 = str7;
            str3 = str6;
            str4 = str5;
            i = 127;
            num = num2;
        } else {
            Object obj = null;
            List list3 = null;
            Long l3 = null;
            String str8 = null;
            String str9 = null;
            String str10 = null;
            String str11 = null;
            Integer num3 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        l3 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                        i2 |= 1;
                        break;
                    case 1:
                        num3 = (Integer) zk5VarB.l(emvVar, 1, sug.a);
                        i2 |= 2;
                        break;
                    case 2:
                        str11 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i2 |= 4;
                        break;
                    case 3:
                        str10 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i2 |= 8;
                        continue;
                    case 4:
                        list3 = (List) zk5VarB.l(emvVar, 4, (egh) xvhVarArr[4].getValue());
                        i2 |= 16;
                        continue;
                    case 5:
                        str9 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i2 |= 32;
                        continue;
                    case 6:
                        str8 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i2 |= 64;
                        continue;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            list = list3;
            l = l3;
            str = str8;
            str2 = str9;
            str3 = str10;
            str4 = str11;
            i = i2;
            num = num3;
        }
        zk5VarB.a(emvVar);
        return new rcj(i, l, num, str4, str3, list, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        rcj rcjVar = (rcj) obj;
        rcjVar.getClass();
        String str = rcjVar.g;
        String str2 = rcjVar.f;
        List list = rcjVar.e;
        String str3 = rcjVar.d;
        String str4 = rcjVar.c;
        Integer num = rcjVar.b;
        Long l = rcjVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = rcj.h;
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 0, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 1, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 4, (egh) xvhVarArr[4].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 6, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}

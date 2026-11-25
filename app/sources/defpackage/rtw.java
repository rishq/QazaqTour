package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class rtw implements zhe {
    public static final rtw a;
    private static final emv descriptor;

    static {
        rtw rtwVar = new rtw();
        a = rtwVar;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.payload.Span", rtwVar, 10);
        qjqVar.k("trace_id", true);
        qjqVar.k("span_id", true);
        qjqVar.k("parent_span_id", true);
        qjqVar.k("name", true);
        qjqVar.k("start_time_unix_nano", true);
        qjqVar.k("end_time_unix_nano", true);
        qjqVar.k("status", true);
        qjqVar.k("events", true);
        qjqVar.k("attributes", true);
        qjqVar.k("links", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = xtw.k;
        gdx gdxVar = gdx.a;
        egh eghVarV = cn3.V(gdxVar);
        egh eghVarV2 = cn3.V(gdxVar);
        egh eghVarV3 = cn3.V(gdxVar);
        egh eghVarV4 = cn3.V(gdxVar);
        ojj ojjVar = ojj.a;
        return new egh[]{eghVarV, eghVarV2, eghVarV3, eghVarV4, cn3.V(ojjVar), cn3.V(ojjVar), cn3.V((egh) xvhVarArr[6].getValue()), cn3.V((egh) xvhVarArr[7].getValue()), cn3.V((egh) xvhVarArr[8].getValue()), cn3.V((egh) xvhVarArr[9].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        List list;
        String str;
        Long l;
        utw utwVar;
        Long l2;
        String str2;
        List list2;
        List list3;
        String str3;
        String str4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = xtw.k;
        int i2 = 9;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str5 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str7 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str8 = (String) ut3Var.l(emvVar, 3, gdxVar);
            ojj ojjVar = ojj.a;
            Long l3 = (Long) ut3Var.l(emvVar, 4, ojjVar);
            Long l4 = (Long) ut3Var.l(emvVar, 5, ojjVar);
            utw utwVar2 = (utw) ut3Var.l(emvVar, 6, (egh) xvhVarArr[6].getValue());
            List list4 = (List) ut3Var.l(emvVar, 7, (egh) xvhVarArr[7].getValue());
            List list5 = (List) ut3Var.l(emvVar, 8, (egh) xvhVarArr[8].getValue());
            list = (List) ut3Var.l(emvVar, 9, (egh) xvhVarArr[9].getValue());
            str = str8;
            l = l4;
            utwVar = utwVar2;
            l2 = l3;
            str2 = str7;
            i = 1023;
            list2 = list4;
            list3 = list5;
            str3 = str6;
            str4 = str5;
        } else {
            boolean z = true;
            int i3 = 0;
            List list6 = null;
            String str9 = null;
            Long l5 = null;
            utw utwVar3 = null;
            Long l6 = null;
            String str10 = null;
            List list7 = null;
            List list8 = null;
            String str11 = null;
            String str12 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        str12 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i3 |= 1;
                        break;
                    case 1:
                        str11 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i3 |= 2;
                        break;
                    case 2:
                        str10 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i3 |= 4;
                        break;
                    case 3:
                        str9 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i3 |= 8;
                        break;
                    case 4:
                        l6 = (Long) zk5VarB.l(emvVar, 4, ojj.a);
                        i3 |= 16;
                        break;
                    case 5:
                        l5 = (Long) zk5VarB.l(emvVar, 5, ojj.a);
                        i3 |= 32;
                        break;
                    case 6:
                        utwVar3 = (utw) zk5VarB.l(emvVar, 6, (egh) xvhVarArr[6].getValue());
                        i3 |= 64;
                        break;
                    case 7:
                        list7 = (List) zk5VarB.l(emvVar, 7, (egh) xvhVarArr[7].getValue());
                        i3 |= 128;
                        break;
                    case 8:
                        list8 = (List) zk5VarB.l(emvVar, 8, (egh) xvhVarArr[8].getValue());
                        i3 |= 256;
                        break;
                    case 9:
                        list6 = (List) zk5VarB.l(emvVar, i2, (egh) xvhVarArr[i2].getValue());
                        i3 |= 512;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 9;
            }
            i = i3;
            list = list6;
            str = str9;
            l = l5;
            utwVar = utwVar3;
            l2 = l6;
            str2 = str10;
            list2 = list7;
            list3 = list8;
            str3 = str11;
            str4 = str12;
        }
        zk5VarB.a(emvVar);
        return new xtw(i, str4, str3, str2, str, l2, l, utwVar, list2, list3, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        xtw xtwVar = (xtw) obj;
        xtwVar.getClass();
        List list = xtwVar.j;
        List list2 = xtwVar.i;
        List list3 = xtwVar.h;
        utw utwVar = xtwVar.g;
        Long l = xtwVar.f;
        Long l2 = xtwVar.e;
        String str = xtwVar.d;
        String str2 = xtwVar.c;
        String str3 = xtwVar.b;
        String str4 = xtwVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = xtw.k;
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || l2 != null) {
            bl5VarB.q(emvVar, 4, ojj.a, l2);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 5, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || utwVar != null) {
            bl5VarB.q(emvVar, 6, (egh) xvhVarArr[6].getValue(), utwVar);
        }
        if (bl5VarB.e(emvVar) || list3 != null) {
            bl5VarB.q(emvVar, 7, (egh) xvhVarArr[7].getValue(), list3);
        }
        if (bl5VarB.e(emvVar) || list2 != null) {
            bl5VarB.q(emvVar, 8, (egh) xvhVarArr[8].getValue(), list2);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 9, (egh) xvhVarArr[9].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}

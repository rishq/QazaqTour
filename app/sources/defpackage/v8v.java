package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v8v implements zhe {
    public static final v8v a;
    private static final emv descriptor;

    static {
        v8v v8vVar = new v8v();
        a = v8vVar;
        qjq qjqVar = new qjq("com.alltrails.shared.page.ui.data.dto.SectionEventPropertiesDto", v8vVar, 6);
        qjqVar.k("sectionType", true);
        qjqVar.k("sectionIndex", true);
        qjqVar.k("detailedSectionType", true);
        qjqVar.k("itemTypes", true);
        qjqVar.k("itemCount", true);
        qjqVar.k("itemSlug", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = x8v.g;
        gdx gdxVar = gdx.a;
        egh eghVarV = cn3.V(gdxVar);
        ojj ojjVar = ojj.a;
        return new egh[]{eghVarV, cn3.V(ojjVar), cn3.V(gdxVar), cn3.V((egh) xvhVarArr[3].getValue()), cn3.V(ojjVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        String str;
        int i;
        Long l;
        String str2;
        Long l2;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = x8v.g;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str4 = (String) ut3Var.l(emvVar, 0, gdxVar);
            ojj ojjVar = ojj.a;
            Long l3 = (Long) ut3Var.l(emvVar, 1, ojjVar);
            String str5 = (String) ut3Var.l(emvVar, 2, gdxVar);
            List list2 = (List) ut3Var.l(emvVar, 3, (egh) xvhVarArr[3].getValue());
            Long l4 = (Long) ut3Var.l(emvVar, 4, ojjVar);
            list = list2;
            str = (String) ut3Var.l(emvVar, 5, gdxVar);
            i = 63;
            l = l4;
            str2 = str5;
            l2 = l3;
            str3 = str4;
        } else {
            Object obj = null;
            List list3 = null;
            String str6 = null;
            Long l5 = null;
            String str7 = null;
            Long l6 = null;
            String str8 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        str8 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i2 |= 1;
                        obj = null;
                        break;
                    case 1:
                        l6 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                        i2 |= 2;
                        break;
                    case 2:
                        str7 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i2 |= 4;
                        break;
                    case 3:
                        list3 = (List) zk5VarB.l(emvVar, 3, (egh) xvhVarArr[3].getValue());
                        i2 |= 8;
                        break;
                    case 4:
                        l5 = (Long) zk5VarB.l(emvVar, 4, ojj.a);
                        i2 |= 16;
                        break;
                    case 5:
                        str6 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i2 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
            }
            list = list3;
            str = str6;
            i = i2;
            l = l5;
            str2 = str7;
            l2 = l6;
            str3 = str8;
        }
        zk5VarB.a(emvVar);
        return new x8v(i, str3, l2, str2, list, l, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        x8v x8vVar = (x8v) obj;
        x8vVar.getClass();
        String str = x8vVar.f;
        Long l = x8vVar.e;
        List list = x8vVar.d;
        String str2 = x8vVar.c;
        Long l2 = x8vVar.b;
        String str3 = x8vVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = x8v.g;
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || l2 != null) {
            bl5VarB.q(emvVar, 1, ojj.a, l2);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 3, (egh) xvhVarArr[3].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 4, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}

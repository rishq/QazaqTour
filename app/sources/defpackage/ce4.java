package defpackage;

import io.ktor.http.LinkHeader;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ce4 implements zhe {
    public static final ce4 a;
    private static final emv descriptor;

    static {
        ce4 ce4Var = new ce4();
        a = ce4Var;
        qjq qjqVar = new qjq("challenge-carousel", ce4Var, 5);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("backgroundColor", true);
        qjqVar.k("items", true);
        qjqVar.k("sectionId", true);
        qjqVar.k("eventProperties", true);
        qjqVar.l(new kb0((byte) 1));
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = ee4.f;
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V((egh) xvhVarArr[2].getValue()), cn3.V(gdxVar), cn3.V(v8v.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        String str;
        x8v x8vVar;
        int i;
        String str2;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = ee4.f;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str4 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str5 = (String) ut3Var.l(emvVar, 1, gdxVar);
            list = (List) ut3Var.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
            str = (String) ut3Var.l(emvVar, 3, gdxVar);
            x8vVar = (x8v) ut3Var.l(emvVar, 4, v8v.a);
            i = 31;
            str2 = str5;
            str3 = str4;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            String str6 = null;
            x8v x8vVar2 = null;
            String str7 = null;
            String str8 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str8 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    str7 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    list2 = (List) zk5VarB.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
                    i2 |= 4;
                } else if (iY == 3) {
                    str6 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return null;
                    }
                    x8vVar2 = (x8v) zk5VarB.l(emvVar, 4, v8v.a);
                    i2 |= 16;
                }
            }
            list = list2;
            str = str6;
            x8vVar = x8vVar2;
            i = i2;
            str2 = str7;
            str3 = str8;
        }
        zk5VarB.a(emvVar);
        return new ee4(i, str3, str2, list, str, x8vVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ee4 ee4Var = (ee4) obj;
        ee4Var.getClass();
        x8v x8vVar = ee4Var.e;
        String str = ee4Var.d;
        List list = ee4Var.c;
        String str2 = ee4Var.b;
        String str3 = ee4Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = ee4.f;
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 2, (egh) xvhVarArr[2].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || x8vVar != null) {
            bl5VarB.q(emvVar, 4, v8v.a, x8vVar);
        }
        bl5VarB.a(emvVar);
    }
}

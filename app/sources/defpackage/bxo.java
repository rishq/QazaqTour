package defpackage;

import io.ktor.http.LinkHeader;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bxo implements zhe {
    public static final bxo a;
    private static final emv descriptor;

    static {
        bxo bxoVar = new bxo();
        a = bxoVar;
        qjq qjqVar = new qjq("explore-more", bxoVar, 4);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("cards", true);
        qjqVar.k("sectionId", true);
        qjqVar.k("eventProperties", true);
        qjqVar.l(new kb0((byte) 4));
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = dxo.e;
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V((egh) xvhVarArr[1].getValue()), cn3.V(gdxVar), cn3.V(v8v.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        String str;
        x8v x8vVar;
        int i;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = dxo.e;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str3 = (String) ut3Var.l(emvVar, 0, gdxVar);
            list = (List) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            str = (String) ut3Var.l(emvVar, 2, gdxVar);
            x8vVar = (x8v) ut3Var.l(emvVar, 3, v8v.a);
            i = 15;
            str2 = str3;
        } else {
            List list2 = null;
            String str4 = null;
            x8v x8vVar2 = null;
            String str5 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str5 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    list2 = (List) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                    i2 |= 2;
                } else if (iY == 2) {
                    str4 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    x8vVar2 = (x8v) zk5VarB.l(emvVar, 3, v8v.a);
                    i2 |= 8;
                }
            }
            list = list2;
            str = str4;
            x8vVar = x8vVar2;
            i = i2;
            str2 = str5;
        }
        zk5VarB.a(emvVar);
        return new dxo(i, str2, list, str, x8vVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        dxo dxoVar = (dxo) obj;
        dxoVar.getClass();
        x8v x8vVar = dxoVar.d;
        String str = dxoVar.c;
        List list = dxoVar.b;
        String str2 = dxoVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = dxo.e;
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || x8vVar != null) {
            bl5VarB.q(emvVar, 3, v8v.a, x8vVar);
        }
        bl5VarB.a(emvVar);
    }
}

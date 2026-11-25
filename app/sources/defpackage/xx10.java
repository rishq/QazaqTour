package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class xx10 implements zhe {
    public static final xx10 a;
    private static final emv descriptor;

    static {
        xx10 xx10Var = new xx10();
        a = xx10Var;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.payload.UserInfo", xx10Var, 4);
        qjqVar.k("id", true);
        qjqVar.k("em", true);
        qjqVar.k("un", true);
        qjqVar.k("per", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = zx10.e;
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V((egh) xvhVarArr[3].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Set set;
        String str;
        int i;
        String str2;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = zx10.e;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str4 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str5 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 2, gdxVar);
            set = (Set) ut3Var.l(emvVar, 3, (egh) xvhVarArr[3].getValue());
            str = str6;
            i = 15;
            str2 = str5;
            str3 = str4;
        } else {
            Set set2 = null;
            String str7 = null;
            String str8 = null;
            String str9 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str9 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    str8 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    str7 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    set2 = (Set) zk5VarB.l(emvVar, 3, (egh) xvhVarArr[3].getValue());
                    i2 |= 8;
                }
            }
            set = set2;
            str = str7;
            i = i2;
            str2 = str8;
            str3 = str9;
        }
        zk5VarB.a(emvVar);
        return new zx10(i, str3, str2, str, set);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        zx10 zx10Var = (zx10) obj;
        zx10Var.getClass();
        Set set = zx10Var.d;
        String str = zx10Var.c;
        String str2 = zx10Var.b;
        String str3 = zx10Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = zx10.e;
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || set != null) {
            bl5VarB.q(emvVar, 3, (egh) xvhVarArr[3].getValue(), set);
        }
        bl5VarB.a(emvVar);
    }
}

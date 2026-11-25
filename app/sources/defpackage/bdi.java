package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class bdi implements zhe {
    public static final bdi a;
    private static final emv descriptor;

    static {
        bdi bdiVar = new bdi();
        a = bdiVar;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.payload.Link", bdiVar, 4);
        qjqVar.k("span_id", true);
        qjqVar.k("trace_id", true);
        qjqVar.k("attributes", true);
        qjqVar.k("is_remote", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = edi.e;
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V((egh) xvhVarArr[2].getValue()), cn3.V(ig3.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        String str;
        Boolean bool;
        int i;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = edi.e;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str3 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str4 = (String) ut3Var.l(emvVar, 1, gdxVar);
            list = (List) ut3Var.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
            str = str4;
            bool = (Boolean) ut3Var.l(emvVar, 3, ig3.a);
            i = 15;
            str2 = str3;
        } else {
            List list2 = null;
            String str5 = null;
            Boolean bool2 = null;
            String str6 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str6 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    str5 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    list2 = (List) zk5VarB.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    bool2 = (Boolean) zk5VarB.l(emvVar, 3, ig3.a);
                    i2 |= 8;
                }
            }
            list = list2;
            str = str5;
            bool = bool2;
            i = i2;
            str2 = str6;
        }
        zk5VarB.a(emvVar);
        return new edi(i, str2, str, list, bool);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        edi ediVar = (edi) obj;
        ediVar.getClass();
        Boolean bool = ediVar.d;
        List list = ediVar.c;
        String str = ediVar.b;
        String str2 = ediVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = edi.e;
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 2, (egh) xvhVarArr[2].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || bool != null) {
            bl5VarB.q(emvVar, 3, ig3.a, bool);
        }
        bl5VarB.a(emvVar);
    }
}

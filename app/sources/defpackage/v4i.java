package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class v4i implements zhe {
    public static final v4i a;
    private static final emv descriptor;

    static {
        v4i v4iVar = new v4i();
        a = v4iVar;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.payload.LegacyExceptionInfo", v4iVar, 4);
        qjqVar.k("n", false);
        qjqVar.k("m", false);
        qjqVar.k("tt", false);
        qjqVar.k("length", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = x4i.e;
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, cn3.V(gdxVar), xvhVarArr[2].getValue(), cn3.V(sug.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        Integer num;
        int i;
        String str;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = x4i.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String str3 = (String) ut3Var.l(emvVar, 1, gdx.a);
            list = (List) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            num = (Integer) ut3Var.l(emvVar, 3, sug.a);
            i = 15;
            str = str3;
            str2 = strB;
        } else {
            int i2 = 0;
            boolean z = true;
            List list2 = null;
            Integer num2 = null;
            String str4 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    str4 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    list2 = (List) zk5VarB.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), list2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    num2 = (Integer) zk5VarB.l(emvVar, 3, sug.a);
                    i2 |= 8;
                }
            }
            list = list2;
            num = num2;
            i = i2;
            str = str4;
            str2 = strJ;
        }
        zk5VarB.a(emvVar);
        return new x4i(i, num, str2, str, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        x4i x4iVar = (x4i) obj;
        x4iVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = x4i.e;
        bl5VarB.p(emvVar, 0, x4iVar.a);
        bl5VarB.q(emvVar, 1, gdx.a, x4iVar.b);
        bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), x4iVar.c);
        bl5VarB.q(emvVar, 3, sug.a, x4iVar.d);
        bl5VarB.a(emvVar);
    }
}

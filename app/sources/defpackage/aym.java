package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class aym implements zhe {
    public static final aym a;
    private static final emv descriptor;

    static {
        aym aymVar = new aym();
        a = aymVar;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.config.remote.NetworkRemoteConfig", aymVar, 2);
        qjqVar.k("defaultCaptureLimit", true);
        qjqVar.k("domains", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(sug.a), cn3.V((egh) cym.c[1].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Map map;
        Integer num;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = cym.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            num = (Integer) ut3Var.l(emvVar, 0, sug.a);
            map = (Map) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            i = 3;
        } else {
            Map map2 = null;
            Integer num2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    num2 = (Integer) zk5VarB.l(emvVar, 0, sug.a);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    map2 = (Map) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                    i2 |= 2;
                }
            }
            map = map2;
            num = num2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new cym(i, num, map);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        cym cymVar = (cym) obj;
        cymVar.getClass();
        Map map = cymVar.b;
        Integer num = cymVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = cym.c;
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 0, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || map != null) {
            bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), map);
        }
        bl5VarB.a(emvVar);
    }
}

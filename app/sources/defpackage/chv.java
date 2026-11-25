package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class chv implements zhe {
    public static final chv a;
    private static final emv descriptor;

    static {
        chv chvVar = new chv();
        a = chvVar;
        qjq qjqVar = new qjq("com.alltrails.overlays.data.parser.SelectorJson", chvVar, 1);
        qjqVar.k("properties", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V((egh) ehv.b[0].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Map map;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = ehv.b;
        int i = 1;
        if (zk5VarB instanceof q78) {
            map = (Map) ((ut3) zk5VarB).l(emvVar, 0, (egh) xvhVarArr[0].getValue());
        } else {
            Map map2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    map2 = (Map) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 = 1;
                }
            }
            map = map2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new ehv(i, map);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ehv ehvVar = (ehv) obj;
        ehvVar.getClass();
        Map map = ehvVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = ehv.b;
        if (bl5VarB.e(emvVar) || map != null) {
            bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), map);
        }
        bl5VarB.a(emvVar);
    }
}

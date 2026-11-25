package defpackage;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class efx implements zhe {
    public static final efx a;
    private static final emv descriptor;

    static {
        efx efxVar = new efx();
        a = efxVar;
        qjq qjqVar = new qjq("com.alltrails.overlays.data.parser.StyleJson", efxVar, 3);
        qjqVar.k("sources", false);
        qjqVar.k(RtspHeaders.Values.LAYERS, false);
        qjqVar.k("featuresets", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = gfx.d;
        return new egh[]{xvhVarArr[0].getValue(), xvhVarArr[1].getValue(), cn3.V((egh) xvhVarArr[2].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Map map;
        Map map2;
        int i;
        List list;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = gfx.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            map2 = (Map) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            list = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            map = (Map) ut3Var.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            Map map3 = null;
            Map map4 = null;
            List list2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    map4 = (Map) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), map4);
                    i2 |= 1;
                } else if (iY == 1) {
                    list2 = (List) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), list2);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    map3 = (Map) zk5VarB.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
                    i2 |= 4;
                }
            }
            map = map3;
            map2 = map4;
            i = i2;
            list = list2;
        }
        zk5VarB.a(emvVar);
        return new gfx(i, map2, list, map);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        gfx gfxVar = (gfx) obj;
        gfxVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = gfx.d;
        egh eghVar = (egh) xvhVarArr[0].getValue();
        Map map = gfxVar.a;
        Map map2 = gfxVar.c;
        bl5VarB.k(emvVar, 0, eghVar, map);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), gfxVar.b);
        if (bl5VarB.e(emvVar) || map2 != null) {
            bl5VarB.q(emvVar, 2, (egh) xvhVarArr[2].getValue(), map2);
        }
        bl5VarB.a(emvVar);
    }
}

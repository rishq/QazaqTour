package defpackage;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cia implements zhe {
    public static final cia a;
    private static final emv descriptor;

    static {
        cia ciaVar = new cia();
        a = ciaVar;
        qjq qjqVar = new qjq("com.alltrails.overlays.data.service.EndpointPublicLandsStyle.PublicLandsStyleResponse", ciaVar, 2);
        qjqVar.k("sources", false);
        qjqVar.k(RtspHeaders.Values.LAYERS, false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = hia.c;
        return new egh[]{cn3.V((egh) xvhVarArr[0].getValue()), cn3.V((egh) xvhVarArr[1].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        Map map;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = hia.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            map = (Map) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            list = (List) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            i = 3;
        } else {
            List list2 = null;
            Map map2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    map2 = (Map) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    list2 = (List) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                    i2 |= 2;
                }
            }
            list = list2;
            map = map2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new hia(i, map, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        hia hiaVar = (hia) obj;
        hiaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = hia.c;
        bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), hiaVar.a);
        bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), hiaVar.b);
        bl5VarB.a(emvVar);
    }
}

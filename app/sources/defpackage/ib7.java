package defpackage;

import io.netty.handler.codec.rtsp.RtspHeaders;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ib7 implements zhe {
    public static final ib7 a;
    private static final emv descriptor;

    static {
        ib7 ib7Var = new ib7();
        a = ib7Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.navtypes.CustomRouteEditorAction.InitWith.FromLocationToSelectedPoint", ib7Var, 2);
        qjqVar.k("start", false);
        qjqVar.k(RtspHeaders.Values.DESTINATION, false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        tie tieVar = tie.a;
        return new egh[]{tieVar, tieVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        vie vieVar;
        int i;
        vie vieVar2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            tie tieVar = tie.a;
            ut3 ut3Var = (ut3) zk5VarB;
            vieVar2 = (vie) ut3Var.A(emvVar, 0, tieVar, null);
            vieVar = (vie) ut3Var.A(emvVar, 1, tieVar, null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            vieVar = null;
            vie vieVar3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    vieVar3 = (vie) zk5VarB.A(emvVar, 0, tie.a, vieVar3);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    vieVar = (vie) zk5VarB.A(emvVar, 1, tie.a, vieVar);
                    i2 |= 2;
                }
            }
            i = i2;
            vieVar2 = vieVar3;
        }
        zk5VarB.a(emvVar);
        return new kb7(i, vieVar2, vieVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        kb7 kb7Var = (kb7) obj;
        kb7Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        tie tieVar = tie.a;
        bl5VarB.k(emvVar, 0, tieVar, kb7Var.c);
        bl5VarB.k(emvVar, 1, tieVar, kb7Var.d);
        bl5VarB.a(emvVar);
    }
}

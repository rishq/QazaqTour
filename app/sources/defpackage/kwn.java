package defpackage;

import com.alltrails.infra.deeplink.navtypes.CameraEntryPoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kwn implements zhe {
    public static final kwn a;
    private static final emv descriptor;

    static {
        kwn kwnVar = new kwn();
        a = kwnVar;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.navtypes.ObservationsDestination.Camera", kwnVar, 1);
        qjqVar.k("entryPoint", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{mwn.c[0].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        CameraEntryPoint cameraEntryPoint;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = mwn.c;
        int i = 1;
        if (zk5VarB instanceof q78) {
            cameraEntryPoint = (CameraEntryPoint) ((ut3) zk5VarB).A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
        } else {
            boolean z = true;
            int i2 = 0;
            CameraEntryPoint cameraEntryPoint2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    cameraEntryPoint2 = (CameraEntryPoint) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), cameraEntryPoint2);
                    i2 = 1;
                }
            }
            cameraEntryPoint = cameraEntryPoint2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new mwn(i, cameraEntryPoint);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mwn mwnVar = (mwn) obj;
        mwnVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) mwn.c[0].getValue(), mwnVar.b);
        bl5VarB.a(emvVar);
    }
}

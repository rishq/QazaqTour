package defpackage;

import com.qazaqtour.infra.deeplink.navtypes.LogbookEntryPoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pwn implements zhe {
    public static final pwn a;
    private static final emv descriptor;

    static {
        pwn pwnVar = new pwn();
        a = pwnVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.navtypes.ObservationsDestination.LogBook", pwnVar, 1);
        qjqVar.k("entryPoint", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{rwn.c[0].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        LogbookEntryPoint logbookEntryPoint;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = rwn.c;
        int i = 1;
        if (zk5VarB instanceof q78) {
            logbookEntryPoint = (LogbookEntryPoint) ((ut3) zk5VarB).A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
        } else {
            boolean z = true;
            int i2 = 0;
            LogbookEntryPoint logbookEntryPoint2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    logbookEntryPoint2 = (LogbookEntryPoint) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), logbookEntryPoint2);
                    i2 = 1;
                }
            }
            logbookEntryPoint = logbookEntryPoint2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new rwn(i, logbookEntryPoint);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        rwn rwnVar = (rwn) obj;
        rwnVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) rwn.c[0].getValue(), rwnVar.b);
        bl5VarB.a(emvVar);
    }
}

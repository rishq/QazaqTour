package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hb0 implements zhe {
    public static final hb0 a;
    private static final emv descriptor;

    static {
        hb0 hb0Var = new hb0();
        a = hb0Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.experiment.experiments.payload.lowbandwidth.AmplitudeLowBandwidthPayload", hb0Var, 6);
        qjqVar.k("enter_low_kbps", false);
        qjqVar.k("exit_low_kbps", false);
        qjqVar.k("enter_forced_offline_kbps", false);
        qjqVar.k("exit_forced_offline_kbps", false);
        qjqVar.k("minimum_sample_count", false);
        qjqVar.k("failure_count_threshold", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        sug sugVar = sug.a;
        return new egh[]{sugVar, sugVar, sugVar, sugVar, sugVar, sugVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int iK;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            int iK2 = ut3Var.k();
            int iK3 = ut3Var.k();
            int iK4 = ut3Var.k();
            int iK5 = ut3Var.k();
            int iK6 = ut3Var.k();
            iK = ut3Var.k();
            i = iK2;
            i2 = iK3;
            i3 = iK4;
            i4 = iK5;
            i5 = iK6;
            i6 = 63;
        } else {
            boolean z = true;
            int iN = 0;
            int iN2 = 0;
            int iN3 = 0;
            int iN4 = 0;
            int iN5 = 0;
            int iN6 = 0;
            int i7 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        iN2 = zk5VarB.n(emvVar, 0);
                        i7 |= 1;
                        break;
                    case 1:
                        iN3 = zk5VarB.n(emvVar, 1);
                        i7 |= 2;
                        break;
                    case 2:
                        iN4 = zk5VarB.n(emvVar, 2);
                        i7 |= 4;
                        break;
                    case 3:
                        iN5 = zk5VarB.n(emvVar, 3);
                        i7 |= 8;
                        break;
                    case 4:
                        iN6 = zk5VarB.n(emvVar, 4);
                        i7 |= 16;
                        break;
                    case 5:
                        iN = zk5VarB.n(emvVar, 5);
                        i7 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            iK = iN;
            i = iN2;
            i2 = iN3;
            i3 = iN4;
            i4 = iN5;
            i5 = iN6;
            i6 = i7;
        }
        zk5VarB.a(emvVar);
        return new jb0(i6, i, i2, i3, i4, i5, iK);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        jb0 jb0Var = (jb0) obj;
        jb0Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.B(0, jb0Var.a, emvVar);
        bl5VarB.B(1, jb0Var.b, emvVar);
        bl5VarB.B(2, jb0Var.c, emvVar);
        bl5VarB.B(3, jb0Var.d, emvVar);
        bl5VarB.B(4, jb0Var.e, emvVar);
        bl5VarB.B(5, jb0Var.f, emvVar);
        bl5VarB.a(emvVar);
    }
}

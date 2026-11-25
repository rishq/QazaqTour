package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uf8 implements zhe {
    public static final uf8 a;
    private static final emv descriptor;

    static {
        uf8 uf8Var = new uf8();
        a = uf8Var;
        qjq qjqVar = new qjq("com.alltrails.debug.drawer.toolboxes.network.DebugNetworkResponseOverrides.Response", uf8Var, 5);
        qjqVar.k("matcher", true);
        qjqVar.k("responseCode", true);
        qjqVar.k("loadingDelayMs", true);
        qjqVar.k("error", true);
        qjqVar.k("longLoading", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ig3 ig3Var = ig3.a;
        return new egh[]{gdx.a, sug.a, ojj.a, ig3Var, ig3Var};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        boolean zV;
        String str;
        int i;
        long j;
        boolean z;
        int i2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            int iK = ut3Var.k();
            long jO = ut3Var.o();
            boolean zV2 = ut3Var.v();
            zV = ut3Var.v();
            str = strB;
            i = iK;
            j = jO;
            z = zV2;
            i2 = 31;
        } else {
            boolean z2 = true;
            int iN = 0;
            boolean zE = false;
            int i3 = 0;
            long jR = 0;
            boolean zE2 = false;
            String strJ = null;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z2 = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i3 |= 1;
                } else if (iY == 1) {
                    iN = zk5VarB.n(emvVar, 1);
                    i3 |= 2;
                } else if (iY == 2) {
                    jR = zk5VarB.r(emvVar, 2);
                    i3 |= 4;
                } else if (iY == 3) {
                    zE = zk5VarB.E(emvVar, 3);
                    i3 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return null;
                    }
                    zE2 = zk5VarB.E(emvVar, 4);
                    i3 |= 16;
                }
            }
            zV = zE2;
            str = strJ;
            i = iN;
            j = jR;
            z = zE;
            i2 = i3;
        }
        zk5VarB.a(emvVar);
        return new wf8(i2, str, i, j, z, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        wf8 wf8Var = (wf8) obj;
        wf8Var.getClass();
        boolean z = wf8Var.e;
        boolean z2 = wf8Var.d;
        long j = wf8Var.c;
        int i = wf8Var.b;
        String str = wf8Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || !Intrinsics.f(str, "")) {
            bl5VarB.p(emvVar, 0, str);
        }
        if (bl5VarB.e(emvVar) || i != 500) {
            bl5VarB.B(1, i, emvVar);
        }
        if (bl5VarB.e(emvVar) || j != 5000) {
            bl5VarB.g(emvVar, 2, j);
        }
        if (bl5VarB.e(emvVar) || !z2) {
            bl5VarB.j(emvVar, 3, z2);
        }
        if (bl5VarB.e(emvVar) || z) {
            bl5VarB.j(emvVar, 4, z);
        }
        bl5VarB.a(emvVar);
    }
}

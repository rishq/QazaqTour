package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class izi implements zhe {
    public static final izi a;
    private static final emv descriptor;

    static {
        izi iziVar = new izi();
        a = iziVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.navtypes.LoadConfig.List", iziVar, 7);
        qjqVar.k("isSelfUser", false);
        qjqVar.k("userRemoteId", false);
        qjqVar.k("isCurrentSelfUser", false);
        qjqVar.k("localId", false);
        qjqVar.k("remoteId", false);
        qjqVar.k("invite", true);
        qjqVar.k("slug", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ig3 ig3Var = ig3.a;
        ojj ojjVar = ojj.a;
        gdx gdxVar = gdx.a;
        return new egh[]{ig3Var, ojjVar, ig3Var, ojjVar, ojjVar, gdxVar, gdxVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strB;
        boolean z;
        long j;
        boolean z2;
        long j2;
        long j3;
        String str;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            boolean zV = ut3Var.v();
            long jO = ut3Var.o();
            boolean zV2 = ut3Var.v();
            long jO2 = ut3Var.o();
            long jO3 = ut3Var.o();
            String strB2 = ut3Var.B();
            strB = ut3Var.B();
            z = zV;
            j = jO;
            z2 = zV2;
            j2 = jO2;
            j3 = jO3;
            str = strB2;
            i = 127;
        } else {
            boolean z3 = true;
            boolean zE = false;
            int i2 = 0;
            long jR = 0;
            long jR2 = 0;
            long jR3 = 0;
            String strJ = null;
            String strJ2 = null;
            boolean zE2 = false;
            while (z3) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z3 = false;
                        break;
                    case 0:
                        zE2 = zk5VarB.E(emvVar, 0);
                        i2 |= 1;
                        break;
                    case 1:
                        jR = zk5VarB.r(emvVar, 1);
                        i2 |= 2;
                        break;
                    case 2:
                        zE = zk5VarB.E(emvVar, 2);
                        i2 |= 4;
                        break;
                    case 3:
                        jR2 = zk5VarB.r(emvVar, 3);
                        i2 |= 8;
                        break;
                    case 4:
                        jR3 = zk5VarB.r(emvVar, 4);
                        i2 |= 16;
                        break;
                    case 5:
                        strJ2 = zk5VarB.j(emvVar, 5);
                        i2 |= 32;
                        break;
                    case 6:
                        strJ = zk5VarB.j(emvVar, 6);
                        i2 |= 64;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            strB = strJ;
            z = zE2;
            j = jR;
            z2 = zE;
            j2 = jR2;
            j3 = jR3;
            str = strJ2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new kzi(i, z, j, z2, j2, j3, str, strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        kzi kziVar = (kzi) obj;
        kziVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.j(emvVar, 0, kziVar.b);
        long j = kziVar.d;
        String str = kziVar.i;
        String str2 = kziVar.h;
        bl5VarB.g(emvVar, 1, j);
        bl5VarB.j(emvVar, 2, kziVar.e);
        bl5VarB.g(emvVar, 3, kziVar.f);
        bl5VarB.g(emvVar, 4, kziVar.g);
        if (bl5VarB.e(emvVar) || !Intrinsics.f(str2, "")) {
            bl5VarB.p(emvVar, 5, str2);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(str, "")) {
            bl5VarB.p(emvVar, 6, str);
        }
        bl5VarB.a(emvVar);
    }
}

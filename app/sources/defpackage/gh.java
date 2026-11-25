package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gh implements zhe {
    public static final gh a;
    private static final emv descriptor;

    static {
        gh ghVar = new gh();
        a = ghVar;
        qjq qjqVar = new qjq("com.alltrails.challenges.data.response.ActivityChallengeResponseItem", ghVar, 7);
        qjqVar.k("id", false);
        qjqVar.k("uid", false);
        qjqVar.k("logoUrl", false);
        qjqVar.k(LinkHeader.Parameters.Title, false);
        qjqVar.k("description", false);
        qjqVar.k("isCompleted", false);
        qjqVar.k("progress", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{ojj.a, gdxVar, gdxVar, gdxVar, gdxVar, ig3.a, ih.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        kh khVar;
        int i;
        long j;
        String str;
        String str2;
        String str3;
        String str4;
        boolean z;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            String strB4 = ut3Var.B();
            boolean zV = ut3Var.v();
            khVar = (kh) ut3Var.A(emvVar, 6, ih.a, null);
            i = 127;
            j = jO;
            str = strB;
            str2 = strB2;
            str3 = strB3;
            str4 = strB4;
            z = zV;
        } else {
            boolean z2 = true;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            String strJ4 = null;
            boolean zE = false;
            long jR = 0;
            kh khVar2 = null;
            int i2 = 0;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z2 = false;
                        continue;
                    case 0:
                        jR = zk5VarB.r(emvVar, 0);
                        i2 |= 1;
                        break;
                    case 1:
                        strJ = zk5VarB.j(emvVar, 1);
                        i2 |= 2;
                        break;
                    case 2:
                        strJ2 = zk5VarB.j(emvVar, 2);
                        i2 |= 4;
                        break;
                    case 3:
                        strJ3 = zk5VarB.j(emvVar, 3);
                        i2 |= 8;
                        break;
                    case 4:
                        strJ4 = zk5VarB.j(emvVar, 4);
                        i2 |= 16;
                        break;
                    case 5:
                        zE = zk5VarB.E(emvVar, 5);
                        i2 |= 32;
                        break;
                    case 6:
                        khVar2 = (kh) zk5VarB.A(emvVar, 6, ih.a, khVar2);
                        i2 |= 64;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            khVar = khVar2;
            i = i2;
            j = jR;
            str = strJ;
            str2 = strJ2;
            str3 = strJ3;
            str4 = strJ4;
            z = zE;
        }
        zk5VarB.a(emvVar);
        return new lh(i, j, str, str2, str3, str4, z, khVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        lh lhVar = (lh) obj;
        lhVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.g(emvVar, 0, lhVar.a);
        bl5VarB.p(emvVar, 1, lhVar.b);
        bl5VarB.p(emvVar, 2, lhVar.c);
        bl5VarB.p(emvVar, 3, lhVar.d);
        bl5VarB.p(emvVar, 4, lhVar.e);
        bl5VarB.j(emvVar, 5, lhVar.f);
        bl5VarB.k(emvVar, 6, ih.a, lhVar.g);
        bl5VarB.a(emvVar);
    }
}

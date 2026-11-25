package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wba implements zhe {
    public static final wba a;
    private static final emv descriptor;

    static {
        wba wbaVar = new wba();
        a = wbaVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.network.service.video.EndpointAttachMapVideo.Response.Video", wbaVar, 16);
        qjqVar.k("id", false);
        qjqVar.k("uploadId", false);
        qjqVar.k("status", false);
        qjqVar.k("processingStatus", false);
        qjqVar.k("userId", false);
        qjqVar.k("assetId", true);
        qjqVar.k("playbackId", true);
        qjqVar.k("playbackPath", true);
        qjqVar.k("playbackUrl", true);
        qjqVar.k("thumbnailUrl", true);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("description", true);
        qjqVar.k("latitude", true);
        qjqVar.k("longitude", true);
        qjqVar.k("resourceType", true);
        qjqVar.k("createdAt", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        egh eghVarV = cn3.V(gdxVar);
        egh eghVarV2 = cn3.V(gdxVar);
        egh eghVarV3 = cn3.V(gdxVar);
        egh eghVarV4 = cn3.V(gdxVar);
        egh eghVarV5 = cn3.V(gdxVar);
        egh eghVarV6 = cn3.V(gdxVar);
        egh eghVarV7 = cn3.V(gdxVar);
        ql9 ql9Var = ql9.a;
        egh eghVarV8 = cn3.V(ql9Var);
        egh eghVarV9 = cn3.V(ql9Var);
        egh eghVarV10 = cn3.V(gdxVar);
        egh eghVarV11 = cn3.V(gdxVar);
        ojj ojjVar = ojj.a;
        return new egh[]{ojjVar, gdxVar, gdxVar, sug.a, ojjVar, eghVarV, eghVarV2, eghVarV3, eghVarV4, eghVarV5, eghVarV6, eghVarV7, eghVarV8, eghVarV9, eghVarV10, eghVarV11};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        int i;
        Double d;
        String str2;
        Double d2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        long j;
        String str10;
        String str11;
        int i2;
        long j2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            int iK = ut3Var.k();
            long jO2 = ut3Var.o();
            gdx gdxVar = gdx.a;
            String str12 = (String) ut3Var.l(emvVar, 5, gdxVar);
            String str13 = (String) ut3Var.l(emvVar, 6, gdxVar);
            String str14 = (String) ut3Var.l(emvVar, 7, gdxVar);
            String str15 = (String) ut3Var.l(emvVar, 8, gdxVar);
            String str16 = (String) ut3Var.l(emvVar, 9, gdxVar);
            String str17 = (String) ut3Var.l(emvVar, 10, gdxVar);
            String str18 = (String) ut3Var.l(emvVar, 11, gdxVar);
            ql9 ql9Var = ql9.a;
            Double d3 = (Double) ut3Var.l(emvVar, 12, ql9Var);
            Double d4 = (Double) ut3Var.l(emvVar, 13, ql9Var);
            String str19 = (String) ut3Var.l(emvVar, 14, gdxVar);
            d = d4;
            str = (String) ut3Var.l(emvVar, 15, gdxVar);
            i = 65535;
            str2 = str19;
            d2 = d3;
            str3 = str18;
            str4 = str17;
            str5 = str16;
            str6 = str14;
            str7 = str13;
            str8 = str12;
            str9 = str15;
            j = jO;
            str10 = strB;
            str11 = strB2;
            i2 = iK;
            j2 = jO2;
        } else {
            Object obj = null;
            boolean z = true;
            Double d5 = null;
            String str20 = null;
            Double d6 = null;
            String str21 = null;
            String str22 = null;
            String str23 = null;
            String str24 = null;
            String str25 = null;
            String str26 = null;
            String str27 = null;
            String strJ = null;
            String strJ2 = null;
            long jR = 0;
            long jR2 = 0;
            int i3 = 0;
            int iN = 0;
            String str28 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        jR = zk5VarB.r(emvVar, 0);
                        i3 |= 1;
                        break;
                    case 1:
                        strJ = zk5VarB.j(emvVar, 1);
                        i3 |= 2;
                        break;
                    case 2:
                        strJ2 = zk5VarB.j(emvVar, 2);
                        i3 |= 4;
                        break;
                    case 3:
                        iN = zk5VarB.n(emvVar, 3);
                        i3 |= 8;
                        break;
                    case 4:
                        jR2 = zk5VarB.r(emvVar, 4);
                        i3 |= 16;
                        break;
                    case 5:
                        str26 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i3 |= 32;
                        break;
                    case 6:
                        str25 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i3 |= 64;
                        break;
                    case 7:
                        str24 = (String) zk5VarB.l(emvVar, 7, gdx.a);
                        i3 |= 128;
                        break;
                    case 8:
                        str27 = (String) zk5VarB.l(emvVar, 8, gdx.a);
                        i3 |= 256;
                        break;
                    case 9:
                        str23 = (String) zk5VarB.l(emvVar, 9, gdx.a);
                        i3 |= 512;
                        break;
                    case 10:
                        str22 = (String) zk5VarB.l(emvVar, 10, gdx.a);
                        i3 |= 1024;
                        break;
                    case 11:
                        str21 = (String) zk5VarB.l(emvVar, 11, gdx.a);
                        i3 |= 2048;
                        break;
                    case 12:
                        d6 = (Double) zk5VarB.l(emvVar, 12, ql9.a);
                        i3 |= 4096;
                        break;
                    case 13:
                        d5 = (Double) zk5VarB.l(emvVar, 13, ql9.a);
                        i3 |= 8192;
                        break;
                    case 14:
                        str20 = (String) zk5VarB.l(emvVar, 14, gdx.a);
                        i3 |= 16384;
                        break;
                    case 15:
                        str28 = (String) zk5VarB.l(emvVar, 15, gdx.a);
                        i3 |= 32768;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            str = str28;
            i = i3;
            d = d5;
            str2 = str20;
            d2 = d6;
            str3 = str21;
            str4 = str22;
            str5 = str23;
            str6 = str24;
            str7 = str25;
            str8 = str26;
            str9 = str27;
            j = jR;
            str10 = strJ;
            str11 = strJ2;
            i2 = iN;
            j2 = jR2;
        }
        zk5VarB.a(emvVar);
        return new yba(i, j, str10, str11, i2, j2, str8, str7, str6, str9, str5, str4, str3, d2, d, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        yba ybaVar = (yba) obj;
        ybaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        long j = ybaVar.a;
        String str = ybaVar.p;
        String str2 = ybaVar.o;
        Double d = ybaVar.n;
        Double d2 = ybaVar.m;
        String str3 = ybaVar.l;
        String str4 = ybaVar.k;
        String str5 = ybaVar.j;
        String str6 = ybaVar.i;
        String str7 = ybaVar.h;
        String str8 = ybaVar.g;
        String str9 = ybaVar.f;
        bl5VarB.g(emvVar, 0, j);
        bl5VarB.p(emvVar, 1, ybaVar.b);
        bl5VarB.p(emvVar, 2, ybaVar.c);
        bl5VarB.B(3, ybaVar.d, emvVar);
        bl5VarB.g(emvVar, 4, ybaVar.e);
        if (bl5VarB.e(emvVar) || str9 != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str9);
        }
        if (bl5VarB.e(emvVar) || str8 != null) {
            bl5VarB.q(emvVar, 6, gdx.a, str8);
        }
        if (bl5VarB.e(emvVar) || str7 != null) {
            bl5VarB.q(emvVar, 7, gdx.a, str7);
        }
        if (bl5VarB.e(emvVar) || str6 != null) {
            bl5VarB.q(emvVar, 8, gdx.a, str6);
        }
        if (bl5VarB.e(emvVar) || str5 != null) {
            bl5VarB.q(emvVar, 9, gdx.a, str5);
        }
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 10, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 11, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || d2 != null) {
            bl5VarB.q(emvVar, 12, ql9.a, d2);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 13, ql9.a, d);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 14, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 15, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}

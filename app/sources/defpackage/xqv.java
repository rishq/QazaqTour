package defpackage;

import com.google.android.gms.location.FusedLocationProviderClient;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xqv implements zhe {
    public static final xqv a;
    private static final emv descriptor;

    static {
        xqv xqvVar = new xqv();
        a = xqvVar;
        qjq qjqVar = new qjq("com.qazaqtour.qazaqtour.util.telemetry.export.sessionData.SessionDataExport.SessionDataSession.SessionDataLocation", xqvVar, 21);
        qjqVar.k("timestamp", false);
        qjqVar.k("locationTimestamp", false);
        qjqVar.k("latitude", false);
        qjqVar.k("longitude", false);
        qjqVar.k("altitude", false);
        qjqVar.k("horizontalAccuracy", true);
        qjqVar.k(FusedLocationProviderClient.KEY_VERTICAL_ACCURACY, true);
        qjqVar.k("speed", true);
        qjqVar.k("speedAccuracy", true);
        qjqVar.k("course", true);
        qjqVar.k("courseAccuracy", true);
        qjqVar.k("heading", true);
        qjqVar.k("headingAccuracy", true);
        qjqVar.k("classification", false);
        qjqVar.k("classificationId", true);
        qjqVar.k("segmentIndex", true);
        qjqVar.k("metadata", true);
        qjqVar.k("subsystem", false);
        qjqVar.k("category", false);
        qjqVar.k("logLevel", false);
        qjqVar.k("sourceInfo", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = zqv.v;
        ql9 ql9Var = ql9.a;
        egh eghVarV = cn3.V(ql9Var);
        egh eghVarV2 = cn3.V(ql9Var);
        egh eghVarV3 = cn3.V(ql9Var);
        egh eghVarV4 = cn3.V(ql9Var);
        egh eghVarV5 = cn3.V(ql9Var);
        egh eghVarV6 = cn3.V(ql9Var);
        egh eghVarV7 = cn3.V(ql9Var);
        egh eghVarV8 = cn3.V(ql9Var);
        gdx gdxVar = gdx.a;
        egh eghVarV9 = cn3.V(gdxVar);
        sug sugVar = sug.a;
        egh eghVarV10 = cn3.V(sugVar);
        egh eghVarV11 = cn3.V((egh) xvhVarArr[16].getValue());
        ojj ojjVar = ojj.a;
        return new egh[]{ojjVar, ojjVar, ql9Var, ql9Var, ql9Var, eghVarV, eghVarV2, eghVarV3, eghVarV4, eghVarV5, eghVarV6, eghVarV7, eghVarV8, gdxVar, eghVarV9, eghVarV10, eghVarV11, gdxVar, gdxVar, sugVar, erv.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        grv grvVar;
        int i;
        Map map;
        Double d;
        Integer num;
        String str;
        String str2;
        Double d2;
        Double d3;
        Double d4;
        Double d5;
        Double d6;
        Double d7;
        Double d8;
        String str3;
        long j;
        long j2;
        double d9;
        double d10;
        double d11;
        String str4;
        int i2;
        int i3;
        char c;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = zqv.v;
        int i4 = 15;
        char c2 = 6;
        char c3 = 5;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            long jO2 = ut3Var.o();
            double dS = ut3Var.s();
            double dS2 = ut3Var.s();
            double dS3 = ut3Var.s();
            ql9 ql9Var = ql9.a;
            Double d12 = (Double) ut3Var.l(emvVar, 5, ql9Var);
            Double d13 = (Double) ut3Var.l(emvVar, 6, ql9Var);
            Double d14 = (Double) ut3Var.l(emvVar, 7, ql9Var);
            Double d15 = (Double) ut3Var.l(emvVar, 8, ql9Var);
            Double d16 = (Double) ut3Var.l(emvVar, 9, ql9Var);
            Double d17 = (Double) ut3Var.l(emvVar, 10, ql9Var);
            Double d18 = (Double) ut3Var.l(emvVar, 11, ql9Var);
            Double d19 = (Double) ut3Var.l(emvVar, 12, ql9Var);
            String strB = ut3Var.B();
            String str5 = (String) ut3Var.l(emvVar, 14, gdx.a);
            Integer num2 = (Integer) ut3Var.l(emvVar, 15, sug.a);
            Map map2 = (Map) ut3Var.l(emvVar, 16, (egh) xvhVarArr[16].getValue());
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            int iK = ut3Var.k();
            num = num2;
            grvVar = (grv) ut3Var.A(emvVar, 20, erv.a, null);
            i = 2097151;
            str = str5;
            str2 = strB;
            d2 = d18;
            d3 = d17;
            d4 = d16;
            d5 = d14;
            d6 = d13;
            d7 = d12;
            d8 = d15;
            str3 = strB2;
            j = jO;
            j2 = jO2;
            d9 = dS;
            d10 = dS2;
            d11 = dS3;
            str4 = strB3;
            i2 = iK;
            map = map2;
            d = d19;
        } else {
            long jR = 0;
            long jR2 = 0;
            double dG = 0.0d;
            double dG2 = 0.0d;
            double dG3 = 0.0d;
            grv grvVar2 = null;
            int i5 = 0;
            Map map3 = null;
            Double d20 = null;
            Integer num3 = null;
            String str6 = null;
            String strJ = null;
            Double d21 = null;
            Double d22 = null;
            Double d23 = null;
            Double d24 = null;
            Double d25 = null;
            Double d26 = null;
            Double d27 = null;
            String strJ2 = null;
            String strJ3 = null;
            int iN = 0;
            boolean z = true;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        i4 = 15;
                        c3 = 5;
                        break;
                    case 0:
                        jR = zk5VarB.r(emvVar, 0);
                        i5 |= 1;
                        i4 = 15;
                        c2 = 6;
                        c3 = 5;
                        break;
                    case 1:
                        c = c3;
                        jR2 = zk5VarB.r(emvVar, 1);
                        i5 |= 2;
                        c3 = c;
                        i4 = 15;
                        c2 = 6;
                        break;
                    case 2:
                        c = c3;
                        dG = zk5VarB.G(emvVar, 2);
                        i5 |= 4;
                        c3 = c;
                        i4 = 15;
                        c2 = 6;
                        break;
                    case 3:
                        c = c3;
                        dG2 = zk5VarB.G(emvVar, 3);
                        i5 |= 8;
                        c3 = c;
                        i4 = 15;
                        c2 = 6;
                        break;
                    case 4:
                        c = c3;
                        dG3 = zk5VarB.G(emvVar, 4);
                        i5 |= 16;
                        c3 = c;
                        i4 = 15;
                        c2 = 6;
                        break;
                    case 5:
                        c = 5;
                        d26 = (Double) zk5VarB.l(emvVar, 5, ql9.a);
                        i5 |= 32;
                        c3 = c;
                        i4 = 15;
                        c2 = 6;
                        break;
                    case 6:
                        d25 = (Double) zk5VarB.l(emvVar, 6, ql9.a);
                        i5 |= 64;
                        c2 = 6;
                        i4 = 15;
                        c3 = 5;
                        break;
                    case 7:
                        d24 = (Double) zk5VarB.l(emvVar, 7, ql9.a);
                        i5 |= 128;
                        c2 = 6;
                        c3 = 5;
                        break;
                    case 8:
                        d27 = (Double) zk5VarB.l(emvVar, 8, ql9.a);
                        i5 |= 256;
                        c2 = 6;
                        c3 = 5;
                        break;
                    case 9:
                        d23 = (Double) zk5VarB.l(emvVar, 9, ql9.a);
                        i5 |= 512;
                        c2 = 6;
                        c3 = 5;
                        break;
                    case 10:
                        d22 = (Double) zk5VarB.l(emvVar, 10, ql9.a);
                        i5 |= 1024;
                        c2 = 6;
                        c3 = 5;
                        break;
                    case 11:
                        d21 = (Double) zk5VarB.l(emvVar, 11, ql9.a);
                        i5 |= 2048;
                        c2 = 6;
                        c3 = 5;
                        break;
                    case 12:
                        d20 = (Double) zk5VarB.l(emvVar, 12, ql9.a);
                        i5 |= 4096;
                        c2 = 6;
                        c3 = 5;
                        break;
                    case 13:
                        strJ = zk5VarB.j(emvVar, 13);
                        i5 |= 8192;
                        c2 = 6;
                        c3 = 5;
                        break;
                    case 14:
                        str6 = (String) zk5VarB.l(emvVar, 14, gdx.a);
                        i5 |= 16384;
                        c2 = 6;
                        c3 = 5;
                        break;
                    case 15:
                        num3 = (Integer) zk5VarB.l(emvVar, i4, sug.a);
                        i5 |= 32768;
                        c2 = 6;
                        c3 = 5;
                        break;
                    case 16:
                        map3 = (Map) zk5VarB.l(emvVar, 16, (egh) xvhVarArr[16].getValue());
                        i5 |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        c2 = 6;
                        c3 = 5;
                        break;
                    case 17:
                        strJ2 = zk5VarB.j(emvVar, 17);
                        i3 = 131072;
                        i5 |= i3;
                        c2 = 6;
                        c3 = 5;
                        break;
                    case 18:
                        strJ3 = zk5VarB.j(emvVar, 18);
                        i3 = 262144;
                        i5 |= i3;
                        c2 = 6;
                        c3 = 5;
                        break;
                    case 19:
                        iN = zk5VarB.n(emvVar, 19);
                        i3 = 524288;
                        i5 |= i3;
                        c2 = 6;
                        c3 = 5;
                        break;
                    case 20:
                        grvVar2 = (grv) zk5VarB.A(emvVar, 20, erv.a, grvVar2);
                        i3 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        i5 |= i3;
                        c2 = 6;
                        c3 = 5;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            grvVar = grvVar2;
            i = i5;
            map = map3;
            d = d20;
            num = num3;
            str = str6;
            str2 = strJ;
            d2 = d21;
            d3 = d22;
            d4 = d23;
            d5 = d24;
            d6 = d25;
            d7 = d26;
            d8 = d27;
            str3 = strJ2;
            j = jR;
            j2 = jR2;
            d9 = dG;
            d10 = dG2;
            d11 = dG3;
            str4 = strJ3;
            i2 = iN;
        }
        zk5VarB.a(emvVar);
        return new zqv(i, j, j2, d9, d10, d11, d7, d6, d5, d8, d4, d3, d2, d, str2, str, num, map, str3, str4, i2, grvVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        zqv zqvVar = (zqv) obj;
        zqvVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = zqv.v;
        long j = zqvVar.a;
        Map map = zqvVar.q;
        Integer num = zqvVar.p;
        String str = zqvVar.o;
        Double d = zqvVar.m;
        Double d2 = zqvVar.l;
        Double d3 = zqvVar.k;
        Double d4 = zqvVar.j;
        Double d5 = zqvVar.i;
        Double d6 = zqvVar.h;
        Double d7 = zqvVar.g;
        Double d8 = zqvVar.f;
        bl5VarB.g(emvVar, 0, j);
        bl5VarB.g(emvVar, 1, zqvVar.b);
        bl5VarB.l(emvVar, 2, zqvVar.c);
        bl5VarB.l(emvVar, 3, zqvVar.d);
        bl5VarB.l(emvVar, 4, zqvVar.e);
        if (bl5VarB.e(emvVar) || d8 != null) {
            bl5VarB.q(emvVar, 5, ql9.a, d8);
        }
        if (bl5VarB.e(emvVar) || d7 != null) {
            bl5VarB.q(emvVar, 6, ql9.a, d7);
        }
        if (bl5VarB.e(emvVar) || d6 != null) {
            bl5VarB.q(emvVar, 7, ql9.a, d6);
        }
        if (bl5VarB.e(emvVar) || d5 != null) {
            bl5VarB.q(emvVar, 8, ql9.a, d5);
        }
        if (bl5VarB.e(emvVar) || d4 != null) {
            bl5VarB.q(emvVar, 9, ql9.a, d4);
        }
        if (bl5VarB.e(emvVar) || d3 != null) {
            bl5VarB.q(emvVar, 10, ql9.a, d3);
        }
        if (bl5VarB.e(emvVar) || d2 != null) {
            bl5VarB.q(emvVar, 11, ql9.a, d2);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 12, ql9.a, d);
        }
        bl5VarB.p(emvVar, 13, zqvVar.n);
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 14, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 15, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || map != null) {
            bl5VarB.q(emvVar, 16, (egh) xvhVarArr[16].getValue(), map);
        }
        bl5VarB.p(emvVar, 17, zqvVar.r);
        bl5VarB.p(emvVar, 18, zqvVar.s);
        bl5VarB.B(19, zqvVar.t, emvVar);
        bl5VarB.k(emvVar, 20, erv.a, zqvVar.u);
        bl5VarB.a(emvVar);
    }
}

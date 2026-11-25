package defpackage;

import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ywm implements zhe {
    public static final ywm a;
    private static final emv descriptor;

    static {
        ywm ywmVar = new ywm();
        a = ywmVar;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.payload.NetworkCapturedCall", ywmVar, 21);
        qjqVar.k("dur", true);
        qjqVar.k("et", true);
        qjqVar.k("m", true);
        qjqVar.k("mu", true);
        qjqVar.k("id", true);
        qjqVar.k("qb", true);
        qjqVar.k("qi", true);
        qjqVar.k("qq", true);
        qjqVar.k("qh", true);
        qjqVar.k("qz", true);
        qjqVar.k("sb", true);
        qjqVar.k("si", true);
        qjqVar.k("sh", true);
        qjqVar.k("sz", true);
        qjqVar.k("sc", true);
        qjqVar.k("sid", true);
        qjqVar.k("usi", true);
        qjqVar.k("st", true);
        qjqVar.k(RtspHeaders.Values.URL, true);
        qjqVar.k("em", true);
        qjqVar.k("ne", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = axm.v;
        ojj ojjVar = ojj.a;
        egh eghVarV = cn3.V(ojjVar);
        egh eghVarV2 = cn3.V(ojjVar);
        gdx gdxVar = gdx.a;
        egh eghVarV3 = cn3.V(gdxVar);
        egh eghVarV4 = cn3.V(gdxVar);
        egh eghVarV5 = cn3.V(gdxVar);
        sug sugVar = sug.a;
        return new egh[]{eghVarV, eghVarV2, eghVarV3, eghVarV4, gdxVar, eghVarV5, cn3.V(sugVar), cn3.V(gdxVar), cn3.V((egh) xvhVarArr[8].getValue()), cn3.V(sugVar), cn3.V(gdxVar), cn3.V(sugVar), cn3.V((egh) xvhVarArr[12].getValue()), cn3.V(sugVar), cn3.V(sugVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(ojjVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        String str;
        Integer num;
        Map map;
        Integer num2;
        String str2;
        Long l;
        String str3;
        String str4;
        String str5;
        String str6;
        Integer num3;
        String str7;
        String str8;
        Map map2;
        Long l2;
        Long l3;
        String str9;
        Integer num4;
        String str10;
        Integer num5;
        String str11;
        int i2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = axm.v;
        int i3 = 5;
        boolean z = true;
        boolean z2 = false;
        if (zk5VarB instanceof q78) {
            ojj ojjVar = ojj.a;
            ut3 ut3Var = (ut3) zk5VarB;
            Long l4 = (Long) ut3Var.l(emvVar, 0, ojjVar);
            Long l5 = (Long) ut3Var.l(emvVar, 1, ojjVar);
            gdx gdxVar = gdx.a;
            String str12 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str13 = (String) ut3Var.l(emvVar, 3, gdxVar);
            String strB = ut3Var.B();
            String str14 = (String) ut3Var.l(emvVar, 5, gdxVar);
            sug sugVar = sug.a;
            Integer num6 = (Integer) ut3Var.l(emvVar, 6, sugVar);
            String str15 = (String) ut3Var.l(emvVar, 7, gdxVar);
            Map map3 = (Map) ut3Var.l(emvVar, 8, (egh) xvhVarArr[8].getValue());
            Integer num7 = (Integer) ut3Var.l(emvVar, 9, sugVar);
            String str16 = (String) ut3Var.l(emvVar, 10, gdxVar);
            Integer num8 = (Integer) ut3Var.l(emvVar, 11, sugVar);
            Map map4 = (Map) ut3Var.l(emvVar, 12, (egh) xvhVarArr[12].getValue());
            Integer num9 = (Integer) ut3Var.l(emvVar, 13, sugVar);
            Integer num10 = (Integer) ut3Var.l(emvVar, 14, sugVar);
            String str17 = (String) ut3Var.l(emvVar, 15, gdxVar);
            String str18 = (String) ut3Var.l(emvVar, 16, gdxVar);
            Long l6 = (Long) ut3Var.l(emvVar, 17, ojjVar);
            String str19 = (String) ut3Var.l(emvVar, 18, gdxVar);
            str3 = (String) ut3Var.l(emvVar, 19, gdxVar);
            str4 = (String) ut3Var.l(emvVar, 20, gdxVar);
            str5 = str19;
            num3 = num9;
            str7 = str13;
            i = 2097151;
            str8 = str12;
            map2 = map3;
            l2 = l5;
            l3 = l4;
            str9 = str17;
            num4 = num7;
            str10 = str15;
            num5 = num6;
            l = l6;
            str2 = str18;
            num2 = num10;
            map = map4;
            str6 = str14;
            str11 = strB;
            str = str16;
            num = num8;
        } else {
            boolean z3 = true;
            int i4 = 0;
            String str20 = null;
            Integer num11 = null;
            Map map5 = null;
            Integer num12 = null;
            String str21 = null;
            Long l7 = null;
            String str22 = null;
            String str23 = null;
            String str24 = null;
            String str25 = null;
            Integer num13 = null;
            String str26 = null;
            String str27 = null;
            Map map6 = null;
            Long l8 = null;
            Long l9 = null;
            String str28 = null;
            Integer num14 = null;
            String str29 = null;
            Integer num15 = null;
            String strJ = null;
            while (z3) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z2 = z2;
                        z3 = z2;
                        i3 = 5;
                        break;
                    case 0:
                        l9 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                        i4 |= 1;
                        z2 = false;
                        i3 = 5;
                        z = true;
                        break;
                    case 1:
                        l8 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                        i4 |= 2;
                        z = true;
                        i3 = 5;
                        z2 = false;
                        break;
                    case 2:
                        str27 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i4 |= 4;
                        z = true;
                        z2 = false;
                        break;
                    case 3:
                        str26 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i4 |= 8;
                        z = true;
                        z2 = false;
                        break;
                    case 4:
                        strJ = zk5VarB.j(emvVar, 4);
                        i4 |= 16;
                        z = true;
                        z2 = false;
                        break;
                    case 5:
                        str25 = (String) zk5VarB.l(emvVar, i3, gdx.a);
                        i4 |= 32;
                        z = true;
                        z2 = false;
                        break;
                    case 6:
                        num15 = (Integer) zk5VarB.l(emvVar, 6, sug.a);
                        i4 |= 64;
                        z = true;
                        z2 = false;
                        break;
                    case 7:
                        str29 = (String) zk5VarB.l(emvVar, 7, gdx.a);
                        i4 |= 128;
                        z = true;
                        z2 = false;
                        break;
                    case 8:
                        map6 = (Map) zk5VarB.l(emvVar, 8, (egh) xvhVarArr[8].getValue());
                        i4 |= 256;
                        z = true;
                        z2 = false;
                        break;
                    case 9:
                        num14 = (Integer) zk5VarB.l(emvVar, 9, sug.a);
                        i4 |= 512;
                        z = true;
                        z2 = false;
                        break;
                    case 10:
                        str20 = (String) zk5VarB.l(emvVar, 10, gdx.a);
                        i4 |= 1024;
                        z = true;
                        z2 = false;
                        break;
                    case 11:
                        num11 = (Integer) zk5VarB.l(emvVar, 11, sug.a);
                        i4 |= 2048;
                        z = true;
                        z2 = false;
                        break;
                    case 12:
                        map5 = (Map) zk5VarB.l(emvVar, 12, (egh) xvhVarArr[12].getValue());
                        i4 |= 4096;
                        z = true;
                        z2 = false;
                        break;
                    case 13:
                        num13 = (Integer) zk5VarB.l(emvVar, 13, sug.a);
                        i4 |= 8192;
                        z = true;
                        z2 = false;
                        break;
                    case 14:
                        i4 |= 16384;
                        num12 = (Integer) zk5VarB.l(emvVar, 14, sug.a);
                        z = true;
                        z2 = false;
                        break;
                    case 15:
                        str28 = (String) zk5VarB.l(emvVar, 15, gdx.a);
                        i2 = 32768;
                        i4 |= i2;
                        z = true;
                        z2 = false;
                        break;
                    case 16:
                        String str30 = (String) zk5VarB.l(emvVar, 16, gdx.a);
                        i4 |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        str21 = str30;
                        z = true;
                        z2 = false;
                        break;
                    case 17:
                        l7 = (Long) zk5VarB.l(emvVar, 17, ojj.a);
                        i2 = 131072;
                        i4 |= i2;
                        z = true;
                        z2 = false;
                        break;
                    case 18:
                        str24 = (String) zk5VarB.l(emvVar, 18, gdx.a);
                        i2 = 262144;
                        i4 |= i2;
                        z = true;
                        z2 = false;
                        break;
                    case 19:
                        str22 = (String) zk5VarB.l(emvVar, 19, gdx.a);
                        i2 = 524288;
                        i4 |= i2;
                        z = true;
                        z2 = false;
                        break;
                    case 20:
                        str23 = (String) zk5VarB.l(emvVar, 20, gdx.a);
                        i2 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        i4 |= i2;
                        z = true;
                        z2 = false;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            i = i4;
            str = str20;
            num = num11;
            map = map5;
            num2 = num12;
            str2 = str21;
            l = l7;
            str3 = str22;
            str4 = str23;
            str5 = str24;
            str6 = str25;
            num3 = num13;
            str7 = str26;
            str8 = str27;
            map2 = map6;
            l2 = l8;
            l3 = l9;
            str9 = str28;
            num4 = num14;
            str10 = str29;
            num5 = num15;
            str11 = strJ;
        }
        zk5VarB.a(emvVar);
        return new axm(i, l3, l2, str8, str7, str11, str6, num5, str10, map2, num4, str, num, map, num3, num2, str9, str2, l, str5, str3, str4);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a7  */
    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        axm axmVar = (axm) obj;
        axmVar.getClass();
        String str = axmVar.u;
        String str2 = axmVar.t;
        String str3 = axmVar.s;
        Long l = axmVar.r;
        String str4 = axmVar.q;
        String str5 = axmVar.p;
        Integer num = axmVar.o;
        Integer num2 = axmVar.n;
        Map map = axmVar.m;
        Integer num3 = axmVar.l;
        String str6 = axmVar.k;
        Integer num4 = axmVar.j;
        Map map2 = axmVar.i;
        String str7 = axmVar.h;
        Integer num5 = axmVar.g;
        String str8 = axmVar.f;
        String str9 = axmVar.e;
        String str10 = axmVar.d;
        String str11 = axmVar.c;
        Long l2 = axmVar.b;
        Long l3 = axmVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = axm.v;
        if (bl5VarB.e(emvVar) || l3 != null) {
            bl5VarB.q(emvVar, 0, ojj.a, l3);
        }
        if (bl5VarB.e(emvVar) || l2 != null) {
            bl5VarB.q(emvVar, 1, ojj.a, l2);
        }
        if (bl5VarB.e(emvVar) || str11 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str11);
        }
        if (bl5VarB.e(emvVar) || str10 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str10);
        }
        if (bl5VarB.e(emvVar)) {
            bl5VarB.p(emvVar, 4, str9);
        } else {
            String string = UUID.randomUUID().toString();
            string.getClass();
            if (!Intrinsics.f(str9, string)) {
                bl5VarB.p(emvVar, 4, str9);
            }
        }
        if (bl5VarB.e(emvVar) || str8 != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str8);
        }
        if (bl5VarB.e(emvVar) || num5 != null) {
            bl5VarB.q(emvVar, 6, sug.a, num5);
        }
        if (bl5VarB.e(emvVar) || str7 != null) {
            bl5VarB.q(emvVar, 7, gdx.a, str7);
        }
        if (bl5VarB.e(emvVar) || map2 != null) {
            bl5VarB.q(emvVar, 8, (egh) xvhVarArr[8].getValue(), map2);
        }
        if (bl5VarB.e(emvVar) || num4 != null) {
            bl5VarB.q(emvVar, 9, sug.a, num4);
        }
        if (bl5VarB.e(emvVar) || str6 != null) {
            bl5VarB.q(emvVar, 10, gdx.a, str6);
        }
        if (bl5VarB.e(emvVar) || num3 != null) {
            bl5VarB.q(emvVar, 11, sug.a, num3);
        }
        if (bl5VarB.e(emvVar) || map != 0) {
            bl5VarB.q(emvVar, 12, (egh) xvhVarArr[12].getValue(), map);
        }
        if (bl5VarB.e(emvVar) || num2 != 0) {
            bl5VarB.q(emvVar, 13, sug.a, num2);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 14, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || str5 != null) {
            bl5VarB.q(emvVar, 15, gdx.a, str5);
        }
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 16, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 17, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 18, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 19, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 20, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}

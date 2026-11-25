package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wy00 implements zhe {
    public static final wy00 a;
    private static final emv descriptor;

    static {
        wy00 wy00Var = new wy00();
        a = wy00Var;
        qjq qjqVar = new qjq("com.qazaqtour.feature.trip.assistant.data.model.TripPlannerTaskResponse.Completed.Success.Trail", wy00Var, 17);
        qjqVar.k("trail_id", true);
        qjqVar.k("name", true);
        qjqVar.k(RtspHeaders.Values.URL, true);
        qjqVar.k("location", true);
        qjqVar.k("rating", true);
        qjqVar.k("difficulty_rating", true);
        qjqVar.k("route_type", true);
        qjqVar.k("length_miles", true);
        qjqVar.k("length_meters", true);
        qjqVar.k("elevation_gain", true);
        qjqVar.k("duration_minutes", true);
        qjqVar.k("features", true);
        qjqVar.k("profile_photo_url", true);
        qjqVar.k("curated_description", true);
        qjqVar.k("trail_head_latitude", true);
        qjqVar.k("trail_head_longitude", true);
        qjqVar.k("verified_map_id", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = yy00.r;
        ojj ojjVar = ojj.a;
        gdx gdxVar = gdx.a;
        ql9 ql9Var = ql9.a;
        sug sugVar = sug.a;
        return new egh[]{cn3.V(ojjVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(ql9Var), cn3.V(sugVar), cn3.V(gdxVar), cn3.V(ql9Var), cn3.V(ql9Var), cn3.V(gdxVar), cn3.V(sugVar), xvhVarArr[11].getValue(), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(ql9Var), cn3.V(ql9Var), cn3.V(ojjVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Double d;
        String str;
        Integer num;
        int i;
        String str2;
        List list;
        String str3;
        String str4;
        Double d2;
        Double d3;
        Long l;
        String str5;
        Long l2;
        Double d4;
        String str6;
        Integer num2;
        String str7;
        Double d5;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = yy00.r;
        int i2 = 2;
        boolean z = true;
        int i3 = 0;
        if (zk5VarB instanceof q78) {
            ojj ojjVar = ojj.a;
            ut3 ut3Var = (ut3) zk5VarB;
            Long l3 = (Long) ut3Var.l(emvVar, 0, ojjVar);
            gdx gdxVar = gdx.a;
            String str8 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str9 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str10 = (String) ut3Var.l(emvVar, 3, gdxVar);
            ql9 ql9Var = ql9.a;
            Double d6 = (Double) ut3Var.l(emvVar, 4, ql9Var);
            sug sugVar = sug.a;
            Integer num3 = (Integer) ut3Var.l(emvVar, 5, sugVar);
            String str11 = (String) ut3Var.l(emvVar, 6, gdxVar);
            Double d7 = (Double) ut3Var.l(emvVar, 7, ql9Var);
            Double d8 = (Double) ut3Var.l(emvVar, 8, ql9Var);
            String str12 = (String) ut3Var.l(emvVar, 9, gdxVar);
            Integer num4 = (Integer) ut3Var.l(emvVar, 10, sugVar);
            List list2 = (List) ut3Var.A(emvVar, 11, (egh) xvhVarArr[11].getValue(), null);
            String str13 = (String) ut3Var.l(emvVar, 12, gdxVar);
            String str14 = (String) ut3Var.l(emvVar, 13, gdxVar);
            Double d9 = (Double) ut3Var.l(emvVar, 14, ql9Var);
            d3 = (Double) ut3Var.l(emvVar, 15, ql9Var);
            l = (Long) ut3Var.l(emvVar, 16, ojjVar);
            str3 = str13;
            i = 131071;
            str5 = str8;
            l2 = l3;
            str4 = str14;
            d4 = d7;
            str6 = str11;
            num2 = num3;
            str7 = str10;
            d5 = d6;
            d2 = d9;
            list = list2;
            str2 = str9;
            num = num4;
            str = str12;
            d = d8;
        } else {
            int i4 = 16;
            boolean z2 = true;
            Double d10 = null;
            String str15 = null;
            Integer num5 = null;
            String str16 = null;
            List list3 = null;
            String str17 = null;
            String str18 = null;
            Double d11 = null;
            Double d12 = null;
            Long l4 = null;
            String str19 = null;
            Long l5 = null;
            Double d13 = null;
            String str20 = null;
            Integer num6 = null;
            String str21 = null;
            Double d14 = null;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z2 = false;
                        i2 = 2;
                        i4 = 16;
                        break;
                    case 0:
                        l5 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                        i3 |= 1;
                        i2 = 2;
                        z = true;
                        i4 = 16;
                        break;
                    case 1:
                        str19 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i3 |= 2;
                        z = true;
                        i2 = 2;
                        i4 = 16;
                        break;
                    case 2:
                        str16 = (String) zk5VarB.l(emvVar, i2, gdx.a);
                        i3 |= 4;
                        z = true;
                        i4 = 16;
                        break;
                    case 3:
                        str21 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i3 |= 8;
                        z = true;
                        i4 = 16;
                        break;
                    case 4:
                        d14 = (Double) zk5VarB.l(emvVar, 4, ql9.a);
                        i3 |= 16;
                        z = true;
                        i4 = 16;
                        break;
                    case 5:
                        num6 = (Integer) zk5VarB.l(emvVar, 5, sug.a);
                        i3 |= 32;
                        z = true;
                        i4 = 16;
                        break;
                    case 6:
                        str20 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i3 |= 64;
                        z = true;
                        i4 = 16;
                        break;
                    case 7:
                        d13 = (Double) zk5VarB.l(emvVar, 7, ql9.a);
                        i3 |= 128;
                        z = true;
                        i4 = 16;
                        break;
                    case 8:
                        d10 = (Double) zk5VarB.l(emvVar, 8, ql9.a);
                        i3 |= 256;
                        z = true;
                        i4 = 16;
                        break;
                    case 9:
                        str15 = (String) zk5VarB.l(emvVar, 9, gdx.a);
                        i3 |= 512;
                        z = true;
                        i4 = 16;
                        break;
                    case 10:
                        num5 = (Integer) zk5VarB.l(emvVar, 10, sug.a);
                        i3 |= 1024;
                        z = true;
                        i4 = 16;
                        break;
                    case 11:
                        list3 = (List) zk5VarB.A(emvVar, 11, (egh) xvhVarArr[11].getValue(), list3);
                        i3 |= 2048;
                        z = true;
                        i4 = 16;
                        break;
                    case 12:
                        str17 = (String) zk5VarB.l(emvVar, 12, gdx.a);
                        i3 |= 4096;
                        z = true;
                        i4 = 16;
                        break;
                    case 13:
                        str18 = (String) zk5VarB.l(emvVar, 13, gdx.a);
                        i3 |= 8192;
                        z = true;
                        i4 = 16;
                        break;
                    case 14:
                        d11 = (Double) zk5VarB.l(emvVar, 14, ql9.a);
                        i3 |= 16384;
                        z = true;
                        i4 = 16;
                        break;
                    case 15:
                        d12 = (Double) zk5VarB.l(emvVar, 15, ql9.a);
                        i3 |= 32768;
                        z = true;
                        i4 = 16;
                        break;
                    case 16:
                        l4 = (Long) zk5VarB.l(emvVar, i4, ojj.a);
                        i3 |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        z = true;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            d = d10;
            str = str15;
            num = num5;
            i = i3;
            str2 = str16;
            list = list3;
            str3 = str17;
            str4 = str18;
            d2 = d11;
            d3 = d12;
            l = l4;
            str5 = str19;
            l2 = l5;
            d4 = d13;
            str6 = str20;
            num2 = num6;
            str7 = str21;
            d5 = d14;
        }
        zk5VarB.a(emvVar);
        return new yy00(i, l2, str5, str2, str7, d5, num2, str6, d4, d, str, num, list, str3, str4, d2, d3, l);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        yy00 yy00Var = (yy00) obj;
        yy00Var.getClass();
        Long l = yy00Var.q;
        Double d = yy00Var.p;
        Double d2 = yy00Var.o;
        String str = yy00Var.n;
        String str2 = yy00Var.m;
        List list = yy00Var.l;
        Integer num = yy00Var.k;
        String str3 = yy00Var.j;
        Double d3 = yy00Var.i;
        Double d4 = yy00Var.h;
        String str4 = yy00Var.g;
        Integer num2 = yy00Var.f;
        Double d5 = yy00Var.e;
        String str5 = yy00Var.d;
        String str6 = yy00Var.c;
        String str7 = yy00Var.b;
        Long l2 = yy00Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = yy00.r;
        if (bl5VarB.e(emvVar) || l2 != null) {
            bl5VarB.q(emvVar, 0, ojj.a, l2);
        }
        if (bl5VarB.e(emvVar) || str7 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str7);
        }
        if (bl5VarB.e(emvVar) || str6 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str6);
        }
        if (bl5VarB.e(emvVar) || str5 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str5);
        }
        if (bl5VarB.e(emvVar) || d5 != null) {
            bl5VarB.q(emvVar, 4, ql9.a, d5);
        }
        if (bl5VarB.e(emvVar) || num2 != null) {
            bl5VarB.q(emvVar, 5, sug.a, num2);
        }
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 6, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || d4 != null) {
            bl5VarB.q(emvVar, 7, ql9.a, d4);
        }
        if (bl5VarB.e(emvVar) || d3 != null) {
            bl5VarB.q(emvVar, 8, ql9.a, d3);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 9, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 10, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 11, (egh) xvhVarArr[11].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || str2 != 0) {
            bl5VarB.q(emvVar, 12, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != 0) {
            bl5VarB.q(emvVar, 13, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || d2 != null) {
            bl5VarB.q(emvVar, 14, ql9.a, d2);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 15, ql9.a, d);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 16, ojj.a, l);
        }
        bl5VarB.a(emvVar);
    }
}

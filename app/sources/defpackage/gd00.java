package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gd00 implements zhe {
    public static final gd00 a;
    private static final emv descriptor;

    static {
        gd00 gd00Var = new gd00();
        a = gd00Var;
        qjq qjqVar = new qjq("com.alltrails.permits.data.model.TrailPermitApiModel", gd00Var, 17);
        qjqVar.k("id", true);
        qjqVar.k("name", true);
        qjqVar.k("permitName", true);
        qjqVar.k("parkName", true);
        qjqVar.k(RtspHeaders.Values.URL, true);
        qjqVar.k("latitude", true);
        qjqVar.k("longitude", true);
        qjqVar.k("timezone", true);
        qjqVar.k("availabilityType", true);
        qjqVar.k("overview", true);
        qjqVar.k("needToKnow", true);
        qjqVar.k("feesAndCancellations", true);
        qjqVar.k("contacts", true);
        qjqVar.k("importantDates", true);
        qjqVar.k("availabilityCalendar", true);
        qjqVar.k("notifications", true);
        qjqVar.k("permitPeriods", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = id00.r;
        gdx gdxVar = gdx.a;
        ql9 ql9Var = ql9.a;
        return new egh[]{cn3.V(ojj.a), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(ql9Var), cn3.V(ql9Var), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(xzp.a), cn3.V(lzp.a), cn3.V(iyp.a), cn3.V(dyp.a), xvhVarArr[13].getValue(), uxp.a, xvhVarArr[15].getValue(), xvhVarArr[16].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        txp txpVar;
        List list2;
        kyp kypVar;
        fyp fypVar;
        int i;
        List list3;
        Long l;
        String str;
        String str2;
        Double d;
        zzp zzpVar;
        String str3;
        nzp nzpVar;
        Double d2;
        String str4;
        String str5;
        String str6;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = id00.r;
        int i2 = 9;
        char c = 4;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            Long l2 = (Long) ut3Var.l(emvVar, 0, ojj.a);
            gdx gdxVar = gdx.a;
            String str7 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str8 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str9 = (String) ut3Var.l(emvVar, 3, gdxVar);
            String str10 = (String) ut3Var.l(emvVar, 4, gdxVar);
            ql9 ql9Var = ql9.a;
            Double d3 = (Double) ut3Var.l(emvVar, 5, ql9Var);
            Double d4 = (Double) ut3Var.l(emvVar, 6, ql9Var);
            String str11 = (String) ut3Var.l(emvVar, 7, gdxVar);
            String str12 = (String) ut3Var.l(emvVar, 8, gdxVar);
            zzp zzpVar2 = (zzp) ut3Var.l(emvVar, 9, xzp.a);
            nzp nzpVar2 = (nzp) ut3Var.l(emvVar, 10, lzp.a);
            kyp kypVar2 = (kyp) ut3Var.l(emvVar, 11, iyp.a);
            fyp fypVar2 = (fyp) ut3Var.l(emvVar, 12, dyp.a);
            List list4 = (List) ut3Var.A(emvVar, 13, (egh) xvhVarArr[13].getValue(), null);
            txp txpVar2 = (txp) ut3Var.A(emvVar, 14, uxp.a, null);
            list = (List) ut3Var.A(emvVar, 15, (egh) xvhVarArr[15].getValue(), null);
            txpVar = txpVar2;
            str = str7;
            l = l2;
            list3 = (List) ut3Var.A(emvVar, 16, (egh) xvhVarArr[16].getValue(), null);
            i = 131071;
            d = d4;
            zzpVar = zzpVar2;
            str3 = str11;
            nzpVar = nzpVar2;
            d2 = d3;
            str4 = str9;
            str5 = str10;
            str6 = str8;
            str2 = str12;
            fypVar = fypVar2;
            kypVar = kypVar2;
            list2 = list4;
        } else {
            int i3 = 16;
            List list5 = null;
            boolean z = true;
            int i4 = 0;
            list = null;
            txp txpVar3 = null;
            kyp kypVar3 = null;
            fyp fypVar3 = null;
            List list6 = null;
            Long l3 = null;
            String str13 = null;
            String str14 = null;
            Double d5 = null;
            zzp zzpVar3 = null;
            String str15 = null;
            nzp nzpVar3 = null;
            Double d6 = null;
            String str16 = null;
            String str17 = null;
            String str18 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        i2 = 9;
                        c = 4;
                        break;
                    case 0:
                        l3 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                        i4 |= 1;
                        i3 = 16;
                        i2 = 9;
                        c = 4;
                        break;
                    case 1:
                        str13 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i4 |= 2;
                        i3 = 16;
                        i2 = 9;
                        c = 4;
                        break;
                    case 2:
                        str18 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i4 |= 4;
                        i3 = 16;
                        i2 = 9;
                        c = 4;
                        break;
                    case 3:
                        str16 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i4 |= 8;
                        i3 = 16;
                        i2 = 9;
                        c = 4;
                        break;
                    case 4:
                        str17 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i4 |= 16;
                        c = 4;
                        i3 = 16;
                        i2 = 9;
                        break;
                    case 5:
                        d6 = (Double) zk5VarB.l(emvVar, 5, ql9.a);
                        i4 |= 32;
                        i3 = 16;
                        c = 4;
                        break;
                    case 6:
                        d5 = (Double) zk5VarB.l(emvVar, 6, ql9.a);
                        i4 |= 64;
                        i3 = 16;
                        c = 4;
                        break;
                    case 7:
                        str15 = (String) zk5VarB.l(emvVar, 7, gdx.a);
                        i4 |= 128;
                        i3 = 16;
                        c = 4;
                        break;
                    case 8:
                        str14 = (String) zk5VarB.l(emvVar, 8, gdx.a);
                        i4 |= 256;
                        i3 = 16;
                        c = 4;
                        break;
                    case 9:
                        zzpVar3 = (zzp) zk5VarB.l(emvVar, i2, xzp.a);
                        i4 |= 512;
                        i3 = 16;
                        c = 4;
                        break;
                    case 10:
                        nzpVar3 = (nzp) zk5VarB.l(emvVar, 10, lzp.a);
                        i4 |= 1024;
                        i3 = 16;
                        c = 4;
                        break;
                    case 11:
                        kypVar3 = (kyp) zk5VarB.l(emvVar, 11, iyp.a);
                        i4 |= 2048;
                        i3 = 16;
                        c = 4;
                        break;
                    case 12:
                        fypVar3 = (fyp) zk5VarB.l(emvVar, 12, dyp.a);
                        i4 |= 4096;
                        i3 = 16;
                        c = 4;
                        break;
                    case 13:
                        list5 = (List) zk5VarB.A(emvVar, 13, (egh) xvhVarArr[13].getValue(), list5);
                        i4 |= 8192;
                        i3 = 16;
                        c = 4;
                        break;
                    case 14:
                        txpVar3 = (txp) zk5VarB.A(emvVar, 14, uxp.a, txpVar3);
                        i4 |= 16384;
                        i3 = 16;
                        c = 4;
                        break;
                    case 15:
                        list = (List) zk5VarB.A(emvVar, 15, (egh) xvhVarArr[15].getValue(), list);
                        i4 |= 32768;
                        i3 = 16;
                        c = 4;
                        break;
                    case 16:
                        list6 = (List) zk5VarB.A(emvVar, i3, (egh) xvhVarArr[i3].getValue(), list6);
                        i4 |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        c = 4;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            txpVar = txpVar3;
            list2 = list5;
            kypVar = kypVar3;
            fypVar = fypVar3;
            i = i4;
            list3 = list6;
            l = l3;
            str = str13;
            str2 = str14;
            d = d5;
            zzpVar = zzpVar3;
            str3 = str15;
            nzpVar = nzpVar3;
            d2 = d6;
            str4 = str16;
            str5 = str17;
            str6 = str18;
        }
        List list7 = list;
        zk5VarB.a(emvVar);
        return new id00(i, l, str, str6, str4, str5, d2, d, str3, str2, zzpVar, nzpVar, kypVar, fypVar, list2, txpVar, list7, list3);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0133  */
    /* JADX WARN: Code duplicated, block: B:78:0x0136  */
    /* JADX WARN: Code duplicated, block: B:83:0x0152  */
    /* JADX WARN: Code duplicated, block: B:84:0x0155  */
    /* JADX WARN: Code duplicated, block: B:89:0x0172  */
    /* JADX WARN: Code duplicated, block: B:90:0x0175  */
    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        List list;
        txp txpVar;
        List list2;
        List list3;
        id00 id00Var = (id00) obj;
        id00Var.getClass();
        List list4 = id00Var.q;
        List list5 = id00Var.p;
        txp txpVar2 = id00Var.o;
        List list6 = id00Var.n;
        fyp fypVar = id00Var.m;
        kyp kypVar = id00Var.l;
        nzp nzpVar = id00Var.k;
        zzp zzpVar = id00Var.j;
        String str = id00Var.i;
        String str2 = id00Var.h;
        Double d = id00Var.g;
        Double d2 = id00Var.f;
        String str3 = id00Var.e;
        String str4 = id00Var.d;
        String str5 = id00Var.c;
        String str6 = id00Var.b;
        Long l = id00Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = id00.r;
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 0, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || str6 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str6);
        }
        if (bl5VarB.e(emvVar) || str5 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str5);
        }
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || d2 != null) {
            bl5VarB.q(emvVar, 5, ql9.a, d2);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 6, ql9.a, d);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 7, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 8, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || zzpVar != null) {
            bl5VarB.q(emvVar, 9, xzp.a, zzpVar);
        }
        if (bl5VarB.e(emvVar) || nzpVar != null) {
            bl5VarB.q(emvVar, 10, lzp.a, nzpVar);
        }
        if (bl5VarB.e(emvVar) || kypVar != null) {
            bl5VarB.q(emvVar, 11, iyp.a, kypVar);
        }
        if (bl5VarB.e(emvVar) || fypVar != 0) {
            bl5VarB.q(emvVar, 12, dyp.a, fypVar);
        }
        if (!bl5VarB.e(emvVar)) {
            list = list6;
            if (!Intrinsics.f(list, y9a.b)) {
            }
            if (bl5VarB.e(emvVar)) {
                txpVar = txpVar2;
                if (!Intrinsics.f(txpVar, new rxp(y9a.b))) {
                }
                if (bl5VarB.e(emvVar)) {
                    list2 = list5;
                    if (!Intrinsics.f(list2, y9a.b)) {
                    }
                    if (bl5VarB.e(emvVar)) {
                        list3 = list4;
                        if (!Intrinsics.f(list3, y9a.b)) {
                        }
                        bl5VarB.a(emvVar);
                    }
                    list3 = list4;
                    bl5VarB.k(emvVar, 16, (egh) xvhVarArr[16].getValue(), list3);
                    bl5VarB.a(emvVar);
                }
                list2 = list5;
                bl5VarB.k(emvVar, 15, (egh) xvhVarArr[15].getValue(), list2);
                if (bl5VarB.e(emvVar)) {
                    list3 = list4;
                    if (!Intrinsics.f(list3, y9a.b)) {
                    }
                    bl5VarB.a(emvVar);
                }
                list3 = list4;
                bl5VarB.k(emvVar, 16, (egh) xvhVarArr[16].getValue(), list3);
                bl5VarB.a(emvVar);
            }
            txpVar = txpVar2;
            bl5VarB.k(emvVar, 14, uxp.a, txpVar);
            if (bl5VarB.e(emvVar)) {
                list2 = list5;
                if (!Intrinsics.f(list2, y9a.b)) {
                }
                if (bl5VarB.e(emvVar)) {
                    list3 = list4;
                    if (!Intrinsics.f(list3, y9a.b)) {
                    }
                    bl5VarB.a(emvVar);
                }
                list3 = list4;
                bl5VarB.k(emvVar, 16, (egh) xvhVarArr[16].getValue(), list3);
                bl5VarB.a(emvVar);
            }
            list2 = list5;
            bl5VarB.k(emvVar, 15, (egh) xvhVarArr[15].getValue(), list2);
            if (bl5VarB.e(emvVar)) {
                list3 = list4;
                if (!Intrinsics.f(list3, y9a.b)) {
                }
                bl5VarB.a(emvVar);
            }
            list3 = list4;
            bl5VarB.k(emvVar, 16, (egh) xvhVarArr[16].getValue(), list3);
            bl5VarB.a(emvVar);
        }
        list = list6;
        bl5VarB.k(emvVar, 13, (egh) xvhVarArr[13].getValue(), list);
        if (bl5VarB.e(emvVar)) {
            txpVar = txpVar2;
            if (!Intrinsics.f(txpVar, new rxp(y9a.b))) {
            }
            if (bl5VarB.e(emvVar)) {
                list2 = list5;
                if (!Intrinsics.f(list2, y9a.b)) {
                }
                if (bl5VarB.e(emvVar)) {
                    list3 = list4;
                    if (!Intrinsics.f(list3, y9a.b)) {
                    }
                    bl5VarB.a(emvVar);
                }
                list3 = list4;
                bl5VarB.k(emvVar, 16, (egh) xvhVarArr[16].getValue(), list3);
                bl5VarB.a(emvVar);
            }
            list2 = list5;
            bl5VarB.k(emvVar, 15, (egh) xvhVarArr[15].getValue(), list2);
            if (bl5VarB.e(emvVar)) {
                list3 = list4;
                if (!Intrinsics.f(list3, y9a.b)) {
                }
                bl5VarB.a(emvVar);
            }
            list3 = list4;
            bl5VarB.k(emvVar, 16, (egh) xvhVarArr[16].getValue(), list3);
            bl5VarB.a(emvVar);
        }
        txpVar = txpVar2;
        bl5VarB.k(emvVar, 14, uxp.a, txpVar);
        if (bl5VarB.e(emvVar)) {
            list2 = list5;
            if (!Intrinsics.f(list2, y9a.b)) {
            }
            if (bl5VarB.e(emvVar)) {
                list3 = list4;
                if (!Intrinsics.f(list3, y9a.b)) {
                }
                bl5VarB.a(emvVar);
            }
            list3 = list4;
            bl5VarB.k(emvVar, 16, (egh) xvhVarArr[16].getValue(), list3);
            bl5VarB.a(emvVar);
        }
        list2 = list5;
        bl5VarB.k(emvVar, 15, (egh) xvhVarArr[15].getValue(), list2);
        if (bl5VarB.e(emvVar)) {
            list3 = list4;
            if (!Intrinsics.f(list3, y9a.b)) {
            }
            bl5VarB.a(emvVar);
        }
        list3 = list4;
        bl5VarB.k(emvVar, 16, (egh) xvhVarArr[16].getValue(), list3);
        bl5VarB.a(emvVar);
    }
}

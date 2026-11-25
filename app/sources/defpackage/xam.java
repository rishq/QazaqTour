package defpackage;

import android.app.Activity;
import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class xam {
    /* JADX WARN: Code duplicated, block: B:688:0x0bf2  */
    /* JADX WARN: Code duplicated, block: B:694:0x0c05  */
    /* JADX WARN: Code duplicated, block: B:698:0x0c0f  */
    /* JADX WARN: Code duplicated, block: B:705:0x0c27  */
    /* JADX WARN: Code duplicated, block: B:709:0x0c31  */
    /* JADX WARN: Code duplicated, block: B:719:0x0c51  */
    /* JADX WARN: Code duplicated, block: B:722:0x0c66  */
    /* JADX WARN: Code duplicated, block: B:724:0x0c72  */
    /* JADX WARN: Code duplicated, block: B:725:0x0c75  */
    /* JADX WARN: Code duplicated, block: B:727:0x0c79  */
    /* JADX WARN: Code duplicated, block: B:729:0x0c83  */
    public static final void a(npm npmVar, final tgm tgmVar, aum aumVar, t6m t6mVar, final gyi gyiVar, final ipo ipoVar, a9m a9mVar, final nd10 nd10Var, final Activity activity, final to6 to6Var, final g210 g210Var, final t2d t2dVar, final lwl lwlVar, final la0 la0Var, final qa00 qa00Var, final gpl gplVar, gql gqlVar, final dhm dhmVar, final boolean z, wim wimVar, final boolean z2, jpo jpoVar, ygy ygyVar, e2m e2mVar, final cpy cpyVar, final boolean z3, final z2f z2fVar, final Function0 function0, final boolean z4, final Function0 function1, final float f, final iam iamVar, final Function0 function2, rk5 rk5Var, final int i) {
        final npm npmVar2;
        a9m a9mVar2;
        gql gqlVar2;
        wim wimVar2;
        jpo jpoVar2;
        e2m e2mVar2;
        aum aumVar2;
        wce wceVar;
        t6m t6mVar2;
        ygy ygyVar2;
        int i2;
        int i3;
        pk5 pk5Var;
        aum aumVar3;
        foj fojVar;
        char c;
        Activity activity2;
        wce wceVar2;
        to6 to6Var2;
        wce wceVar3;
        int i4;
        Object vamVar;
        wce wceVar4;
        ipo ipoVar2;
        byte b;
        boolean z5;
        ham hamVar;
        boolean z6;
        Object objO0;
        boolean z7;
        Object objO1;
        Object objO2;
        boolean z8;
        npmVar.getClass();
        aumVar.getClass();
        t6mVar.getClass();
        gyiVar.getClass();
        ipoVar.getClass();
        a9mVar.getClass();
        to6Var.getClass();
        g210Var.getClass();
        t2dVar.getClass();
        lwlVar.getClass();
        la0Var.getClass();
        qa00Var.getClass();
        gplVar.getClass();
        gqlVar.getClass();
        wimVar.getClass();
        jpoVar.getClass();
        ygyVar.getClass();
        e2mVar.getClass();
        z2fVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar5 = (wce) rk5Var;
        wceVar5.H0(46718964);
        int i5 = i | (wceVar5.h(npmVar) ? 4 : 2) | (wceVar5.h(tgmVar) ? 32 : 16) | (wceVar5.j(aumVar) ? 256 : 128) | (wceVar5.h(t6mVar) ? 2048 : 1024) | (wceVar5.j(gyiVar) ? 16384 : 8192);
        boolean zJ = wceVar5.j(ipoVar);
        int i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        int i7 = i5 | (zJ ? 131072 : 65536) | (wceVar5.h(a9mVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar5.j(nd10Var) ? 8388608 : 4194304) | (wceVar5.j(activity) ? 67108864 : 33554432) | (wceVar5.h(to6Var) ? 536870912 : 268435456);
        int i8 = 1073741824 | (wceVar5.h(g210Var) ? 4 : 2) | (wceVar5.h(t2dVar) ? 32 : 16) | (wceVar5.h(lwlVar) ? 256 : 128) | (wceVar5.h(la0Var) ? 2048 : 1024) | (wceVar5.h(qa00Var) ? 16384 : 8192) | (wceVar5.h(gplVar) ? 131072 : 65536) | (wceVar5.h(gqlVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar5.h(dhmVar) ? 8388608 : 4194304) | (wceVar5.i(z) ? 67108864 : 33554432) | (wceVar5.j(wimVar) ? 536870912 : 268435456);
        int i9 = 817889344 | (wceVar5.i(z2) ? 4 : 2) | (wceVar5.j(jpoVar) ? 32 : 16) | (wceVar5.h(ygyVar) ? 256 : 128) | (wceVar5.h(e2mVar) ? 2048 : 1024) | (wceVar5.h(cpyVar) ? 16384 : 8192);
        if (wceVar5.i(z3)) {
            i6 = 131072;
        }
        int i10 = i9 | i6 | (wceVar5.h(z2fVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar5.i(z4) ? 67108864 : 33554432);
        int i11 = (wceVar5.e(f) ? (char) 4 : (char) 2) | (wceVar5.h(iamVar) ? ' ' : (char) 16) | (wceVar5.j(function2) ? (char) 256 : (char) 128);
        if (wceVar5.t0(i7 & 1, ((i7 & 306783379) == 306783378 && (i8 & 306783379) == 306783378 && (i10 & 306783379) == 306783378 && (i11 & 147) == 146) ? false : true)) {
            tfg tfgVar = g210Var.b;
            boolean z9 = z4 && !z2;
            int i12 = i7 & 896;
            boolean z10 = i12 == 256 || wceVar5.j(aumVar);
            Object objO3 = wceVar5.o0();
            pk5 pk5Var2 = qk5.a;
            if (z10 || objO3 == pk5Var2) {
                objO3 = new mam(aumVar, (byte) 0);
                wceVar5.R0(objO3);
            }
            tqi.c(tfgVar, z9, function1, (Function1) objO3, wceVar5, 384);
            if (g210Var.d) {
                wceVar5.F0(237542003);
                boolean z11 = i12 == 256 || wceVar5.j(aumVar);
                Object objO4 = wceVar5.o0();
                if (z11 || objO4 == pk5Var2) {
                    objO4 = new oam(aumVar, (byte) 0);
                    wceVar5.R0(objO4);
                }
                Function0 function3 = (Function0) objO4;
                boolean z12 = i12 == 256 || wceVar5.j(aumVar);
                Object objO5 = wceVar5.o0();
                if (z12 || objO5 == pk5Var2) {
                    objO5 = new oam(aumVar, (byte) 4);
                    wceVar5.R0(objO5);
                }
                i2 = 0;
                rzi.w(function3, (Function0) objO5, wceVar5, 0);
                wceVar5.C();
            } else {
                i2 = 0;
                wceVar5.F0(237813966);
                wceVar5.C();
            }
            gti gtiVar = (gti) ut3.d0(gyiVar.o, wceVar5, i2).getValue();
            if ((gtiVar != null ? gtiVar.a : null) == null) {
                wceVar5.F0(237896797);
                wceVar5.C();
            } else {
                wceVar5.F0(237896798);
                dl5.i(phw.v(phw.e(l7l.b, 1.0f), 3), wceVar5, 54);
                Unit unit = Unit.a;
                wceVar5.C();
            }
            int i13 = i7 & 7168;
            boolean z13 = i13 == 2048;
            Object objO6 = wceVar5.o0();
            if (z13 || objO6 == pk5Var2) {
                i3 = 0;
                objO6 = new ram(t6mVar, (byte) 0);
                wceVar5.R0(objO6);
            } else {
                i3 = 0;
            }
            foj fojVarV = q2j.V((Function1) objO6, wceVar5, i3);
            boolean zH = wceVar5.h(activity);
            Object objO7 = wceVar5.o0();
            if (zH || objO7 == pk5Var2) {
                pk5Var = pk5Var2;
                objO7 = new nw1(gyiVar, to6Var, aumVar, activity, fojVarV, t6mVar, (byte) 8);
                aumVar3 = aumVar;
                fojVar = fojVarV;
                wceVar5.R0(objO7);
            } else {
                pk5Var = pk5Var2;
                fojVar = fojVarV;
                aumVar3 = aumVar;
            }
            Function1 function4 = (Function1) objO7;
            boolean z14 = npmVar.l;
            tfg tfgVar2 = t2dVar.c;
            x8g x8gVar = t2dVar.d;
            cpy cpyVar2 = t2dVar.e;
            boolean z15 = i12 == 256 || wceVar5.j(aumVar3);
            Object objO8 = wceVar5.o0();
            if (z15 || objO8 == pk5Var) {
                objO8 = new tam(aumVar3, (byte) 6);
                wceVar5.R0(objO8);
            }
            Function0 function5 = (Function0) ((dfh) objO8);
            boolean zH2 = wceVar5.h(function4);
            Object objO9 = wceVar5.o0();
            if (zH2 || objO9 == pk5Var) {
                objO9 = new ksk(function4, (byte) 24);
                wceVar5.R0(objO9);
            }
            Function0 function6 = (Function0) objO9;
            boolean z16 = (r18 == 2048) | (i12 == 256 || wceVar5.j(aumVar3));
            Object objO10 = wceVar5.o0();
            if (z16 || objO10 == pk5Var) {
                objO10 = new sam((t6m) r9, aumVar3);
                wceVar5.R0(objO10);
            }
            szi.f(z14, tfgVar2, x8gVar, cpyVar2, function5, function6, (Function0) objO10, wceVar5, 0);
            nev nevVar = t2dVar.b;
            if (!t2dVar.a || nevVar == null) {
                wceVar5.F0(241494286);
                wceVar5.C();
            } else {
                wceVar5.F0(241273256);
                boolean z17 = i12 == 256 || wceVar5.j(aumVar3);
                Object objO11 = wceVar5.o0();
                if (z17 || objO11 == pk5Var) {
                    objO11 = new hsk(aumVar3, (byte) 16);
                    wceVar5.R0(objO11);
                }
                Function1 function7 = (Function1) ((dfh) objO11);
                boolean z18 = i12 == 256 || wceVar5.j(aumVar3);
                Object objO12 = wceVar5.o0();
                if (z18 || objO12 == pk5Var) {
                    objO12 = new tam(aumVar3, (byte) 7);
                    wceVar5.R0(objO12);
                }
                cm60.a(nevVar, function7, (Function0) ((dfh) objO12), wceVar5, 0);
                wceVar5.C();
            }
            if (lwlVar.a) {
                wceVar5.F0(241580156);
                boolean z19 = (i12 == 256 || wceVar5.j(aumVar3)) | (i13 == 2048);
                Object objO13 = wceVar5.o0();
                if (z19 || objO13 == pk5Var) {
                    objO13 = new k4m(aumVar3, t6mVar, (byte) 3);
                    wceVar5.R0(objO13);
                }
                Function2 function8 = (Function2) objO13;
                boolean z20 = i12 == 256 || wceVar5.j(aumVar3);
                Object objO14 = wceVar5.o0();
                if (z20 || objO14 == pk5Var) {
                    objO14 = new hsk(aumVar3, HttpConstants.CR);
                    wceVar5.R0(objO14);
                }
                fti.k(lwlVar, function8, (Function1) ((dfh) objO14), wceVar5, (i8 >> 6) & 14);
                wceVar5.C();
            } else {
                wceVar5.F0(242150990);
                wceVar5.C();
            }
            boolean z21 = la0Var.d;
            Set set = la0Var.f;
            boolean z22 = la0Var.h;
            boolean z23 = i12 == 256 || wceVar5.j(aumVar3);
            Object objO15 = wceVar5.o0();
            if (z23 || objO15 == pk5Var) {
                objO15 = new hsk(aumVar3, (byte) 14);
                wceVar5.R0(objO15);
            }
            t6mVar2 = t6mVar;
            foj fojVar2 = fojVar;
            oy2.a(z21, set, z22, (Function1) ((dfh) objO15), null, wceVar5, 0);
            Object objO16 = wceVar5.o0();
            if (objO16 == pk5Var) {
                objO16 = new oam(aumVar3, (byte) 7);
                wceVar5.R0(objO16);
            }
            Function0 function9 = (Function0) objO16;
            boolean z24 = t2dVar.g;
            boolean z25 = (r18 == 2048) | (i12 == 256 || wceVar5.j(aumVar3));
            Object objO17 = wceVar5.o0();
            if (z25 || objO17 == pk5Var) {
                c = 14;
                objO17 = new voi(function9, t6mVar2, aumVar3, (byte) 14);
                wceVar5.R0(objO17);
            } else {
                c = 14;
            }
            Function1 function10 = (Function1) objO17;
            boolean zJ2 = (i12 == 256 || wceVar5.j(aumVar3)) | wceVar5.j(activity) | wceVar5.j(fojVar2) | ((i8 & SyslogConstants.LOG_ALERT) == 32);
            Object objO18 = wceVar5.o0();
            if (zJ2 || objO18 == pk5Var) {
                aumVar2 = aumVar3;
                n9e n9eVar = new n9e(aumVar2, activity, fojVar2, t2dVar, function9);
                activity2 = activity;
                wceVar5.R0(n9eVar);
                objO18 = n9eVar;
            } else {
                aumVar2 = aumVar3;
                activity2 = activity;
            }
            Function0 function11 = (Function0) objO18;
            boolean z26 = r18 == 2048;
            Object objO19 = wceVar5.o0();
            if (z26 || objO19 == pk5Var) {
                objO19 = new nam(function9, t6mVar2, (byte) 2);
                wceVar5.R0(objO19);
            }
            Function0 function12 = (Function0) objO19;
            boolean z27 = i12 == 256 || wceVar5.j(aumVar2);
            Object objO20 = wceVar5.o0();
            if (z27 || objO20 == pk5Var) {
                objO20 = new eej(aumVar2, (byte) 26);
                wceVar5.R0(objO20);
            }
            Function0 function13 = (Function0) ((dfh) objO20);
            boolean z28 = i12 == 256 || wceVar5.j(aumVar2);
            Object objO21 = wceVar5.o0();
            if (z28 || objO21 == pk5Var) {
                objO21 = new mam(aumVar2, (byte) 2);
                wceVar5.R0(objO21);
            }
            si3.l(z24, function10, function11, function12, function13, (Function1) objO21, null, wceVar5, 0);
            npmVar2 = npmVar;
            if (npmVar2.p) {
                wceVar5.F0(243822944);
                boolean z29 = r18 == 2048;
                Object objO22 = wceVar5.o0();
                if (z29 || objO22 == pk5Var) {
                    objO22 = new eej(t6mVar2, (byte) 27);
                    wceVar5.R0(objO22);
                }
                Function0 function14 = (Function0) ((dfh) objO22);
                boolean z30 = r18 == 2048;
                Object objO23 = wceVar5.o0();
                if (z30 || objO23 == pk5Var) {
                    objO23 = new eej(t6mVar2, (byte) 28);
                    wceVar5.R0(objO23);
                }
                zfj.g(function14, (Function0) ((dfh) objO23), wceVar5, 0);
                wceVar5.C();
            } else {
                wceVar5.F0(244051662);
                wceVar5.C();
            }
            boolean z31 = (i12 == 256 || wceVar5.j(aumVar2)) | ((i7 & SyslogConstants.LOG_ALERT) == 32);
            Object objO24 = wceVar5.o0();
            if (z31 || objO24 == pk5Var) {
                objO24 = new v5k(aumVar2, tgmVar, (byte) 29);
                wceVar5.R0(objO24);
            }
            foj fojVarV2 = q2j.V((Function1) objO24, wceVar5, 0);
            boolean z32 = qa00Var instanceof pa00;
            if (z32) {
                wceVar5.F0(244785370);
                Unit unit2 = Unit.a;
                boolean z33 = i12 == 256 || wceVar5.j(aumVar2);
                Object objO25 = wceVar5.o0();
                if (z33 || objO25 == pk5Var) {
                    objO25 = new q1d(aumVar2, null, (byte) 25);
                    wceVar5.R0(objO25);
                }
                isg.k(wceVar5, unit2, (Function2) objO25);
                pa00 pa00Var = (pa00) qa00Var;
                ta00 ta00Var = pa00Var.a;
                boolean z34 = pa00Var.b;
                boolean zJ3 = ((i8 & 57344) == 16384) | (i12 == 256 || wceVar5.j(aumVar2)) | ((i11 & 896) == 256) | wceVar5.j(activity2) | wceVar5.j(fojVarV2);
                Object objO26 = wceVar5.o0();
                if (zJ3 || objO26 == pk5Var) {
                    n9e n9eVar2 = new n9e(aumVar2, qa00Var, function2, activity2, fojVarV2);
                    wceVar5.R0(n9eVar2);
                    objO26 = n9eVar2;
                }
                Function0 function15 = (Function0) objO26;
                boolean z35 = i12 == 256 || wceVar5.j(aumVar2);
                Object objO27 = wceVar5.o0();
                if (z35 || objO27 == pk5Var) {
                    objO27 = new eej(aumVar2, (byte) 29);
                    wceVar5.R0(objO27);
                }
                Function0 function16 = (Function0) ((dfh) objO27);
                boolean z36 = i12 == 256 || wceVar5.j(aumVar2);
                Object objO28 = wceVar5.o0();
                if (z36 || objO28 == pk5Var) {
                    objO28 = new tam(aumVar2, (byte) 0);
                    wceVar5.R0(objO28);
                }
                mbj.U(ta00Var, z34, function15, function16, (Function0) ((dfh) objO28), wceVar5, 0);
                wceVar2 = wceVar5;
                wceVar2.C();
            } else {
                aumVar2 = aumVar2;
                wceVar2 = wceVar5;
                wceVar2.F0(245819406);
                wceVar2.C();
            }
            if (z32 || !(gplVar instanceof fpl)) {
                wceVar2.F0(246343182);
                wceVar2.C();
            } else {
                wceVar2.F0(245959743);
                boolean z37 = (i12 == 256 || wceVar2.j(aumVar2)) | (r18 == 2048);
                Object objO29 = wceVar2.o0();
                if (z37 || objO29 == pk5Var) {
                    objO29 = new sam(aumVar2, t6mVar2);
                    wceVar2.R0(objO29);
                }
                Function0 function17 = (Function0) objO29;
                boolean z38 = i12 == 256 || wceVar2.j(aumVar2);
                Object objO30 = wceVar2.o0();
                if (z38 || objO30 == pk5Var) {
                    objO30 = new mam(aumVar2, (byte) 3);
                    wceVar2.R0(objO30);
                }
                isi.m(0, wceVar2, function17, (Function1) objO30);
                wceVar2.C();
            }
            uql uqlVar = aumVar2.G;
            gqlVar2 = gqlVar;
            boolean z39 = gqlVar2.a;
            cpy cpyVar3 = gqlVar2.b;
            boolean zJ4 = wceVar2.j(uqlVar);
            Object objO31 = wceVar2.o0();
            if (zJ4 || objO31 == pk5Var) {
                objO31 = new tam(uqlVar, (byte) 1);
                wceVar2.R0(objO31);
            }
            Function0 function18 = (Function0) ((dfh) objO31);
            boolean zJ5 = (r18 == 2048) | wceVar2.j(uqlVar);
            Object objO32 = wceVar2.o0();
            if (zJ5 || objO32 == pk5Var) {
                objO32 = new nam(t6mVar2, uqlVar, (byte) 3);
                wceVar2.R0(objO32);
            }
            Function0 function19 = (Function0) objO32;
            boolean zJ6 = wceVar2.j(uqlVar);
            Object objO33 = wceVar2.o0();
            if (zJ6 || objO33 == pk5Var) {
                objO33 = new tck(uqlVar, HttpConstants.CR);
                wceVar2.R0(objO33);
            }
            wce wceVar6 = wceVar2;
            l3j.p(z39, cpyVar3, function18, function19, (Function0) objO33, wceVar6, 0);
            int i14 = i7 & 1879048192;
            boolean zJ7 = (i14 == 536870912) | wceVar6.j(uqlVar);
            Object objO34 = wceVar6.o0();
            if (zJ7 || objO34 == pk5Var) {
                to6Var2 = to6Var;
                objO34 = new nam(to6Var2, uqlVar, (byte) 0);
                wceVar6.R0(objO34);
            } else {
                to6Var2 = to6Var;
            }
            Function0 function20 = (Function0) objO34;
            boolean zJ8 = wceVar6.j(uqlVar);
            Object objO35 = wceVar6.o0();
            if (zJ8 || objO35 == pk5Var) {
                objO35 = new qyj(uqlVar, (byte) 19);
                wceVar6.R0(objO35);
            }
            Function1 function21 = (Function1) objO35;
            boolean zJ9 = wceVar6.j(uqlVar);
            Object objO36 = wceVar6.o0();
            if (zJ9 || objO36 == pk5Var) {
                objO36 = new tam(uqlVar, (byte) 2);
                wceVar6.R0(objO36);
            }
            to6 to6Var3 = to6Var2;
            f6j.f(dhmVar, function20, function21, (Function0) ((dfh) objO36), wceVar6, (i8 >> 21) & 14);
            nw4.n(z3, z2fVar, function0, wceVar6, (i10 >> 15) & 1022);
            if (npmVar2.m) {
                wceVar6.F0(247490585);
                nw4.l(null, 0.0f, 0L, wceVar6, 0);
                wceVar3 = wceVar6;
                wceVar3.C();
            } else {
                wceVar3 = wceVar6;
                wceVar3.F0(247541518);
                wceVar3.C();
            }
            wceVar3.F0(1947650128);
            r5k r5kVar = (r5k) ut3.d0(nd10Var.c, wceVar3, 0).getValue();
            y.a("UnsupportedMap", "Migration Alert Received: " + r5kVar);
            boolean zJ10 = (i14 == 536870912) | wceVar3.j(nd10Var) | wceVar3.j(r5kVar);
            Object objO37 = wceVar3.o0();
            if (zJ10 || objO37 == pk5Var) {
                objO37 = new ijd(to6Var3, nd10Var, r5kVar, (byte) 15);
                wceVar3.R0(objO37);
            }
            Function0 function22 = (Function0) objO37;
            boolean z40 = r18 == 2048;
            Object objO38 = wceVar3.o0();
            if (z40 || objO38 == pk5Var) {
                i4 = 0;
                objO38 = new pam(t6mVar2, (byte) 0);
                wceVar3.R0(objO38);
            } else {
                i4 = 0;
            }
            qri.y(r5kVar, function22, (Function0) objO38, wceVar3, i4);
            Unit unit3 = Unit.a;
            wceVar3.C();
            uhl uhlVarD0 = ut3.d0(gyiVar.s, wceVar3, i4);
            uhl uhlVarD1 = ut3.d0(ipoVar.D, wceVar3, i4);
            uhl uhlVarD2 = ut3.d0(uqlVar.v, wceVar3, i4);
            wimVar2 = wimVar;
            boolean z41 = wimVar2.b;
            boolean z42 = wimVar2.g;
            boolean zI = wceVar3.i(z41);
            Object objO39 = wceVar3.o0();
            if (zI || objO39 == pk5Var) {
                wceVar4 = wceVar3;
                vamVar = new vam(gyiVar, ipoVar, uqlVar, aumVar2, z41);
                ipoVar2 = ipoVar;
                wceVar4.R0(vamVar);
            } else {
                wce wceVar7 = wceVar3;
                vamVar = objO39;
                wceVar4 = wceVar7;
                ipoVar2 = ipoVar;
            }
            wce wceVar8 = wceVar4;
            ghj.f((cpy) uhlVarD0.getValue(), (epd) uhlVarD1.getValue(), (cpy) uhlVarD2.getValue(), z2, z42, (vam) vamVar, null, cpyVar, f + y29.E, wimVar2.f, wceVar8, (i10 << 9) & 29367296);
            jpoVar2 = jpoVar;
            wceVar = wceVar8;
            if (jpoVar2.c) {
                wceVar.F0(1947736554);
                ygyVar2 = ygyVar;
                xgy xgyVar = ygyVar2 instanceof xgy ? (xgy) ygyVar2 : null;
                if (xgyVar == null) {
                    wceVar.F0(250291031);
                    wceVar.C();
                } else {
                    wceVar.F0(250291032);
                    rux ruxVar = xgyVar.b;
                    boolean z43 = (i7 & 458752) == 131072 || wceVar.j(ipoVar2);
                    Object objO40 = wceVar.o0();
                    if (z43 || objO40 == pk5Var) {
                        objO40 = new tck(ipoVar2, (byte) 12);
                        wceVar.R0(objO40);
                    }
                    a3j.r(ruxVar, (Function0) objO40, null, wceVar, 0);
                    wceVar.C();
                }
                wceVar.C();
            } else {
                ygyVar2 = ygyVar;
                wceVar.F0(250502638);
                wceVar.C();
            }
            s6m s6mVar = (s6m) t6mVar2;
            i6r i6rVar = (i6r) hvo.u(s6mVar.e.j.d, wceVar, 0).getValue();
            boolean z44 = r18 == 2048;
            Object objO41 = wceVar.o0();
            if (z44 || objO41 == pk5Var) {
                objO41 = new hsk(s6mVar);
                wceVar.R0(objO41);
            }
            Function1 function23 = (Function1) ((dfh) objO41);
            boolean z45 = r18 == 2048;
            Object objO42 = wceVar.o0();
            if (z45 || objO42 == pk5Var) {
                objO42 = new tam(s6mVar);
                wceVar.R0(objO42);
            }
            fti.q(i6rVar, function23, (Function0) ((dfh) objO42), null, wceVar, 8);
            if (z) {
                wceVar.F0(250940265);
                boolean z46 = i12 == 256 || wceVar.j(aumVar2);
                Object objO43 = wceVar.o0();
                if (z46 || objO43 == pk5Var) {
                    objO43 = new oam(aumVar2, (byte) 1);
                    wceVar.R0(objO43);
                }
                mwr.a((Function0) objO43, wceVar, 0);
                wceVar.C();
            } else {
                wceVar.F0(251098830);
                wceVar.C();
            }
            if (wimVar2.d) {
                wceVar.F0(251172300);
                boolean z47 = wimVar2.e;
                boolean z48 = i12 == 256 || wceVar.j(aumVar2);
                Object objO44 = wceVar.o0();
                if (z48 || objO44 == pk5Var) {
                    objO44 = new oam(aumVar2, (byte) 2);
                    wceVar.R0(objO44);
                }
                Function0 function24 = (Function0) objO44;
                boolean z49 = i12 == 256 || wceVar.j(aumVar2);
                Object objO45 = wceVar.o0();
                if (z49 || objO45 == pk5Var) {
                    objO45 = new mam(aumVar2, (byte) 1);
                    wceVar.R0(objO45);
                }
                f9j.e(0, wceVar, function24, (Function1) objO45, z47);
                wceVar.C();
            } else {
                wceVar.F0(251604750);
                wceVar.C();
            }
            e2m e2mVar3 = npmVar2.o;
            if (e2mVar3 == null) {
                b = -1;
            } else if (e2mVar3 instanceof c2m) {
                b = 0;
            } else if (e2mVar3 instanceof d2m) {
                b = 1;
            } else {
                b = e2mVar3 instanceof b2m ? (byte) 2 : (byte) -2;
            }
            if (b != 0) {
                if (b == 1) {
                    z5 = true;
                } else {
                    if (b != 2) {
                        wceVar.F0(1947779860);
                        wceVar.C();
                        k530.a();
                        return;
                    }
                    wceVar.F0(251857245);
                    elv elvVar = elv.v;
                    int i15 = i7 & 3670016;
                    boolean zJ11 = (i15 == 1048576) | wceVar.j(e2mVar3);
                    Object objO46 = wceVar.o0();
                    if (zJ11 || objO46 == pk5Var) {
                        a9mVar2 = a9mVar;
                        z8 = true;
                        objO46 = new nam(a9mVar2, e2mVar3, (byte) 1);
                        wceVar.R0(objO46);
                    } else {
                        a9mVar2 = a9mVar;
                        z8 = true;
                    }
                    Function0 function25 = (Function0) objO46;
                    boolean z50 = i15 == 1048576 ? z8 : false;
                    Object objO47 = wceVar.o0();
                    if (z50 || objO47 == pk5Var) {
                        objO47 = new tam(a9mVar2, (byte) 4);
                        wceVar.R0(objO47);
                    }
                    Function0 function26 = (Function0) ((dfh) objO47);
                    boolean z51 = i15 == 1048576;
                    Object objO48 = wceVar.o0();
                    if (z51 || objO48 == pk5Var) {
                        objO48 = new tam(a9mVar2, (byte) 5);
                        wceVar.R0(objO48);
                    }
                    z5 = true;
                    elvVar.y(function25, function26, (Function0) ((dfh) objO48), wceVar, 3072);
                    wceVar.C();
                }
                e2mVar2 = e2mVar;
                if (e2mVar2 instanceof d2m) {
                    wceVar.F0(1947806635);
                    if (i12 != 256 || wceVar.j(aumVar2)) {
                        z6 = z5;
                    } else {
                        z6 = false;
                    }
                    objO0 = wceVar.o0();
                    if (z6 || objO0 == pk5Var) {
                        objO0 = new oam(aumVar2, (byte) 3);
                        wceVar.R0(objO0);
                    }
                    Function0 function27 = (Function0) objO0;
                    if (i12 != 256 || wceVar.j(aumVar2)) {
                        z7 = z5;
                    } else {
                        z7 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z7 || objO1 == pk5Var) {
                        objO1 = new oam(aumVar2, (byte) 5);
                        wceVar.R0(objO1);
                    }
                    Function0 function28 = (Function0) objO1;
                    if (i12 != 256 && !wceVar.j(aumVar2)) {
                        z5 = false;
                    }
                    objO2 = wceVar.o0();
                    if (z5 || objO2 == pk5Var) {
                        objO2 = new oam(aumVar2, (byte) 6);
                        wceVar.R0(objO2);
                    }
                    ghj.A(function27, function28, (Function0) objO2, wceVar, 0);
                    wceVar.C();
                } else {
                    wceVar.F0(1947829720);
                    wceVar.C();
                }
                if (iamVar != null) {
                    hamVar = iamVar.d;
                } else {
                    hamVar = null;
                }
                if (hamVar == null) {
                    wceVar.F0(253220996);
                } else {
                    wceVar.F0(253220997);
                    qri.w(hamVar, wceVar, 0);
                }
                wceVar.C();
            } else {
                z5 = true;
            }
            a9mVar2 = a9mVar;
            wceVar.F0(1947784248);
            wceVar.C();
            e2mVar2 = e2mVar;
            if (e2mVar2 instanceof d2m) {
                wceVar.F0(1947806635);
                if (i12 != 256) {
                    z6 = z5;
                } else {
                    z6 = z5;
                }
                objO0 = wceVar.o0();
                if (z6) {
                    objO0 = new oam(aumVar2, (byte) 3);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new oam(aumVar2, (byte) 3);
                    wceVar.R0(objO0);
                }
                Function0 function29 = (Function0) objO0;
                if (i12 != 256) {
                    z7 = z5;
                } else {
                    z7 = z5;
                }
                objO1 = wceVar.o0();
                if (z7) {
                    objO1 = new oam(aumVar2, (byte) 5);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new oam(aumVar2, (byte) 5);
                    wceVar.R0(objO1);
                }
                Function0 function210 = (Function0) objO1;
                if (i12 != 256) {
                    z5 = false;
                }
                objO2 = wceVar.o0();
                if (z5) {
                    objO2 = new oam(aumVar2, (byte) 6);
                    wceVar.R0(objO2);
                } else {
                    objO2 = new oam(aumVar2, (byte) 6);
                    wceVar.R0(objO2);
                }
                ghj.A(function29, function210, (Function0) objO2, wceVar, 0);
                wceVar.C();
            } else {
                wceVar.F0(1947829720);
                wceVar.C();
            }
            if (iamVar != null) {
                hamVar = iamVar.d;
            } else {
                hamVar = null;
            }
            if (hamVar == null) {
                wceVar.F0(253220996);
            } else {
                wceVar.F0(253220997);
                qri.w(hamVar, wceVar, 0);
            }
            wceVar.C();
        } else {
            npmVar2 = npmVar;
            a9mVar2 = a9mVar;
            gqlVar2 = gqlVar;
            wimVar2 = wimVar;
            jpoVar2 = jpoVar;
            e2mVar2 = e2mVar;
            aumVar2 = aumVar;
            wceVar = wceVar5;
            t6mVar2 = t6mVar;
            ygyVar2 = ygyVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final jpo jpoVar3 = jpoVar2;
            final e2m e2mVar4 = e2mVar2;
            final ygy ygyVar3 = ygyVar2;
            final wim wimVar3 = wimVar2;
            final t6m t6mVar3 = t6mVar2;
            final a9m a9mVar3 = a9mVar2;
            final gql gqlVar3 = gqlVar2;
            final aum aumVar4 = aumVar2;
            f6sVarE.e(new Function2(tgmVar, aumVar4, t6mVar3, gyiVar, ipoVar, a9mVar3, nd10Var, activity, to6Var, g210Var, t2dVar, lwlVar, la0Var, qa00Var, gplVar, gqlVar3, dhmVar, z, wimVar3, z2, jpoVar3, ygyVar3, e2mVar4, cpyVar, z3, z2fVar, function0, z4, function1, f, iamVar, function2, i) { // from class: qam
                public final /* synthetic */ boolean A;
                public final /* synthetic */ z2f B;
                public final /* synthetic */ Function0 C;
                public final /* synthetic */ boolean D;
                public final /* synthetic */ Function0 E;
                public final /* synthetic */ float F;
                public final /* synthetic */ iam G;
                public final /* synthetic */ Function0 H;
                public final /* synthetic */ tgm c;
                public final /* synthetic */ aum d;
                public final /* synthetic */ t6m e;
                public final /* synthetic */ gyi f;
                public final /* synthetic */ ipo g;
                public final /* synthetic */ a9m h;
                public final /* synthetic */ nd10 i;
                public final /* synthetic */ Activity j;
                public final /* synthetic */ to6 k;
                public final /* synthetic */ g210 l;
                public final /* synthetic */ t2d m;
                public final /* synthetic */ lwl n;
                public final /* synthetic */ la0 o;
                public final /* synthetic */ qa00 p;
                public final /* synthetic */ gpl q;
                public final /* synthetic */ gql r;
                public final /* synthetic */ dhm s;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ wim u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ jpo w;
                public final /* synthetic */ ygy x;
                public final /* synthetic */ e2m y;
                public final /* synthetic */ cpy z;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(295425);
                    xam.a(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, (rk5) obj, iI0);
                    return Unit.a;
                }
            });
        }
    }
}

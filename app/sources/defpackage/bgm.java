package defpackage;

import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class bgm {
    /* JADX WARN: Code duplicated, block: B:119:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:121:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:126:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:129:0x0332  */
    public static final void a(npm npmVar, jom jomVar, p90 p90Var, boolean z, kpl kplVar, lwl lwlVar, boolean z2, t6m t6mVar, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        wce wceVar;
        t6m t6mVar2;
        int i2;
        int i3;
        char c;
        boolean z3;
        Object hskVar;
        tfg tfgVar;
        pk5 pk5Var;
        Function1 function3;
        pk5 pk5Var2;
        boolean z4;
        boolean z5;
        boolean z6;
        Object objO0;
        npmVar.getClass();
        jomVar.getClass();
        p90Var.getClass();
        kplVar.getClass();
        lwlVar.getClass();
        t6mVar.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1435758027);
        int i4 = i | (wceVar2.h(npmVar) ? 4 : 2) | (wceVar2.h(jomVar) ? 32 : 16) | (wceVar2.h(p90Var) ? 256 : 128) | (wceVar2.i(z) ? 2048 : 1024) | (wceVar2.h(kplVar) ? 16384 : 8192) | (wceVar2.h(lwlVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if ((i & 1572864) == 0) {
            i4 |= wceVar2.i(z2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i5 = i4 | (wceVar2.h(t6mVar) ? 8388608 : 4194304) | (wceVar2.j(function1) ? 67108864 : 33554432) | (wceVar2.j(function2) ? 536870912 : 268435456);
        if (wceVar2.t0(i5 & 1, (i5 & 306783379) != 306783378)) {
            float f = y29.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13), f, 0.0f, 2);
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            boolean z7 = jomVar instanceof iom;
            pk5 pk5Var3 = qk5.a;
            if (z7) {
                wceVar2.F0(1747392013);
                iom iomVar = (iom) jomVar;
                boolean z8 = (i5 & 1879048192) == 536870912;
                Object objO1 = wceVar2.o0();
                if (z8 || objO1 == pk5Var3) {
                    objO1 = new g5m(function2, (byte) 5);
                    wceVar2.R0(objO1);
                }
                i2 = 8388608;
                qej.h(iomVar, (Function1) objO1, null, wceVar2, (i5 >> 3) & 14, 4);
                wceVar2.w(false);
            } else {
                i2 = 8388608;
                wceVar2.F0(1747607277);
                wceVar2.w(false);
            }
            if (!jomVar.b() || z || p90Var.g.b.isEmpty()) {
                i3 = i2;
                c = 0;
                z3 = true;
                wceVar2.F0(1748217357);
                wceVar2.w(false);
            } else {
                wceVar2.F0(1747775297);
                Unit unit = Unit.a;
                int i6 = i5 & 1879048192;
                boolean z9 = i6 == 536870912;
                Object objO2 = wceVar2.o0();
                if (z9 || objO2 == pk5Var3) {
                    objO2 = new hv1((byte) 11, null, function2);
                    wceVar2.R0(objO2);
                }
                isg.k(wceVar2, unit, (Function2) objO2);
                c = 0;
                boolean z10 = i6 == 536870912;
                Object objO3 = wceVar2.o0();
                if (z10 || objO3 == pk5Var3) {
                    objO3 = new ksk(function2, (byte) 28);
                    wceVar2.R0(objO3);
                }
                i3 = 8388608;
                z3 = true;
                gn1.b(p90Var, function1, (Function0) objO3, null, wceVar2, ((i5 >> 6) & 14) | ((i5 >> 21) & SyslogConstants.LOG_ALERT));
                wceVar2.w(false);
            }
            jy9 jy9Var = jy9.t;
            float f2 = y29.E;
            boolean z11 = z3;
            int i7 = i3;
            jy9Var.C(p510.V(l7lVar, f2), null, 0.0f, wceVar2, 0, 6);
            tfg tfgVar2 = npmVar.e;
            boolean zL = tsi.L(kplVar);
            bgg bggVar = lwlVar.b;
            int i8 = i5 & 29360128;
            boolean z12 = i8 != i7 ? false : z11;
            Object objO4 = wceVar2.o0();
            if (z12 || objO4 == pk5Var3) {
                tfgVar = tfgVar2;
                pk5Var = pk5Var3;
                function3 = function2;
                hskVar = new hsk(1, t6mVar, t6m.class, "handleRecordingSettingClick", "handleRecordingSettingClick(Lcom/qazaqtour/navigator/ui/bottomsheet/state/RecordingSetting;)V", 0, (byte) 20);
                wceVar2.R0(hskVar);
            } else {
                hskVar = objO4;
                function3 = function2;
                pk5Var = pk5Var3;
                tfgVar = tfgVar2;
            }
            dfh dfhVar = (dfh) hskVar;
            boolean zL2 = tsi.L(kplVar);
            boolean z13 = ((i5 & 1879048192) == 536870912) | (i8 == i7);
            Object objO5 = wceVar2.o0();
            if (z13) {
                pk5Var2 = pk5Var;
            } else {
                pk5Var2 = pk5Var;
                if (objO5 != pk5Var2) {
                    z4 = false;
                }
                Function1 function4 = function3;
                t6mVar2 = t6mVar;
                z5 = z4;
                zti.k(tfgVar, zL, bggVar, zL2, (Function1) objO5, (Function1) dfhVar, function4, wceVar2, (i5 >> 9) & 3670016);
                wceVar = wceVar2;
                if (z2) {
                    wceVar.F0(1749469850);
                    vlf vlfVar = vlf.u;
                    bpy bpyVar = new bpy(R.string.navigator_delete_activity);
                    riy riyVar = riy.Size200;
                    mx8 mx8Var = zfx.a;
                    d29 d29Var = d29.d;
                    o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar, 1.0f), f2, 0.0f, f2, f2, 2);
                    if (i8 != 8388608) {
                        z6 = z5;
                    } else {
                        z6 = true;
                    }
                    objO0 = wceVar.o0();
                    if (z6 || objO0 == pk5Var2) {
                        objO0 = new pam(t6mVar2, (byte) 4);
                        wceVar.R0(objO0);
                    }
                    vlfVar.y(bpyVar, b.c(o7lVarJ0, false, null, null, (Function0) objO0, 15), new uhy(3), d29Var, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 992);
                    wceVar = wceVar;
                    wceVar.w(z5);
                } else {
                    wceVar.F0(1749990061);
                    wceVar.w(z5);
                }
                wceVar.w(true);
            }
            z4 = false;
            objO5 = new agm((Object) r13, function3, (byte) 0);
            wceVar2.R0(objO5);
            Function1 function5 = function3;
            t6mVar2 = t6mVar;
            z5 = z4;
            zti.k(tfgVar, zL, bggVar, zL2, (Function1) objO5, (Function1) dfhVar, function5, wceVar2, (i5 >> 9) & 3670016);
            wceVar = wceVar2;
            if (z2) {
                wceVar.F0(1749469850);
                vlf vlfVar2 = vlf.u;
                bpy bpyVar2 = new bpy(R.string.navigator_delete_activity);
                riy riyVar2 = riy.Size200;
                mx8 mx8Var2 = zfx.a;
                d29 d29Var2 = d29.d;
                o7l o7lVarJ1 = ut3.J0(phw.e(l7lVar, 1.0f), f2, 0.0f, f2, f2, 2);
                if (i8 != 8388608) {
                    z6 = z5;
                } else {
                    z6 = true;
                }
                objO0 = wceVar.o0();
                if (z6) {
                    objO0 = new pam(t6mVar2, (byte) 4);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new pam(t6mVar2, (byte) 4);
                    wceVar.R0(objO0);
                }
                vlfVar2.y(bpyVar2, b.c(o7lVarJ1, false, null, null, (Function0) objO0, 15), new uhy(3), d29Var2, riyVar2, null, null, 0, 0, null, wceVar, 24576, 0, 992);
                wceVar = wceVar;
                wceVar.w(z5);
            } else {
                wceVar.F0(1749990061);
                wceVar.w(z5);
            }
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            t6mVar2 = t6mVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new l2k(npmVar, jomVar, p90Var, z, kplVar, lwlVar, z2, t6mVar2, function1, function2, i);
        }
    }

    public static final void b(p1a p1aVar, t6m t6mVar, Function1 function1, rk5 rk5Var, int i) {
        p1a p1aVar2;
        p1aVar.getClass();
        t6mVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2076420801);
        int i2 = (wceVar.h(p1aVar) ? 4 : 2) | i | (wceVar.h(t6mVar) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new fbi(true);
                wceVar.R0(objO0);
            }
            fbi fbiVar = (fbi) objO0;
            boolean zH = ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.h(fbiVar);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new w8l((Object) fbiVar, (Object) t6mVar, (Continuation) null, (byte) 29);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, fbiVar, (Function2) objO1);
            jai jaiVar = u0a.b;
            hai haiVar = u0a.a;
            o7l o7lVarG0 = ut3.G0(l7l.b, y29.G, y29.E);
            gh5 gh5VarK = szr.K(-853572646, wceVar, new pqg(p1aVar, (byte) 10));
            boolean z = (i2 & 896) == 256;
            Object objO2 = wceVar.o0();
            if (z || objO2 == pk5Var) {
                objO2 = new ksk(function1, (byte) 26);
                wceVar.R0(objO2);
            }
            p1aVar2 = p1aVar;
            a3j.h(p1aVar2, fbiVar, jaiVar, o7lVarG0, haiVar, null, gh5VarK, (Function0) objO2, wceVar, (i2 & 14) | 1572864, 32);
        } else {
            p1aVar2 = p1aVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yfm(p1aVar2, t6mVar, function1, i);
        }
    }

    public static final void c(ek3 ek3Var, dpm dpmVar, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        int i2;
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(317074909);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(ek3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(dpmVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            o7l o7lVarA = ek3Var.a(l7l.b, jy9.j);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarA);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            int i3 = i2 & 896;
            boolean z = ((i2 & 7168) == 2048) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | (i3 == 256);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new zfm(function1, dpmVar, function2, (byte) 0);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            boolean z2 = i3 == 256;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new ksk(function1, (byte) 27);
                wceVar.R0(objO1);
            }
            r9j.r(function0, (Function0) objO1, wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) ek3Var, (Object) dpmVar, (Object) function1, (Object) function2, i, HttpConstants.CR);
        }
    }

    public static final void d(npm npmVar, jom jomVar, t6m t6mVar, rk5 rk5Var, int i) {
        npmVar.getClass();
        jomVar.getClass();
        t6mVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-750273898);
        byte b = 2;
        int i2 = (wceVar.h(npmVar) ? 4 : 2) | i | (wceVar.h(jomVar) ? 32 : 16) | (wceVar.h(t6mVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ifv ifvVar = npmVar.c;
            boolean z = npmVar.s == mpm.None;
            bpy bpyVar = jomVar instanceof fom ? new bpy(R.string.navigator_segments_show_full_route_content_description) : new bpy(R.string.button_clear);
            int i3 = i2 & 896;
            boolean z2 = i3 == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new pam(t6mVar, b);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            boolean z3 = i3 == 256;
            Object objO1 = wceVar.o0();
            if (z3 || objO1 == pk5Var) {
                objO1 = new pam(t6mVar, (byte) 3);
                wceVar.R0(objO1);
            }
            mcj.B(ifvVar, function0, (Function0) objO1, z, bpyVar, wceVar, 0, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xfm(npmVar, jomVar, t6mVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x009b  */
    /* JADX WARN: Code duplicated, block: B:33:0x009f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:40:0x0104  */
    /* JADX WARN: Code duplicated, block: B:41:0x0108  */
    /* JADX WARN: Code duplicated, block: B:43:0x010b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0116  */
    /* JADX WARN: Code duplicated, block: B:46:0x0128  */
    /* JADX WARN: Code duplicated, block: B:47:0x012a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0135  */
    /* JADX WARN: Code duplicated, block: B:54:0x0143  */
    /* JADX WARN: Code duplicated, block: B:55:0x0145  */
    /* JADX WARN: Code duplicated, block: B:59:0x014e  */
    /* JADX WARN: Code duplicated, block: B:62:0x017e  */
    /* JADX WARN: Code duplicated, block: B:65:0x018a  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void e(jom jomVar, Function1 function1, y3e y3eVar, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        y3e y3eVar2;
        boolean z;
        gh5 gh5Var2;
        y3e y3eVar3;
        f6s f6sVarE;
        y3e y3eVar4;
        vuh vuhVar;
        int i3;
        fom fomVar;
        int i4;
        boolean z2;
        Object objO0;
        boolean z3;
        Object objO1;
        jom jomVar2 = jomVar;
        jomVar2.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-876332207);
        int i5 = (wceVar.h(jomVar2) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                y3eVar2 = y3eVar;
                i5 |= wceVar.j(y3eVar2) ? 256 : 128;
            }
            if ((i5 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i5 & 1, z)) {
                if (i6 != 0) {
                    y3eVar4 = pjf.g;
                } else {
                    y3eVar4 = y3eVar2;
                }
                float f = y29.G;
                l7l l7lVar = l7l.b;
                o7l o7lVarJ0 = ut3.J0(ut3.H0(l7lVar, f, 0.0f, 2), 0.0f, 0.0f, 0.0f, y29.E, 7);
                mok mokVarC = rj3.c(jy9.c, false);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var = ik5.g;
                h7z.f(wceVar, mokVarC, wa1Var);
                wa1 wa1Var2 = ik5.f;
                h7z.f(wceVar, q2qVarP, wa1Var2);
                Integer numValueOf = Integer.valueOf(iHashCode);
                wa1 wa1Var3 = ik5.j;
                h7z.b(wceVar, numValueOf, wa1Var3);
                qa0 qa0Var = ik5.k;
                h7z.e(wceVar, qa0Var);
                wa1 wa1Var4 = ik5.d;
                h7z.f(wceVar, o7lVarF, wa1Var4);
                i3 = i5;
                x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar, 0);
                y3e y3eVar5 = y3eVar4;
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, l7lVar);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA, wa1Var);
                h7z.f(wceVar, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF2, wa1Var4);
                jomVar2 = jomVar;
                if (jomVar2 instanceof fom) {
                    fomVar = (fom) jomVar2;
                } else {
                    fomVar = null;
                }
                if (fomVar == null) {
                    wceVar.F0(-1655452258);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1655452257);
                    edv edvVar = fomVar.b;
                    cpy cpyVar = fomVar.a.b;
                    i4 = i3 & SyslogConstants.LOG_ALERT;
                    if (i4 == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (z2 || objO0 == pk5Var) {
                        objO0 = new ksk(function1, (byte) 25);
                        wceVar.R0(objO0);
                    }
                    Function0 function0 = (Function0) objO0;
                    if (i4 == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z3 || objO1 == pk5Var) {
                        objO1 = new g5m(function1, (byte) 4);
                        wceVar.R0(objO1);
                    }
                    scj.l(edvVar, cpyVar, function0, (Function1) objO1, null, wceVar, 0);
                    wceVar.w(false);
                }
                gh5Var2 = gh5Var;
                hza.i(6, gh5Var2, wceVar, true);
                y3eVar3 = y3eVar5;
                y3eVar3.invoke(fk3.a, wceVar, Integer.valueOf(6 | ((i3 >> 3) & SyslogConstants.LOG_ALERT)));
                wceVar.w(true);
            } else {
                gh5Var2 = gh5Var;
                wceVar.w0();
                y3eVar3 = y3eVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new gq5((byte) 6, i, i2, jomVar2, function1, y3eVar3, gh5Var2);
            }
        }
        i5 |= 384;
        y3eVar2 = y3eVar;
        if ((i5 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i5 & 1, z)) {
            if (i6 != 0) {
                y3eVar4 = pjf.g;
            } else {
                y3eVar4 = y3eVar2;
            }
            float f2 = y29.G;
            l7l l7lVar2 = l7l.b;
            o7l o7lVarJ1 = ut3.J0(ut3.H0(l7lVar2, f2, 0.0f, 2), 0.0f, 0.0f, 0.0f, y29.E, 7);
            mok mokVarC2 = rj3.c(jy9.c, false);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarJ1);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var5 = ik5.g;
            h7z.f(wceVar, mokVarC2, wa1Var5);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar, q2qVarP3, wa1Var6);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar, numValueOf2, wa1Var7);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar, o7lVarF3, wa1Var8);
            i3 = i5;
            x05 x05VarA2 = v05.a(new j42(f2, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            y3e y3eVar6 = y3eVar4;
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, l7lVar2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var5);
            h7z.f(wceVar, q2qVarP4, wa1Var6);
            u.A(iHashCode4, wceVar, wa1Var7, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF4, wa1Var8);
            jomVar2 = jomVar;
            if (jomVar2 instanceof fom) {
                fomVar = (fom) jomVar2;
            } else {
                fomVar = null;
            }
            if (fomVar == null) {
                wceVar.F0(-1655452258);
                wceVar.w(false);
            } else {
                wceVar.F0(-1655452257);
                edv edvVar2 = fomVar.b;
                cpy cpyVar2 = fomVar.a.b;
                i4 = i3 & SyslogConstants.LOG_ALERT;
                if (i4 == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO0 = wceVar.o0();
                pk5 pk5Var2 = qk5.a;
                if (z2) {
                    objO0 = new ksk(function1, (byte) 25);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new ksk(function1, (byte) 25);
                    wceVar.R0(objO0);
                }
                Function0 function2 = (Function0) objO0;
                if (i4 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO1 = wceVar.o0();
                if (z3) {
                    objO1 = new g5m(function1, (byte) 4);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new g5m(function1, (byte) 4);
                    wceVar.R0(objO1);
                }
                scj.l(edvVar2, cpyVar2, function2, (Function1) objO1, null, wceVar, 0);
                wceVar.w(false);
            }
            gh5Var2 = gh5Var;
            hza.i(6, gh5Var2, wceVar, true);
            y3eVar3 = y3eVar6;
            y3eVar3.invoke(fk3.a, wceVar, Integer.valueOf(6 | ((i3 >> 3) & SyslogConstants.LOG_ALERT)));
            wceVar.w(true);
        } else {
            gh5Var2 = gh5Var;
            wceVar.w0();
            y3eVar3 = y3eVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gq5((byte) 6, i, i2, jomVar2, function1, y3eVar3, gh5Var2);
        }
    }

    public static final void f(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-193117847);
        if (wceVar.t0(i & 1, i != 0)) {
            float f = y29.G;
            j42 j42Var = new j42(f, true, new b31((byte) 25));
            o7l o7lVarJ0 = ut3.J0(ut3.H0(phw.e(l7l.b, 1.0f), f, 0.0f, 2), 0.0f, f, 0.0f, 0.0f, 13);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            d3j.c(pjf.h, null, null, wceVar, 54);
            d3j.c(pjf.i, null, null, wceVar, 54);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsj(i, (byte) 22);
        }
    }
}

package defpackage;

import android.content.Context;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.sse.ServerSentEventKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class yei {
    public static final owt a = pwt.b(8.0f);

    public static final void a(final bfi bfiVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1494619870);
        int i2 = i | (wceVar.h(bfiVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | 384;
        final byte b = 0;
        final byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            evg evgVar = evg.w;
            owt owtVar = a;
            owtVar.getClass();
            l7l l7lVar = l7l.b;
            o7l o7lVarO = phw.o(hzg.i(isg.X(l7lVar, 4.0f, owtVar, false, 28), owtVar), 145.0f, 196.0f);
            boolean z = ((i2 & 14) == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new y2e((byte) 29, bfiVar, function1);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = b.c(o7lVarO, false, null, null, (Function0) objO0, 15);
            mx8 mx8Var = zfx.a;
            evgVar.D(py8.d, szr.K(28842733, wceVar, new Function2() { // from class: xei
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    String strK;
                    byte b3 = b;
                    l7l l7lVar2 = l7l.b;
                    bfi bfiVar2 = bfiVar;
                    switch (b3) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                pcg pcgVar = new pcg((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b));
                                pcgVar.c = bfiVar2.a();
                                p45.c(pcgVar.a(), null, phw.e(phw.c(l7lVar2, 0.5f), 1.0f), null, ofj.g, wceVar2, 1573296, 4024);
                            } else {
                                wceVar2.w0();
                            }
                            return Unit.a;
                        default:
                            rk5 rk5Var3 = (rk5) obj;
                            int iIntValue2 = ((Integer) obj2).intValue();
                            wce wceVar3 = (wce) rk5Var3;
                            if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                zfx.b.getClass();
                                o7l o7lVarD = phw.d(ut3.F0(l7lVar2, y29.D), 1.0f);
                                x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar3, 0);
                                int iHashCode = Long.hashCode(wceVar3.T);
                                q2q q2qVarP = wceVar3.p();
                                o7l o7lVarF = e78.F(wceVar3, o7lVarD);
                                jk5.j0.getClass();
                                vuh vuhVar = ik5.b;
                                wceVar3.J0();
                                if (wceVar3.S) {
                                    wceVar3.o(vuhVar);
                                } else {
                                    wceVar3.U0();
                                }
                                h7z.f(wceVar3, x05VarA, ik5.g);
                                h7z.f(wceVar3, q2qVarP, ik5.f);
                                h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                                h7z.e(wceVar3, ik5.k);
                                h7z.f(wceVar3, o7lVarF, ik5.d);
                                vlf vlfVar = vlf.u;
                                vlfVar.J(dpy.f(bfiVar2.getName()), null, null, l29.d, viy.Size100, 0, 0, null, null, null, wceVar3, 24576, 998);
                                if (bfiVar2 instanceof afi) {
                                    wceVar3.F0(-2064533302);
                                    afi afiVar = (afi) bfiVar2;
                                    strK = zfj.T(afiVar.e, afiVar.f, wceVar3);
                                    wceVar3.w(false);
                                } else {
                                    if (!(bfiVar2 instanceof zei)) {
                                        throw yjx.p(wceVar3, -2064535409, false);
                                    }
                                    wceVar3.F0(424205271);
                                    zei zeiVar = (zei) bfiVar2;
                                    strK = u.k(zeiVar.e, ServerSentEventKt.SPACE, uq50.d0(wceVar3, R.string.list_item_separator_dot), ServerSentEventKt.SPACE, zeiVar.f);
                                    wceVar3.w(false);
                                }
                                vlfVar.I(dpy.f(strK), null, null, o29.d, uiy.Size50, 0, 0, null, null, null, wceVar3, 24576, 0, 998);
                                wceVar3.w(true);
                            } else {
                                wceVar3.w0();
                            }
                            return Unit.a;
                    }
                }
            }), szr.K(-1905363666, wceVar, new Function2() { // from class: xei
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    String strK;
                    byte b3 = b2;
                    l7l l7lVar2 = l7l.b;
                    bfi bfiVar2 = bfiVar;
                    switch (b3) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                pcg pcgVar = new pcg((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b));
                                pcgVar.c = bfiVar2.a();
                                p45.c(pcgVar.a(), null, phw.e(phw.c(l7lVar2, 0.5f), 1.0f), null, ofj.g, wceVar2, 1573296, 4024);
                            } else {
                                wceVar2.w0();
                            }
                            return Unit.a;
                        default:
                            rk5 rk5Var3 = (rk5) obj;
                            int iIntValue2 = ((Integer) obj2).intValue();
                            wce wceVar3 = (wce) rk5Var3;
                            if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                zfx.b.getClass();
                                o7l o7lVarD = phw.d(ut3.F0(l7lVar2, y29.D), 1.0f);
                                x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar3, 0);
                                int iHashCode = Long.hashCode(wceVar3.T);
                                q2q q2qVarP = wceVar3.p();
                                o7l o7lVarF = e78.F(wceVar3, o7lVarD);
                                jk5.j0.getClass();
                                vuh vuhVar = ik5.b;
                                wceVar3.J0();
                                if (wceVar3.S) {
                                    wceVar3.o(vuhVar);
                                } else {
                                    wceVar3.U0();
                                }
                                h7z.f(wceVar3, x05VarA, ik5.g);
                                h7z.f(wceVar3, q2qVarP, ik5.f);
                                h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                                h7z.e(wceVar3, ik5.k);
                                h7z.f(wceVar3, o7lVarF, ik5.d);
                                vlf vlfVar = vlf.u;
                                vlfVar.J(dpy.f(bfiVar2.getName()), null, null, l29.d, viy.Size100, 0, 0, null, null, null, wceVar3, 24576, 998);
                                if (bfiVar2 instanceof afi) {
                                    wceVar3.F0(-2064533302);
                                    afi afiVar = (afi) bfiVar2;
                                    strK = zfj.T(afiVar.e, afiVar.f, wceVar3);
                                    wceVar3.w(false);
                                } else {
                                    if (!(bfiVar2 instanceof zei)) {
                                        throw yjx.p(wceVar3, -2064535409, false);
                                    }
                                    wceVar3.F0(424205271);
                                    zei zeiVar = (zei) bfiVar2;
                                    strK = u.k(zeiVar.e, ServerSentEventKt.SPACE, uq50.d0(wceVar3, R.string.list_item_separator_dot), ServerSentEventKt.SPACE, zeiVar.f);
                                    wceVar3.w(false);
                                }
                                vlfVar.I(dpy.f(strK), null, null, o29.d, uiy.Size50, 0, 0, null, null, null, wceVar3, 24576, 0, 998);
                                wceVar3.w(true);
                            } else {
                                wceVar3.w0();
                            }
                            return Unit.a;
                    }
                }
            }), o7lVarC, wceVar, 432);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(bfiVar, function1, o7lVar2, i, (byte) 20);
        }
    }
}

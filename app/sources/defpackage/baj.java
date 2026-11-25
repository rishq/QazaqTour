package defpackage;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.text.PrecomputedText;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.google.android.gms.internal.ads.zzaz;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class baj {
    public static final /* synthetic */ int a = 0;

    public static final void A(r3w r3wVar, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(54057885);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(r3wVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            b(48, szr.K(-209039173, wceVar, new xun(r3wVar, gh5Var, (byte) 26)), wceVar, null);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(r3wVar, gh5Var, i, (byte) 22);
        }
    }

    public static final void B(r3w r3wVar, gh5 gh5Var, o7l o7lVar, rwv rwvVar, rk5 rk5Var, int i) {
        int i2;
        rwv rwvVar2;
        int i3;
        rwv rwvVarB;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1500252300);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(r3wVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= 1024;
        }
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                zfx.b.getClass();
                i3 = i2 & (-7169);
                rwvVarB = pwt.b(y29.m);
            } else {
                wceVar.w0();
                i3 = i2 & (-7169);
                rwvVarB = rwvVar;
            }
            wceVar.x();
            f9j.m(r3wVar.a, false, o7lVar, rwvVarB, szr.K(-2016478596, wceVar, new e4w(gh5Var, r3wVar, b)), wceVar, (i3 & 896) | 24624, 0);
            rwvVar2 = rwvVarB;
        } else {
            wceVar.w0();
            rwvVar2 = rwvVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) r3wVar, (Object) gh5Var, o7lVar, (Object) rwvVar2, i, HttpConstants.CR);
        }
    }

    public static final void C(s3w s3wVar, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1179187181);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(s3wVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            b(48, szr.K(443396107, wceVar, new xun(s3wVar, gh5Var, (byte) 27)), wceVar, null);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(s3wVar, gh5Var, i, (byte) 23);
        }
    }

    public static final void D(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1956781845);
        if (wceVar.t0(i & 1, i != 0)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, keh.c, wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsn(i, (byte) 21);
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    public static final void E(w1t w1tVar, zko zkoVar, rk5 rk5Var, int i) {
        xty xtyVar;
        String strB;
        Object fctVar;
        Map mapE;
        cmf cmfVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-778961779);
        int i2 = (wceVar.h(zkoVar) ? 32 : 16) | (wceVar.h(w1tVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            pjo pjoVar = w1tVar.c;
            djo djoVar = w1tVar.e;
            double d = w1tVar.d;
            if (pjoVar instanceof ojo) {
                wceVar.F0(-1257954251);
                ojo ojoVar = (ojo) pjoVar;
                ysy ysyVar = ojoVar.a;
                String str = ojoVar.b;
                double d2 = d * ojoVar.c;
                jxr jxrVar = ojoVar.e;
                if (Intrinsics.f(ojoVar.d, uio.a)) {
                    ajo ajoVar = djoVar instanceof ajo ? (ajo) djoVar : null;
                    if (ajoVar == null || (cmfVar = ajoVar.a) == null) {
                        cmfVar = new cmf();
                    }
                    mapE = sjk.e(new Pair("{activity}", cmfVar.a.getTileSlug()), new Pair("{period}", cmfVar.b.getTileSlug()));
                } else {
                    mapE = aaa.b;
                    mapE.getClass();
                }
                uf30.a(ysyVar, str, d2, jxrVar, zkoVar, null, mapE, wceVar, (i2 << 9) & 57344, 32);
                wceVar.w(false);
            } else if (pjoVar instanceof qjo) {
                wceVar.F0(-1257935656);
                qjo qjoVar = (qjo) pjoVar;
                ysy ysyVar2 = qjoVar.a;
                String str2 = qjoVar.b;
                double d3 = d * 0.55d;
                t7k t7kVar = zkoVar.b;
                zio zioVar = djoVar instanceof zio ? (zio) djoVar : null;
                if (zioVar == null) {
                    xtyVar = null;
                    zioVar = new zio(null);
                } else {
                    xtyVar = null;
                }
                buy buyVar = qjoVar.c.a;
                t7kVar.getClass();
                xty xtyVar2 = zioVar.a;
                if (xtyVar2 == null) {
                    strB = t7kVar.b();
                } else {
                    if (buyVar.b) {
                        xtyVar = xtyVar2;
                    }
                    if (xtyVar != null) {
                        long j = xtyVar.a;
                        long j2 = buyVar.a;
                        cv9 cv9Var = cv9.SECONDS;
                        long jQ = wu9.q(j2, cv9Var);
                        long jQ2 = (((jQ / 2) + wu9.q(j, cv9Var)) / jQ) * jQ;
                        try {
                            ect ectVar = gct.c;
                            fctVar = t7kVar.c(bb20.H0(jQ2, cv9Var));
                        } catch (Throwable th) {
                            ect ectVar2 = gct.c;
                            fctVar = new fct(th);
                        }
                        if (gct.b(fctVar) != null) {
                            fctVar = t7kVar.b();
                        }
                        strB = (String) fctVar;
                    } else {
                        strB = t7kVar.b();
                    }
                }
                uf30.a(ysyVar2, str2, d3, null, zkoVar, strB, null, wceVar, ((i2 << 9) & 57344) | 3072, 64);
                wceVar.w(false);
            } else {
                if (!(pjoVar instanceof rjo)) {
                    throw yjx.p(wceVar, -1257956074, false);
                }
                wceVar.F0(-1257918663);
                F(w1tVar, (rjo) pjoVar, zkoVar, wceVar, (i2 & 14) | ((i2 << 3) & 896));
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(w1tVar, zkoVar, i, (byte) 29);
        }
    }

    public static final void F(w1t w1tVar, rjo rjoVar, zko zkoVar, rk5 rk5Var, int i) {
        Integer num;
        ysy ysyVar = rjoVar.a;
        tfg tfgVar = zkoVar.e;
        String str = zkoVar.a;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1061266659);
        int i2 = (wceVar.h(w1tVar) ? 4 : 2) | i | (wceVar.j(rjoVar) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= wceVar.h(zkoVar) ? 256 : 128;
        }
        int iIntValue = 1;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            bho bhoVar = w1tVar.b;
            double d = w1tVar.d;
            djo djoVar = w1tVar.e;
            int i3 = oko.a[bhoVar.b.ordinal()];
            if (i3 == 1) {
                wceVar.F0(-940516909);
                cjo cjoVar = djoVar instanceof cjo ? (cjo) djoVar : null;
                Set set = cjoVar != null ? cjoVar.a : null;
                if (set == null) {
                    set = jaa.b;
                }
                boolean zH = wceVar.h(set) | wceVar.h(tfgVar);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : tfgVar.b) {
                        if (set.contains(((wor) obj).a)) {
                            arrayList.add(obj);
                        }
                    }
                    objO0 = isg.c0(arrayList);
                    wceVar.R0(objO0);
                }
                yor.b((tfg) objO0, thj.T(ysyVar, str, null), w1tVar.d, zkoVar.g, wceVar, 0);
                wceVar = wceVar;
                wceVar.w(false);
            } else if (i3 == 2) {
                wceVar.F0(-1969980835);
                y9r.b(thj.T(ysyVar, str, null), Double.valueOf(d), zkoVar.h, wceVar, 0);
                wceVar.w(false);
            } else if (i3 == 3) {
                wceVar.F0(-1969972098);
                ke.b(thj.T(ysyVar, str, null), Double.valueOf(d), zkoVar.i, zkoVar.j, wceVar, 0);
                wceVar.w(false);
            } else if (i3 != 4) {
                wceVar.F0(-1969943647);
                wceVar.w(false);
            } else {
                wceVar.F0(-1969961184);
                mac macVar = zkoVar.f;
                vd20 vd20VarT = thj.T(ysyVar, str, macVar.d);
                yio yioVar = djoVar instanceof yio ? (yio) djoVar : null;
                if (yioVar == null || (num = yioVar.a) == null) {
                    uac uacVar = macVar.a;
                    if (uacVar != null) {
                        iIntValue = uacVar.a;
                    }
                } else {
                    iIntValue = num.intValue();
                }
                zvz.k(vd20VarT, iIntValue, macVar.b, macVar.c, w1tVar.d, zkoVar.j, wceVar, 0);
                wceVar = wceVar;
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gi7(w1tVar, rjoVar, zkoVar, i, (byte) 5);
        }
    }

    public static final void G(tfg tfgVar, rk5 rk5Var, int i) {
        boolean z;
        boolean z2;
        Pair pair;
        boolean z3;
        List<m2y> list = tfgVar.b;
        vlf vlfVar = vlf.u;
        ja3 ja3Var = jy9.l;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1248380228);
        int i2 = i | (wceVar.h(tfgVar) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            byte b = 25;
            x05 x05VarA = v05.a(new j42(y29.A, true, new b31(b)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            vlf vlfVar2 = vlfVar;
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31(b)), ja3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            float f = 2.0f;
            g("Task", 2.0f, wceVar, 438);
            g("Status", 1.0f, wceVar, 438);
            g("Duration", 1.0f, wceVar, 438);
            wceVar.w(true);
            wceVar.F0(715617455);
            for (m2y m2yVar : list) {
                switch (e2y.a[m2yVar.b.ordinal()]) {
                    case 1:
                        mx8 mx8Var = zfx.a;
                        pair = new Pair("SUCCESS", q29.d);
                        break;
                    case 2:
                        mx8 mx8Var2 = zfx.a;
                        pair = new Pair("PARTIAL", z19.d);
                        break;
                    case 3:
                        mx8 mx8Var3 = zfx.a;
                        pair = new Pair("FAILED", d29.d);
                        break;
                    case 4:
                        mx8 mx8Var4 = zfx.a;
                        pair = new Pair("RUNNING", z19.d);
                        break;
                    case 5:
                        mx8 mx8Var5 = zfx.a;
                        pair = new Pair("IN PROGRESS", z19.d);
                        break;
                    case 6:
                        mx8 mx8Var6 = zfx.a;
                        pair = new Pair("NOT RUN", o29.d);
                        break;
                    case 7:
                        mx8 mx8Var7 = zfx.a;
                        pair = new Pair("ABORTED", d29.d);
                        break;
                    default:
                        k530.a();
                        return;
                }
                String str = (String) pair.b;
                o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                zfx.b.getClass();
                idu iduVarA2 = hdu.a(new j42(y29.C, true, new b31((byte) 25)), ja3Var, wceVar, 0);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarE3);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var5 = ik5.g;
                h7z.f(wceVar, iduVarA2, wa1Var5);
                wa1 wa1Var6 = ik5.f;
                h7z.f(wceVar, q2qVarP3, wa1Var6);
                Integer numValueOf2 = Integer.valueOf(iHashCode3);
                wa1 wa1Var7 = ik5.j;
                h7z.b(wceVar, numValueOf2, wa1Var7);
                qa0 qa0Var2 = ik5.k;
                h7z.e(wceVar, qa0Var2);
                wa1 wa1Var8 = ik5.d;
                h7z.f(wceVar, o7lVarF3, wa1Var8);
                L(m2yVar.a, f, wceVar, 390);
                apy apyVarF = dpy.f(str);
                xfx xfxVar = (xfx) pair.c;
                if (1.0f <= 0.0d) {
                    emg.a("invalid weight; must be greater than zero");
                }
                l7l l7lVar2 = l7lVar;
                ja3 ja3Var2 = ja3Var;
                vlf vlfVar3 = vlfVar2;
                vlfVar3.I(apyVarF, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, xfxVar, null, 0, 0, null, null, null, wceVar, 0, 0, 1012);
                if (m2yVar.b == czx.RUNNING) {
                    wceVar.F0(1191493486);
                    if (1.0f <= 0.0d) {
                        emg.a("invalid weight; must be greater than zero");
                    }
                    z3 = true;
                    uvh uvhVar = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode4 = Long.hashCode(wceVar.T);
                    q2q q2qVarP4 = wceVar.p();
                    o7l o7lVarF4 = e78.F(wceVar, uvhVar);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar2);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC, wa1Var5);
                    h7z.f(wceVar, q2qVarP4, wa1Var6);
                    u.A(iHashCode4, wceVar, wa1Var7, wceVar, qa0Var2);
                    h7z.f(wceVar, o7lVarF4, wa1Var8);
                    hct.k.g(0, 2, wceVar, null, z19.d);
                    wceVar.w(true);
                    wceVar.w(false);
                } else {
                    z3 = true;
                    wceVar.F0(1191690181);
                    L(m2yVar.c, 1.0f, wceVar, 390);
                    wceVar.w(false);
                }
                wceVar.w(z3);
                ja3Var = ja3Var2;
                l7lVar = l7lVar2;
                f = 2.0f;
                vlfVar2 = vlfVar3;
            }
            vlf vlfVar4 = vlfVar2;
            boolean z4 = true;
            boolean z5 = false;
            wceVar.w(false);
            wceVar.F0(715663134);
            for (m2y m2yVar2 : list) {
                String str2 = m2yVar2.d;
                if (str2 == null) {
                    wceVar.F0(276354304);
                    wceVar.w(z5);
                    z = z4;
                    z2 = z5;
                } else {
                    wceVar.F0(276354305);
                    boolean z6 = z4;
                    apy apyVar = new apy(d6e.B(m2yVar2.a, " failed with ", str2));
                    mx8 mx8Var8 = zfx.a;
                    z = z6;
                    z2 = z5;
                    vlfVar4.I(apyVar, null, null, d29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
                    Unit unit = Unit.a;
                    wceVar.w(z2);
                }
                z5 = z2;
                z4 = z;
            }
            wceVar.w(z5);
            wceVar.w(z4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wu1(tfgVar, i, (byte) 15);
        }
    }

    public static final void H(s9z s9zVar, cso csoVar, Function0 function0, Function1 function1, Function1 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function1 function7, Function1 function8, rk5 rk5Var, int i, int i2) {
        int i3;
        Function0 function9;
        Function0 function10;
        int i4;
        cso csoVar2;
        Function1 function11;
        boolean z;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1982017145);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(s9zVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(csoVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function9 = function0;
            i3 |= wceVar.j(function9) ? 256 : 128;
        } else {
            function9 = function0;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= wceVar.j(function2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= wceVar.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            function10 = function4;
            i3 |= wceVar.j(function10) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            function10 = function4;
        }
        if ((i & 12582912) == 0) {
            i3 |= wceVar.j(function5) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= wceVar.j(function6) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= wceVar.j(function7) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (wceVar.j(function8) ? 4 : 2);
        } else {
            i4 = i2;
        }
        int i5 = i2 & 48;
        l7l l7lVar = l7l.b;
        if (i5 == 0) {
            i4 |= wceVar.h(l7lVar) ? 32 : 16;
        }
        int i6 = i4;
        if (wceVar.t0(i3 & 1, ((i3 & 306783379) == 306783378 && (i6 & 19) == 18) ? false : true)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.b(0);
                wceVar.R0(objO0);
            }
            hqw hqwVar = (hqw) objO0;
            if (s9zVar == null) {
                z = false;
            } else if (s9zVar instanceof l9z) {
                wceVar.F0(-936990837);
                int i7 = i3;
                l9z l9zVar = (l9z) s9zVar;
                o7l o7lVarD = phw.d(l7lVar, 1.0f);
                Object objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = u.d(wceVar);
                }
                o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarD, (lgl) objO1, null, false, null, null, function9, 28);
                int i8 = i7 & 14;
                int i9 = i7 >> 9;
                r9j.A(l9zVar, function2, function7, function10, function5, function8, function6, o7lVarB, wceVar, (3670016 & (i7 >> 6)) | i8 | (i9 & SyslogConstants.LOG_ALERT) | ((i7 >> 21) & 896) | (i9 & 7168) | (i9 & 57344) | ((i6 << 15) & 458752));
                function11 = function2;
                wceVar = wceVar;
                Integer numValueOf = Integer.valueOf(l9zVar.b);
                boolean z2 = i8 == 4;
                Object objO2 = wceVar.o0();
                if (z2 || objO2 == pk5Var) {
                    objO2 = new h7x(s9zVar, hqwVar, null, (byte) 22);
                    wceVar.R0(objO2);
                }
                isg.k(wceVar, numValueOf, (Function2) objO2);
                wceVar.w(false);
                csoVar2 = csoVar;
            } else {
                function11 = function2;
                int i10 = i3;
                byte b = 6;
                if (s9zVar instanceof o9z) {
                    wceVar.F0(-936114622);
                    o9z o9zVar = (o9z) s9zVar;
                    int iG = hqwVar.g();
                    o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
                    int i11 = i10 & 14;
                    boolean z3 = (i11 == 4) | ((i10 & 57344) == 16384) | ((i10 & 7168) == 2048);
                    Object objO3 = wceVar.o0();
                    if (z3 || objO3 == pk5Var) {
                        objO3 = new y5z(s9zVar, function11, function1, b);
                        wceVar.R0(objO3);
                    }
                    x9j.u(o9zVar, iG, (Function1) objO3, csoVar, o7lVarD2, wceVar, i11 | ((i10 << 6) & 7168));
                    csoVar2 = csoVar;
                    wceVar.w(false);
                } else {
                    csoVar2 = csoVar;
                    z = false;
                    if (s9zVar instanceof m9z) {
                        wceVar.F0(2048027005);
                        wceVar.w(false);
                    } else if (s9zVar instanceof n9z) {
                        wceVar.F0(2048028279);
                        s7j.r(function3, wceVar, (i10 >> 15) & 14);
                        wceVar.w(false);
                    } else if (s9zVar instanceof p9z) {
                        wceVar.F0(2048030732);
                        u2j.d(phw.d(l7lVar, 1.0f), wceVar, 0);
                        wceVar.w(false);
                    } else if (s9zVar instanceof q9z) {
                        wceVar.F0(2048033786);
                        mwr.l(csoVar2, phw.d(l7lVar, 1.0f), wceVar, (i10 >> 3) & 14);
                        wceVar.w(false);
                    }
                }
            }
            throw yjx.p(wceVar, 2047983572, z);
        }
        csoVar2 = csoVar;
        function11 = function2;
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nae(s9zVar, csoVar2, function0, function1, function11, function3, function4, function5, function6, function7, function8, i, i2);
        }
    }

    public static final void I(kbe kbeVar, dol dolVar, j9z j9zVar, float f, Function1 function1, Function1 function2, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        int i2;
        int i3;
        boolean z;
        dolVar.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-902716335);
        int i4 = i | (wceVar.h(kbeVar) ? 4 : 2) | (wceVar.j(dolVar) ? 32 : 16) | (wceVar.j(j9zVar) ? 256 : 128) | (wceVar.e(f) ? 2048 : 1024) | (wceVar.j(function1) ? 16384 : 8192) | (wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | 1572864;
        if (wceVar.t0(i4 & 1, (599187 & i4) != 599186)) {
            uhl uhlVarD0 = ut3.d0(j9zVar.k, wceVar, 0);
            j7i j7iVar = j7i.ON_RESUME;
            int i5 = i4 & 896;
            boolean z2 = i5 == 256 || wceVar.j(j9zVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new h0x(j9zVar, (byte) 19);
                wceVar.R0(objO0);
            }
            d0f.h(j7iVar, null, (Function0) objO0, wceVar, 6);
            s9z s9zVar = (s9z) uhlVarD0.getValue();
            WeakHashMap weakHashMap = p530.x;
            cso csoVarN = ut3.N(0.0f, f, 0.0f, uq50.j(wsy.a(wceVar).g, wceVar).a() + 80.0f, 5);
            boolean z3 = i5 == 256 || wceVar.j(j9zVar);
            Object objO1 = wceVar.o0();
            if (z3 || objO1 == pk5Var) {
                i2 = i4;
                i3 = i5;
                z = false;
                zwz zwzVar = new zwz(0, j9zVar, j9z.class, "toggleControlVisibility", "toggleControlVisibility()V", 0, (byte) 15);
                wceVar.R0(zwzVar);
                objO1 = zwzVar;
            } else {
                i2 = i4;
                i3 = i5;
                z = false;
            }
            Function0 function0 = (Function0) ((dfh) objO1);
            boolean zJ = wceVar.j(dolVar) | ((i2 & 14) == 4 ? true : z) | ((i3 == 256 || wceVar.j(j9zVar)) ? true : z);
            Object objO2 = wceVar.o0();
            if (zJ || objO2 == pk5Var) {
                objO2 = new y5z(kbeVar, dolVar, j9zVar, (byte) 7);
                wceVar.R0(objO2);
            }
            Function1 function3 = (Function1) objO2;
            boolean z4 = (i3 == 256 || wceVar.j(j9zVar)) ? true : z;
            Object objO3 = wceVar.o0();
            if (z4 || objO3 == pk5Var) {
                objO3 = new ylx(1, j9zVar, j9z.class, "onPlaybackEvent", "onPlaybackEvent(Lcom/alltrails/gallery/ui/tour/model/PlaybackEvent;)V", 0, (byte) 23);
                wceVar.R0(objO3);
            }
            Function1 function4 = (Function1) ((dfh) objO3);
            boolean z5 = (i3 == 256 || wceVar.j(j9zVar)) ? true : z;
            Object objO4 = wceVar.o0();
            if (z5 || objO4 == pk5Var) {
                objO4 = new zwz(0, j9zVar, j9z.class, "retry", "retry()V", 0, (byte) 16);
                wceVar.R0(objO4);
            }
            Function0 function5 = (Function0) ((dfh) objO4);
            boolean z6 = (i3 == 256 || wceVar.j(j9zVar)) ? true : z;
            Object objO5 = wceVar.o0();
            if (z6 || objO5 == pk5Var) {
                objO5 = new zwz(0, j9zVar, j9z.class, "onUnlockTourClick", "onUnlockTourClick()V", 0, (byte) 17);
                wceVar.R0(objO5);
            }
            Function0 function6 = (Function0) ((dfh) objO5);
            boolean z7 = (i3 == 256 || wceVar.j(j9zVar)) ? true : z;
            Object objO6 = wceVar.o0();
            if (z7 || objO6 == pk5Var) {
                objO6 = new zwz(0, j9zVar, j9z.class, "onTourPreviewEnded", "onTourPreviewEnded()V", 0, (byte) 18);
                wceVar.R0(objO6);
            }
            Function0 function7 = (Function0) ((dfh) objO6);
            boolean z8 = (i3 == 256 || wceVar.j(j9zVar)) ? true : z;
            Object objO7 = wceVar.o0();
            if (z8 || objO7 == pk5Var) {
                zwz zwzVar2 = new zwz(0, j9zVar, j9z.class, "onTourPhotoClick", "onTourPhotoClick()V", 0, (byte) 19);
                wceVar.R0(zwzVar2);
                objO7 = zwzVar2;
            }
            H(s9zVar, csoVarN, function0, function3, function4, function5, function6, function7, (Function0) ((dfh) objO7), function1, function2, wceVar, (i2 << 15) & 1879048192, (i2 >> 15) & 126);
            o7lVar2 = l7l.b;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ec4(kbeVar, dolVar, j9zVar, f, function1, function2, o7lVar2, i, (byte) 3);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void J(au00 au00Var, boolean z, Function0 function0, Function0 function1, Function0 function2, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        boolean z2;
        l7l l7lVar;
        fk3 fk3Var;
        ka3 ka3Var = jy9.g;
        ka3 ka3Var2 = jy9.f;
        au00Var.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1771987314);
        if ((i & 6) == 0) {
            i2 = (wceVar2.f(au00Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(function2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i3 = i2;
        if (wceVar2.t0(i3 & 1, (i3 & 74899) != 74898)) {
            WeakHashMap weakHashMap = p530.x;
            float fD = uq50.j(wsy.a(wceVar2).g, wceVar2).d();
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(ut3.J0(o7lVarE, 0.0f, fD, 0.0f, y29.C, 5), y29.G, 0.0f, 2);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar2, mokVarC, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            int[] iArr = zt00.a;
            int i4 = iArr[au00Var.ordinal()];
            l7l l7lVar2 = l7l.b;
            fk3 fk3Var2 = fk3.a;
            if (i4 == 1) {
                z2 = false;
                wceVar2.F0(1289013821);
                c((i3 >> 6) & 14, wceVar2, fk3Var2.a(l7lVar2, ka3Var2), function0);
                wceVar2.w(false);
            } else if (i4 == 2) {
                z2 = false;
                wceVar2.F0(1289019873);
                a(R.string.accessibility_trip_assistant_history_back_button_click_label, (i3 >> 9) & SyslogConstants.LOG_ALERT, wceVar2, fk3Var2.a(l7lVar2, ka3Var2), function2);
                wceVar2.w(false);
            } else {
                if (i4 != 3) {
                    throw yjx.p(wceVar2, 1289012572, false);
                }
                wceVar2.F0(1289028992);
                a(R.string.accessibility_trip_assistant_result_back_button_click_label, (i3 >> 9) & SyslogConstants.LOG_ALERT, wceVar2, fk3Var2.a(l7lVar2, ka3Var2), function2);
                z2 = false;
                wceVar2.w(false);
            }
            int i5 = iArr[au00Var.ordinal()];
            if (i5 == 1) {
                wceVar = wceVar2;
                l7lVar = l7lVar2;
                fk3Var = fk3Var2;
                wceVar.F0(1289038867);
                K(fk3Var.a(l7lVar, ka3Var), wceVar, z2 ? 1 : 0);
                wceVar.w(z2);
            } else if (i5 == 2) {
                wceVar2.F0(1305635863);
                vlf vlfVar = vlf.u;
                boolean z3 = z2 ? 1 : 0;
                l7lVar = l7lVar2;
                fk3Var = fk3Var2;
                vlfVar.y(new bpy(R.string.trip_assistant_history_title), fk3Var2.a(l7lVar2, ka3Var), null, null, riy.Size100, null, null, 0, 0, null, wceVar2, 24576, 0, 1004);
                wceVar = wceVar2;
                wceVar.w(z3);
                z2 = z3 ? 1 : 0;
            } else {
                if (i5 != 3) {
                    throw yjx.p(wceVar2, 1289037485, z2);
                }
                wceVar2.F0(1289054680);
                wceVar2.w(z2);
                wceVar = wceVar2;
                l7lVar = l7lVar2;
                fk3Var = fk3Var2;
            }
            if (au00Var.getShowsHistoryButton() && z) {
                wceVar.F0(1306125787);
                vlf vlfVar2 = vlf.j;
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                wce wceVar3 = wceVar;
                vlfVar2.x(hx8.m, uq50.d0(wceVar, R.string.accessibility_trip_assistant_history_button_content_description), uq50.d0(wceVar, R.string.accessibility_trip_assistant_history_button_click_label), fk3Var.a(l7lVar, jy9.h), false, a8g.SMALL, null, y7g.b, function1, wceVar3, ((i3 << 15) & 234881024) | 12779520, 80);
                wceVar = wceVar3;
                wceVar.w(z2);
            } else {
                wceVar.F0(1306707502);
                wceVar.w(z2);
            }
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq((Enum) au00Var, z, function0, function1, function2, o7lVar, i, (byte) 17);
        }
    }

    public static final void K(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-780369338);
        int i2 = i | (wceVar.h(o7lVar) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ja3 ja3Var = jy9.m;
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.h(gx8.H, null, null, m8g.Small, c09.d, wceVar, 3120, 4);
            vlf.u.y(new bpy(R.string.trip_assistant_header_title), null, null, null, riy.Size100, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            oz2 oz2Var = oz2.Beta;
            oz2Var.getClass();
            new owm((Object) oz2Var, (byte) 7).W(0, 1, wceVar, null);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, (byte) 12);
        }
    }

    public static final void L(String str, float f, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-747470509);
        int i2 = (wceVar.h(str) ? 32 : 16) | i;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            vlf vlfVar = vlf.u;
            apy apyVar = new apy(str);
            if (f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            vlfVar.I(apyVar, new uvh(f <= Float.MAX_VALUE ? f : Float.MAX_VALUE, true), null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1020);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d2y(str, f, i, (byte) 0);
        }
    }

    public static final void M(tfg tfgVar, tfg tfgVar2, r03 r03Var, g13 g13Var, float f, o7l o7lVar, float f2, rk5 rk5Var, int i) {
        int i2;
        r03 r03Var2;
        tfgVar.getClass();
        tfgVar2.getClass();
        r03Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2146170634);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(tfgVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.f(r03Var.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(g13Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.e(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.e(f2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            gh5 gh5VarK = szr.K(-326476873, wceVar, new jq3(f2, tfgVar2, g13Var, (byte) 11));
            int iN = ((j39) wceVar.n(lm5.h)).N(f);
            boolean zF = ((i2 & 14) == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256) | wceVar.f(iN);
            Object objO0 = wceVar.o0();
            if (zF || objO0 == qk5.a) {
                r03Var2 = r03Var;
                objO0 = new kb30(tfgVar, r03Var2, iN, tfgVar2);
                wceVar.R0(objO0);
            } else {
                r03Var2 = r03Var;
            }
            mok mokVar = (mok) objO0;
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVar, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            hza.i(6, gh5VarK, wceVar, true);
        } else {
            r03Var2 = r03Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bo3(tfgVar, tfgVar2, r03Var2, g13Var, f, o7lVar, f2, i);
        }
    }

    public static final void N(ArrayList arrayList, int i, Function1 function1, Function2 function2) {
        List listV0 = CollectionsKt.v0(CollectionsKt.B0(arrayList, new lsw((byte) 27)));
        int i2 = ((rnh) CollectionsKt.d0(listV0)).a;
        int i3 = 0;
        for (Object obj : listV0) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                iz4.p();
                throw null;
            }
            rnh rnhVar = (rnh) obj;
            int i5 = rnhVar.a;
            if (!((Boolean) function1.invoke(Integer.valueOf(i5))).booleanValue()) {
                Integer numValueOf = i5 > i2 ? Integer.valueOf(i) : null;
                int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                int size = listV0.size();
                for (int i6 = i4; i6 < size; i6++) {
                    rnh rnhVar2 = (rnh) listV0.get(i6);
                    if (rnhVar.e - iIntValue < rnhVar2.d) {
                        function2.invoke(Integer.valueOf(i5), Integer.valueOf(rnhVar2.a));
                    }
                }
            }
            i3 = i4;
        }
    }

    public static final String O(rkx rkxVar) {
        nnx nnxVar = rkxVar.b;
        hkx hkxVar = rkxVar.d;
        StringBuilder sb = new StringBuilder("Tier: " + nnxVar);
        sb.append('\n');
        String str = rkxVar.e;
        if (str == null) {
            str = "";
        }
        sb.append("Product ID: ".concat(str));
        sb.append('\n');
        sb.append("Platform: " + rkxVar.h);
        sb.append('\n');
        sb.append("Start Date: " + rkxVar.i);
        sb.append('\n');
        sb.append("Renewal/End Date: " + rkxVar.a);
        sb.append('\n');
        sb.append("Renewal Price: " + hkxVar.a + ServerSentEventKt.SPACE + hkxVar.b);
        sb.append('\n');
        sb.append("Last Paid Price: " + hkxVar.f + ServerSentEventKt.SPACE + hkxVar.b);
        return sb.toString();
    }

    public static final int P(int i, CharSequence charSequence) {
        int length = charSequence.length();
        while (i < length) {
            if (charSequence.charAt(i) == '\n') {
                return i;
            }
            i++;
        }
        return charSequence.length();
    }

    public static final int Q(int i, CharSequence charSequence) {
        while (i > 0) {
            if (charSequence.charAt(i - 1) == '\n') {
                return i;
            }
            i--;
        }
        return 0;
    }

    public static zfz R(Bundle bundle) {
        return new zfz(bundle != null ? bundle.getLong("KEY_TRAIL_ID", 0L) : 0L, bundle != null ? bundle.getLong("KEY_REVIEW_LOCAL_ID", 0L) : 0L, bundle != null ? bundle.getLong("KEY_REVIEW_REMOTE_ID", 0L) : 0L, bundle != null ? bundle.getString("KEY_REVIEW_SOURCE_NAME") : null);
    }

    public static hw6 S(ol20 ol20Var) {
        return ol20Var instanceof ijf ? ((ijf) ol20Var).getDefaultViewModelCreationExtras() : fw6.b;
    }

    public static il20 T(ol20 ol20Var) {
        return ol20Var instanceof ijf ? ((ijf) ol20Var).getDefaultViewModelProviderFactory() : qs8.a;
    }

    public static Location U() {
        return daj.n;
    }

    public static final l0u V(t60 t60Var) {
        l0u l0uVar;
        t60Var.getClass();
        Iterator it = t60Var.m.iterator();
        do {
            l0uVar = null;
            if (!it.hasNext()) {
                break;
            }
            b80 b80Var = (b80) it.next();
            if (b80Var instanceof l0u) {
                l0uVar = (l0u) b80Var;
            }
        } while (l0uVar == null);
        return l0uVar;
    }

    public static PrecomputedText.Params W(AppCompatTextView appCompatTextView) {
        return appCompatTextView.getTextMetricsParams();
    }

    public static final void X(String str) {
        str.getClass();
        throw new IllegalArgumentException(d6e.B("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (Z(r6, r7, r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
    
        if (defpackage.ln1.K0(r2, r8, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.vo6 Y(defpackage.zhq r6, defpackage.clo r7, defpackage.yk6 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.qiq
            if (r0 == 0) goto L13
            r0 = r8
            qiq r0 = (defpackage.qiq) r0
            int r1 = r0.i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.i = r1
            goto L18
        L13:
            qiq r0 = new qiq
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.i
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 == r3) goto L2d
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r5
        L2d:
            defpackage.hzg.W(r8)
            goto L76
        L31:
            defpackage.hzg.W(r8)
            goto L50
        L35:
            defpackage.hzg.W(r8)
            android.os.Looper r8 = android.os.Looper.myLooper()
            r2 = r6
            m2b r2 = (defpackage.m2b) r2
            android.os.Looper r2 = r2.t
            boolean r8 = kotlin.jvm.internal.Intrinsics.f(r8, r2)
            if (r8 == 0) goto L54
            r0.i = r4
            vo6 r6 = Z(r6, r7, r0)
            if (r6 != r1) goto L50
            goto L75
        L50:
            defpackage.lr6.f()
            return r5
        L54:
            r8 = r6
            m2b r8 = (defpackage.m2b) r8
            android.os.Looper r8 = r8.t
            android.os.Handler r8 = android.os.Handler.createAsync(r8)
            r8.getClass()
            int r2 = defpackage.aif.a
            zhf r2 = new zhf
            r4 = 0
            r2.<init>(r8, r5, r4)
            riq r8 = new riq
            r8.<init>(r6, r7, r5, r4)
            r0.i = r3
            java.lang.Object r6 = defpackage.ln1.K0(r2, r8, r0)
            if (r6 != r1) goto L76
        L75:
            return r1
        L76:
            defpackage.lr6.f()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.baj.Y(zhq, clo, yk6):vo6");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0091  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final vo6 Z(zhq zhqVar, Function2 function2, yk6 yk6Var) throws Throwable {
        siq siqVar;
        els elsVarC;
        Object obj;
        if (yk6Var instanceof siq) {
            siqVar = (siq) yk6Var;
            int i = siqVar.l;
            if ((i & Level.ALL_INT) != 0) {
                siqVar.l = i - Level.ALL_INT;
            } else {
                siqVar = new siq(yk6Var);
            }
        } else {
            siqVar = new siq(yk6Var);
        }
        Object obj2 = siqVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = siqVar.l;
        byte b = 1;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            els elsVar = siqVar.j;
            zhq zhqVar2 = siqVar.h;
            try {
                hzg.W(obj2);
                throw new KotlinNothingValueException();
            } catch (Throwable th) {
                elsVarC = elsVar;
                zhqVar = zhqVar2;
                th = th;
                obj = elsVarC.b;
                if (obj == null) {
                    Intrinsics.l("listener");
                    throw null;
                }
                ((m2b) zhqVar).D((uiq) obj);
                throw th;
            }
        }
        elsVarC = d6e.c(obj2);
        try {
            siqVar.h = zhqVar;
            siqVar.i = function2;
            siqVar.j = elsVarC;
            siqVar.l = 1;
            d74 d74Var = new d74(1, ozg.b(siqVar));
            d74Var.q();
            elsVarC.b = new uiq(function2, d74Var);
            d74Var.i(new gbg(elsVarC, b));
            Object obj3 = elsVarC.b;
            if (obj3 == null) {
                Intrinsics.l("listener");
                throw null;
            }
            m2b m2bVar = (m2b) zhqVar;
            m2bVar.m.a((uiq) obj3);
            try {
                if (d74Var.o() == vo6Var) {
                    return vo6Var;
                }
                throw new KotlinNothingValueException();
            } catch (Throwable th2) {
                th = th2;
                zhqVar = m2bVar;
                obj = elsVarC.b;
                if (obj == null) {
                    Intrinsics.l("listener");
                    throw null;
                }
                ((m2b) zhqVar).D((uiq) obj);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static final void a(int i, int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(260155023);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.f(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar.x(bx8.v, uq50.d0(wceVar, R.string.accessibility_trip_assistant_history_back_button_content_description), uq50.d0(wceVar, i), o7lVar, false, a8g.SMALL, null, y7g.b, function0, wceVar, ((i3 << 3) & 7168) | 12779520 | ((i3 << 21) & 234881024), 80);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ct9(i, function0, o7lVar, i2, (byte) 1);
        }
    }

    public static vie a0(double d, double d2) {
        double d3 = d * 2.0d * 3.141592653589793d;
        double dSin = ((Math.sin(7.0d * d3) * 0.1d) + (Math.sin(3.0d * d3) * 0.25d) + 1.0d) * 0.0288d;
        vie vieVar = ykm.i;
        return new vie((Math.sin(d3) * dSin) + vieVar.b + d2, ((Math.cos(d3) * dSin) / Math.cos((vieVar.b * 3.141592653589793d) / 180.0d)) + vieVar.c + d2, Double.valueOf((Math.sin(2.0d * d3) * 250.0d) + 300.0d));
    }

    public static final void b(int i, gh5 gh5Var, rk5 rk5Var, o7l o7lVar) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1428466456);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7lVar = l7l.b;
            o7l o7lVarI = hzg.i(phw.d(o7lVar, 1.0f), pwt.b(y29.G));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI);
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
            nw4.e(phw.d(o7lVar, 1.0f), false, 0.0f, 0L, 0L, wceVar, 6, 30);
            gh5Var.invoke(fk3.a, wceVar, 54);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new az0(o7lVar, gh5Var, i, (byte) 6);
        }
    }

    public static void b0(z13 z13Var, d810 d810Var, Function1 function1, String str) {
        d810Var.getClass();
        int i = 0;
        int i2 = 1;
        Class<d810> cls = d810.class;
        yg8.s(z13Var, d810Var.a, function1, str, new nu00(i2, d810Var, cls, "handlePrimaryButtonClick", "handlePrimaryButtonClick(Lcom/alltrails/ui/alerts/domain/UiAlert$Parameters;)V", i, (byte) 9), new nu00(i2, d810Var, cls, "handleDialogClick", "handleDialogClick(Lcom/alltrails/ui/alerts/domain/UiAlert$Parameters;)V", i, (byte) 10));
    }

    public static final void c(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(99934113);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar.x(bx8.D, uq50.d0(wceVar, R.string.accessibility_trip_assistant_close_button_content_description), uq50.d0(wceVar, R.string.accessibility_trip_assistant_close_button_click_label), o7lVar, false, a8g.SMALL, null, y7g.b, function0, wceVar, ((i2 << 6) & 7168) | 12779520 | ((i2 << 24) & 234881024), 80);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar, i, (byte) 27);
        }
    }

    public static void c0(TextView textView, int i) {
        textView.setFirstBaselineToTopHeight(i);
    }

    public static final void d(o2y o2yVar, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1236897391);
        int i2 = (wceVar.h(o2yVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            chg.y.C(new apy("Sync Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(-218221298, wceVar, new x9w(o2yVar, function1, (byte) 7)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new c2y(o2yVar, function1, i);
        }
    }

    public static void d0(PopupWindow popupWindow) {
        popupWindow.setWindowLayoutType(2);
    }

    public static final void e(String str, boolean z, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2115181540);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            vlf.u.I(new apy("Current User Subscription"), null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            float f = y29.A;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, f));
            vlf vlfVar = vlf.v;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            apy apyVar = new apy("Current user subscription will load here");
            tiy tiyVar = tiy.Size200;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new exq((byte) 28);
                wceVar.R0(objO0);
            }
            vlfVar.L(o7lVarE, null, str, apyVar, null, null, 0, tiyVar, false, (Function1) objO0, null, null, wceVar, ((i2 << 6) & 896) | 100663302, 6, 6890);
            e78.d(wceVar, phw.g(l7lVar, y29.C));
            jy9.r.E(new apy("Refresh Current User Subscription"), null, function0, phw.e(l7lVar, 1.0f), null, false, z, null, null, 0, 0, wceVar, (i2 & 896) | 3120 | ((i2 << 15) & 3670016), 4016);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nu(str, z, function0, i, (byte) 1);
        }
    }

    public static /* synthetic */ void e0(sfy sfyVar, Long l, int i) {
        if ((i & 1) != 0) {
            l = null;
        }
        sfyVar.b(null, l);
    }

    public static final void f(g1g g1gVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(530049930);
        int i2 = i | (wceVar.h(g1gVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            if (g1gVar != null) {
                if (g1gVar instanceof e1g) {
                    wceVar.F0(-1723118547);
                    dl5.m(function0, o7lVar, null, null, null, null, 0L, null, wceVar, (i2 >> 3) & 126, 252);
                    wceVar.w(false);
                } else if (g1gVar instanceof f1g) {
                    wceVar.F0(-1723113425);
                    dl5.t(function0, o7lVar, null, null, null, null, 0L, null, wceVar, (i2 >> 3) & 126, 252);
                    wceVar.w(false);
                }
            }
            throw yjx.p(wceVar, -1723120673, false);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) g1gVar, (Object) function0, (Object) o7lVar, i, (byte) 17);
        }
    }

    public static final String f0(String str) {
        str.getClass();
        return "emb.properties." + str;
    }

    public static final void g(String str, float f, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1551576123);
        if (wceVar.t0(i & 1, (i & 147) != 146)) {
            vlf vlfVar = vlf.u;
            apy apyVar = new apy(str);
            if (f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            vlfVar.J(apyVar, new uvh(f <= Float.MAX_VALUE ? f : Float.MAX_VALUE, true), null, null, null, 0, 0, null, null, null, wceVar, 0, 1020);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d2y(str, f, i, (byte) 1);
        }
    }

    public static void g0() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    public static final void h(o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2102518534);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7lVar2 = o7lVar;
            o7l o7lVarD = phw.d(ut3.J0(o7lVar2, yg8.w(wceVar, R.dimen.space_300), 0.0f, 0.0f, 0.0f, 14), 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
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
            D(wceVar, 0);
            wceVar.w(true);
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar2, i, (byte) 11);
        }
    }

    public static boolean h0(ds30 ds30Var) {
        rd50 rd50Var = new rd50(8);
        int i = tsg.b(ds30Var, rd50Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        ds30Var.F(rd50Var.a, 0, 4);
        rd50Var.j(0);
        int iO = rd50Var.o();
        if (iO == 1463899717) {
            return true;
        }
        uwm.Q("WavHeaderReader", "Unsupported form type: " + iO);
        return false;
    }

    public static final void i(j1g j1gVar, String str, Function1 function1, Function0 function0, Function0 function2, rk5 rk5Var, int i) {
        j1g j1gVar2;
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1711449642);
        if ((i & 6) == 0) {
            j1gVar2 = j1gVar;
            i2 = (wceVar2.h(j1gVar2) ? 4 : 2) | i;
        } else {
            j1gVar2 = j1gVar;
            i2 = i;
        }
        byte b = 16;
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(function2) ? 16384 : 8192;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            yy4 yy4VarY = p510.Y(e1iVarA, wceVar2);
            mx8 mx8Var = zfx.a;
            wceVar = wceVar2;
            rtu.a(p45.X(o41.T(phw.d(l7l.b, 1.0f)), yy4VarY.f, null), null, szr.K(-1637007845, wceVar2, new p0o(str, yy4VarY, function2, b)), null, null, null, 0, false, null, 0.0f, 0L, 0L, 0L, py8.d.d(wceVar2), 0L, szr.K(-996022380, wceVar2, new kzh((Object) j1gVar2, (Object) function0, (Object) e1iVarA, (Object) function1, (byte) 23)), wceVar, 384, 98298);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y4i(j1gVar, str, function1, function0, function2, i);
        }
    }

    public static tsg i0(int i, ds30 ds30Var, rd50 rd50Var) throws zzaz {
        tsg tsgVarB = tsg.b(ds30Var, rd50Var);
        while (true) {
            int i2 = tsgVarB.a;
            if (i2 == i) {
                return tsgVarB;
            }
            n830.i(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
            long j = tsgVarB.b;
            long j2 = 8 + j;
            if ((1 & j) != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                throw zzaz.b("Chunk is too large (~2GB+) to skip; id: " + i2);
            }
            ds30Var.z((int) j2);
            tsgVarB = tsg.b(ds30Var, rd50Var);
        }
    }

    public static final void j(o7l o7lVar, long j, int i, long j2, rk5 rk5Var, int i2) {
        int i3;
        long jC;
        long j3;
        int i4;
        o7lVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(268920985);
        if ((i2 & 14) == 0) {
            i3 = i2 | (wceVar.h(o7lVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (((i3 | 3504) & 5851) == 1170 && wceVar.W()) {
            wceVar.w0();
            jC = j;
            i4 = i;
            j3 = j2;
        } else {
            jC = uq50.c(4292006617L);
            long j4 = vz4.g;
            o7l o7lVarN = yg8.n(o7lVar, jC, bb20.k);
            vz4 vz4Var = new vz4(j4);
            wceVar.G0(511388516);
            boolean zH = wceVar.h(vz4Var) | wceVar.h(5);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new n9k(j4);
                wceVar.R0(objO0);
            }
            wceVar.w(false);
            o41.a(0, wceVar, o7lVarN, (Function1) objO0);
            j3 = j4;
            i4 = 5;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new o9k(o7lVar, jC, i4, j3, i2);
    }

    public static final void k(String str, tfg tfgVar, gh5 gh5Var, gh5 gh5Var2, rk5 rk5Var, int i) {
        str.getClass();
        tfgVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(704535767);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.h(tfgVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            Object[] objArr = {str};
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new guk((byte) 11);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO0, wceVar, 48);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = pqw.b(new xfi((Object) tfgVar, (Object) uhlVar, (byte) 25));
                wceVar.R0(objO1);
            }
            if (((Boolean) ((w5x) objO1).getValue()).booleanValue()) {
                wceVar.F0(-679693523);
                gh5Var2.invoke(wceVar, 6);
                wceVar.w(false);
            } else {
                wceVar.F0(-679647085);
                Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
                boolean zJ = wceVar.j(context) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.h(uhlVar);
                Object objO2 = wceVar.o0();
                if (zJ || objO2 == pk5Var) {
                    n4l n4lVar = new n4l(tfgVar, context, uhlVar, null, (byte) 1);
                    wceVar.R0(n4lVar);
                    objO2 = n4lVar;
                }
                isg.k(wceVar, str, (Function2) objO2);
                gh5Var.invoke(wceVar, 6);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) str, (Object) tfgVar, (Object) gh5Var, (Object) gh5Var2, i, (byte) 19);
        }
    }

    public static final void l(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1328480487);
        if (wceVar.t0(i & 1, i != 0)) {
            zfx.b.getClass();
            float f = y29.J;
            l7l l7lVar = l7l.b;
            o7l o7lVarO = phw.o(l7lVar, 170.0f, f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarO);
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
            o7l o7lVarN = phw.n(a930.P(l7lVar, -8.0f), f);
            py8 py8Var = py8.d;
            long jD = py8Var.d(wceVar);
            float f2 = y29.l;
            o7l o7lVarI = hzg.i(isg.X(uq50.m(o7lVarN, 1.0f, jD, pwt.b(f2)), 8.0f, pwt.b(f2), false, 28), pwt.b(f2));
            ka3 ka3Var = new ka3(-1.0f, -1.0f);
            fk3 fk3Var = fk3.a;
            o7l o7lVarA = fk3Var.a(o7lVarI, ka3Var);
            b2p b2pVarO0 = cn3.o0(R.drawable.plant_example_1, wceVar, 0);
            yh6 yh6Var = ofj.g;
            oo3.h(b2pVarO0, null, o7lVarA, null, yh6Var, 0.0f, null, wceVar, 24632, SyslogConstants.LOG_AUDIT);
            oo3.h(cn3.o0(R.drawable.plant_example_2, wceVar, 0), null, fk3Var.a(hzg.i(isg.X(uq50.m(phw.n(l7lVar, f), 1.0f, py8Var.d(wceVar), pwt.b(f2)), 8.0f, pwt.b(f2), false, 28), pwt.b(f2)), new ka3(0.0f, -1.0f)), null, yh6Var, 0.0f, null, wceVar, 24632, SyslogConstants.LOG_AUDIT);
            oo3.h(cn3.o0(R.drawable.plant_example_3, wceVar, 0), null, fk3Var.a(hzg.i(isg.X(uq50.m(phw.n(a930.P(l7lVar, 8.0f), f), 1.0f, py8Var.d(wceVar), pwt.b(f2)), 8.0f, pwt.b(f2), false, 28), pwt.b(f2)), new ka3(1.0f, -1.0f)), null, yh6Var, 0.0f, null, wceVar, 24632, SyslogConstants.LOG_AUDIT);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsj(i, (byte) 26);
        }
    }

    public static final void m(List list, zko zkoVar, rk5 rk5Var, int i) {
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1042540578);
        int i2 = (wceVar.h(list) ? 4 : 2) | i | (wceVar.h(zkoVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                w1t w1tVar = (w1t) it.next();
                wceVar.A0(1532781251, w1tVar.a);
                E(w1tVar, zkoVar, wceVar, i2 & SyslogConstants.LOG_ALERT);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(list, zkoVar, i, (byte) 28);
        }
    }

    public static final void n(n1g n1gVar, String str, sxn sxnVar, f5p f5pVar, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-812665696);
        int i2 = i | (wceVar2.j(n1gVar) ? 4 : 2) | (wceVar2.h(str) ? 32 : 16) | (wceVar2.j(sxnVar) ? 256 : 128) | (wceVar2.j(f5pVar) ? 2048 : 1024);
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            j1g j1gVar = (j1g) ut3.d0(n1gVar.c.d, wceVar2, 0).getValue();
            boolean z = (i2 & 14) == 4 || wceVar2.j(n1gVar);
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new f5p(0, n1gVar, n1g.class, "retry", "retry()V", 0, (byte) 10);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            i(j1gVar, str, sxnVar, (Function0) ((dfh) objO0), f5pVar, wceVar, (i2 & 1008) | ((i2 << 3) & 57344));
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p((Object) n1gVar, (Object) str, (Object) sxnVar, (Object) f5pVar, i, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:105:0x034e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0382  */
    /* JADX WARN: Code duplicated, block: B:108:0x0388  */
    /* JADX WARN: Code duplicated, block: B:110:0x038e  */
    /* JADX WARN: Code duplicated, block: B:111:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:113:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:115:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:117:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:119:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:122:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:125:0x0443  */
    /* JADX WARN: Code duplicated, block: B:127:0x044b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0479  */
    /* JADX WARN: Code duplicated, block: B:131:0x047b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0484  */
    /* JADX WARN: Code duplicated, block: B:138:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:140:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:141:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:145:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:148:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:90:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:91:0x02af  */
    /* JADX WARN: Code duplicated, block: B:94:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:97:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:98:0x02f6  */
    /* JADX WARN: Instruction removed from duplicated block: B:105:0x034e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:110:0x038e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:113:0x03ac, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r11v17, types: [wce] */
    /* JADX WARN: Type inference failed for: r11v19, types: [wce] */
    /* JADX WARN: Type inference failed for: r11v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v5, types: [wce] */
    /* JADX WARN: Type inference failed for: r11v7, types: [wce] */
    /* JADX WARN: Type inference failed for: r11v8, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r16v1, types: [rk5] */
    /* JADX WARN: Type inference failed for: r16v2, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v7, types: [vlf] */
    /* JADX WARN: Type inference failed for: r7v28, types: [vlf] */
    /* JADX WARN: Type inference failed for: r7v34, types: [jy9] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void o(y05 y05Var, lrr lrrVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        ?? r11;
        uhl uhlVar;
        ia3 ia3Var;
        y20 y20Var;
        qa0 qa0Var;
        wa1 wa1Var;
        l7l l7lVar;
        ?? r3;
        ?? r12;
        ?? r6;
        ?? r13;
        String str;
        pk5 pk5Var;
        ?? r16;
        pk5 pk5Var2;
        y20 y20Var2;
        l7l l7lVar2;
        Object objO0;
        uhl uhlVar2;
        Object objO1;
        byte b;
        boolean z;
        Object objO2;
        uhl uhlVar3;
        y20 y20Var3;
        String string;
        Object objO3;
        y20 y20Var4;
        ?? r7;
        boolean z2;
        Object objO4;
        ?? r14;
        ?? r15;
        boolean z3;
        Object objO5;
        StringBuilder sb;
        String strConcat;
        vlf vlfVar = vlf.t;
        vlf vlfVar2 = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-146281591);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(y05Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(lrrVar) : wceVar.j(lrrVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Object objO6 = wceVar.o0();
            pk5 pk5Var3 = qk5.a;
            if (objO6 == pk5Var3) {
                objO6 = b.d("", vlfVar);
                wceVar.R0(objO6);
            }
            uhl uhlVar4 = (uhl) objO6;
            Object objO7 = wceVar.o0();
            if (objO7 == pk5Var3) {
                objO7 = b.d("", vlfVar);
                wceVar.R0(objO7);
            }
            uhl uhlVar5 = (uhl) objO7;
            l7l l7lVar3 = l7l.b;
            o7l o7lVarV = szr.V(y05Var.b(1.0f, l7lVar3, true), szr.L(wceVar), 14);
            g42 g42Var = al6.d;
            ia3 ia3Var2 = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var2, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarV);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var2 = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var2);
            wa1 wa1Var3 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var4 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var4);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            wa1 wa1Var5 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var5);
            String str2 = lrrVar.f;
            y20 y20Var5 = lrrVar.c;
            if (str2 == null) {
                wceVar.F0(749372303);
                wceVar.w(false);
                r3 = 0;
                uhlVar = uhlVar4;
                y20Var = y20Var5;
                ia3Var = ia3Var2;
                qa0Var = qa0Var2;
                wa1Var = wa1Var4;
                l7lVar = l7lVar3;
                r6 = vlfVar2;
                r12 = wceVar;
            } else {
                wceVar.F0(749372304);
                e78.d(wceVar, phw.g(l7lVar3, y29.E));
                apy apyVar = new apy(str2);
                tiy tiyVar = tiy.Size200;
                mx8 mx8Var = zfx.a;
                vlf vlfVar3 = vlfVar2;
                uhlVar = uhlVar4;
                ia3Var = ia3Var2;
                y20Var = y20Var5;
                qa0Var = qa0Var2;
                wa1Var = wa1Var4;
                l7lVar = l7lVar3;
                r3 = 0;
                vlfVar3.C(apyVar, tiyVar, null, null, null, d29.d, 0, 0, null, wceVar, 48, 0, 988);
                wce wceVar2 = wceVar;
                Unit unit = Unit.a;
                wceVar2.w(false);
                r6 = vlfVar3;
                r12 = wceVar2;
            }
            String str3 = lrrVar.g;
            if (str3 == null) {
                r12.F0(749720030);
                r12.w(r3);
                r13 = r12;
            } else {
                apy apyVarD = jg3.d(r12, 749720031, str3);
                tiy tiyVar2 = tiy.Size200;
                mx8 mx8Var2 = zfx.a;
                ?? r17 = r12;
                r6.C(apyVarD, tiyVar2, null, null, null, q29.d, 0, 0, null, r17, 48, 0, 988);
                ?? r18 = r17;
                Unit unit2 = Unit.a;
                r18.w(r3);
                r13 = r18;
            }
            j920 j920Var = lrrVar.a;
            if (j920Var != null) {
                if (j920Var instanceof z820) {
                    StringBuilder sb2 = new StringBuilder("Status: Active\n");
                    z820 z820Var = (z820) j920Var;
                    sb2.append(O(z820Var.a));
                    sb2.append('\n');
                    rkx rkxVar = z820Var.b;
                    if (rkxVar != null) {
                        sb2.append("\nPending Subscription:\n");
                        sb2.append(O(rkxVar));
                    }
                    strConcat = sb2.toString();
                } else if (j920Var.equals(e920.INSTANCE)) {
                    strConcat = "Status: Free User";
                } else if (j920Var.equals(f920.INSTANCE)) {
                    strConcat = "Status: Non-renewable";
                } else if (j920Var instanceof i920) {
                    strConcat = "Status: On Hold";
                } else {
                    if (!(j920Var instanceof d920)) {
                        k530.a();
                        return;
                    }
                    strConcat = "Status: Expired\n".concat("Current Subscription:\n".concat(O(((d920) j920Var).a)));
                }
                str = strConcat;
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            boolean z4 = lrrVar.b;
            int i3 = i2 & 896;
            ?? r19 = i3 == 256 ? 1 : r3;
            Object objO8 = r13.o0();
            if (r19 == 0) {
                pk5Var = pk5Var3;
                if (objO8 == pk5Var) {
                }
                e(str, z4, (Function0) objO8, r13, r3);
                float f = y29.G;
                e78.d(r13, phw.g(l7lVar, f));
                r16 = r13;
                pk5Var2 = pk5Var;
                y20Var2 = y20Var;
                l7lVar2 = l7lVar;
                r6.y(new apy("Go to Google Play Console for specific info.\nThere is no validation or verification, proceed at your own peril"), null, null, null, riy.Size200, null, null, 0, 0, null, r16, 24576, 0, 1006);
                float f2 = y29.E;
                e78.d(r16, phw.g(l7lVar2, f2));
                String str4 = (String) uhlVar.getValue();
                objO0 = r16.o0();
                if (objO0 == pk5Var2) {
                    uhlVar2 = uhlVar;
                    objO0 = new hip(uhlVar2, (byte) 7);
                    r16.R0(objO0);
                } else {
                    uhlVar2 = uhlVar;
                }
                q("Product ID", "com.alltrails.peak.int", str4, (Function1) objO0, r16, 3126);
                e78.d(r16, phw.g(l7lVar2, f2));
                String str5 = (String) uhlVar5.getValue();
                objO1 = r16.o0();
                b = 8;
                if (objO1 == pk5Var2) {
                    objO1 = new hip(uhlVar5, b);
                    r16.R0(objO1);
                }
                q("Offer ID (empty for base plan)", "e.g. introprice30", str5, (Function1) objO1, r16, 3126);
                e78.d(r16, phw.g(l7lVar2, f2));
                irr irrVar = lrrVar.h;
                if (i3 == 256) {
                    z = true;
                } else {
                    z = false;
                }
                objO2 = r16.o0();
                if (z || objO2 == pk5Var2) {
                    objO2 = new dep(function1, b);
                    r16.R0(objO2);
                }
                r(irrVar, (Function1) objO2, r16, 0);
                e78.d(r16, phw.g(l7lVar2, f));
                uhlVar3 = uhlVar2;
                r6.I(new apy("Loaded Offer"), null, null, null, uiy.Size200, 0, 0, null, null, null, r16, 24576, 0, 1006);
                ?? r8 = vlf.v;
                o7l o7lVarE = phw.e(l7lVar2, 1.0f);
                if (y20Var2 != null) {
                    sb = new StringBuilder(rr4.l("Product ID: ", y20Var2.a()));
                    sb.append('\n');
                    sb.append("Base Plan: " + y20Var2.b().a);
                    sb.append('\n');
                    y20Var3 = y20Var2;
                    if (y20Var3 instanceof u20) {
                        sb.append("Offer Type: Standard");
                    } else if (y20Var3 instanceof e20) {
                        sb.append("Offer Type: Discount\n");
                        sb.append("Offer ID: " + ((e20) y20Var3).d);
                    } else {
                        if (y20Var3 instanceof x20) {
                            k530.a();
                            return;
                        }
                        sb.append("Offer Type: Trial\n");
                        sb.append("Offer ID: " + ((x20) y20Var3).d);
                    }
                    string = sb.toString();
                } else {
                    y20Var3 = y20Var2;
                    string = null;
                }
                if (string == null) {
                    string = r10;
                }
                apy apyVar2 = new apy("Offer will load here");
                tiy tiyVar3 = tiy.Size200;
                objO3 = r16.o0();
                if (objO3 == pk5Var2) {
                    objO3 = new exq((byte) 29);
                    r16.R0(objO3);
                }
                y20Var4 = y20Var3;
                r8.L(o7lVarE, null, string, apyVar2, null, null, 0, tiyVar3, false, (Function1) objO3, null, null, r16, 100663302, 6, 6890);
                r16.w(true);
                o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar2, 1.0f), 0.0f, f2, 0.0f, 0.0f, 13);
                x05 x05VarA2 = v05.a(g42Var, ia3Var, r16, 0);
                int iHashCode2 = Long.hashCode(r16.T);
                q2q q2qVarP2 = r16.p();
                o7l o7lVarF2 = e78.F(r16, o7lVarJ0);
                r16.J0();
                if (r16.S) {
                    r16.o(vuhVar);
                } else {
                    r16.U0();
                }
                h7z.f(r16, x05VarA2, wa1Var2);
                h7z.f(r16, q2qVarP2, wa1Var3);
                u.A(iHashCode2, r16, wa1Var, r16, qa0Var);
                h7z.f(r16, o7lVarF2, wa1Var5);
                r7 = jy9.r;
                o7l o7lVarE2 = phw.e(l7lVar2, 1.0f);
                apy apyVar3 = new apy("Load Offer");
                boolean z5 = lrrVar.d;
                if (i3 == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO4 = r16.o0();
                if (z2 || objO4 == pk5Var2) {
                    objO4 = new s3a(function1, uhlVar3, uhlVar5, (byte) 2);
                    r16.R0(objO4);
                }
                r7.E(apyVar3, null, (Function0) objO4, o7lVarE2, null, false, z5, null, null, 0, 0, r16, 3120, 4016);
                r14 = r16;
                if (y20Var4 != null) {
                    r14.F0(177130878);
                    o7l o7lVarE3 = jwo.e(l7lVar2, y29.C, r14, l7lVar2, 1.0f);
                    apy apyVar4 = new apy("Perform Purchase");
                    if (i3 == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objO5 = r14.o0();
                    if (z3 || objO5 == pk5Var2) {
                        objO5 = new jrr(function1, (byte) 1);
                        r14.R0(objO5);
                    }
                    r7.E(apyVar4, null, (Function0) objO5, o7lVarE3, null, false, false, null, null, 0, 0, r14, 3120, 4080);
                    ?? r110 = r14;
                    r110.w(false);
                    r15 = r110;
                } else {
                    r14.F0(177476838);
                    r14.w(false);
                    r15 = r14;
                }
                r15.w(true);
                r11 = r15;
            } else {
                pk5Var = r20;
            }
            objO8 = new jrr(function1, r3);
            r13.R0(objO8);
            e(str, z4, (Function0) objO8, r13, r3);
            float f3 = y29.G;
            e78.d(r13, phw.g(l7lVar, f3));
            r16 = r13;
            pk5Var2 = pk5Var;
            y20Var2 = y20Var;
            l7lVar2 = l7lVar;
            r6.y(new apy("Go to Google Play Console for specific info.\nThere is no validation or verification, proceed at your own peril"), null, null, null, riy.Size200, null, null, 0, 0, null, r16, 24576, 0, 1006);
            float f4 = y29.E;
            e78.d(r16, phw.g(l7lVar2, f4));
            String str6 = (String) uhlVar.getValue();
            objO0 = r16.o0();
            if (objO0 == pk5Var2) {
                uhlVar2 = uhlVar;
                objO0 = new hip(uhlVar2, (byte) 7);
                r16.R0(objO0);
            } else {
                uhlVar2 = uhlVar;
            }
            q("Product ID", "com.alltrails.peak.int", str6, (Function1) objO0, r16, 3126);
            e78.d(r16, phw.g(l7lVar2, f4));
            String str7 = (String) uhlVar5.getValue();
            objO1 = r16.o0();
            b = 8;
            if (objO1 == pk5Var2) {
                objO1 = new hip(uhlVar5, b);
                r16.R0(objO1);
            }
            q("Offer ID (empty for base plan)", "e.g. introprice30", str7, (Function1) objO1, r16, 3126);
            e78.d(r16, phw.g(l7lVar2, f4));
            irr irrVar2 = lrrVar.h;
            if (i3 == 256) {
                z = true;
            } else {
                z = false;
            }
            objO2 = r16.o0();
            if (z) {
                objO2 = new dep(function1, b);
                r16.R0(objO2);
            } else {
                objO2 = new dep(function1, b);
                r16.R0(objO2);
            }
            r(irrVar2, (Function1) objO2, r16, 0);
            e78.d(r16, phw.g(l7lVar2, f3));
            uhlVar3 = uhlVar2;
            r6.I(new apy("Loaded Offer"), null, null, null, uiy.Size200, 0, 0, null, null, null, r16, 24576, 0, 1006);
            ?? r9 = vlf.v;
            o7l o7lVarE4 = phw.e(l7lVar2, 1.0f);
            if (y20Var2 != null) {
                sb = new StringBuilder(rr4.l("Product ID: ", y20Var2.a()));
                sb.append('\n');
                sb.append("Base Plan: " + y20Var2.b().a);
                sb.append('\n');
                y20Var3 = y20Var2;
                if (y20Var3 instanceof u20) {
                    sb.append("Offer Type: Standard");
                } else if (y20Var3 instanceof e20) {
                    sb.append("Offer Type: Discount\n");
                    sb.append("Offer ID: " + ((e20) y20Var3).d);
                } else {
                    if (y20Var3 instanceof x20) {
                        k530.a();
                        return;
                    }
                    sb.append("Offer Type: Trial\n");
                    sb.append("Offer ID: " + ((x20) y20Var3).d);
                }
                string = sb.toString();
            } else {
                y20Var3 = y20Var2;
                string = null;
            }
            if (string == null) {
                string = r10;
            }
            apy apyVar5 = new apy("Offer will load here");
            tiy tiyVar4 = tiy.Size200;
            objO3 = r16.o0();
            if (objO3 == pk5Var2) {
                objO3 = new exq((byte) 29);
                r16.R0(objO3);
            }
            y20Var4 = y20Var3;
            r9.L(o7lVarE4, null, string, apyVar5, null, null, 0, tiyVar4, false, (Function1) objO3, null, null, r16, 100663302, 6, 6890);
            r16.w(true);
            o7l o7lVarJ1 = ut3.J0(phw.e(l7lVar2, 1.0f), 0.0f, f4, 0.0f, 0.0f, 13);
            x05 x05VarA3 = v05.a(g42Var, ia3Var, r16, 0);
            int iHashCode3 = Long.hashCode(r16.T);
            q2q q2qVarP3 = r16.p();
            o7l o7lVarF3 = e78.F(r16, o7lVarJ1);
            r16.J0();
            if (r16.S) {
                r16.o(vuhVar);
            } else {
                r16.U0();
            }
            h7z.f(r16, x05VarA3, wa1Var2);
            h7z.f(r16, q2qVarP3, wa1Var3);
            u.A(iHashCode3, r16, wa1Var, r16, qa0Var);
            h7z.f(r16, o7lVarF3, wa1Var5);
            r7 = jy9.r;
            o7l o7lVarE5 = phw.e(l7lVar2, 1.0f);
            apy apyVar6 = new apy("Load Offer");
            boolean z6 = lrrVar.d;
            if (i3 == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO4 = r16.o0();
            if (z2) {
                objO4 = new s3a(function1, uhlVar3, uhlVar5, (byte) 2);
                r16.R0(objO4);
            } else {
                objO4 = new s3a(function1, uhlVar3, uhlVar5, (byte) 2);
                r16.R0(objO4);
            }
            r7.E(apyVar6, null, (Function0) objO4, o7lVarE5, null, false, z6, null, null, 0, 0, r16, 3120, 4016);
            r14 = r16;
            if (y20Var4 != null) {
                r14.F0(177130878);
                o7l o7lVarE6 = jwo.e(l7lVar2, y29.C, r14, l7lVar2, 1.0f);
                apy apyVar7 = new apy("Perform Purchase");
                if (i3 == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO5 = r14.o0();
                if (z3) {
                    objO5 = new jrr(function1, (byte) 1);
                    r14.R0(objO5);
                } else {
                    objO5 = new jrr(function1, (byte) 1);
                    r14.R0(objO5);
                }
                r7.E(apyVar7, null, (Function0) objO5, o7lVarE6, null, false, false, null, null, 0, 0, r14, 3120, 4080);
                ?? r111 = r14;
                r111.w(false);
                r15 = r111;
            } else {
                r14.F0(177476838);
                r14.w(false);
                r15 = r14;
            }
            r15.w(true);
            r11 = r15;
        } else {
            wceVar.w0();
            r11 = wceVar;
        }
        f6s f6sVarE = r11.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((byte) 22, i, (Object) y05Var, (Object) lrrVar, function1);
        }
    }

    public static final void p(krr krrVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1467004463);
        int i2 = (wceVar.j(krrVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            chg.y.C(new apy("Purchase Sandbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(-619139442, wceVar, new xun(krrVar, ut3.d0(krrVar.g, wceVar, 0), (byte) 7)), wceVar, 907542528, 190);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f8q(krrVar, i, (byte) 18);
        }
    }

    public static final void q(String str, String str2, String str3, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1210350814);
        int i2 = i | (wceVar.h(str3) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            vlf.u.I(new apy(str), null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            float f = y29.A;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, f));
            vlf.v.M(phw.e(l7lVar, 1.0f), str3, null, null, new apy(str2), tiy.Size200, false, null, new fih(0, 1, 7, 115), null, null, function1, null, null, wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | 196614, 48, 14028);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr((Object) str, (Object) str2, (Object) str3, (Object) function1, i, (byte) 1);
        }
    }

    public static final void r(irr irrVar, Function1 function1, rk5 rk5Var, int i) {
        Function1 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(964062739);
        int i2 = i | (wceVar.f(irrVar.ordinal()) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            vlf.u.I(new apy("Purchase Type"), null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            float f = y29.A;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = jwo.e(l7lVar, f, wceVar, l7lVar, 1.0f);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new vyp(uhlVar, (byte) 10);
                wceVar.R0(objO1);
            }
            o7l o7lVarC = androidx.compose.foundation.b.c(o7lVarE, false, null, null, (Function0) objO1, 15);
            mx8 mx8Var = zfx.a;
            s(irrVar, ut3.F0(yg8.n(o7lVarC, ry8.d.d(wceVar), bb20.k), y29.D), wceVar, i2 & 14, 0);
            function2 = function1;
            b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-865754332, wceVar, new j37(uhlVar, function2, (byte) 3)), wceVar, 3072, 6);
        } else {
            function2 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(irrVar, function2, i, (byte) 29);
        }
    }

    public static final void s(irr irrVar, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        o7l o7lVar3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(654093850);
        int i4 = i | (wceVar.f(irrVar.ordinal()) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = i4 | (wceVar.h(o7lVar2) ? 32 : 16);
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVar4 = i5 != 0 ? l7lVar : o7lVar2;
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar4);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            o7l o7lVar5 = o7lVar4;
            vlf.u.I(dpy.f(irrVar.getDisplayName()), new uvh(1.0f, true), null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1020);
            e78.d(wceVar, phw.r(l7lVar, y29.C));
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(bx8.u, "Expand purchase type dropdown", null, m8g.Small, null, wceVar, 3120, 20);
            wceVar.w(true);
            o7lVar3 = o7lVar5;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((byte) 21, i, i2, irrVar, o7lVar3);
        }
    }

    public static final void t(e1i e1iVar, tfg tfgVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1404414969);
        byte b = 2;
        int i2 = i | (wceVar.h(e1iVar) ? 4 : 2) | (wceVar.h(tfgVar) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            cso csoVarM = ut3.M(1, 0.0f, yg8.w(wceVar, R.dimen.space_200));
            o7l o7lVarD = phw.d(o7lVar, 1.0f);
            boolean z = ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new kl(tfgVar, function1, b);
                wceVar.R0(objO0);
            }
            p45.d(o7lVarD, e1iVar, csoVarM, null, null, null, false, null, (Function1) objO0, wceVar, (i2 << 3) & SyslogConstants.LOG_ALERT, 504);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p((Object) e1iVar, (Object) tfgVar, (Object) function1, (Object) o7lVar, i, (byte) 5);
        }
    }

    public static final void u(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1462341242);
        if (wceVar.t0(i & 1, i != 0)) {
            ka3 ka3Var = jy9.g;
            zfx.b.getClass();
            o7l o7lVarN = yg8.n(phw.n(l7l.b, y29.G), qqs.a, pwt.b(y29.k));
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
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
            oo3.h(cn3.o0(2131232669, wceVar, 0), null, null, null, ofj.i, 0.0f, null, wceVar, 24632, 108);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wwp(i, (byte) 29);
        }
    }

    public static final void v(fm10 fm10Var, o7l o7lVar, rk5 rk5Var, int i) {
        fm10 fm10Var2;
        o7l o7lVar2;
        fm10Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-709623023);
        int i2 = i | (wceVar.h(fm10Var) ? 4 : 2) | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            long jD = ay8.d.d(wceVar);
            zfx.b.getClass();
            o7l o7lVarF0 = ut3.F0(yg8.n(o7lVarE, jD, pwt.b(y29.l)), y29.E);
            ja3 ja3Var = jy9.n;
            h42 h42Var = al6.b;
            idu iduVarA = hdu.a(h42Var, ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            uvh uvhVarC = sh5.c(wceVar, o7lVarF, wa1Var4, 1.0f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVarC);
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
            idu iduVarA2 = hdu.a(h42Var, jy9.m, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            u(wceVar, 0);
            float f = y29.C;
            e78.d(wceVar, phw.r(l7lVar, f));
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.rei_status_flair_text);
            uiy uiyVar = uiy.Size150;
            vlfVar.I(bpyVar, null, null, l29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            e78.d(wceVar, phw.g(l7lVar, f));
            fm10Var2 = fm10Var;
            vlfVar.z(fm10Var2.a, uiyVar, null, null, new uhy(5), 0, 0, null, null, null, wceVar, 48, 2028);
            wceVar.w(true);
            y8x.a.a(fm10Var2.b, s8x.a, null, j8x.Strong, m8x.Sm, null, false, wceVar, 27696, 228);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            fm10Var2 = fm10Var;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y3s(fm10Var2, o7lVar2, i, (byte) 5);
        }
    }

    public static final void w(prt prtVar, ib30 ib30Var, nyr nyrVar, myr myrVar, wbq wbqVar, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function0 function0, Function0 function6, f7w f7wVar, rk5 rk5Var, int i) {
        int i2;
        wbq wbqVar2;
        Function1 function7;
        prtVar.getClass();
        ib30Var.getClass();
        nyrVar.getClass();
        wbqVar.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function0.getClass();
        function6.getClass();
        f7wVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(972192349);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(prtVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(ib30Var) : wceVar.j(ib30Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar.h(nyrVar) : wceVar.j(nyrVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? wceVar.h(myrVar) : wceVar.j(myrVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            wbqVar2 = wbqVar;
            i2 |= wceVar.h(wbqVar2) ? 16384 : 8192;
        } else {
            wbqVar2 = wbqVar;
        }
        if ((196608 & i) == 0) {
            function7 = function1;
            i2 |= wceVar.j(function7) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function7 = function1;
        }
        if ((i & 1572864) == 0) {
            i2 |= wceVar.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= wceVar.j(function3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= wceVar.j(function4) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= wceVar.j(function5) ? 536870912 : 268435456;
        }
        int i3 = (wceVar.j(function0) ? 4 : 2) | (wceVar.j(function6) ? 32 : 16) | (wceVar.f(f7wVar.ordinal()) ? 256 : 128);
        if (wceVar.t0(i2 & 1, ((306783379 & i2) == 306783378 && (i3 & 147) == 146) ? false : true)) {
            yg8.b((i3 << 3) & SyslogConstants.LOG_ALERT, 1, wceVar, function0, false);
            egc egcVar = egc.w;
            Map mapB = rjk.b(new Pair(f7w.Expanded, new o6w(0.94f)));
            gh5 gh5VarK = szr.K(-608927423, wceVar, new rks(nyrVar, function3, myrVar, wbqVar2, function7, prtVar, function4, function0, function6, ib30Var, function2, function5));
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new ais((byte) 25);
                wceVar.R0(objO0);
            }
            egcVar.j(null, gh5VarK, mapB, false, f7wVar, null, null, (Function1) objO0, null, null, function0, null, null, wceVar, (57344 & (i3 << 6)) | 12582960, i3 & 14, 7017);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nct(prtVar, ib30Var, nyrVar, myrVar, wbqVar, function1, function2, function3, function4, function5, function0, function6, f7wVar, i);
        }
    }

    public static final void x(cpy cpyVar, boolean z, boolean z2, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        cpy cpyVar2;
        o7l o7lVar2;
        ofj ofjVar;
        float f;
        boolean z3;
        ofj ofjVar2 = ofj.p;
        cpyVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1749166351);
        int i2 = i | (wceVar.h(cpyVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.i(z2) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            w5x w5xVarB = ub1.b(z2 ? 180.0f : 0.0f, null, "DescriptionChevronRotation", wceVar, 3072, 22);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarN = yg8.n(hzg.i(o7lVarE, pwt.b(y29.l)), ry8.d.d(wceVar), bb20.k);
            float f2 = y29.C;
            o7l o7lVarF0 = ut3.F0(o7lVarN, f2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            j42 j42Var = new j42(f2, true, new b31((byte) 25));
            ja3 ja3Var = jy9.m;
            boolean z4 = ((i2 & 7168) == 2048) | ((i2 & 896) == 256);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            byte b = 3;
            if (z4 || objO0 == pk5Var) {
                objO0 = new kk4(b, function1, z2);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = androidx.compose.foundation.b.c(l7lVar, false, null, null, (Function0) objO0, 15);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarC);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            if (z) {
                wceVar.F0(290075127);
                m8g m8gVar = m8g.ExtraSmall;
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                ofjVar = ofjVar2;
                f = 1.0f;
                z3 = true;
                ofjVar.h(gx8.H, uq50.d0(wceVar, R.string.accessibility_custom_routes_route_assistant_badge), null, m8gVar, l29.d, wceVar, 3072, 4);
                wceVar.w(false);
            } else {
                ofjVar = ofjVar2;
                f = 1.0f;
                z3 = true;
                wceVar.F0(290427287);
                wceVar.w(false);
            }
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.description);
            viy viyVar = viy.Size100;
            l29 l29Var = l29.d;
            boolean z5 = z3;
            vlfVar.J(bpyVar, null, null, l29Var, viyVar, 0, 0, null, null, null, wceVar, 24576, 998);
            wceVar = wceVar;
            e78.d(wceVar, new uvh(f, z5));
            m8g m8gVar2 = m8g.ExtraSmall;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            bx8 bx8Var = bx8.u;
            String strD0 = uq50.d0(wceVar, R.string.accessibility_custom_routes_route_assistant_badge);
            boolean zH = wceVar.h(w5xVarB);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new u03(w5xVarB, (byte) 17);
                wceVar.R0(objO1);
            }
            ofjVar.o(bx8Var, strD0, ln1.Z(l7lVar, (Function1) objO1), m8gVar2, l29Var, wceVar, 3072, 0);
            wceVar.w(z5);
            cpyVar2 = cpyVar;
            j740.b(y05.a, z2, null, bpa.f(null, 3).a(bpa.e(null, null, 15)), bpa.g(null, 3).a(bpa.l(null, null, 15)), null, szr.K(-1882485697, wceVar, new pu5(cpyVar2, (byte) 3)), wceVar, 1600518 | ((i2 >> 3) & SyslogConstants.LOG_ALERT), 18);
            wceVar.w(z5);
            o7lVar2 = l7lVar;
        } else {
            cpyVar2 = cpyVar;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ga0(cpyVar2, z, z2, function1, o7lVar2, i, (byte) 6);
        }
    }

    public static final void y(String str, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1891237209);
        int i2 = (wceVar.h(str) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            if (str != null) {
                wceVar.F0(-466613497);
                pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
                pcgVar.c = str;
                pcgVar.m = Boolean.FALSE;
                p45.c(pcgVar.a(), null, phw.n(l7lVar, 184.0f), null, ofj.h, wceVar, 1573296, 4024);
                wceVar.w(false);
            } else {
                wceVar.F0(-466247914);
                e78.d(wceVar, phw.n(l7lVar, 184.0f));
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v94(str, i, (byte) 19);
        }
    }

    public static final void z(s3w s3wVar, gh5 gh5Var, o7l o7lVar, o7l o7lVar2, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVarJ0;
        o7l o7lVar3;
        o7l o7lVar4;
        o7l o7lVar5;
        int i4;
        o7l o7lVar6;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2043837026);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(s3wVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        int i5 = i3 | 384;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                o7lVarJ0 = o7lVar2;
                int i6 = wceVar.h(o7lVarJ0) ? 2048 : 1024;
                i5 |= i6;
            } else {
                o7lVarJ0 = o7lVar2;
            }
            i5 |= i6;
        } else {
            o7lVarJ0 = o7lVar2;
        }
        byte b = 1;
        if (wceVar.t0(i5 & 1, (i5 & 1171) != 1170)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                int i7 = i2 & 8;
                l7l l7lVar = l7l.b;
                if (i7 != 0) {
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    zfx.b.getClass();
                    o7lVarJ0 = ut3.J0(o7lVarE, 0.0f, y29.E, 0.0f, 0.0f, 13);
                    i5 &= -7169;
                }
                o7lVar5 = o7lVarJ0;
                i4 = i5;
                o7lVar6 = l7lVar;
            } else {
                wceVar.w0();
                if ((i2 & 8) != 0) {
                    i5 &= -7169;
                }
                o7lVar5 = o7lVarJ0;
                i4 = i5;
                o7lVar6 = o7lVar;
            }
            wceVar.x();
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar6);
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
            y(s3wVar.b, wceVar, 0);
            f9j.m(s3wVar.a, true, o7lVar5, null, szr.K(1720102436, wceVar, new e4w(gh5Var, s3wVar, b)), wceVar, ((i4 >> 3) & 896) | 24624, 8);
            wceVar.w(true);
            o7lVar4 = o7lVar6;
            o7lVar3 = o7lVar5;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVarJ0;
            o7lVar4 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq4((t3w) s3wVar, gh5Var, o7lVar4, (Object) o7lVar3, i, i2, HttpConstants.CR);
        }
    }
}

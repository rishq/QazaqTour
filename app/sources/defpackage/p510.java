package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.StyleSpan;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.common.ParserException;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.gdpremailsignup.GdprEmailSignupFragment;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.reflect.KTypeProjection;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class p510 {
    public static final gh5 a = new gh5(false, -216169607, new qh5(0));
    public static final gh5 b = new gh5(false, 392381027, new qh5(29));
    public static final gh5 c = new gh5(false, 40309864, new kh5(24));
    public static final gh5 d = new gh5(false, 1981907612, new ji5((byte) 18));
    public static final gh5 e = new gh5(false, -1717840942, new ji5((byte) 19));
    public static final p f = new p((byte) 19);
    public static final byte[] g = {0, 0, 0, 0, 16, 0, -128, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] h = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};
    public static final i650 i = new i650(20);

    public static final void A(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(509042059);
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            chg.y.C(new apy("Loading..."), null, 0.0f, 0.0f, null, null, false, null, j62.c, wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new l07(i2, HttpConstants.CR);
        }
    }

    public static final void B(o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1737736332);
        int i3 = i2 | 6;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            o7l o7lVarN = jq6.n(1.0f, phw.e(l7lVar, 1.0f), false);
            zfx.b.getClass();
            jy9Var.F(o7lVarN, y29.l, false, wceVar, 6, 4);
            o7l o7lVarG = phw.g(jwo.e(l7lVar, y29.C, wceVar, l7lVar, 0.8f), 20.0f);
            float f2 = y29.k;
            jy9Var.F(o7lVarG, f2, false, wceVar, 6, 4);
            jy9Var.F(phw.g(jwo.e(l7lVar, y29.A, wceVar, l7lVar, 0.55f), 16.0f), f2, false, wceVar, 6, 4);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar2, i2, (byte) 15);
        }
    }

    public static final void C(Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1665259531);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVar);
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
            vlf vlfVar = vlf.j;
            o7l o7lVarN = phw.n(ut3.J0(l7l.b, 0.0f, yg8.w(wceVar2, R.dimen.space_48), yg8.w(wceVar2, R.dimen.space_24), 0.0f, 9), 32.0f);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            fx8 fx8Var = fx8.G;
            y7g y7gVar = y7g.b;
            String strD0 = uq50.d0(wceVar2, R.string.overflow_menu_button_on_click_label);
            String strD1 = uq50.d0(wceVar2, R.string.overflow_menu_button_content_description);
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = new ki7(uhlVar, (byte) 25);
                wceVar2.R0(objO1);
            }
            vlfVar.x(fx8Var, strD1, strD0, o7lVarN, false, null, null, y7gVar, (Function0) objO1, wceVar2, 113246208, SyslogConstants.LOG_ALERT);
            boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = new ki7(uhlVar, (byte) 26);
                wceVar2.R0(objO2);
            }
            k71.a(zBooleanValue, (Function0) objO2, null, (((long) Float.floatToRawIntBits(yg8.w(wceVar2, R.dimen.space_24))) << 32) | (((long) Float.floatToRawIntBits(yg8.w(wceVar2, R.dimen.space_12))) & 4294967295L), null, null, szr.K(1376501102, wceVar2, new s9f(function0, function1, uhlVar, (byte) 0)), wceVar2, 1572912, 52);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new t9f(function0, function1, o7lVar, i2, (byte) 0);
        }
    }

    public static final void D(z7g z7gVar, bb9 bb9Var, Function0 function0, Function0 function1, Function0 function2, Function0 function3, boolean z, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        o7l o7lVar2;
        uhl uhlVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-657236051);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar2.h(z7gVar) : wceVar2.j(z7gVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(bb9Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.j(function2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar2.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar2.i(z) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i4 = i3 | 12582912;
        if (wceVar2.t0(i4 & 1, (4793491 & i4) != 4793490)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar2 = (uhl) objO0;
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar2, l7lVar);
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
            vlf vlfVar = vlf.j;
            a8g a8gVar = a8g.SMALL;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            fx8 fx8Var = fx8.G;
            String strD0 = uq50.d0(wceVar2, !((Boolean) uhlVar2.getValue()).booleanValue() ? R.string.overflow_menu_button_on_click_label : R.string.overflow_menu_button_on_click_label_close);
            String strD1 = uq50.d0(wceVar2, R.string.overflow_menu_button_content_description);
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = new k9(uhlVar2, (byte) 27);
                wceVar2.R0(objO1);
            }
            vlfVar.x(fx8Var, strD1, strD0, null, false, a8gVar, null, z7gVar, (Function0) objO1, wceVar2, 117637120 | ((i4 << 21) & 29360128), 88);
            boolean zBooleanValue = ((Boolean) uhlVar2.getValue()).booleanValue();
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                uhlVar = uhlVar2;
                objO2 = new e97(uhlVar, (byte) 0);
                wceVar2.R0(objO2);
            } else {
                uhlVar = uhlVar2;
            }
            o7lVar2 = l7lVar;
            wceVar = wceVar2;
            k71.a(zBooleanValue, (Function0) ((dfh) objO2), yg8.n(o7lVar2, py8.d.d(wceVar2), bb20.k), 0L, null, null, szr.K(-611100698, wceVar2, new d97(bb9Var, function0, function1, function2, z, function3, uhlVar)), wceVar, 1572912, 56);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new o14(z7gVar, bb9Var, function0, function1, function2, function3, z, o7lVar2, i2);
        }
    }

    public static final void E(boolean z, rk5 rk5Var, int i2) {
        vlf vlfVar = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-680045717);
        int i3 = (wceVar.i(z) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            if (z) {
                apy apyVarD = jg3.d(wceVar, 118891315, " ⚠");
                mx8 mx8Var = zfx.a;
                vlfVar.I(apyVarD, ut3.J0(l7lVar, 4.0f, 0.0f, 0.0f, 0.0f, 14), null, g19.d, null, 0, 0, null, null, null, wceVar, 48, 0, 1012);
                wceVar.w(false);
            } else {
                apy apyVarD2 = jg3.d(wceVar, 119096721, " ✓");
                mx8 mx8Var2 = zfx.a;
                vlfVar.I(apyVarD2, ut3.J0(l7lVar, 4.0f, 0.0f, 0.0f, 0.0f, 14), null, q29.d, null, 0, 0, null, null, null, wceVar, 48, 0, 1012);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e54((byte) 1, i2, z);
        }
    }

    public static final void F(zk2 zk2Var, Function1 function1, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(893251818);
        int i3 = (wceVar.h(zk2Var) ? 4 : 2) | i2 | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            syi.l(new apy("Reset Preferences"), null, true, false, szr.K(2064937769, wceVar, new xk2(function1, zk2Var)), wceVar, 24960, 10);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xk2(zk2Var, function1, i2, (byte) 3);
        }
    }

    public static final void G(zk2 zk2Var, Function1 function1, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1680674782);
        int i3 = (wceVar.h(zk2Var) ? 4 : 2) | i2 | (wceVar.j(function1) ? 32 : 16);
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            d(zk2Var, function1, wceVar, i3 & 126);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xk2(zk2Var, function1, i2, b2);
        }
    }

    public static final void H(cm10 cm10Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        boolean z;
        vlf vlfVar = vlf.u;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(15824503);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(cm10Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVar);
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
            l7l l7lVar = l7l.b;
            q(cm10Var, function0, u2j.C(phw.e(l7lVar, 1.0f), "sticky_footer_primary_button", wceVar2), wceVar2, i3 & 126);
            zfx.b.getClass();
            e78.d(wceVar2, phw.g(l7lVar, y29.E));
            cm10Var.getClass();
            wceVar2.F0(-48948709);
            wceVar2.w(false);
            cpy cpyVar = cm10Var.c;
            if (cpyVar == null) {
                wceVar2.F0(-48546918);
                wceVar2.w(false);
                wceVar = wceVar2;
                z = true;
            } else {
                wceVar2.F0(-48546917);
                vlfVar.I(cpyVar, phw.e(l7lVar, 1.0f), new uhy(3), cm10Var.d, uiy.Size100, 0, 0, null, null, null, wceVar2, 24624, 0, 992);
                wceVar = wceVar2;
                wceVar.w(false);
                z = true;
            }
            wceVar.w(z);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) cm10Var, (Object) function0, (Object) o7lVar, i2, (byte) 8);
        }
    }

    public static final void I(float f2, int i2, rk5 rk5Var, o7l o7lVar) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1987980916);
        int i3 = (wceVar.e(f2) ? 4 : 2) | i2 | 48;
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7lVar = l7l.b;
            o7l o7lVarE = phw.e(phw.g(o7lVar, f2), 1.0f);
            mx8 mx8Var = zfx.a;
            e78.d(wceVar, yg8.n(o7lVarE, py8.d.d(wceVar), bb20.k));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new h90(f2, o7lVar, i2, b2);
        }
    }

    public static final void J(p5b p5bVar, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1686107788);
        int i3 = (wceVar.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | i2 | (wceVar.j(p5bVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.j(function2) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            fb20.n.u(p5bVar.b, function0, null, false, null, null, false, szr.K(190219427, wceVar, new wk(p5bVar, function2, function3, z, function1)), wceVar, ((i3 >> 3) & SyslogConstants.LOG_ALERT) | 12582912, 124);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia0((Object) p5bVar, z, function0, function1, function2, (Object) function3, i2, (byte) 4);
        }
    }

    public static final void K(q4b q4bVar, Function1 function1, Function1 function2, Function0 function0, Function1 function3, Function1 function4, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1004552563);
        int i4 = i2 | (wceVar.h(q4bVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024) | (wceVar.j(function3) ? 16384 : 8192) | (wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i4 & 1, (74899 & i4) != 74898)) {
            boolean z = q4bVar instanceof o4b;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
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
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            vlf.u.y(new apy("Variants"), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            wceVar = wceVar;
            if (z) {
                wceVar.F0(-311431413);
                jy9.r.B(new apy("Add Custom"), null, function0, null, null, false, false, null, 0, 0, wceVar, ((i4 >> 3) & 896) | 48, 4088);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                wceVar.F0(-311285031);
                wceVar.w(false);
            }
            wceVar.w(true);
            if (z && ((o4b) q4bVar).b) {
                wceVar.F0(707770429);
                hct hctVar = hct.k;
                mx8 mx8Var = zfx.a;
                hctVar.g(0, 2, wceVar, null, l29.d);
                i3 = 0;
                wceVar.w(false);
            } else {
                i3 = 0;
                wceVar.F0(707854997);
                wceVar.w(false);
            }
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, i3);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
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
            wceVar.F0(496318250);
            for (p5b p5bVar : q4bVar.getOptions()) {
                boolean zJ = ((i4 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(p5bVar);
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (zJ || objO0 == pk5Var) {
                    objO0 = new h4b(function1, p5bVar, (byte) 0);
                    wceVar.R0(objO0);
                }
                Function0 function5 = (Function0) objO0;
                boolean zJ2 = ((i4 & 896) == 256) | wceVar.j(p5bVar);
                Object objO1 = wceVar.o0();
                if (zJ2 || objO1 == pk5Var) {
                    objO1 = new h4b(function2, p5bVar, (byte) 1);
                    wceVar.R0(objO1);
                }
                Function0 function6 = (Function0) objO1;
                boolean zJ3 = ((57344 & i4) == 16384) | wceVar.j(p5bVar);
                Object objO2 = wceVar.o0();
                if (zJ3 || objO2 == pk5Var) {
                    objO2 = new h4b(function3, p5bVar, (byte) 2);
                    wceVar.R0(objO2);
                }
                Function0 function7 = (Function0) objO2;
                boolean zJ4 = ((i4 & 458752) == 131072) | wceVar.j(p5bVar);
                Object objO3 = wceVar.o0();
                if (zJ4 || objO3 == pk5Var) {
                    objO3 = new h4b(function4, p5bVar, (byte) 3);
                    wceVar.R0(objO3);
                }
                wce wceVar2 = wceVar;
                J(p5bVar, z, function5, function6, function7, (Function0) objO3, wceVar2, 8);
                wceVar = wceVar2;
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fm(q4bVar, function1, function2, function0, function3, function4, i2, (byte) 5);
        }
    }

    public static final boolean L(float f2, CharSequence charSequence, TextPaint textPaint) {
        if (f2 == 0.0f) {
            return false;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (mbj.e0(spanned, c7i.class) || mbj.e0(spanned, b7i.class)) {
                return true;
            }
        }
        return textPaint.getLetterSpacing() != 0.0f;
    }

    public static final CharSequence M(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (mbj.e0(spanned, CharacterStyle.class)) {
                CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, charSequence.length(), CharacterStyle.class);
                if (characterStyleArr != null && characterStyleArr.length != 0) {
                    SpannableString spannableString = null;
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        if (!(characterStyle instanceof MetricAffectingSpan)) {
                            if (spannableString == null) {
                                spannableString = new SpannableString(charSequence);
                            }
                            spannableString.removeSpan(characterStyle);
                        }
                    }
                    if (spannableString != null) {
                        return spannableString;
                    }
                }
            }
        }
        return charSequence;
    }

    public static boolean N(d7c d7cVar) {
        lop lopVar = new lop(8);
        int i2 = tsg.a(d7cVar, lopVar).a;
        if (i2 != 1380533830 && i2 != 1380333108) {
            return false;
        }
        d7cVar.J(lopVar.a, 0, 4);
        lopVar.M(0);
        int iM = lopVar.m();
        if (iM == 1463899717) {
            return true;
        }
        sm30.t("WavHeaderReader", "Unsupported form type: " + iM);
        return false;
    }

    public static final Type O(fgh fghVar, boolean z) {
        peh pehVarO = fghVar.o();
        if (pehVarO instanceof igh) {
            igh ighVar = (igh) pehVarO;
            GenericDeclaration genericDeclaration = (GenericDeclaration) ighVar.c.getValue();
            if (genericDeclaration == null) {
                qfu.k(fghVar, "javaType is not supported for this type: ");
                return null;
            }
            TypeVariable<?>[] typeParameters = genericDeclaration.getTypeParameters();
            typeParameters.getClass();
            TypeVariable<?> typeVariable = null;
            boolean z2 = false;
            for (TypeVariable<?> typeVariable2 : typeParameters) {
                if (Intrinsics.f(typeVariable2.getName(), ighVar.b())) {
                    if (z2) {
                        k530.l("Array contains more than one matching element.");
                        return null;
                    }
                    z2 = true;
                    typeVariable = typeVariable2;
                }
            }
            if (z2) {
                typeVariable.getClass();
                return typeVariable;
            }
            wg3.r("Array contains no element matching the predicate.");
            return null;
        }
        if (!(pehVarO instanceof ceh)) {
            qfu.k(fghVar, "Unsupported type classifier: ");
            return null;
        }
        ceh cehVar = (ceh) pehVarO;
        Class clsF = z ? vbh.F(cehVar) : vbh.E(cehVar);
        List arguments = fghVar.getArguments();
        if (arguments.isEmpty()) {
            return clsF;
        }
        if (!clsF.isArray()) {
            return P(arguments, clsF);
        }
        if (clsF.getComponentType().isPrimitive()) {
            return clsF;
        }
        KTypeProjection kTypeProjection = (KTypeProjection) CollectionsKt.z0(arguments);
        if (kTypeProjection == null) {
            i1f.i(fghVar, "kotlin.Array must have exactly one type argument: ");
            return null;
        }
        rgh rghVar = kTypeProjection.a;
        fgh fghVar2 = kTypeProjection.b;
        int i2 = rghVar == null ? -1 : n510.a[rghVar.ordinal()];
        if (i2 == -1 || i2 == 1) {
            return clsF;
        }
        if (i2 != 2 && i2 != 3) {
            k530.a();
            return null;
        }
        fghVar2.getClass();
        Type typeO = O(fghVar2, false);
        return typeO instanceof Class ? clsF : new die(typeO);
    }

    public static final j3p P(List list, Class cls) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(U((KTypeProjection) it.next()));
            }
            return new j3p(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            List list3 = list;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list3));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(U((KTypeProjection) it2.next()));
            }
            return new j3p(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        j3p j3pVarP = P(list.subList(length, list.size()), declaringClass);
        List listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(jz4.q(10, listSubList));
        Iterator it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(U((KTypeProjection) it3.next()));
        }
        return new j3p(cls, j3pVarP, arrayList3);
    }

    public static ApiException Q(Status status) {
        return status.d != null ? new ResolvableApiException(status) : new ApiException(status);
    }

    public static final String[] R(ii6 ii6Var) {
        ii6Var.getClass();
        return (String[]) ((z41) ii6Var).b.toArray(new String[0]);
    }

    public static final SpannableStringBuilder S(Context context, String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(context.getColor(R.color.color_neutral_white));
        StyleSpan styleSpan = new StyleSpan(1);
        spannableStringBuilder.append((CharSequence) context.getString(R.string.curated_by, str));
        int iR = StringsKt.R(spannableStringBuilder, str, 0, false, 6);
        spannableStringBuilder.setSpan(foregroundColorSpan, iR, spannableStringBuilder.length(), 17);
        spannableStringBuilder.setSpan(styleSpan, iR, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final Type T(fgh fghVar) {
        fghVar.getClass();
        if (fghVar instanceof hgh) {
            mos mosVar = ((p3) ((hgh) fghVar)).b;
            Type type = mosVar != null ? (Type) mosVar.invoke() : null;
            if (type != null) {
                return type;
            }
        }
        return O(fghVar, false);
    }

    public static final Type U(KTypeProjection kTypeProjection) {
        rgh rghVar = kTypeProjection.a;
        if (rghVar == null) {
            i330.d.getClass();
            return i330.e;
        }
        fgh fghVar = kTypeProjection.b;
        fghVar.getClass();
        int i2 = n510.a[rghVar.ordinal()];
        if (i2 == 1) {
            return new i330(null, O(fghVar, true));
        }
        if (i2 == 2) {
            return O(fghVar, true);
        }
        if (i2 == 3) {
            return new i330(O(fghVar, true), null);
        }
        k530.a();
        return null;
    }

    public static o7l V(o7l o7lVar, float f2) {
        o7lVar.getClass();
        return e78.p(o7lVar, new mv1(f2, f2, (byte) 1));
    }

    public static final void W(double d2, double d3, als alsVar, els elsVar, p510 p510Var) {
        els elsVar2;
        if (p510Var instanceof teh) {
            teh tehVar = (teh) p510Var;
            p510 p510Var2 = tehVar.j;
            veh vehVar = tehVar.k;
            int i2 = tehVar.l;
            p510 p510Var3 = tehVar.m;
            double d4 = d2 - vehVar.a;
            double d5 = d3 - vehVar.b;
            double d6 = (d5 * d5) + (d4 * d4);
            if (d6 < alsVar.b) {
                alsVar.b = d6;
                elsVar2 = elsVar;
                elsVar2.b = vehVar;
            } else {
                elsVar2 = elsVar;
            }
            if (i2 == 0) {
                d5 = d4;
            }
            p510 p510Var4 = d5 < 0.0d ? p510Var2 : p510Var3;
            els elsVar3 = elsVar2;
            p510 p510Var5 = d5 < 0.0d ? p510Var3 : p510Var2;
            W(d2, d3, alsVar, elsVar3, p510Var4);
            if (d5 * d5 < alsVar.b) {
                W(d2, d3, alsVar, elsVar, p510Var5);
            }
        }
    }

    public static GdprEmailSignupFragment X() {
        GdprEmailSignupFragment gdprEmailSignupFragment = new GdprEmailSignupFragment();
        gdprEmailSignupFragment.setArguments(new Bundle(0));
        return gdprEmailSignupFragment;
    }

    public static final yy4 Y(e1i e1iVar, rk5 rk5Var) {
        e1iVar.getClass();
        float fQ = u84.Q(48.0f, rk5Var);
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (objO0 == qk5.a) {
            objO0 = new yy4(e1iVar, fQ);
            wceVar.R0(objO0);
        }
        return (yy4) objO0;
    }

    public static final qac Z(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        Context applicationContext = ((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
        boolean zH = wceVar.h(applicationContext);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = (qac) ((p28) ((oac) ml6.D(oac.class, applicationContext))).r9.get();
            wceVar.R0(objO0);
        }
        return (qac) objO0;
    }

    public static final void a(o7l o7lVar, rk5 rk5Var, int i2) {
        jy9 jy9Var = jy9.G;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(511368475);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            o7l o7lVarF0 = ut3.F0(o7lVar, yg8.w(wceVar, R.dimen.space_16));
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
            bx9 bx9Var = biw.a;
            l7l l7lVar = l7l.b;
            jy9Var.F(jq6.n(1.0f, phw.e(l7lVar, 1.0f), false), 0.0f, false, wceVar, 6, 6);
            jy9Var.F(phw.r(phw.g(ut3.J0(l7lVar, 0.0f, yg8.w(wceVar, R.dimen.space_12), 0.0f, 0.0f, 13), 16.0f), 280.0f), 0.0f, false, wceVar, 0, 6);
            jy9Var.F(phw.r(phw.g(ut3.J0(l7lVar, 0.0f, yg8.w(wceVar, R.dimen.space_4), 0.0f, 0.0f, 13), 16.0f), 220.0f), 0.0f, false, wceVar, 0, 6);
            j42 j42Var = new j42(yg8.w(wceVar, R.dimen.space_12), true, new b31((byte) 25));
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, yg8.w(wceVar, R.dimen.space_12), 0.0f, 0.0f, 13);
            idu iduVarA = hdu.a(j42Var, jy9.l, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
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
            wceVar.F0(-112173827);
            IntRange intRange = new IntRange(1, 3, 1);
            ArrayList arrayList = new ArrayList(jz4.q(10, intRange));
            Iterator it = intRange.iterator();
            while (((oug) it).d) {
                ((hug) it).nextInt();
                jy9Var.F(phw.r(phw.g(ut3.J0(l7lVar, 0.0f, yg8.w(wceVar, R.dimen.space_4), 0.0f, 0.0f, 13), 38.0f), 64.0f), 0.0f, false, wceVar, 0, 6);
                arrayList.add(Unit.a);
            }
            jwo.r(wceVar, false, true, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i2, (byte) 2);
        }
    }

    public static tsg a0(int i2, d7c d7cVar, lop lopVar) {
        tsg tsgVarA = tsg.a(d7cVar, lopVar);
        while (true) {
            int i3 = tsgVarA.a;
            if (i3 == i2) {
                return tsgVarA;
            }
            cy3.q(i3, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
            long j = tsgVarA.b;
            long j2 = 8 + j;
            if (j % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                throw ParserException.d("Chunk is too large (~2GB+) to skip; id: " + i3);
            }
            d7cVar.H((int) j2);
            tsgVarA = tsg.a(d7cVar, lopVar);
        }
    }

    public static final void b(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1940071824);
        int i3 = i2 | 6;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            oo3.h(cn3.o0(R.drawable.alltrails_logo_color_48, wceVar, 0), null, phw.g(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 16.0f, 7), 32.0f), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i2, (byte) 5);
        }
    }

    public static final float b0(bt9 bt9Var) {
        if (bt9Var != null) {
            if (bt9Var instanceof ys9) {
                return 0.0f;
            }
            if (bt9Var instanceof zs9) {
                return ((zs9) bt9Var).b;
            }
            if (bt9Var instanceof at9) {
                return 1.0f;
            }
        }
        k530.a();
        return 0.0f;
    }

    public static final void c(i4b i4bVar, boolean z, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-275979911);
        int i3 = (wceVar.h(i4bVar) ? 4 : 2) | i2 | (wceVar.i(z) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            syi.l(new apy("Amplitude Details"), null, true, false, szr.K(-1570744648, wceVar, new f4b(z, i4bVar)), wceVar, 24960, 10);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f4b(i4bVar, z, i2);
        }
    }

    public static final String c0(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            return cls.getName();
        }
        Sequence sequenceE = vlv.e(type, o510.b);
        return ((Class) zlv.n(sequenceE)).getName() + c.p(zlv.f(sequenceE), "[]");
    }

    public static final void d(zk2 zk2Var, Function1 function1, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1771764335);
        byte b2 = 4;
        int i3 = (wceVar.h(zk2Var) ? 4 : 2) | i2 | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            chg.y.C(new apy("Auth Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(-1877451148, wceVar, new vr(zk2Var, function1, b2)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xk2(zk2Var, function1, i2, (byte) 1);
        }
    }

    public static final void e(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(689593473);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7l o7lVarO = phw.o(o7lVar, 32.0f, 4.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarO, hz8.d.d(wceVar), pwt.b(2.0f)), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i2, HttpConstants.CR);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0118  */
    /* JADX WARN: Code duplicated, block: B:102:0x011e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0130  */
    /* JADX WARN: Code duplicated, block: B:106:0x0134  */
    /* JADX WARN: Code duplicated, block: B:108:0x013a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0147  */
    /* JADX WARN: Code duplicated, block: B:112:0x014b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0151  */
    /* JADX WARN: Code duplicated, block: B:116:0x0163  */
    /* JADX WARN: Code duplicated, block: B:118:0x0168  */
    /* JADX WARN: Code duplicated, block: B:120:0x016e  */
    /* JADX WARN: Code duplicated, block: B:123:0x017e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0182  */
    /* JADX WARN: Code duplicated, block: B:126:0x0190  */
    /* JADX WARN: Code duplicated, block: B:128:0x0195  */
    /* JADX WARN: Code duplicated, block: B:129:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:131:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:136:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:139:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x0085  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00da  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:94:0x0105  */
    /* JADX WARN: Code duplicated, block: B:96:0x010b  */
    public static final void f(n4b n4bVar, Function1 function1, Function1 function2, Function0 function0, Function0 function3, Function1 function4, Function1 function5, rk5 rk5Var, int i2, int i3) {
        int i4;
        int i5;
        Function1 function6;
        int i6;
        int i7;
        Function0 function7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        Function1 function8;
        int i14;
        boolean z;
        Function1 function9;
        Function0 function10;
        Function1 function11;
        Function0 function12;
        Function1 function13;
        Function1 function14;
        f6s f6sVarE;
        pk5 pk5Var;
        int i15;
        Function1 function15;
        byte b2;
        Function1 function16;
        int i16;
        Function0 function17;
        Function0 function18;
        int i17;
        Function1 function19;
        Object objO0;
        Object objO1;
        Object objO2;
        Object objO3;
        Object objO4;
        Object objO5;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1323869010);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? wceVar.h(n4bVar) : wceVar.j(n4bVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i18 = i3 & 2;
        if (i18 == 0) {
            if ((i2 & 48) == 0) {
                i4 |= wceVar.j(function1) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    function6 = function2;
                    if (wceVar.j(function6)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i2 & 3072) == 0) {
                        function7 = function0;
                        if (wceVar.j(function7)) {
                            i8 = 2048;
                        } else {
                            i8 = 1024;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 16;
                    if (i9 != 0) {
                        if ((i2 & 24576) == 0) {
                            if (wceVar.j(function3)) {
                                i10 = 16384;
                            } else {
                                i10 = 8192;
                            }
                            i4 |= i10;
                        }
                        i11 = i3 & 32;
                        if (i11 != 0) {
                            if ((196608 & i2) == 0) {
                                if (wceVar.j(function4)) {
                                    i12 = 131072;
                                } else {
                                    i12 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                                }
                                i4 |= i12;
                            }
                            i13 = i3 & 64;
                            if (i13 != 0) {
                                if ((1572864 & i2) == 0) {
                                    function8 = function5;
                                    if (wceVar.j(function8)) {
                                        i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                                    } else {
                                        i14 = 524288;
                                    }
                                    i4 |= i14;
                                }
                                if ((i4 & 599187) != 599186) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (wceVar.t0(i4 & 1, z)) {
                                    pk5Var = qk5.a;
                                    if (i18 != 0) {
                                        objO5 = wceVar.o0();
                                        if (objO5 == pk5Var) {
                                            objO5 = new b7a((byte) 7);
                                            wceVar.R0(objO5);
                                        }
                                        function15 = (Function1) objO5;
                                        i15 = i9;
                                    } else {
                                        i15 = i9;
                                        function15 = function1;
                                    }
                                    b2 = 8;
                                    if (i5 != 0) {
                                        objO4 = wceVar.o0();
                                        if (objO4 == pk5Var) {
                                            objO4 = new b7a(b2);
                                            wceVar.R0(objO4);
                                        }
                                        function6 = (Function1) objO4;
                                    }
                                    function16 = function6;
                                    if (i7 != 0) {
                                        objO3 = wceVar.o0();
                                        if (objO3 == pk5Var) {
                                            objO3 = new qba((byte) 29);
                                            wceVar.R0(objO3);
                                        }
                                        function17 = (Function0) objO3;
                                        i16 = i11;
                                    } else {
                                        i16 = i11;
                                        function17 = function7;
                                    }
                                    if (i15 != 0) {
                                        objO2 = wceVar.o0();
                                        if (objO2 == pk5Var) {
                                            objO2 = new g4b((byte) 0);
                                            wceVar.R0(objO2);
                                        }
                                        function18 = (Function0) objO2;
                                    } else {
                                        function18 = function3;
                                    }
                                    if (i16 != 0) {
                                        objO1 = wceVar.o0();
                                        if (objO1 == pk5Var) {
                                            objO1 = new b7a((byte) 9);
                                            wceVar.R0(objO1);
                                        }
                                        function19 = (Function1) objO1;
                                        i17 = i13;
                                    } else {
                                        i17 = i13;
                                        function19 = function4;
                                    }
                                    if (i17 != 0) {
                                        objO0 = wceVar.o0();
                                        if (objO0 == pk5Var) {
                                            objO0 = new b7a((byte) 10);
                                            wceVar.R0(objO0);
                                        }
                                        function8 = (Function1) objO0;
                                    }
                                    if (n4bVar != null) {
                                        if (n4bVar instanceof m4b) {
                                            wceVar.F0(-927784642);
                                            A(wceVar, 0);
                                            wceVar.w(false);
                                        } else if (n4bVar instanceof k4b) {
                                            wceVar.F0(-927782391);
                                            o(((k4b) n4bVar).a, wceVar, 0);
                                            wceVar.w(false);
                                        } else if (n4bVar instanceof l4b) {
                                            wceVar.F0(-927779581);
                                            z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                            wceVar.w(false);
                                        }
                                        function9 = function15;
                                        function11 = function16;
                                        function12 = function17;
                                        function10 = function18;
                                        function13 = function19;
                                    }
                                    throw yjx.p(wceVar, -927786457, false);
                                }
                                wceVar.w0();
                                function9 = function1;
                                function10 = function3;
                                function11 = function6;
                                function12 = function7;
                                function13 = function4;
                                function14 = function8;
                                f6sVarE = wceVar.E();
                                if (f6sVarE != null) {
                                    f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                                }
                            }
                            i4 |= 1572864;
                            function8 = function5;
                            if ((i4 & 599187) != 599186) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (wceVar.t0(i4 & 1, z)) {
                                pk5Var = qk5.a;
                                if (i18 != 0) {
                                    objO5 = wceVar.o0();
                                    if (objO5 == pk5Var) {
                                        objO5 = new b7a((byte) 7);
                                        wceVar.R0(objO5);
                                    }
                                    function15 = (Function1) objO5;
                                    i15 = i9;
                                } else {
                                    i15 = i9;
                                    function15 = function1;
                                }
                                b2 = 8;
                                if (i5 != 0) {
                                    objO4 = wceVar.o0();
                                    if (objO4 == pk5Var) {
                                        objO4 = new b7a(b2);
                                        wceVar.R0(objO4);
                                    }
                                    function6 = (Function1) objO4;
                                }
                                function16 = function6;
                                if (i7 != 0) {
                                    objO3 = wceVar.o0();
                                    if (objO3 == pk5Var) {
                                        objO3 = new qba((byte) 29);
                                        wceVar.R0(objO3);
                                    }
                                    function17 = (Function0) objO3;
                                    i16 = i11;
                                } else {
                                    i16 = i11;
                                    function17 = function7;
                                }
                                if (i15 != 0) {
                                    objO2 = wceVar.o0();
                                    if (objO2 == pk5Var) {
                                        objO2 = new g4b((byte) 0);
                                        wceVar.R0(objO2);
                                    }
                                    function18 = (Function0) objO2;
                                } else {
                                    function18 = function3;
                                }
                                if (i16 != 0) {
                                    objO1 = wceVar.o0();
                                    if (objO1 == pk5Var) {
                                        objO1 = new b7a((byte) 9);
                                        wceVar.R0(objO1);
                                    }
                                    function19 = (Function1) objO1;
                                    i17 = i13;
                                } else {
                                    i17 = i13;
                                    function19 = function4;
                                }
                                if (i17 != 0) {
                                    objO0 = wceVar.o0();
                                    if (objO0 == pk5Var) {
                                        objO0 = new b7a((byte) 10);
                                        wceVar.R0(objO0);
                                    }
                                    function8 = (Function1) objO0;
                                }
                                if (n4bVar != null) {
                                    if (n4bVar instanceof m4b) {
                                        wceVar.F0(-927784642);
                                        A(wceVar, 0);
                                        wceVar.w(false);
                                    } else if (n4bVar instanceof k4b) {
                                        wceVar.F0(-927782391);
                                        o(((k4b) n4bVar).a, wceVar, 0);
                                        wceVar.w(false);
                                    } else if (n4bVar instanceof l4b) {
                                        wceVar.F0(-927779581);
                                        z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                        wceVar.w(false);
                                    }
                                    function9 = function15;
                                    function11 = function16;
                                    function12 = function17;
                                    function10 = function18;
                                    function13 = function19;
                                }
                                throw yjx.p(wceVar, -927786457, false);
                            }
                            wceVar.w0();
                            function9 = function1;
                            function10 = function3;
                            function11 = function6;
                            function12 = function7;
                            function13 = function4;
                            function14 = function8;
                            f6sVarE = wceVar.E();
                            if (f6sVarE != null) {
                                f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                            }
                        }
                        i4 |= 196608;
                        i13 = i3 & 64;
                        if (i13 != 0) {
                            if ((1572864 & i2) == 0) {
                                function8 = function5;
                                if (wceVar.j(function8)) {
                                    i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                                } else {
                                    i14 = 524288;
                                }
                                i4 |= i14;
                            }
                            if ((i4 & 599187) != 599186) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (wceVar.t0(i4 & 1, z)) {
                                pk5Var = qk5.a;
                                if (i18 != 0) {
                                    objO5 = wceVar.o0();
                                    if (objO5 == pk5Var) {
                                        objO5 = new b7a((byte) 7);
                                        wceVar.R0(objO5);
                                    }
                                    function15 = (Function1) objO5;
                                    i15 = i9;
                                } else {
                                    i15 = i9;
                                    function15 = function1;
                                }
                                b2 = 8;
                                if (i5 != 0) {
                                    objO4 = wceVar.o0();
                                    if (objO4 == pk5Var) {
                                        objO4 = new b7a(b2);
                                        wceVar.R0(objO4);
                                    }
                                    function6 = (Function1) objO4;
                                }
                                function16 = function6;
                                if (i7 != 0) {
                                    objO3 = wceVar.o0();
                                    if (objO3 == pk5Var) {
                                        objO3 = new qba((byte) 29);
                                        wceVar.R0(objO3);
                                    }
                                    function17 = (Function0) objO3;
                                    i16 = i11;
                                } else {
                                    i16 = i11;
                                    function17 = function7;
                                }
                                if (i15 != 0) {
                                    objO2 = wceVar.o0();
                                    if (objO2 == pk5Var) {
                                        objO2 = new g4b((byte) 0);
                                        wceVar.R0(objO2);
                                    }
                                    function18 = (Function0) objO2;
                                } else {
                                    function18 = function3;
                                }
                                if (i16 != 0) {
                                    objO1 = wceVar.o0();
                                    if (objO1 == pk5Var) {
                                        objO1 = new b7a((byte) 9);
                                        wceVar.R0(objO1);
                                    }
                                    function19 = (Function1) objO1;
                                    i17 = i13;
                                } else {
                                    i17 = i13;
                                    function19 = function4;
                                }
                                if (i17 != 0) {
                                    objO0 = wceVar.o0();
                                    if (objO0 == pk5Var) {
                                        objO0 = new b7a((byte) 10);
                                        wceVar.R0(objO0);
                                    }
                                    function8 = (Function1) objO0;
                                }
                                if (n4bVar != null) {
                                    if (n4bVar instanceof m4b) {
                                        wceVar.F0(-927784642);
                                        A(wceVar, 0);
                                        wceVar.w(false);
                                    } else if (n4bVar instanceof k4b) {
                                        wceVar.F0(-927782391);
                                        o(((k4b) n4bVar).a, wceVar, 0);
                                        wceVar.w(false);
                                    } else if (n4bVar instanceof l4b) {
                                        wceVar.F0(-927779581);
                                        z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                        wceVar.w(false);
                                    }
                                    function9 = function15;
                                    function11 = function16;
                                    function12 = function17;
                                    function10 = function18;
                                    function13 = function19;
                                }
                                throw yjx.p(wceVar, -927786457, false);
                            }
                            wceVar.w0();
                            function9 = function1;
                            function10 = function3;
                            function11 = function6;
                            function12 = function7;
                            function13 = function4;
                            function14 = function8;
                            f6sVarE = wceVar.E();
                            if (f6sVarE != null) {
                                f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                            }
                        }
                        i4 |= 1572864;
                        function8 = function5;
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i4 & 1, z)) {
                            pk5Var = qk5.a;
                            if (i18 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == pk5Var) {
                                    objO5 = new b7a((byte) 7);
                                    wceVar.R0(objO5);
                                }
                                function15 = (Function1) objO5;
                                i15 = i9;
                            } else {
                                i15 = i9;
                                function15 = function1;
                            }
                            b2 = 8;
                            if (i5 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == pk5Var) {
                                    objO4 = new b7a(b2);
                                    wceVar.R0(objO4);
                                }
                                function6 = (Function1) objO4;
                            }
                            function16 = function6;
                            if (i7 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == pk5Var) {
                                    objO3 = new qba((byte) 29);
                                    wceVar.R0(objO3);
                                }
                                function17 = (Function0) objO3;
                                i16 = i11;
                            } else {
                                i16 = i11;
                                function17 = function7;
                            }
                            if (i15 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = new g4b((byte) 0);
                                    wceVar.R0(objO2);
                                }
                                function18 = (Function0) objO2;
                            } else {
                                function18 = function3;
                            }
                            if (i16 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new b7a((byte) 9);
                                    wceVar.R0(objO1);
                                }
                                function19 = (Function1) objO1;
                                i17 = i13;
                            } else {
                                i17 = i13;
                                function19 = function4;
                            }
                            if (i17 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new b7a((byte) 10);
                                    wceVar.R0(objO0);
                                }
                                function8 = (Function1) objO0;
                            }
                            if (n4bVar != null) {
                                if (n4bVar instanceof m4b) {
                                    wceVar.F0(-927784642);
                                    A(wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof k4b) {
                                    wceVar.F0(-927782391);
                                    o(((k4b) n4bVar).a, wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof l4b) {
                                    wceVar.F0(-927779581);
                                    z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                    wceVar.w(false);
                                }
                                function9 = function15;
                                function11 = function16;
                                function12 = function17;
                                function10 = function18;
                                function13 = function19;
                            }
                            throw yjx.p(wceVar, -927786457, false);
                        }
                        wceVar.w0();
                        function9 = function1;
                        function10 = function3;
                        function11 = function6;
                        function12 = function7;
                        function13 = function4;
                        function14 = function8;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                        }
                    }
                    i4 |= 24576;
                    i11 = i3 & 32;
                    if (i11 != 0) {
                        if ((196608 & i2) == 0) {
                            if (wceVar.j(function4)) {
                                i12 = 131072;
                            } else {
                                i12 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i4 |= i12;
                        }
                        i13 = i3 & 64;
                        if (i13 != 0) {
                            if ((1572864 & i2) == 0) {
                                function8 = function5;
                                if (wceVar.j(function8)) {
                                    i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                                } else {
                                    i14 = 524288;
                                }
                                i4 |= i14;
                            }
                            if ((i4 & 599187) != 599186) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (wceVar.t0(i4 & 1, z)) {
                                pk5Var = qk5.a;
                                if (i18 != 0) {
                                    objO5 = wceVar.o0();
                                    if (objO5 == pk5Var) {
                                        objO5 = new b7a((byte) 7);
                                        wceVar.R0(objO5);
                                    }
                                    function15 = (Function1) objO5;
                                    i15 = i9;
                                } else {
                                    i15 = i9;
                                    function15 = function1;
                                }
                                b2 = 8;
                                if (i5 != 0) {
                                    objO4 = wceVar.o0();
                                    if (objO4 == pk5Var) {
                                        objO4 = new b7a(b2);
                                        wceVar.R0(objO4);
                                    }
                                    function6 = (Function1) objO4;
                                }
                                function16 = function6;
                                if (i7 != 0) {
                                    objO3 = wceVar.o0();
                                    if (objO3 == pk5Var) {
                                        objO3 = new qba((byte) 29);
                                        wceVar.R0(objO3);
                                    }
                                    function17 = (Function0) objO3;
                                    i16 = i11;
                                } else {
                                    i16 = i11;
                                    function17 = function7;
                                }
                                if (i15 != 0) {
                                    objO2 = wceVar.o0();
                                    if (objO2 == pk5Var) {
                                        objO2 = new g4b((byte) 0);
                                        wceVar.R0(objO2);
                                    }
                                    function18 = (Function0) objO2;
                                } else {
                                    function18 = function3;
                                }
                                if (i16 != 0) {
                                    objO1 = wceVar.o0();
                                    if (objO1 == pk5Var) {
                                        objO1 = new b7a((byte) 9);
                                        wceVar.R0(objO1);
                                    }
                                    function19 = (Function1) objO1;
                                    i17 = i13;
                                } else {
                                    i17 = i13;
                                    function19 = function4;
                                }
                                if (i17 != 0) {
                                    objO0 = wceVar.o0();
                                    if (objO0 == pk5Var) {
                                        objO0 = new b7a((byte) 10);
                                        wceVar.R0(objO0);
                                    }
                                    function8 = (Function1) objO0;
                                }
                                if (n4bVar != null) {
                                    if (n4bVar instanceof m4b) {
                                        wceVar.F0(-927784642);
                                        A(wceVar, 0);
                                        wceVar.w(false);
                                    } else if (n4bVar instanceof k4b) {
                                        wceVar.F0(-927782391);
                                        o(((k4b) n4bVar).a, wceVar, 0);
                                        wceVar.w(false);
                                    } else if (n4bVar instanceof l4b) {
                                        wceVar.F0(-927779581);
                                        z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                        wceVar.w(false);
                                    }
                                    function9 = function15;
                                    function11 = function16;
                                    function12 = function17;
                                    function10 = function18;
                                    function13 = function19;
                                }
                                throw yjx.p(wceVar, -927786457, false);
                            }
                            wceVar.w0();
                            function9 = function1;
                            function10 = function3;
                            function11 = function6;
                            function12 = function7;
                            function13 = function4;
                            function14 = function8;
                            f6sVarE = wceVar.E();
                            if (f6sVarE != null) {
                                f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                            }
                        }
                        i4 |= 1572864;
                        function8 = function5;
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i4 & 1, z)) {
                            pk5Var = qk5.a;
                            if (i18 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == pk5Var) {
                                    objO5 = new b7a((byte) 7);
                                    wceVar.R0(objO5);
                                }
                                function15 = (Function1) objO5;
                                i15 = i9;
                            } else {
                                i15 = i9;
                                function15 = function1;
                            }
                            b2 = 8;
                            if (i5 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == pk5Var) {
                                    objO4 = new b7a(b2);
                                    wceVar.R0(objO4);
                                }
                                function6 = (Function1) objO4;
                            }
                            function16 = function6;
                            if (i7 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == pk5Var) {
                                    objO3 = new qba((byte) 29);
                                    wceVar.R0(objO3);
                                }
                                function17 = (Function0) objO3;
                                i16 = i11;
                            } else {
                                i16 = i11;
                                function17 = function7;
                            }
                            if (i15 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = new g4b((byte) 0);
                                    wceVar.R0(objO2);
                                }
                                function18 = (Function0) objO2;
                            } else {
                                function18 = function3;
                            }
                            if (i16 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new b7a((byte) 9);
                                    wceVar.R0(objO1);
                                }
                                function19 = (Function1) objO1;
                                i17 = i13;
                            } else {
                                i17 = i13;
                                function19 = function4;
                            }
                            if (i17 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new b7a((byte) 10);
                                    wceVar.R0(objO0);
                                }
                                function8 = (Function1) objO0;
                            }
                            if (n4bVar != null) {
                                if (n4bVar instanceof m4b) {
                                    wceVar.F0(-927784642);
                                    A(wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof k4b) {
                                    wceVar.F0(-927782391);
                                    o(((k4b) n4bVar).a, wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof l4b) {
                                    wceVar.F0(-927779581);
                                    z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                    wceVar.w(false);
                                }
                                function9 = function15;
                                function11 = function16;
                                function12 = function17;
                                function10 = function18;
                                function13 = function19;
                            }
                            throw yjx.p(wceVar, -927786457, false);
                        }
                        wceVar.w0();
                        function9 = function1;
                        function10 = function3;
                        function11 = function6;
                        function12 = function7;
                        function13 = function4;
                        function14 = function8;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                        }
                    }
                    i4 |= 196608;
                    i13 = i3 & 64;
                    if (i13 != 0) {
                        if ((1572864 & i2) == 0) {
                            function8 = function5;
                            if (wceVar.j(function8)) {
                                i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i14 = 524288;
                            }
                            i4 |= i14;
                        }
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i4 & 1, z)) {
                            pk5Var = qk5.a;
                            if (i18 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == pk5Var) {
                                    objO5 = new b7a((byte) 7);
                                    wceVar.R0(objO5);
                                }
                                function15 = (Function1) objO5;
                                i15 = i9;
                            } else {
                                i15 = i9;
                                function15 = function1;
                            }
                            b2 = 8;
                            if (i5 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == pk5Var) {
                                    objO4 = new b7a(b2);
                                    wceVar.R0(objO4);
                                }
                                function6 = (Function1) objO4;
                            }
                            function16 = function6;
                            if (i7 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == pk5Var) {
                                    objO3 = new qba((byte) 29);
                                    wceVar.R0(objO3);
                                }
                                function17 = (Function0) objO3;
                                i16 = i11;
                            } else {
                                i16 = i11;
                                function17 = function7;
                            }
                            if (i15 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = new g4b((byte) 0);
                                    wceVar.R0(objO2);
                                }
                                function18 = (Function0) objO2;
                            } else {
                                function18 = function3;
                            }
                            if (i16 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new b7a((byte) 9);
                                    wceVar.R0(objO1);
                                }
                                function19 = (Function1) objO1;
                                i17 = i13;
                            } else {
                                i17 = i13;
                                function19 = function4;
                            }
                            if (i17 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new b7a((byte) 10);
                                    wceVar.R0(objO0);
                                }
                                function8 = (Function1) objO0;
                            }
                            if (n4bVar != null) {
                                if (n4bVar instanceof m4b) {
                                    wceVar.F0(-927784642);
                                    A(wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof k4b) {
                                    wceVar.F0(-927782391);
                                    o(((k4b) n4bVar).a, wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof l4b) {
                                    wceVar.F0(-927779581);
                                    z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                    wceVar.w(false);
                                }
                                function9 = function15;
                                function11 = function16;
                                function12 = function17;
                                function10 = function18;
                                function13 = function19;
                            }
                            throw yjx.p(wceVar, -927786457, false);
                        }
                        wceVar.w0();
                        function9 = function1;
                        function10 = function3;
                        function11 = function6;
                        function12 = function7;
                        function13 = function4;
                        function14 = function8;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                        }
                    }
                    i4 |= 1572864;
                    function8 = function5;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 3072;
                function7 = function0;
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & 24576) == 0) {
                        if (wceVar.j(function3)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 32;
                    if (i11 != 0) {
                        if ((196608 & i2) == 0) {
                            if (wceVar.j(function4)) {
                                i12 = 131072;
                            } else {
                                i12 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i4 |= i12;
                        }
                        i13 = i3 & 64;
                        if (i13 != 0) {
                            if ((1572864 & i2) == 0) {
                                function8 = function5;
                                if (wceVar.j(function8)) {
                                    i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                                } else {
                                    i14 = 524288;
                                }
                                i4 |= i14;
                            }
                            if ((i4 & 599187) != 599186) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (wceVar.t0(i4 & 1, z)) {
                                pk5Var = qk5.a;
                                if (i18 != 0) {
                                    objO5 = wceVar.o0();
                                    if (objO5 == pk5Var) {
                                        objO5 = new b7a((byte) 7);
                                        wceVar.R0(objO5);
                                    }
                                    function15 = (Function1) objO5;
                                    i15 = i9;
                                } else {
                                    i15 = i9;
                                    function15 = function1;
                                }
                                b2 = 8;
                                if (i5 != 0) {
                                    objO4 = wceVar.o0();
                                    if (objO4 == pk5Var) {
                                        objO4 = new b7a(b2);
                                        wceVar.R0(objO4);
                                    }
                                    function6 = (Function1) objO4;
                                }
                                function16 = function6;
                                if (i7 != 0) {
                                    objO3 = wceVar.o0();
                                    if (objO3 == pk5Var) {
                                        objO3 = new qba((byte) 29);
                                        wceVar.R0(objO3);
                                    }
                                    function17 = (Function0) objO3;
                                    i16 = i11;
                                } else {
                                    i16 = i11;
                                    function17 = function7;
                                }
                                if (i15 != 0) {
                                    objO2 = wceVar.o0();
                                    if (objO2 == pk5Var) {
                                        objO2 = new g4b((byte) 0);
                                        wceVar.R0(objO2);
                                    }
                                    function18 = (Function0) objO2;
                                } else {
                                    function18 = function3;
                                }
                                if (i16 != 0) {
                                    objO1 = wceVar.o0();
                                    if (objO1 == pk5Var) {
                                        objO1 = new b7a((byte) 9);
                                        wceVar.R0(objO1);
                                    }
                                    function19 = (Function1) objO1;
                                    i17 = i13;
                                } else {
                                    i17 = i13;
                                    function19 = function4;
                                }
                                if (i17 != 0) {
                                    objO0 = wceVar.o0();
                                    if (objO0 == pk5Var) {
                                        objO0 = new b7a((byte) 10);
                                        wceVar.R0(objO0);
                                    }
                                    function8 = (Function1) objO0;
                                }
                                if (n4bVar != null) {
                                    if (n4bVar instanceof m4b) {
                                        wceVar.F0(-927784642);
                                        A(wceVar, 0);
                                        wceVar.w(false);
                                    } else if (n4bVar instanceof k4b) {
                                        wceVar.F0(-927782391);
                                        o(((k4b) n4bVar).a, wceVar, 0);
                                        wceVar.w(false);
                                    } else if (n4bVar instanceof l4b) {
                                        wceVar.F0(-927779581);
                                        z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                        wceVar.w(false);
                                    }
                                    function9 = function15;
                                    function11 = function16;
                                    function12 = function17;
                                    function10 = function18;
                                    function13 = function19;
                                }
                                throw yjx.p(wceVar, -927786457, false);
                            }
                            wceVar.w0();
                            function9 = function1;
                            function10 = function3;
                            function11 = function6;
                            function12 = function7;
                            function13 = function4;
                            function14 = function8;
                            f6sVarE = wceVar.E();
                            if (f6sVarE != null) {
                                f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                            }
                        }
                        i4 |= 1572864;
                        function8 = function5;
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i4 & 1, z)) {
                            pk5Var = qk5.a;
                            if (i18 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == pk5Var) {
                                    objO5 = new b7a((byte) 7);
                                    wceVar.R0(objO5);
                                }
                                function15 = (Function1) objO5;
                                i15 = i9;
                            } else {
                                i15 = i9;
                                function15 = function1;
                            }
                            b2 = 8;
                            if (i5 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == pk5Var) {
                                    objO4 = new b7a(b2);
                                    wceVar.R0(objO4);
                                }
                                function6 = (Function1) objO4;
                            }
                            function16 = function6;
                            if (i7 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == pk5Var) {
                                    objO3 = new qba((byte) 29);
                                    wceVar.R0(objO3);
                                }
                                function17 = (Function0) objO3;
                                i16 = i11;
                            } else {
                                i16 = i11;
                                function17 = function7;
                            }
                            if (i15 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = new g4b((byte) 0);
                                    wceVar.R0(objO2);
                                }
                                function18 = (Function0) objO2;
                            } else {
                                function18 = function3;
                            }
                            if (i16 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new b7a((byte) 9);
                                    wceVar.R0(objO1);
                                }
                                function19 = (Function1) objO1;
                                i17 = i13;
                            } else {
                                i17 = i13;
                                function19 = function4;
                            }
                            if (i17 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new b7a((byte) 10);
                                    wceVar.R0(objO0);
                                }
                                function8 = (Function1) objO0;
                            }
                            if (n4bVar != null) {
                                if (n4bVar instanceof m4b) {
                                    wceVar.F0(-927784642);
                                    A(wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof k4b) {
                                    wceVar.F0(-927782391);
                                    o(((k4b) n4bVar).a, wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof l4b) {
                                    wceVar.F0(-927779581);
                                    z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                    wceVar.w(false);
                                }
                                function9 = function15;
                                function11 = function16;
                                function12 = function17;
                                function10 = function18;
                                function13 = function19;
                            }
                            throw yjx.p(wceVar, -927786457, false);
                        }
                        wceVar.w0();
                        function9 = function1;
                        function10 = function3;
                        function11 = function6;
                        function12 = function7;
                        function13 = function4;
                        function14 = function8;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                        }
                    }
                    i4 |= 196608;
                    i13 = i3 & 64;
                    if (i13 != 0) {
                        if ((1572864 & i2) == 0) {
                            function8 = function5;
                            if (wceVar.j(function8)) {
                                i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i14 = 524288;
                            }
                            i4 |= i14;
                        }
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i4 & 1, z)) {
                            pk5Var = qk5.a;
                            if (i18 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == pk5Var) {
                                    objO5 = new b7a((byte) 7);
                                    wceVar.R0(objO5);
                                }
                                function15 = (Function1) objO5;
                                i15 = i9;
                            } else {
                                i15 = i9;
                                function15 = function1;
                            }
                            b2 = 8;
                            if (i5 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == pk5Var) {
                                    objO4 = new b7a(b2);
                                    wceVar.R0(objO4);
                                }
                                function6 = (Function1) objO4;
                            }
                            function16 = function6;
                            if (i7 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == pk5Var) {
                                    objO3 = new qba((byte) 29);
                                    wceVar.R0(objO3);
                                }
                                function17 = (Function0) objO3;
                                i16 = i11;
                            } else {
                                i16 = i11;
                                function17 = function7;
                            }
                            if (i15 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = new g4b((byte) 0);
                                    wceVar.R0(objO2);
                                }
                                function18 = (Function0) objO2;
                            } else {
                                function18 = function3;
                            }
                            if (i16 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new b7a((byte) 9);
                                    wceVar.R0(objO1);
                                }
                                function19 = (Function1) objO1;
                                i17 = i13;
                            } else {
                                i17 = i13;
                                function19 = function4;
                            }
                            if (i17 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new b7a((byte) 10);
                                    wceVar.R0(objO0);
                                }
                                function8 = (Function1) objO0;
                            }
                            if (n4bVar != null) {
                                if (n4bVar instanceof m4b) {
                                    wceVar.F0(-927784642);
                                    A(wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof k4b) {
                                    wceVar.F0(-927782391);
                                    o(((k4b) n4bVar).a, wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof l4b) {
                                    wceVar.F0(-927779581);
                                    z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                    wceVar.w(false);
                                }
                                function9 = function15;
                                function11 = function16;
                                function12 = function17;
                                function10 = function18;
                                function13 = function19;
                            }
                            throw yjx.p(wceVar, -927786457, false);
                        }
                        wceVar.w0();
                        function9 = function1;
                        function10 = function3;
                        function11 = function6;
                        function12 = function7;
                        function13 = function4;
                        function14 = function8;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                        }
                    }
                    i4 |= 1572864;
                    function8 = function5;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 24576;
                i11 = i3 & 32;
                if (i11 != 0) {
                    if ((196608 & i2) == 0) {
                        if (wceVar.j(function4)) {
                            i12 = 131072;
                        } else {
                            i12 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i12;
                    }
                    i13 = i3 & 64;
                    if (i13 != 0) {
                        if ((1572864 & i2) == 0) {
                            function8 = function5;
                            if (wceVar.j(function8)) {
                                i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i14 = 524288;
                            }
                            i4 |= i14;
                        }
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i4 & 1, z)) {
                            pk5Var = qk5.a;
                            if (i18 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == pk5Var) {
                                    objO5 = new b7a((byte) 7);
                                    wceVar.R0(objO5);
                                }
                                function15 = (Function1) objO5;
                                i15 = i9;
                            } else {
                                i15 = i9;
                                function15 = function1;
                            }
                            b2 = 8;
                            if (i5 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == pk5Var) {
                                    objO4 = new b7a(b2);
                                    wceVar.R0(objO4);
                                }
                                function6 = (Function1) objO4;
                            }
                            function16 = function6;
                            if (i7 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == pk5Var) {
                                    objO3 = new qba((byte) 29);
                                    wceVar.R0(objO3);
                                }
                                function17 = (Function0) objO3;
                                i16 = i11;
                            } else {
                                i16 = i11;
                                function17 = function7;
                            }
                            if (i15 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = new g4b((byte) 0);
                                    wceVar.R0(objO2);
                                }
                                function18 = (Function0) objO2;
                            } else {
                                function18 = function3;
                            }
                            if (i16 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new b7a((byte) 9);
                                    wceVar.R0(objO1);
                                }
                                function19 = (Function1) objO1;
                                i17 = i13;
                            } else {
                                i17 = i13;
                                function19 = function4;
                            }
                            if (i17 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new b7a((byte) 10);
                                    wceVar.R0(objO0);
                                }
                                function8 = (Function1) objO0;
                            }
                            if (n4bVar != null) {
                                if (n4bVar instanceof m4b) {
                                    wceVar.F0(-927784642);
                                    A(wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof k4b) {
                                    wceVar.F0(-927782391);
                                    o(((k4b) n4bVar).a, wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof l4b) {
                                    wceVar.F0(-927779581);
                                    z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                    wceVar.w(false);
                                }
                                function9 = function15;
                                function11 = function16;
                                function12 = function17;
                                function10 = function18;
                                function13 = function19;
                            }
                            throw yjx.p(wceVar, -927786457, false);
                        }
                        wceVar.w0();
                        function9 = function1;
                        function10 = function3;
                        function11 = function6;
                        function12 = function7;
                        function13 = function4;
                        function14 = function8;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                        }
                    }
                    i4 |= 1572864;
                    function8 = function5;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 196608;
                i13 = i3 & 64;
                if (i13 != 0) {
                    if ((1572864 & i2) == 0) {
                        function8 = function5;
                        if (wceVar.j(function8)) {
                            i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i14 = 524288;
                        }
                        i4 |= i14;
                    }
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 1572864;
                function8 = function5;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    pk5Var = qk5.a;
                    if (i18 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new b7a((byte) 7);
                            wceVar.R0(objO5);
                        }
                        function15 = (Function1) objO5;
                        i15 = i9;
                    } else {
                        i15 = i9;
                        function15 = function1;
                    }
                    b2 = 8;
                    if (i5 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new b7a(b2);
                            wceVar.R0(objO4);
                        }
                        function6 = (Function1) objO4;
                    }
                    function16 = function6;
                    if (i7 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qba((byte) 29);
                            wceVar.R0(objO3);
                        }
                        function17 = (Function0) objO3;
                        i16 = i11;
                    } else {
                        i16 = i11;
                        function17 = function7;
                    }
                    if (i15 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new g4b((byte) 0);
                            wceVar.R0(objO2);
                        }
                        function18 = (Function0) objO2;
                    } else {
                        function18 = function3;
                    }
                    if (i16 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new b7a((byte) 9);
                            wceVar.R0(objO1);
                        }
                        function19 = (Function1) objO1;
                        i17 = i13;
                    } else {
                        i17 = i13;
                        function19 = function4;
                    }
                    if (i17 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new b7a((byte) 10);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function1) objO0;
                    }
                    if (n4bVar != null) {
                        if (n4bVar instanceof m4b) {
                            wceVar.F0(-927784642);
                            A(wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof k4b) {
                            wceVar.F0(-927782391);
                            o(((k4b) n4bVar).a, wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof l4b) {
                            wceVar.F0(-927779581);
                            z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                            wceVar.w(false);
                        }
                        function9 = function15;
                        function11 = function16;
                        function12 = function17;
                        function10 = function18;
                        function13 = function19;
                    }
                    throw yjx.p(wceVar, -927786457, false);
                }
                wceVar.w0();
                function9 = function1;
                function10 = function3;
                function11 = function6;
                function12 = function7;
                function13 = function4;
                function14 = function8;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                }
            }
            i4 |= 384;
            function6 = function2;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 3072) == 0) {
                    function7 = function0;
                    if (wceVar.j(function7)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & 24576) == 0) {
                        if (wceVar.j(function3)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 32;
                    if (i11 != 0) {
                        if ((196608 & i2) == 0) {
                            if (wceVar.j(function4)) {
                                i12 = 131072;
                            } else {
                                i12 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i4 |= i12;
                        }
                        i13 = i3 & 64;
                        if (i13 != 0) {
                            if ((1572864 & i2) == 0) {
                                function8 = function5;
                                if (wceVar.j(function8)) {
                                    i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                                } else {
                                    i14 = 524288;
                                }
                                i4 |= i14;
                            }
                            if ((i4 & 599187) != 599186) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (wceVar.t0(i4 & 1, z)) {
                                pk5Var = qk5.a;
                                if (i18 != 0) {
                                    objO5 = wceVar.o0();
                                    if (objO5 == pk5Var) {
                                        objO5 = new b7a((byte) 7);
                                        wceVar.R0(objO5);
                                    }
                                    function15 = (Function1) objO5;
                                    i15 = i9;
                                } else {
                                    i15 = i9;
                                    function15 = function1;
                                }
                                b2 = 8;
                                if (i5 != 0) {
                                    objO4 = wceVar.o0();
                                    if (objO4 == pk5Var) {
                                        objO4 = new b7a(b2);
                                        wceVar.R0(objO4);
                                    }
                                    function6 = (Function1) objO4;
                                }
                                function16 = function6;
                                if (i7 != 0) {
                                    objO3 = wceVar.o0();
                                    if (objO3 == pk5Var) {
                                        objO3 = new qba((byte) 29);
                                        wceVar.R0(objO3);
                                    }
                                    function17 = (Function0) objO3;
                                    i16 = i11;
                                } else {
                                    i16 = i11;
                                    function17 = function7;
                                }
                                if (i15 != 0) {
                                    objO2 = wceVar.o0();
                                    if (objO2 == pk5Var) {
                                        objO2 = new g4b((byte) 0);
                                        wceVar.R0(objO2);
                                    }
                                    function18 = (Function0) objO2;
                                } else {
                                    function18 = function3;
                                }
                                if (i16 != 0) {
                                    objO1 = wceVar.o0();
                                    if (objO1 == pk5Var) {
                                        objO1 = new b7a((byte) 9);
                                        wceVar.R0(objO1);
                                    }
                                    function19 = (Function1) objO1;
                                    i17 = i13;
                                } else {
                                    i17 = i13;
                                    function19 = function4;
                                }
                                if (i17 != 0) {
                                    objO0 = wceVar.o0();
                                    if (objO0 == pk5Var) {
                                        objO0 = new b7a((byte) 10);
                                        wceVar.R0(objO0);
                                    }
                                    function8 = (Function1) objO0;
                                }
                                if (n4bVar != null) {
                                    if (n4bVar instanceof m4b) {
                                        wceVar.F0(-927784642);
                                        A(wceVar, 0);
                                        wceVar.w(false);
                                    } else if (n4bVar instanceof k4b) {
                                        wceVar.F0(-927782391);
                                        o(((k4b) n4bVar).a, wceVar, 0);
                                        wceVar.w(false);
                                    } else if (n4bVar instanceof l4b) {
                                        wceVar.F0(-927779581);
                                        z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                        wceVar.w(false);
                                    }
                                    function9 = function15;
                                    function11 = function16;
                                    function12 = function17;
                                    function10 = function18;
                                    function13 = function19;
                                }
                                throw yjx.p(wceVar, -927786457, false);
                            }
                            wceVar.w0();
                            function9 = function1;
                            function10 = function3;
                            function11 = function6;
                            function12 = function7;
                            function13 = function4;
                            function14 = function8;
                            f6sVarE = wceVar.E();
                            if (f6sVarE != null) {
                                f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                            }
                        }
                        i4 |= 1572864;
                        function8 = function5;
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i4 & 1, z)) {
                            pk5Var = qk5.a;
                            if (i18 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == pk5Var) {
                                    objO5 = new b7a((byte) 7);
                                    wceVar.R0(objO5);
                                }
                                function15 = (Function1) objO5;
                                i15 = i9;
                            } else {
                                i15 = i9;
                                function15 = function1;
                            }
                            b2 = 8;
                            if (i5 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == pk5Var) {
                                    objO4 = new b7a(b2);
                                    wceVar.R0(objO4);
                                }
                                function6 = (Function1) objO4;
                            }
                            function16 = function6;
                            if (i7 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == pk5Var) {
                                    objO3 = new qba((byte) 29);
                                    wceVar.R0(objO3);
                                }
                                function17 = (Function0) objO3;
                                i16 = i11;
                            } else {
                                i16 = i11;
                                function17 = function7;
                            }
                            if (i15 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = new g4b((byte) 0);
                                    wceVar.R0(objO2);
                                }
                                function18 = (Function0) objO2;
                            } else {
                                function18 = function3;
                            }
                            if (i16 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new b7a((byte) 9);
                                    wceVar.R0(objO1);
                                }
                                function19 = (Function1) objO1;
                                i17 = i13;
                            } else {
                                i17 = i13;
                                function19 = function4;
                            }
                            if (i17 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new b7a((byte) 10);
                                    wceVar.R0(objO0);
                                }
                                function8 = (Function1) objO0;
                            }
                            if (n4bVar != null) {
                                if (n4bVar instanceof m4b) {
                                    wceVar.F0(-927784642);
                                    A(wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof k4b) {
                                    wceVar.F0(-927782391);
                                    o(((k4b) n4bVar).a, wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof l4b) {
                                    wceVar.F0(-927779581);
                                    z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                    wceVar.w(false);
                                }
                                function9 = function15;
                                function11 = function16;
                                function12 = function17;
                                function10 = function18;
                                function13 = function19;
                            }
                            throw yjx.p(wceVar, -927786457, false);
                        }
                        wceVar.w0();
                        function9 = function1;
                        function10 = function3;
                        function11 = function6;
                        function12 = function7;
                        function13 = function4;
                        function14 = function8;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                        }
                    }
                    i4 |= 196608;
                    i13 = i3 & 64;
                    if (i13 != 0) {
                        if ((1572864 & i2) == 0) {
                            function8 = function5;
                            if (wceVar.j(function8)) {
                                i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i14 = 524288;
                            }
                            i4 |= i14;
                        }
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i4 & 1, z)) {
                            pk5Var = qk5.a;
                            if (i18 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == pk5Var) {
                                    objO5 = new b7a((byte) 7);
                                    wceVar.R0(objO5);
                                }
                                function15 = (Function1) objO5;
                                i15 = i9;
                            } else {
                                i15 = i9;
                                function15 = function1;
                            }
                            b2 = 8;
                            if (i5 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == pk5Var) {
                                    objO4 = new b7a(b2);
                                    wceVar.R0(objO4);
                                }
                                function6 = (Function1) objO4;
                            }
                            function16 = function6;
                            if (i7 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == pk5Var) {
                                    objO3 = new qba((byte) 29);
                                    wceVar.R0(objO3);
                                }
                                function17 = (Function0) objO3;
                                i16 = i11;
                            } else {
                                i16 = i11;
                                function17 = function7;
                            }
                            if (i15 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = new g4b((byte) 0);
                                    wceVar.R0(objO2);
                                }
                                function18 = (Function0) objO2;
                            } else {
                                function18 = function3;
                            }
                            if (i16 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new b7a((byte) 9);
                                    wceVar.R0(objO1);
                                }
                                function19 = (Function1) objO1;
                                i17 = i13;
                            } else {
                                i17 = i13;
                                function19 = function4;
                            }
                            if (i17 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new b7a((byte) 10);
                                    wceVar.R0(objO0);
                                }
                                function8 = (Function1) objO0;
                            }
                            if (n4bVar != null) {
                                if (n4bVar instanceof m4b) {
                                    wceVar.F0(-927784642);
                                    A(wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof k4b) {
                                    wceVar.F0(-927782391);
                                    o(((k4b) n4bVar).a, wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof l4b) {
                                    wceVar.F0(-927779581);
                                    z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                    wceVar.w(false);
                                }
                                function9 = function15;
                                function11 = function16;
                                function12 = function17;
                                function10 = function18;
                                function13 = function19;
                            }
                            throw yjx.p(wceVar, -927786457, false);
                        }
                        wceVar.w0();
                        function9 = function1;
                        function10 = function3;
                        function11 = function6;
                        function12 = function7;
                        function13 = function4;
                        function14 = function8;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                        }
                    }
                    i4 |= 1572864;
                    function8 = function5;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 24576;
                i11 = i3 & 32;
                if (i11 != 0) {
                    if ((196608 & i2) == 0) {
                        if (wceVar.j(function4)) {
                            i12 = 131072;
                        } else {
                            i12 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i12;
                    }
                    i13 = i3 & 64;
                    if (i13 != 0) {
                        if ((1572864 & i2) == 0) {
                            function8 = function5;
                            if (wceVar.j(function8)) {
                                i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i14 = 524288;
                            }
                            i4 |= i14;
                        }
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i4 & 1, z)) {
                            pk5Var = qk5.a;
                            if (i18 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == pk5Var) {
                                    objO5 = new b7a((byte) 7);
                                    wceVar.R0(objO5);
                                }
                                function15 = (Function1) objO5;
                                i15 = i9;
                            } else {
                                i15 = i9;
                                function15 = function1;
                            }
                            b2 = 8;
                            if (i5 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == pk5Var) {
                                    objO4 = new b7a(b2);
                                    wceVar.R0(objO4);
                                }
                                function6 = (Function1) objO4;
                            }
                            function16 = function6;
                            if (i7 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == pk5Var) {
                                    objO3 = new qba((byte) 29);
                                    wceVar.R0(objO3);
                                }
                                function17 = (Function0) objO3;
                                i16 = i11;
                            } else {
                                i16 = i11;
                                function17 = function7;
                            }
                            if (i15 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = new g4b((byte) 0);
                                    wceVar.R0(objO2);
                                }
                                function18 = (Function0) objO2;
                            } else {
                                function18 = function3;
                            }
                            if (i16 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new b7a((byte) 9);
                                    wceVar.R0(objO1);
                                }
                                function19 = (Function1) objO1;
                                i17 = i13;
                            } else {
                                i17 = i13;
                                function19 = function4;
                            }
                            if (i17 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new b7a((byte) 10);
                                    wceVar.R0(objO0);
                                }
                                function8 = (Function1) objO0;
                            }
                            if (n4bVar != null) {
                                if (n4bVar instanceof m4b) {
                                    wceVar.F0(-927784642);
                                    A(wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof k4b) {
                                    wceVar.F0(-927782391);
                                    o(((k4b) n4bVar).a, wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof l4b) {
                                    wceVar.F0(-927779581);
                                    z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                    wceVar.w(false);
                                }
                                function9 = function15;
                                function11 = function16;
                                function12 = function17;
                                function10 = function18;
                                function13 = function19;
                            }
                            throw yjx.p(wceVar, -927786457, false);
                        }
                        wceVar.w0();
                        function9 = function1;
                        function10 = function3;
                        function11 = function6;
                        function12 = function7;
                        function13 = function4;
                        function14 = function8;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                        }
                    }
                    i4 |= 1572864;
                    function8 = function5;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 196608;
                i13 = i3 & 64;
                if (i13 != 0) {
                    if ((1572864 & i2) == 0) {
                        function8 = function5;
                        if (wceVar.j(function8)) {
                            i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i14 = 524288;
                        }
                        i4 |= i14;
                    }
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 1572864;
                function8 = function5;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    pk5Var = qk5.a;
                    if (i18 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new b7a((byte) 7);
                            wceVar.R0(objO5);
                        }
                        function15 = (Function1) objO5;
                        i15 = i9;
                    } else {
                        i15 = i9;
                        function15 = function1;
                    }
                    b2 = 8;
                    if (i5 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new b7a(b2);
                            wceVar.R0(objO4);
                        }
                        function6 = (Function1) objO4;
                    }
                    function16 = function6;
                    if (i7 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qba((byte) 29);
                            wceVar.R0(objO3);
                        }
                        function17 = (Function0) objO3;
                        i16 = i11;
                    } else {
                        i16 = i11;
                        function17 = function7;
                    }
                    if (i15 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new g4b((byte) 0);
                            wceVar.R0(objO2);
                        }
                        function18 = (Function0) objO2;
                    } else {
                        function18 = function3;
                    }
                    if (i16 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new b7a((byte) 9);
                            wceVar.R0(objO1);
                        }
                        function19 = (Function1) objO1;
                        i17 = i13;
                    } else {
                        i17 = i13;
                        function19 = function4;
                    }
                    if (i17 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new b7a((byte) 10);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function1) objO0;
                    }
                    if (n4bVar != null) {
                        if (n4bVar instanceof m4b) {
                            wceVar.F0(-927784642);
                            A(wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof k4b) {
                            wceVar.F0(-927782391);
                            o(((k4b) n4bVar).a, wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof l4b) {
                            wceVar.F0(-927779581);
                            z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                            wceVar.w(false);
                        }
                        function9 = function15;
                        function11 = function16;
                        function12 = function17;
                        function10 = function18;
                        function13 = function19;
                    }
                    throw yjx.p(wceVar, -927786457, false);
                }
                wceVar.w0();
                function9 = function1;
                function10 = function3;
                function11 = function6;
                function12 = function7;
                function13 = function4;
                function14 = function8;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                }
            }
            i4 |= 3072;
            function7 = function0;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & 24576) == 0) {
                    if (wceVar.j(function3)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 32;
                if (i11 != 0) {
                    if ((196608 & i2) == 0) {
                        if (wceVar.j(function4)) {
                            i12 = 131072;
                        } else {
                            i12 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i12;
                    }
                    i13 = i3 & 64;
                    if (i13 != 0) {
                        if ((1572864 & i2) == 0) {
                            function8 = function5;
                            if (wceVar.j(function8)) {
                                i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i14 = 524288;
                            }
                            i4 |= i14;
                        }
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i4 & 1, z)) {
                            pk5Var = qk5.a;
                            if (i18 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == pk5Var) {
                                    objO5 = new b7a((byte) 7);
                                    wceVar.R0(objO5);
                                }
                                function15 = (Function1) objO5;
                                i15 = i9;
                            } else {
                                i15 = i9;
                                function15 = function1;
                            }
                            b2 = 8;
                            if (i5 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == pk5Var) {
                                    objO4 = new b7a(b2);
                                    wceVar.R0(objO4);
                                }
                                function6 = (Function1) objO4;
                            }
                            function16 = function6;
                            if (i7 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == pk5Var) {
                                    objO3 = new qba((byte) 29);
                                    wceVar.R0(objO3);
                                }
                                function17 = (Function0) objO3;
                                i16 = i11;
                            } else {
                                i16 = i11;
                                function17 = function7;
                            }
                            if (i15 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = new g4b((byte) 0);
                                    wceVar.R0(objO2);
                                }
                                function18 = (Function0) objO2;
                            } else {
                                function18 = function3;
                            }
                            if (i16 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new b7a((byte) 9);
                                    wceVar.R0(objO1);
                                }
                                function19 = (Function1) objO1;
                                i17 = i13;
                            } else {
                                i17 = i13;
                                function19 = function4;
                            }
                            if (i17 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new b7a((byte) 10);
                                    wceVar.R0(objO0);
                                }
                                function8 = (Function1) objO0;
                            }
                            if (n4bVar != null) {
                                if (n4bVar instanceof m4b) {
                                    wceVar.F0(-927784642);
                                    A(wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof k4b) {
                                    wceVar.F0(-927782391);
                                    o(((k4b) n4bVar).a, wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof l4b) {
                                    wceVar.F0(-927779581);
                                    z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                    wceVar.w(false);
                                }
                                function9 = function15;
                                function11 = function16;
                                function12 = function17;
                                function10 = function18;
                                function13 = function19;
                            }
                            throw yjx.p(wceVar, -927786457, false);
                        }
                        wceVar.w0();
                        function9 = function1;
                        function10 = function3;
                        function11 = function6;
                        function12 = function7;
                        function13 = function4;
                        function14 = function8;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                        }
                    }
                    i4 |= 1572864;
                    function8 = function5;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 196608;
                i13 = i3 & 64;
                if (i13 != 0) {
                    if ((1572864 & i2) == 0) {
                        function8 = function5;
                        if (wceVar.j(function8)) {
                            i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i14 = 524288;
                        }
                        i4 |= i14;
                    }
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 1572864;
                function8 = function5;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    pk5Var = qk5.a;
                    if (i18 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new b7a((byte) 7);
                            wceVar.R0(objO5);
                        }
                        function15 = (Function1) objO5;
                        i15 = i9;
                    } else {
                        i15 = i9;
                        function15 = function1;
                    }
                    b2 = 8;
                    if (i5 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new b7a(b2);
                            wceVar.R0(objO4);
                        }
                        function6 = (Function1) objO4;
                    }
                    function16 = function6;
                    if (i7 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qba((byte) 29);
                            wceVar.R0(objO3);
                        }
                        function17 = (Function0) objO3;
                        i16 = i11;
                    } else {
                        i16 = i11;
                        function17 = function7;
                    }
                    if (i15 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new g4b((byte) 0);
                            wceVar.R0(objO2);
                        }
                        function18 = (Function0) objO2;
                    } else {
                        function18 = function3;
                    }
                    if (i16 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new b7a((byte) 9);
                            wceVar.R0(objO1);
                        }
                        function19 = (Function1) objO1;
                        i17 = i13;
                    } else {
                        i17 = i13;
                        function19 = function4;
                    }
                    if (i17 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new b7a((byte) 10);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function1) objO0;
                    }
                    if (n4bVar != null) {
                        if (n4bVar instanceof m4b) {
                            wceVar.F0(-927784642);
                            A(wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof k4b) {
                            wceVar.F0(-927782391);
                            o(((k4b) n4bVar).a, wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof l4b) {
                            wceVar.F0(-927779581);
                            z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                            wceVar.w(false);
                        }
                        function9 = function15;
                        function11 = function16;
                        function12 = function17;
                        function10 = function18;
                        function13 = function19;
                    }
                    throw yjx.p(wceVar, -927786457, false);
                }
                wceVar.w0();
                function9 = function1;
                function10 = function3;
                function11 = function6;
                function12 = function7;
                function13 = function4;
                function14 = function8;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                }
            }
            i4 |= 24576;
            i11 = i3 & 32;
            if (i11 != 0) {
                if ((196608 & i2) == 0) {
                    if (wceVar.j(function4)) {
                        i12 = 131072;
                    } else {
                        i12 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 64;
                if (i13 != 0) {
                    if ((1572864 & i2) == 0) {
                        function8 = function5;
                        if (wceVar.j(function8)) {
                            i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i14 = 524288;
                        }
                        i4 |= i14;
                    }
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 1572864;
                function8 = function5;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    pk5Var = qk5.a;
                    if (i18 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new b7a((byte) 7);
                            wceVar.R0(objO5);
                        }
                        function15 = (Function1) objO5;
                        i15 = i9;
                    } else {
                        i15 = i9;
                        function15 = function1;
                    }
                    b2 = 8;
                    if (i5 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new b7a(b2);
                            wceVar.R0(objO4);
                        }
                        function6 = (Function1) objO4;
                    }
                    function16 = function6;
                    if (i7 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qba((byte) 29);
                            wceVar.R0(objO3);
                        }
                        function17 = (Function0) objO3;
                        i16 = i11;
                    } else {
                        i16 = i11;
                        function17 = function7;
                    }
                    if (i15 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new g4b((byte) 0);
                            wceVar.R0(objO2);
                        }
                        function18 = (Function0) objO2;
                    } else {
                        function18 = function3;
                    }
                    if (i16 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new b7a((byte) 9);
                            wceVar.R0(objO1);
                        }
                        function19 = (Function1) objO1;
                        i17 = i13;
                    } else {
                        i17 = i13;
                        function19 = function4;
                    }
                    if (i17 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new b7a((byte) 10);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function1) objO0;
                    }
                    if (n4bVar != null) {
                        if (n4bVar instanceof m4b) {
                            wceVar.F0(-927784642);
                            A(wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof k4b) {
                            wceVar.F0(-927782391);
                            o(((k4b) n4bVar).a, wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof l4b) {
                            wceVar.F0(-927779581);
                            z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                            wceVar.w(false);
                        }
                        function9 = function15;
                        function11 = function16;
                        function12 = function17;
                        function10 = function18;
                        function13 = function19;
                    }
                    throw yjx.p(wceVar, -927786457, false);
                }
                wceVar.w0();
                function9 = function1;
                function10 = function3;
                function11 = function6;
                function12 = function7;
                function13 = function4;
                function14 = function8;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                }
            }
            i4 |= 196608;
            i13 = i3 & 64;
            if (i13 != 0) {
                if ((1572864 & i2) == 0) {
                    function8 = function5;
                    if (wceVar.j(function8)) {
                        i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i14 = 524288;
                    }
                    i4 |= i14;
                }
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    pk5Var = qk5.a;
                    if (i18 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new b7a((byte) 7);
                            wceVar.R0(objO5);
                        }
                        function15 = (Function1) objO5;
                        i15 = i9;
                    } else {
                        i15 = i9;
                        function15 = function1;
                    }
                    b2 = 8;
                    if (i5 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new b7a(b2);
                            wceVar.R0(objO4);
                        }
                        function6 = (Function1) objO4;
                    }
                    function16 = function6;
                    if (i7 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qba((byte) 29);
                            wceVar.R0(objO3);
                        }
                        function17 = (Function0) objO3;
                        i16 = i11;
                    } else {
                        i16 = i11;
                        function17 = function7;
                    }
                    if (i15 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new g4b((byte) 0);
                            wceVar.R0(objO2);
                        }
                        function18 = (Function0) objO2;
                    } else {
                        function18 = function3;
                    }
                    if (i16 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new b7a((byte) 9);
                            wceVar.R0(objO1);
                        }
                        function19 = (Function1) objO1;
                        i17 = i13;
                    } else {
                        i17 = i13;
                        function19 = function4;
                    }
                    if (i17 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new b7a((byte) 10);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function1) objO0;
                    }
                    if (n4bVar != null) {
                        if (n4bVar instanceof m4b) {
                            wceVar.F0(-927784642);
                            A(wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof k4b) {
                            wceVar.F0(-927782391);
                            o(((k4b) n4bVar).a, wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof l4b) {
                            wceVar.F0(-927779581);
                            z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                            wceVar.w(false);
                        }
                        function9 = function15;
                        function11 = function16;
                        function12 = function17;
                        function10 = function18;
                        function13 = function19;
                    }
                    throw yjx.p(wceVar, -927786457, false);
                }
                wceVar.w0();
                function9 = function1;
                function10 = function3;
                function11 = function6;
                function12 = function7;
                function13 = function4;
                function14 = function8;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                }
            }
            i4 |= 1572864;
            function8 = function5;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                pk5Var = qk5.a;
                if (i18 != 0) {
                    objO5 = wceVar.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new b7a((byte) 7);
                        wceVar.R0(objO5);
                    }
                    function15 = (Function1) objO5;
                    i15 = i9;
                } else {
                    i15 = i9;
                    function15 = function1;
                }
                b2 = 8;
                if (i5 != 0) {
                    objO4 = wceVar.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new b7a(b2);
                        wceVar.R0(objO4);
                    }
                    function6 = (Function1) objO4;
                }
                function16 = function6;
                if (i7 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new qba((byte) 29);
                        wceVar.R0(objO3);
                    }
                    function17 = (Function0) objO3;
                    i16 = i11;
                } else {
                    i16 = i11;
                    function17 = function7;
                }
                if (i15 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new g4b((byte) 0);
                        wceVar.R0(objO2);
                    }
                    function18 = (Function0) objO2;
                } else {
                    function18 = function3;
                }
                if (i16 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new b7a((byte) 9);
                        wceVar.R0(objO1);
                    }
                    function19 = (Function1) objO1;
                    i17 = i13;
                } else {
                    i17 = i13;
                    function19 = function4;
                }
                if (i17 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new b7a((byte) 10);
                        wceVar.R0(objO0);
                    }
                    function8 = (Function1) objO0;
                }
                if (n4bVar != null) {
                    if (n4bVar instanceof m4b) {
                        wceVar.F0(-927784642);
                        A(wceVar, 0);
                        wceVar.w(false);
                    } else if (n4bVar instanceof k4b) {
                        wceVar.F0(-927782391);
                        o(((k4b) n4bVar).a, wceVar, 0);
                        wceVar.w(false);
                    } else if (n4bVar instanceof l4b) {
                        wceVar.F0(-927779581);
                        z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                        wceVar.w(false);
                    }
                    function9 = function15;
                    function11 = function16;
                    function12 = function17;
                    function10 = function18;
                    function13 = function19;
                }
                throw yjx.p(wceVar, -927786457, false);
            }
            wceVar.w0();
            function9 = function1;
            function10 = function3;
            function11 = function6;
            function12 = function7;
            function13 = function4;
            function14 = function8;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
            }
        }
        i4 |= 48;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                function6 = function2;
                if (wceVar.j(function6)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 3072) == 0) {
                    function7 = function0;
                    if (wceVar.j(function7)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & 24576) == 0) {
                        if (wceVar.j(function3)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 32;
                    if (i11 != 0) {
                        if ((196608 & i2) == 0) {
                            if (wceVar.j(function4)) {
                                i12 = 131072;
                            } else {
                                i12 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i4 |= i12;
                        }
                        i13 = i3 & 64;
                        if (i13 != 0) {
                            if ((1572864 & i2) == 0) {
                                function8 = function5;
                                if (wceVar.j(function8)) {
                                    i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                                } else {
                                    i14 = 524288;
                                }
                                i4 |= i14;
                            }
                            if ((i4 & 599187) != 599186) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (wceVar.t0(i4 & 1, z)) {
                                pk5Var = qk5.a;
                                if (i18 != 0) {
                                    objO5 = wceVar.o0();
                                    if (objO5 == pk5Var) {
                                        objO5 = new b7a((byte) 7);
                                        wceVar.R0(objO5);
                                    }
                                    function15 = (Function1) objO5;
                                    i15 = i9;
                                } else {
                                    i15 = i9;
                                    function15 = function1;
                                }
                                b2 = 8;
                                if (i5 != 0) {
                                    objO4 = wceVar.o0();
                                    if (objO4 == pk5Var) {
                                        objO4 = new b7a(b2);
                                        wceVar.R0(objO4);
                                    }
                                    function6 = (Function1) objO4;
                                }
                                function16 = function6;
                                if (i7 != 0) {
                                    objO3 = wceVar.o0();
                                    if (objO3 == pk5Var) {
                                        objO3 = new qba((byte) 29);
                                        wceVar.R0(objO3);
                                    }
                                    function17 = (Function0) objO3;
                                    i16 = i11;
                                } else {
                                    i16 = i11;
                                    function17 = function7;
                                }
                                if (i15 != 0) {
                                    objO2 = wceVar.o0();
                                    if (objO2 == pk5Var) {
                                        objO2 = new g4b((byte) 0);
                                        wceVar.R0(objO2);
                                    }
                                    function18 = (Function0) objO2;
                                } else {
                                    function18 = function3;
                                }
                                if (i16 != 0) {
                                    objO1 = wceVar.o0();
                                    if (objO1 == pk5Var) {
                                        objO1 = new b7a((byte) 9);
                                        wceVar.R0(objO1);
                                    }
                                    function19 = (Function1) objO1;
                                    i17 = i13;
                                } else {
                                    i17 = i13;
                                    function19 = function4;
                                }
                                if (i17 != 0) {
                                    objO0 = wceVar.o0();
                                    if (objO0 == pk5Var) {
                                        objO0 = new b7a((byte) 10);
                                        wceVar.R0(objO0);
                                    }
                                    function8 = (Function1) objO0;
                                }
                                if (n4bVar != null) {
                                    if (n4bVar instanceof m4b) {
                                        wceVar.F0(-927784642);
                                        A(wceVar, 0);
                                        wceVar.w(false);
                                    } else if (n4bVar instanceof k4b) {
                                        wceVar.F0(-927782391);
                                        o(((k4b) n4bVar).a, wceVar, 0);
                                        wceVar.w(false);
                                    } else if (n4bVar instanceof l4b) {
                                        wceVar.F0(-927779581);
                                        z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                        wceVar.w(false);
                                    }
                                    function9 = function15;
                                    function11 = function16;
                                    function12 = function17;
                                    function10 = function18;
                                    function13 = function19;
                                }
                                throw yjx.p(wceVar, -927786457, false);
                            }
                            wceVar.w0();
                            function9 = function1;
                            function10 = function3;
                            function11 = function6;
                            function12 = function7;
                            function13 = function4;
                            function14 = function8;
                            f6sVarE = wceVar.E();
                            if (f6sVarE != null) {
                                f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                            }
                        }
                        i4 |= 1572864;
                        function8 = function5;
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i4 & 1, z)) {
                            pk5Var = qk5.a;
                            if (i18 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == pk5Var) {
                                    objO5 = new b7a((byte) 7);
                                    wceVar.R0(objO5);
                                }
                                function15 = (Function1) objO5;
                                i15 = i9;
                            } else {
                                i15 = i9;
                                function15 = function1;
                            }
                            b2 = 8;
                            if (i5 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == pk5Var) {
                                    objO4 = new b7a(b2);
                                    wceVar.R0(objO4);
                                }
                                function6 = (Function1) objO4;
                            }
                            function16 = function6;
                            if (i7 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == pk5Var) {
                                    objO3 = new qba((byte) 29);
                                    wceVar.R0(objO3);
                                }
                                function17 = (Function0) objO3;
                                i16 = i11;
                            } else {
                                i16 = i11;
                                function17 = function7;
                            }
                            if (i15 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = new g4b((byte) 0);
                                    wceVar.R0(objO2);
                                }
                                function18 = (Function0) objO2;
                            } else {
                                function18 = function3;
                            }
                            if (i16 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new b7a((byte) 9);
                                    wceVar.R0(objO1);
                                }
                                function19 = (Function1) objO1;
                                i17 = i13;
                            } else {
                                i17 = i13;
                                function19 = function4;
                            }
                            if (i17 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new b7a((byte) 10);
                                    wceVar.R0(objO0);
                                }
                                function8 = (Function1) objO0;
                            }
                            if (n4bVar != null) {
                                if (n4bVar instanceof m4b) {
                                    wceVar.F0(-927784642);
                                    A(wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof k4b) {
                                    wceVar.F0(-927782391);
                                    o(((k4b) n4bVar).a, wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof l4b) {
                                    wceVar.F0(-927779581);
                                    z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                    wceVar.w(false);
                                }
                                function9 = function15;
                                function11 = function16;
                                function12 = function17;
                                function10 = function18;
                                function13 = function19;
                            }
                            throw yjx.p(wceVar, -927786457, false);
                        }
                        wceVar.w0();
                        function9 = function1;
                        function10 = function3;
                        function11 = function6;
                        function12 = function7;
                        function13 = function4;
                        function14 = function8;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                        }
                    }
                    i4 |= 196608;
                    i13 = i3 & 64;
                    if (i13 != 0) {
                        if ((1572864 & i2) == 0) {
                            function8 = function5;
                            if (wceVar.j(function8)) {
                                i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i14 = 524288;
                            }
                            i4 |= i14;
                        }
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i4 & 1, z)) {
                            pk5Var = qk5.a;
                            if (i18 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == pk5Var) {
                                    objO5 = new b7a((byte) 7);
                                    wceVar.R0(objO5);
                                }
                                function15 = (Function1) objO5;
                                i15 = i9;
                            } else {
                                i15 = i9;
                                function15 = function1;
                            }
                            b2 = 8;
                            if (i5 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == pk5Var) {
                                    objO4 = new b7a(b2);
                                    wceVar.R0(objO4);
                                }
                                function6 = (Function1) objO4;
                            }
                            function16 = function6;
                            if (i7 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == pk5Var) {
                                    objO3 = new qba((byte) 29);
                                    wceVar.R0(objO3);
                                }
                                function17 = (Function0) objO3;
                                i16 = i11;
                            } else {
                                i16 = i11;
                                function17 = function7;
                            }
                            if (i15 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = new g4b((byte) 0);
                                    wceVar.R0(objO2);
                                }
                                function18 = (Function0) objO2;
                            } else {
                                function18 = function3;
                            }
                            if (i16 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new b7a((byte) 9);
                                    wceVar.R0(objO1);
                                }
                                function19 = (Function1) objO1;
                                i17 = i13;
                            } else {
                                i17 = i13;
                                function19 = function4;
                            }
                            if (i17 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new b7a((byte) 10);
                                    wceVar.R0(objO0);
                                }
                                function8 = (Function1) objO0;
                            }
                            if (n4bVar != null) {
                                if (n4bVar instanceof m4b) {
                                    wceVar.F0(-927784642);
                                    A(wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof k4b) {
                                    wceVar.F0(-927782391);
                                    o(((k4b) n4bVar).a, wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof l4b) {
                                    wceVar.F0(-927779581);
                                    z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                    wceVar.w(false);
                                }
                                function9 = function15;
                                function11 = function16;
                                function12 = function17;
                                function10 = function18;
                                function13 = function19;
                            }
                            throw yjx.p(wceVar, -927786457, false);
                        }
                        wceVar.w0();
                        function9 = function1;
                        function10 = function3;
                        function11 = function6;
                        function12 = function7;
                        function13 = function4;
                        function14 = function8;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                        }
                    }
                    i4 |= 1572864;
                    function8 = function5;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 24576;
                i11 = i3 & 32;
                if (i11 != 0) {
                    if ((196608 & i2) == 0) {
                        if (wceVar.j(function4)) {
                            i12 = 131072;
                        } else {
                            i12 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i12;
                    }
                    i13 = i3 & 64;
                    if (i13 != 0) {
                        if ((1572864 & i2) == 0) {
                            function8 = function5;
                            if (wceVar.j(function8)) {
                                i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i14 = 524288;
                            }
                            i4 |= i14;
                        }
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i4 & 1, z)) {
                            pk5Var = qk5.a;
                            if (i18 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == pk5Var) {
                                    objO5 = new b7a((byte) 7);
                                    wceVar.R0(objO5);
                                }
                                function15 = (Function1) objO5;
                                i15 = i9;
                            } else {
                                i15 = i9;
                                function15 = function1;
                            }
                            b2 = 8;
                            if (i5 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == pk5Var) {
                                    objO4 = new b7a(b2);
                                    wceVar.R0(objO4);
                                }
                                function6 = (Function1) objO4;
                            }
                            function16 = function6;
                            if (i7 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == pk5Var) {
                                    objO3 = new qba((byte) 29);
                                    wceVar.R0(objO3);
                                }
                                function17 = (Function0) objO3;
                                i16 = i11;
                            } else {
                                i16 = i11;
                                function17 = function7;
                            }
                            if (i15 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = new g4b((byte) 0);
                                    wceVar.R0(objO2);
                                }
                                function18 = (Function0) objO2;
                            } else {
                                function18 = function3;
                            }
                            if (i16 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new b7a((byte) 9);
                                    wceVar.R0(objO1);
                                }
                                function19 = (Function1) objO1;
                                i17 = i13;
                            } else {
                                i17 = i13;
                                function19 = function4;
                            }
                            if (i17 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new b7a((byte) 10);
                                    wceVar.R0(objO0);
                                }
                                function8 = (Function1) objO0;
                            }
                            if (n4bVar != null) {
                                if (n4bVar instanceof m4b) {
                                    wceVar.F0(-927784642);
                                    A(wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof k4b) {
                                    wceVar.F0(-927782391);
                                    o(((k4b) n4bVar).a, wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof l4b) {
                                    wceVar.F0(-927779581);
                                    z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                    wceVar.w(false);
                                }
                                function9 = function15;
                                function11 = function16;
                                function12 = function17;
                                function10 = function18;
                                function13 = function19;
                            }
                            throw yjx.p(wceVar, -927786457, false);
                        }
                        wceVar.w0();
                        function9 = function1;
                        function10 = function3;
                        function11 = function6;
                        function12 = function7;
                        function13 = function4;
                        function14 = function8;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                        }
                    }
                    i4 |= 1572864;
                    function8 = function5;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 196608;
                i13 = i3 & 64;
                if (i13 != 0) {
                    if ((1572864 & i2) == 0) {
                        function8 = function5;
                        if (wceVar.j(function8)) {
                            i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i14 = 524288;
                        }
                        i4 |= i14;
                    }
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 1572864;
                function8 = function5;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    pk5Var = qk5.a;
                    if (i18 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new b7a((byte) 7);
                            wceVar.R0(objO5);
                        }
                        function15 = (Function1) objO5;
                        i15 = i9;
                    } else {
                        i15 = i9;
                        function15 = function1;
                    }
                    b2 = 8;
                    if (i5 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new b7a(b2);
                            wceVar.R0(objO4);
                        }
                        function6 = (Function1) objO4;
                    }
                    function16 = function6;
                    if (i7 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qba((byte) 29);
                            wceVar.R0(objO3);
                        }
                        function17 = (Function0) objO3;
                        i16 = i11;
                    } else {
                        i16 = i11;
                        function17 = function7;
                    }
                    if (i15 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new g4b((byte) 0);
                            wceVar.R0(objO2);
                        }
                        function18 = (Function0) objO2;
                    } else {
                        function18 = function3;
                    }
                    if (i16 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new b7a((byte) 9);
                            wceVar.R0(objO1);
                        }
                        function19 = (Function1) objO1;
                        i17 = i13;
                    } else {
                        i17 = i13;
                        function19 = function4;
                    }
                    if (i17 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new b7a((byte) 10);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function1) objO0;
                    }
                    if (n4bVar != null) {
                        if (n4bVar instanceof m4b) {
                            wceVar.F0(-927784642);
                            A(wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof k4b) {
                            wceVar.F0(-927782391);
                            o(((k4b) n4bVar).a, wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof l4b) {
                            wceVar.F0(-927779581);
                            z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                            wceVar.w(false);
                        }
                        function9 = function15;
                        function11 = function16;
                        function12 = function17;
                        function10 = function18;
                        function13 = function19;
                    }
                    throw yjx.p(wceVar, -927786457, false);
                }
                wceVar.w0();
                function9 = function1;
                function10 = function3;
                function11 = function6;
                function12 = function7;
                function13 = function4;
                function14 = function8;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                }
            }
            i4 |= 3072;
            function7 = function0;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & 24576) == 0) {
                    if (wceVar.j(function3)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 32;
                if (i11 != 0) {
                    if ((196608 & i2) == 0) {
                        if (wceVar.j(function4)) {
                            i12 = 131072;
                        } else {
                            i12 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i12;
                    }
                    i13 = i3 & 64;
                    if (i13 != 0) {
                        if ((1572864 & i2) == 0) {
                            function8 = function5;
                            if (wceVar.j(function8)) {
                                i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i14 = 524288;
                            }
                            i4 |= i14;
                        }
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i4 & 1, z)) {
                            pk5Var = qk5.a;
                            if (i18 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == pk5Var) {
                                    objO5 = new b7a((byte) 7);
                                    wceVar.R0(objO5);
                                }
                                function15 = (Function1) objO5;
                                i15 = i9;
                            } else {
                                i15 = i9;
                                function15 = function1;
                            }
                            b2 = 8;
                            if (i5 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == pk5Var) {
                                    objO4 = new b7a(b2);
                                    wceVar.R0(objO4);
                                }
                                function6 = (Function1) objO4;
                            }
                            function16 = function6;
                            if (i7 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == pk5Var) {
                                    objO3 = new qba((byte) 29);
                                    wceVar.R0(objO3);
                                }
                                function17 = (Function0) objO3;
                                i16 = i11;
                            } else {
                                i16 = i11;
                                function17 = function7;
                            }
                            if (i15 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = new g4b((byte) 0);
                                    wceVar.R0(objO2);
                                }
                                function18 = (Function0) objO2;
                            } else {
                                function18 = function3;
                            }
                            if (i16 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new b7a((byte) 9);
                                    wceVar.R0(objO1);
                                }
                                function19 = (Function1) objO1;
                                i17 = i13;
                            } else {
                                i17 = i13;
                                function19 = function4;
                            }
                            if (i17 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new b7a((byte) 10);
                                    wceVar.R0(objO0);
                                }
                                function8 = (Function1) objO0;
                            }
                            if (n4bVar != null) {
                                if (n4bVar instanceof m4b) {
                                    wceVar.F0(-927784642);
                                    A(wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof k4b) {
                                    wceVar.F0(-927782391);
                                    o(((k4b) n4bVar).a, wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof l4b) {
                                    wceVar.F0(-927779581);
                                    z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                    wceVar.w(false);
                                }
                                function9 = function15;
                                function11 = function16;
                                function12 = function17;
                                function10 = function18;
                                function13 = function19;
                            }
                            throw yjx.p(wceVar, -927786457, false);
                        }
                        wceVar.w0();
                        function9 = function1;
                        function10 = function3;
                        function11 = function6;
                        function12 = function7;
                        function13 = function4;
                        function14 = function8;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                        }
                    }
                    i4 |= 1572864;
                    function8 = function5;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 196608;
                i13 = i3 & 64;
                if (i13 != 0) {
                    if ((1572864 & i2) == 0) {
                        function8 = function5;
                        if (wceVar.j(function8)) {
                            i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i14 = 524288;
                        }
                        i4 |= i14;
                    }
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 1572864;
                function8 = function5;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    pk5Var = qk5.a;
                    if (i18 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new b7a((byte) 7);
                            wceVar.R0(objO5);
                        }
                        function15 = (Function1) objO5;
                        i15 = i9;
                    } else {
                        i15 = i9;
                        function15 = function1;
                    }
                    b2 = 8;
                    if (i5 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new b7a(b2);
                            wceVar.R0(objO4);
                        }
                        function6 = (Function1) objO4;
                    }
                    function16 = function6;
                    if (i7 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qba((byte) 29);
                            wceVar.R0(objO3);
                        }
                        function17 = (Function0) objO3;
                        i16 = i11;
                    } else {
                        i16 = i11;
                        function17 = function7;
                    }
                    if (i15 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new g4b((byte) 0);
                            wceVar.R0(objO2);
                        }
                        function18 = (Function0) objO2;
                    } else {
                        function18 = function3;
                    }
                    if (i16 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new b7a((byte) 9);
                            wceVar.R0(objO1);
                        }
                        function19 = (Function1) objO1;
                        i17 = i13;
                    } else {
                        i17 = i13;
                        function19 = function4;
                    }
                    if (i17 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new b7a((byte) 10);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function1) objO0;
                    }
                    if (n4bVar != null) {
                        if (n4bVar instanceof m4b) {
                            wceVar.F0(-927784642);
                            A(wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof k4b) {
                            wceVar.F0(-927782391);
                            o(((k4b) n4bVar).a, wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof l4b) {
                            wceVar.F0(-927779581);
                            z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                            wceVar.w(false);
                        }
                        function9 = function15;
                        function11 = function16;
                        function12 = function17;
                        function10 = function18;
                        function13 = function19;
                    }
                    throw yjx.p(wceVar, -927786457, false);
                }
                wceVar.w0();
                function9 = function1;
                function10 = function3;
                function11 = function6;
                function12 = function7;
                function13 = function4;
                function14 = function8;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                }
            }
            i4 |= 24576;
            i11 = i3 & 32;
            if (i11 != 0) {
                if ((196608 & i2) == 0) {
                    if (wceVar.j(function4)) {
                        i12 = 131072;
                    } else {
                        i12 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 64;
                if (i13 != 0) {
                    if ((1572864 & i2) == 0) {
                        function8 = function5;
                        if (wceVar.j(function8)) {
                            i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i14 = 524288;
                        }
                        i4 |= i14;
                    }
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 1572864;
                function8 = function5;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    pk5Var = qk5.a;
                    if (i18 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new b7a((byte) 7);
                            wceVar.R0(objO5);
                        }
                        function15 = (Function1) objO5;
                        i15 = i9;
                    } else {
                        i15 = i9;
                        function15 = function1;
                    }
                    b2 = 8;
                    if (i5 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new b7a(b2);
                            wceVar.R0(objO4);
                        }
                        function6 = (Function1) objO4;
                    }
                    function16 = function6;
                    if (i7 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qba((byte) 29);
                            wceVar.R0(objO3);
                        }
                        function17 = (Function0) objO3;
                        i16 = i11;
                    } else {
                        i16 = i11;
                        function17 = function7;
                    }
                    if (i15 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new g4b((byte) 0);
                            wceVar.R0(objO2);
                        }
                        function18 = (Function0) objO2;
                    } else {
                        function18 = function3;
                    }
                    if (i16 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new b7a((byte) 9);
                            wceVar.R0(objO1);
                        }
                        function19 = (Function1) objO1;
                        i17 = i13;
                    } else {
                        i17 = i13;
                        function19 = function4;
                    }
                    if (i17 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new b7a((byte) 10);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function1) objO0;
                    }
                    if (n4bVar != null) {
                        if (n4bVar instanceof m4b) {
                            wceVar.F0(-927784642);
                            A(wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof k4b) {
                            wceVar.F0(-927782391);
                            o(((k4b) n4bVar).a, wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof l4b) {
                            wceVar.F0(-927779581);
                            z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                            wceVar.w(false);
                        }
                        function9 = function15;
                        function11 = function16;
                        function12 = function17;
                        function10 = function18;
                        function13 = function19;
                    }
                    throw yjx.p(wceVar, -927786457, false);
                }
                wceVar.w0();
                function9 = function1;
                function10 = function3;
                function11 = function6;
                function12 = function7;
                function13 = function4;
                function14 = function8;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                }
            }
            i4 |= 196608;
            i13 = i3 & 64;
            if (i13 != 0) {
                if ((1572864 & i2) == 0) {
                    function8 = function5;
                    if (wceVar.j(function8)) {
                        i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i14 = 524288;
                    }
                    i4 |= i14;
                }
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    pk5Var = qk5.a;
                    if (i18 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new b7a((byte) 7);
                            wceVar.R0(objO5);
                        }
                        function15 = (Function1) objO5;
                        i15 = i9;
                    } else {
                        i15 = i9;
                        function15 = function1;
                    }
                    b2 = 8;
                    if (i5 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new b7a(b2);
                            wceVar.R0(objO4);
                        }
                        function6 = (Function1) objO4;
                    }
                    function16 = function6;
                    if (i7 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qba((byte) 29);
                            wceVar.R0(objO3);
                        }
                        function17 = (Function0) objO3;
                        i16 = i11;
                    } else {
                        i16 = i11;
                        function17 = function7;
                    }
                    if (i15 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new g4b((byte) 0);
                            wceVar.R0(objO2);
                        }
                        function18 = (Function0) objO2;
                    } else {
                        function18 = function3;
                    }
                    if (i16 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new b7a((byte) 9);
                            wceVar.R0(objO1);
                        }
                        function19 = (Function1) objO1;
                        i17 = i13;
                    } else {
                        i17 = i13;
                        function19 = function4;
                    }
                    if (i17 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new b7a((byte) 10);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function1) objO0;
                    }
                    if (n4bVar != null) {
                        if (n4bVar instanceof m4b) {
                            wceVar.F0(-927784642);
                            A(wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof k4b) {
                            wceVar.F0(-927782391);
                            o(((k4b) n4bVar).a, wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof l4b) {
                            wceVar.F0(-927779581);
                            z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                            wceVar.w(false);
                        }
                        function9 = function15;
                        function11 = function16;
                        function12 = function17;
                        function10 = function18;
                        function13 = function19;
                    }
                    throw yjx.p(wceVar, -927786457, false);
                }
                wceVar.w0();
                function9 = function1;
                function10 = function3;
                function11 = function6;
                function12 = function7;
                function13 = function4;
                function14 = function8;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                }
            }
            i4 |= 1572864;
            function8 = function5;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                pk5Var = qk5.a;
                if (i18 != 0) {
                    objO5 = wceVar.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new b7a((byte) 7);
                        wceVar.R0(objO5);
                    }
                    function15 = (Function1) objO5;
                    i15 = i9;
                } else {
                    i15 = i9;
                    function15 = function1;
                }
                b2 = 8;
                if (i5 != 0) {
                    objO4 = wceVar.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new b7a(b2);
                        wceVar.R0(objO4);
                    }
                    function6 = (Function1) objO4;
                }
                function16 = function6;
                if (i7 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new qba((byte) 29);
                        wceVar.R0(objO3);
                    }
                    function17 = (Function0) objO3;
                    i16 = i11;
                } else {
                    i16 = i11;
                    function17 = function7;
                }
                if (i15 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new g4b((byte) 0);
                        wceVar.R0(objO2);
                    }
                    function18 = (Function0) objO2;
                } else {
                    function18 = function3;
                }
                if (i16 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new b7a((byte) 9);
                        wceVar.R0(objO1);
                    }
                    function19 = (Function1) objO1;
                    i17 = i13;
                } else {
                    i17 = i13;
                    function19 = function4;
                }
                if (i17 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new b7a((byte) 10);
                        wceVar.R0(objO0);
                    }
                    function8 = (Function1) objO0;
                }
                if (n4bVar != null) {
                    if (n4bVar instanceof m4b) {
                        wceVar.F0(-927784642);
                        A(wceVar, 0);
                        wceVar.w(false);
                    } else if (n4bVar instanceof k4b) {
                        wceVar.F0(-927782391);
                        o(((k4b) n4bVar).a, wceVar, 0);
                        wceVar.w(false);
                    } else if (n4bVar instanceof l4b) {
                        wceVar.F0(-927779581);
                        z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                        wceVar.w(false);
                    }
                    function9 = function15;
                    function11 = function16;
                    function12 = function17;
                    function10 = function18;
                    function13 = function19;
                }
                throw yjx.p(wceVar, -927786457, false);
            }
            wceVar.w0();
            function9 = function1;
            function10 = function3;
            function11 = function6;
            function12 = function7;
            function13 = function4;
            function14 = function8;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
            }
        }
        i4 |= 384;
        function6 = function2;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & 3072) == 0) {
                function7 = function0;
                if (wceVar.j(function7)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & 24576) == 0) {
                    if (wceVar.j(function3)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 32;
                if (i11 != 0) {
                    if ((196608 & i2) == 0) {
                        if (wceVar.j(function4)) {
                            i12 = 131072;
                        } else {
                            i12 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i12;
                    }
                    i13 = i3 & 64;
                    if (i13 != 0) {
                        if ((1572864 & i2) == 0) {
                            function8 = function5;
                            if (wceVar.j(function8)) {
                                i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i14 = 524288;
                            }
                            i4 |= i14;
                        }
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i4 & 1, z)) {
                            pk5Var = qk5.a;
                            if (i18 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == pk5Var) {
                                    objO5 = new b7a((byte) 7);
                                    wceVar.R0(objO5);
                                }
                                function15 = (Function1) objO5;
                                i15 = i9;
                            } else {
                                i15 = i9;
                                function15 = function1;
                            }
                            b2 = 8;
                            if (i5 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == pk5Var) {
                                    objO4 = new b7a(b2);
                                    wceVar.R0(objO4);
                                }
                                function6 = (Function1) objO4;
                            }
                            function16 = function6;
                            if (i7 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == pk5Var) {
                                    objO3 = new qba((byte) 29);
                                    wceVar.R0(objO3);
                                }
                                function17 = (Function0) objO3;
                                i16 = i11;
                            } else {
                                i16 = i11;
                                function17 = function7;
                            }
                            if (i15 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = new g4b((byte) 0);
                                    wceVar.R0(objO2);
                                }
                                function18 = (Function0) objO2;
                            } else {
                                function18 = function3;
                            }
                            if (i16 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new b7a((byte) 9);
                                    wceVar.R0(objO1);
                                }
                                function19 = (Function1) objO1;
                                i17 = i13;
                            } else {
                                i17 = i13;
                                function19 = function4;
                            }
                            if (i17 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new b7a((byte) 10);
                                    wceVar.R0(objO0);
                                }
                                function8 = (Function1) objO0;
                            }
                            if (n4bVar != null) {
                                if (n4bVar instanceof m4b) {
                                    wceVar.F0(-927784642);
                                    A(wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof k4b) {
                                    wceVar.F0(-927782391);
                                    o(((k4b) n4bVar).a, wceVar, 0);
                                    wceVar.w(false);
                                } else if (n4bVar instanceof l4b) {
                                    wceVar.F0(-927779581);
                                    z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                    wceVar.w(false);
                                }
                                function9 = function15;
                                function11 = function16;
                                function12 = function17;
                                function10 = function18;
                                function13 = function19;
                            }
                            throw yjx.p(wceVar, -927786457, false);
                        }
                        wceVar.w0();
                        function9 = function1;
                        function10 = function3;
                        function11 = function6;
                        function12 = function7;
                        function13 = function4;
                        function14 = function8;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                        }
                    }
                    i4 |= 1572864;
                    function8 = function5;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 196608;
                i13 = i3 & 64;
                if (i13 != 0) {
                    if ((1572864 & i2) == 0) {
                        function8 = function5;
                        if (wceVar.j(function8)) {
                            i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i14 = 524288;
                        }
                        i4 |= i14;
                    }
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 1572864;
                function8 = function5;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    pk5Var = qk5.a;
                    if (i18 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new b7a((byte) 7);
                            wceVar.R0(objO5);
                        }
                        function15 = (Function1) objO5;
                        i15 = i9;
                    } else {
                        i15 = i9;
                        function15 = function1;
                    }
                    b2 = 8;
                    if (i5 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new b7a(b2);
                            wceVar.R0(objO4);
                        }
                        function6 = (Function1) objO4;
                    }
                    function16 = function6;
                    if (i7 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qba((byte) 29);
                            wceVar.R0(objO3);
                        }
                        function17 = (Function0) objO3;
                        i16 = i11;
                    } else {
                        i16 = i11;
                        function17 = function7;
                    }
                    if (i15 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new g4b((byte) 0);
                            wceVar.R0(objO2);
                        }
                        function18 = (Function0) objO2;
                    } else {
                        function18 = function3;
                    }
                    if (i16 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new b7a((byte) 9);
                            wceVar.R0(objO1);
                        }
                        function19 = (Function1) objO1;
                        i17 = i13;
                    } else {
                        i17 = i13;
                        function19 = function4;
                    }
                    if (i17 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new b7a((byte) 10);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function1) objO0;
                    }
                    if (n4bVar != null) {
                        if (n4bVar instanceof m4b) {
                            wceVar.F0(-927784642);
                            A(wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof k4b) {
                            wceVar.F0(-927782391);
                            o(((k4b) n4bVar).a, wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof l4b) {
                            wceVar.F0(-927779581);
                            z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                            wceVar.w(false);
                        }
                        function9 = function15;
                        function11 = function16;
                        function12 = function17;
                        function10 = function18;
                        function13 = function19;
                    }
                    throw yjx.p(wceVar, -927786457, false);
                }
                wceVar.w0();
                function9 = function1;
                function10 = function3;
                function11 = function6;
                function12 = function7;
                function13 = function4;
                function14 = function8;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                }
            }
            i4 |= 24576;
            i11 = i3 & 32;
            if (i11 != 0) {
                if ((196608 & i2) == 0) {
                    if (wceVar.j(function4)) {
                        i12 = 131072;
                    } else {
                        i12 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 64;
                if (i13 != 0) {
                    if ((1572864 & i2) == 0) {
                        function8 = function5;
                        if (wceVar.j(function8)) {
                            i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i14 = 524288;
                        }
                        i4 |= i14;
                    }
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 1572864;
                function8 = function5;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    pk5Var = qk5.a;
                    if (i18 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new b7a((byte) 7);
                            wceVar.R0(objO5);
                        }
                        function15 = (Function1) objO5;
                        i15 = i9;
                    } else {
                        i15 = i9;
                        function15 = function1;
                    }
                    b2 = 8;
                    if (i5 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new b7a(b2);
                            wceVar.R0(objO4);
                        }
                        function6 = (Function1) objO4;
                    }
                    function16 = function6;
                    if (i7 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qba((byte) 29);
                            wceVar.R0(objO3);
                        }
                        function17 = (Function0) objO3;
                        i16 = i11;
                    } else {
                        i16 = i11;
                        function17 = function7;
                    }
                    if (i15 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new g4b((byte) 0);
                            wceVar.R0(objO2);
                        }
                        function18 = (Function0) objO2;
                    } else {
                        function18 = function3;
                    }
                    if (i16 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new b7a((byte) 9);
                            wceVar.R0(objO1);
                        }
                        function19 = (Function1) objO1;
                        i17 = i13;
                    } else {
                        i17 = i13;
                        function19 = function4;
                    }
                    if (i17 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new b7a((byte) 10);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function1) objO0;
                    }
                    if (n4bVar != null) {
                        if (n4bVar instanceof m4b) {
                            wceVar.F0(-927784642);
                            A(wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof k4b) {
                            wceVar.F0(-927782391);
                            o(((k4b) n4bVar).a, wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof l4b) {
                            wceVar.F0(-927779581);
                            z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                            wceVar.w(false);
                        }
                        function9 = function15;
                        function11 = function16;
                        function12 = function17;
                        function10 = function18;
                        function13 = function19;
                    }
                    throw yjx.p(wceVar, -927786457, false);
                }
                wceVar.w0();
                function9 = function1;
                function10 = function3;
                function11 = function6;
                function12 = function7;
                function13 = function4;
                function14 = function8;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                }
            }
            i4 |= 196608;
            i13 = i3 & 64;
            if (i13 != 0) {
                if ((1572864 & i2) == 0) {
                    function8 = function5;
                    if (wceVar.j(function8)) {
                        i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i14 = 524288;
                    }
                    i4 |= i14;
                }
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    pk5Var = qk5.a;
                    if (i18 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new b7a((byte) 7);
                            wceVar.R0(objO5);
                        }
                        function15 = (Function1) objO5;
                        i15 = i9;
                    } else {
                        i15 = i9;
                        function15 = function1;
                    }
                    b2 = 8;
                    if (i5 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new b7a(b2);
                            wceVar.R0(objO4);
                        }
                        function6 = (Function1) objO4;
                    }
                    function16 = function6;
                    if (i7 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qba((byte) 29);
                            wceVar.R0(objO3);
                        }
                        function17 = (Function0) objO3;
                        i16 = i11;
                    } else {
                        i16 = i11;
                        function17 = function7;
                    }
                    if (i15 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new g4b((byte) 0);
                            wceVar.R0(objO2);
                        }
                        function18 = (Function0) objO2;
                    } else {
                        function18 = function3;
                    }
                    if (i16 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new b7a((byte) 9);
                            wceVar.R0(objO1);
                        }
                        function19 = (Function1) objO1;
                        i17 = i13;
                    } else {
                        i17 = i13;
                        function19 = function4;
                    }
                    if (i17 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new b7a((byte) 10);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function1) objO0;
                    }
                    if (n4bVar != null) {
                        if (n4bVar instanceof m4b) {
                            wceVar.F0(-927784642);
                            A(wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof k4b) {
                            wceVar.F0(-927782391);
                            o(((k4b) n4bVar).a, wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof l4b) {
                            wceVar.F0(-927779581);
                            z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                            wceVar.w(false);
                        }
                        function9 = function15;
                        function11 = function16;
                        function12 = function17;
                        function10 = function18;
                        function13 = function19;
                    }
                    throw yjx.p(wceVar, -927786457, false);
                }
                wceVar.w0();
                function9 = function1;
                function10 = function3;
                function11 = function6;
                function12 = function7;
                function13 = function4;
                function14 = function8;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                }
            }
            i4 |= 1572864;
            function8 = function5;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                pk5Var = qk5.a;
                if (i18 != 0) {
                    objO5 = wceVar.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new b7a((byte) 7);
                        wceVar.R0(objO5);
                    }
                    function15 = (Function1) objO5;
                    i15 = i9;
                } else {
                    i15 = i9;
                    function15 = function1;
                }
                b2 = 8;
                if (i5 != 0) {
                    objO4 = wceVar.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new b7a(b2);
                        wceVar.R0(objO4);
                    }
                    function6 = (Function1) objO4;
                }
                function16 = function6;
                if (i7 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new qba((byte) 29);
                        wceVar.R0(objO3);
                    }
                    function17 = (Function0) objO3;
                    i16 = i11;
                } else {
                    i16 = i11;
                    function17 = function7;
                }
                if (i15 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new g4b((byte) 0);
                        wceVar.R0(objO2);
                    }
                    function18 = (Function0) objO2;
                } else {
                    function18 = function3;
                }
                if (i16 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new b7a((byte) 9);
                        wceVar.R0(objO1);
                    }
                    function19 = (Function1) objO1;
                    i17 = i13;
                } else {
                    i17 = i13;
                    function19 = function4;
                }
                if (i17 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new b7a((byte) 10);
                        wceVar.R0(objO0);
                    }
                    function8 = (Function1) objO0;
                }
                if (n4bVar != null) {
                    if (n4bVar instanceof m4b) {
                        wceVar.F0(-927784642);
                        A(wceVar, 0);
                        wceVar.w(false);
                    } else if (n4bVar instanceof k4b) {
                        wceVar.F0(-927782391);
                        o(((k4b) n4bVar).a, wceVar, 0);
                        wceVar.w(false);
                    } else if (n4bVar instanceof l4b) {
                        wceVar.F0(-927779581);
                        z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                        wceVar.w(false);
                    }
                    function9 = function15;
                    function11 = function16;
                    function12 = function17;
                    function10 = function18;
                    function13 = function19;
                }
                throw yjx.p(wceVar, -927786457, false);
            }
            wceVar.w0();
            function9 = function1;
            function10 = function3;
            function11 = function6;
            function12 = function7;
            function13 = function4;
            function14 = function8;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
            }
        }
        i4 |= 3072;
        function7 = function0;
        i9 = i3 & 16;
        if (i9 != 0) {
            if ((i2 & 24576) == 0) {
                if (wceVar.j(function3)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i4 |= i10;
            }
            i11 = i3 & 32;
            if (i11 != 0) {
                if ((196608 & i2) == 0) {
                    if (wceVar.j(function4)) {
                        i12 = 131072;
                    } else {
                        i12 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 64;
                if (i13 != 0) {
                    if ((1572864 & i2) == 0) {
                        function8 = function5;
                        if (wceVar.j(function8)) {
                            i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i14 = 524288;
                        }
                        i4 |= i14;
                    }
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        pk5Var = qk5.a;
                        if (i18 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == pk5Var) {
                                objO5 = new b7a((byte) 7);
                                wceVar.R0(objO5);
                            }
                            function15 = (Function1) objO5;
                            i15 = i9;
                        } else {
                            i15 = i9;
                            function15 = function1;
                        }
                        b2 = 8;
                        if (i5 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new b7a(b2);
                                wceVar.R0(objO4);
                            }
                            function6 = (Function1) objO4;
                        }
                        function16 = function6;
                        if (i7 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qba((byte) 29);
                                wceVar.R0(objO3);
                            }
                            function17 = (Function0) objO3;
                            i16 = i11;
                        } else {
                            i16 = i11;
                            function17 = function7;
                        }
                        if (i15 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new g4b((byte) 0);
                                wceVar.R0(objO2);
                            }
                            function18 = (Function0) objO2;
                        } else {
                            function18 = function3;
                        }
                        if (i16 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new b7a((byte) 9);
                                wceVar.R0(objO1);
                            }
                            function19 = (Function1) objO1;
                            i17 = i13;
                        } else {
                            i17 = i13;
                            function19 = function4;
                        }
                        if (i17 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new b7a((byte) 10);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function1) objO0;
                        }
                        if (n4bVar != null) {
                            if (n4bVar instanceof m4b) {
                                wceVar.F0(-927784642);
                                A(wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof k4b) {
                                wceVar.F0(-927782391);
                                o(((k4b) n4bVar).a, wceVar, 0);
                                wceVar.w(false);
                            } else if (n4bVar instanceof l4b) {
                                wceVar.F0(-927779581);
                                z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                                wceVar.w(false);
                            }
                            function9 = function15;
                            function11 = function16;
                            function12 = function17;
                            function10 = function18;
                            function13 = function19;
                        }
                        throw yjx.p(wceVar, -927786457, false);
                    }
                    wceVar.w0();
                    function9 = function1;
                    function10 = function3;
                    function11 = function6;
                    function12 = function7;
                    function13 = function4;
                    function14 = function8;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                    }
                }
                i4 |= 1572864;
                function8 = function5;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    pk5Var = qk5.a;
                    if (i18 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new b7a((byte) 7);
                            wceVar.R0(objO5);
                        }
                        function15 = (Function1) objO5;
                        i15 = i9;
                    } else {
                        i15 = i9;
                        function15 = function1;
                    }
                    b2 = 8;
                    if (i5 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new b7a(b2);
                            wceVar.R0(objO4);
                        }
                        function6 = (Function1) objO4;
                    }
                    function16 = function6;
                    if (i7 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qba((byte) 29);
                            wceVar.R0(objO3);
                        }
                        function17 = (Function0) objO3;
                        i16 = i11;
                    } else {
                        i16 = i11;
                        function17 = function7;
                    }
                    if (i15 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new g4b((byte) 0);
                            wceVar.R0(objO2);
                        }
                        function18 = (Function0) objO2;
                    } else {
                        function18 = function3;
                    }
                    if (i16 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new b7a((byte) 9);
                            wceVar.R0(objO1);
                        }
                        function19 = (Function1) objO1;
                        i17 = i13;
                    } else {
                        i17 = i13;
                        function19 = function4;
                    }
                    if (i17 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new b7a((byte) 10);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function1) objO0;
                    }
                    if (n4bVar != null) {
                        if (n4bVar instanceof m4b) {
                            wceVar.F0(-927784642);
                            A(wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof k4b) {
                            wceVar.F0(-927782391);
                            o(((k4b) n4bVar).a, wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof l4b) {
                            wceVar.F0(-927779581);
                            z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                            wceVar.w(false);
                        }
                        function9 = function15;
                        function11 = function16;
                        function12 = function17;
                        function10 = function18;
                        function13 = function19;
                    }
                    throw yjx.p(wceVar, -927786457, false);
                }
                wceVar.w0();
                function9 = function1;
                function10 = function3;
                function11 = function6;
                function12 = function7;
                function13 = function4;
                function14 = function8;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                }
            }
            i4 |= 196608;
            i13 = i3 & 64;
            if (i13 != 0) {
                if ((1572864 & i2) == 0) {
                    function8 = function5;
                    if (wceVar.j(function8)) {
                        i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i14 = 524288;
                    }
                    i4 |= i14;
                }
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    pk5Var = qk5.a;
                    if (i18 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new b7a((byte) 7);
                            wceVar.R0(objO5);
                        }
                        function15 = (Function1) objO5;
                        i15 = i9;
                    } else {
                        i15 = i9;
                        function15 = function1;
                    }
                    b2 = 8;
                    if (i5 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new b7a(b2);
                            wceVar.R0(objO4);
                        }
                        function6 = (Function1) objO4;
                    }
                    function16 = function6;
                    if (i7 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qba((byte) 29);
                            wceVar.R0(objO3);
                        }
                        function17 = (Function0) objO3;
                        i16 = i11;
                    } else {
                        i16 = i11;
                        function17 = function7;
                    }
                    if (i15 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new g4b((byte) 0);
                            wceVar.R0(objO2);
                        }
                        function18 = (Function0) objO2;
                    } else {
                        function18 = function3;
                    }
                    if (i16 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new b7a((byte) 9);
                            wceVar.R0(objO1);
                        }
                        function19 = (Function1) objO1;
                        i17 = i13;
                    } else {
                        i17 = i13;
                        function19 = function4;
                    }
                    if (i17 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new b7a((byte) 10);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function1) objO0;
                    }
                    if (n4bVar != null) {
                        if (n4bVar instanceof m4b) {
                            wceVar.F0(-927784642);
                            A(wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof k4b) {
                            wceVar.F0(-927782391);
                            o(((k4b) n4bVar).a, wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof l4b) {
                            wceVar.F0(-927779581);
                            z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                            wceVar.w(false);
                        }
                        function9 = function15;
                        function11 = function16;
                        function12 = function17;
                        function10 = function18;
                        function13 = function19;
                    }
                    throw yjx.p(wceVar, -927786457, false);
                }
                wceVar.w0();
                function9 = function1;
                function10 = function3;
                function11 = function6;
                function12 = function7;
                function13 = function4;
                function14 = function8;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                }
            }
            i4 |= 1572864;
            function8 = function5;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                pk5Var = qk5.a;
                if (i18 != 0) {
                    objO5 = wceVar.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new b7a((byte) 7);
                        wceVar.R0(objO5);
                    }
                    function15 = (Function1) objO5;
                    i15 = i9;
                } else {
                    i15 = i9;
                    function15 = function1;
                }
                b2 = 8;
                if (i5 != 0) {
                    objO4 = wceVar.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new b7a(b2);
                        wceVar.R0(objO4);
                    }
                    function6 = (Function1) objO4;
                }
                function16 = function6;
                if (i7 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new qba((byte) 29);
                        wceVar.R0(objO3);
                    }
                    function17 = (Function0) objO3;
                    i16 = i11;
                } else {
                    i16 = i11;
                    function17 = function7;
                }
                if (i15 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new g4b((byte) 0);
                        wceVar.R0(objO2);
                    }
                    function18 = (Function0) objO2;
                } else {
                    function18 = function3;
                }
                if (i16 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new b7a((byte) 9);
                        wceVar.R0(objO1);
                    }
                    function19 = (Function1) objO1;
                    i17 = i13;
                } else {
                    i17 = i13;
                    function19 = function4;
                }
                if (i17 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new b7a((byte) 10);
                        wceVar.R0(objO0);
                    }
                    function8 = (Function1) objO0;
                }
                if (n4bVar != null) {
                    if (n4bVar instanceof m4b) {
                        wceVar.F0(-927784642);
                        A(wceVar, 0);
                        wceVar.w(false);
                    } else if (n4bVar instanceof k4b) {
                        wceVar.F0(-927782391);
                        o(((k4b) n4bVar).a, wceVar, 0);
                        wceVar.w(false);
                    } else if (n4bVar instanceof l4b) {
                        wceVar.F0(-927779581);
                        z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                        wceVar.w(false);
                    }
                    function9 = function15;
                    function11 = function16;
                    function12 = function17;
                    function10 = function18;
                    function13 = function19;
                }
                throw yjx.p(wceVar, -927786457, false);
            }
            wceVar.w0();
            function9 = function1;
            function10 = function3;
            function11 = function6;
            function12 = function7;
            function13 = function4;
            function14 = function8;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
            }
        }
        i4 |= 24576;
        i11 = i3 & 32;
        if (i11 != 0) {
            if ((196608 & i2) == 0) {
                if (wceVar.j(function4)) {
                    i12 = 131072;
                } else {
                    i12 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i12;
            }
            i13 = i3 & 64;
            if (i13 != 0) {
                if ((1572864 & i2) == 0) {
                    function8 = function5;
                    if (wceVar.j(function8)) {
                        i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i14 = 524288;
                    }
                    i4 |= i14;
                }
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    pk5Var = qk5.a;
                    if (i18 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new b7a((byte) 7);
                            wceVar.R0(objO5);
                        }
                        function15 = (Function1) objO5;
                        i15 = i9;
                    } else {
                        i15 = i9;
                        function15 = function1;
                    }
                    b2 = 8;
                    if (i5 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new b7a(b2);
                            wceVar.R0(objO4);
                        }
                        function6 = (Function1) objO4;
                    }
                    function16 = function6;
                    if (i7 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qba((byte) 29);
                            wceVar.R0(objO3);
                        }
                        function17 = (Function0) objO3;
                        i16 = i11;
                    } else {
                        i16 = i11;
                        function17 = function7;
                    }
                    if (i15 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new g4b((byte) 0);
                            wceVar.R0(objO2);
                        }
                        function18 = (Function0) objO2;
                    } else {
                        function18 = function3;
                    }
                    if (i16 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new b7a((byte) 9);
                            wceVar.R0(objO1);
                        }
                        function19 = (Function1) objO1;
                        i17 = i13;
                    } else {
                        i17 = i13;
                        function19 = function4;
                    }
                    if (i17 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new b7a((byte) 10);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function1) objO0;
                    }
                    if (n4bVar != null) {
                        if (n4bVar instanceof m4b) {
                            wceVar.F0(-927784642);
                            A(wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof k4b) {
                            wceVar.F0(-927782391);
                            o(((k4b) n4bVar).a, wceVar, 0);
                            wceVar.w(false);
                        } else if (n4bVar instanceof l4b) {
                            wceVar.F0(-927779581);
                            z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                            wceVar.w(false);
                        }
                        function9 = function15;
                        function11 = function16;
                        function12 = function17;
                        function10 = function18;
                        function13 = function19;
                    }
                    throw yjx.p(wceVar, -927786457, false);
                }
                wceVar.w0();
                function9 = function1;
                function10 = function3;
                function11 = function6;
                function12 = function7;
                function13 = function4;
                function14 = function8;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
                }
            }
            i4 |= 1572864;
            function8 = function5;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                pk5Var = qk5.a;
                if (i18 != 0) {
                    objO5 = wceVar.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new b7a((byte) 7);
                        wceVar.R0(objO5);
                    }
                    function15 = (Function1) objO5;
                    i15 = i9;
                } else {
                    i15 = i9;
                    function15 = function1;
                }
                b2 = 8;
                if (i5 != 0) {
                    objO4 = wceVar.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new b7a(b2);
                        wceVar.R0(objO4);
                    }
                    function6 = (Function1) objO4;
                }
                function16 = function6;
                if (i7 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new qba((byte) 29);
                        wceVar.R0(objO3);
                    }
                    function17 = (Function0) objO3;
                    i16 = i11;
                } else {
                    i16 = i11;
                    function17 = function7;
                }
                if (i15 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new g4b((byte) 0);
                        wceVar.R0(objO2);
                    }
                    function18 = (Function0) objO2;
                } else {
                    function18 = function3;
                }
                if (i16 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new b7a((byte) 9);
                        wceVar.R0(objO1);
                    }
                    function19 = (Function1) objO1;
                    i17 = i13;
                } else {
                    i17 = i13;
                    function19 = function4;
                }
                if (i17 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new b7a((byte) 10);
                        wceVar.R0(objO0);
                    }
                    function8 = (Function1) objO0;
                }
                if (n4bVar != null) {
                    if (n4bVar instanceof m4b) {
                        wceVar.F0(-927784642);
                        A(wceVar, 0);
                        wceVar.w(false);
                    } else if (n4bVar instanceof k4b) {
                        wceVar.F0(-927782391);
                        o(((k4b) n4bVar).a, wceVar, 0);
                        wceVar.w(false);
                    } else if (n4bVar instanceof l4b) {
                        wceVar.F0(-927779581);
                        z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                        wceVar.w(false);
                    }
                    function9 = function15;
                    function11 = function16;
                    function12 = function17;
                    function10 = function18;
                    function13 = function19;
                }
                throw yjx.p(wceVar, -927786457, false);
            }
            wceVar.w0();
            function9 = function1;
            function10 = function3;
            function11 = function6;
            function12 = function7;
            function13 = function4;
            function14 = function8;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
            }
        }
        i4 |= 196608;
        i13 = i3 & 64;
        if (i13 != 0) {
            if ((1572864 & i2) == 0) {
                function8 = function5;
                if (wceVar.j(function8)) {
                    i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i14 = 524288;
                }
                i4 |= i14;
            }
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                pk5Var = qk5.a;
                if (i18 != 0) {
                    objO5 = wceVar.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new b7a((byte) 7);
                        wceVar.R0(objO5);
                    }
                    function15 = (Function1) objO5;
                    i15 = i9;
                } else {
                    i15 = i9;
                    function15 = function1;
                }
                b2 = 8;
                if (i5 != 0) {
                    objO4 = wceVar.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new b7a(b2);
                        wceVar.R0(objO4);
                    }
                    function6 = (Function1) objO4;
                }
                function16 = function6;
                if (i7 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new qba((byte) 29);
                        wceVar.R0(objO3);
                    }
                    function17 = (Function0) objO3;
                    i16 = i11;
                } else {
                    i16 = i11;
                    function17 = function7;
                }
                if (i15 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new g4b((byte) 0);
                        wceVar.R0(objO2);
                    }
                    function18 = (Function0) objO2;
                } else {
                    function18 = function3;
                }
                if (i16 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new b7a((byte) 9);
                        wceVar.R0(objO1);
                    }
                    function19 = (Function1) objO1;
                    i17 = i13;
                } else {
                    i17 = i13;
                    function19 = function4;
                }
                if (i17 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new b7a((byte) 10);
                        wceVar.R0(objO0);
                    }
                    function8 = (Function1) objO0;
                }
                if (n4bVar != null) {
                    if (n4bVar instanceof m4b) {
                        wceVar.F0(-927784642);
                        A(wceVar, 0);
                        wceVar.w(false);
                    } else if (n4bVar instanceof k4b) {
                        wceVar.F0(-927782391);
                        o(((k4b) n4bVar).a, wceVar, 0);
                        wceVar.w(false);
                    } else if (n4bVar instanceof l4b) {
                        wceVar.F0(-927779581);
                        z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                        wceVar.w(false);
                    }
                    function9 = function15;
                    function11 = function16;
                    function12 = function17;
                    function10 = function18;
                    function13 = function19;
                }
                throw yjx.p(wceVar, -927786457, false);
            }
            wceVar.w0();
            function9 = function1;
            function10 = function3;
            function11 = function6;
            function12 = function7;
            function13 = function4;
            function14 = function8;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
            }
        }
        i4 |= 1572864;
        function8 = function5;
        if ((i4 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            pk5Var = qk5.a;
            if (i18 != 0) {
                objO5 = wceVar.o0();
                if (objO5 == pk5Var) {
                    objO5 = new b7a((byte) 7);
                    wceVar.R0(objO5);
                }
                function15 = (Function1) objO5;
                i15 = i9;
            } else {
                i15 = i9;
                function15 = function1;
            }
            b2 = 8;
            if (i5 != 0) {
                objO4 = wceVar.o0();
                if (objO4 == pk5Var) {
                    objO4 = new b7a(b2);
                    wceVar.R0(objO4);
                }
                function6 = (Function1) objO4;
            }
            function16 = function6;
            if (i7 != 0) {
                objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = new qba((byte) 29);
                    wceVar.R0(objO3);
                }
                function17 = (Function0) objO3;
                i16 = i11;
            } else {
                i16 = i11;
                function17 = function7;
            }
            if (i15 != 0) {
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new g4b((byte) 0);
                    wceVar.R0(objO2);
                }
                function18 = (Function0) objO2;
            } else {
                function18 = function3;
            }
            if (i16 != 0) {
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new b7a((byte) 9);
                    wceVar.R0(objO1);
                }
                function19 = (Function1) objO1;
                i17 = i13;
            } else {
                i17 = i13;
                function19 = function4;
            }
            if (i17 != 0) {
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new b7a((byte) 10);
                    wceVar.R0(objO0);
                }
                function8 = (Function1) objO0;
            }
            if (n4bVar != null) {
                if (n4bVar instanceof m4b) {
                    wceVar.F0(-927784642);
                    A(wceVar, 0);
                    wceVar.w(false);
                } else if (n4bVar instanceof k4b) {
                    wceVar.F0(-927782391);
                    o(((k4b) n4bVar).a, wceVar, 0);
                    wceVar.w(false);
                } else if (n4bVar instanceof l4b) {
                    wceVar.F0(-927779581);
                    z((l4b) n4bVar, function15, function16, function17, function18, function19, function8, wceVar, (i4 & 14) | 8 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                    wceVar.w(false);
                }
                function9 = function15;
                function11 = function16;
                function12 = function17;
                function10 = function18;
                function13 = function19;
            }
            throw yjx.p(wceVar, -927786457, false);
        }
        wceVar.w0();
        function9 = function1;
        function10 = function3;
        function11 = function6;
        function12 = function7;
        function13 = function4;
        function14 = function8;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a97(n4bVar, function9, function11, function12, function10, function13, function14, i2, i3);
        }
    }

    public static final z41 g(String str) {
        return new z41(luv.b(str));
    }

    public static final void h(int i2, rk5 rk5Var, o7l o7lVar, String str) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1943106378);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2 | (wceVar.h(str) ? 32 : 16);
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z = i4 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new zac(str, (byte) 9);
                wceVar.R0(objO0);
            }
            Function1 function1 = (Function1) objO0;
            boolean z2 = i4 == 32;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new zac(str, (byte) 10);
                wceVar.R0(objO1);
            }
            o7lVar2 = o7lVar;
            szr.b(function1, o7lVar2, (Function1) objO1, wceVar, (i3 << 3) & SyslogConstants.LOG_ALERT, 0);
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe4(o7lVar2, str, i2, b2);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r13v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 wce, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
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
    public static final void i(w5x w5xVar, w5x w5xVar2, boolean z, boolean z2, bb9 bb9Var, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, boolean z3, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        int i5;
        o7l o7lVar2;
        boolean z4;
        w5xVar.getClass();
        w5xVar2.getClass();
        bb9Var.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1684451359);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(w5xVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(w5xVar2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.i(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.i(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar.h(bb9Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= wceVar.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= wceVar.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= wceVar.j(function2) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= wceVar.j(function3) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= wceVar.j(function4) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (wceVar.j(function5) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar.j(function6) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= wceVar.i(z3) ? 256 : 128;
        }
        int i6 = i5 | 3072;
        if (wceVar.t0(i4 & 1, ((i4 & 306783379) == 306783378 && (i6 & 1171) == 1170) ? false : true)) {
            j39 j39Var = (j39) wceVar.n(lm5.h);
            Object objO0 = wceVar.o0();
            Object obj = qk5.a;
            if (objO0 == obj) {
                objO0 = b.b(0);
                wceVar.R0(objO0);
            }
            hqw hqwVar = (hqw) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == obj) {
                objO1 = pqw.b(new f32(j39Var, w5xVar, w5xVar2, hqwVar));
                wceVar.R0(objO1);
            }
            w5x w5xVar3 = (w5x) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == obj) {
                objO2 = pqw.b(new rd1(w5xVar3, (byte) 1));
                wceVar.R0(objO2);
            }
            w5x w5xVar4 = (w5x) objO2;
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            int i7 = i4;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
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
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            Object objO3 = wceVar.o0();
            if (objO3 == obj) {
                objO3 = new u03(w5xVar3, (byte) 4);
                wceVar.R0(objO3);
            }
            o7l o7lVarZ = ln1.Z(o7lVarE, (Function1) objO3);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarZ);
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
            I(cn1.b0(wceVar, hqwVar.g()), 0, wceVar, null);
            l(wceVar, 0);
            wceVar.w(true);
            Object objO4 = wceVar.o0();
            if (objO4 == obj) {
                objO4 = new g32(hqwVar, (byte) 10);
                wceVar.R0(objO4);
            }
            o7l o7lVarF3 = eo1.F(l7lVar, (Function1) objO4);
            float f2 = y29.C;
            float f3 = y29.G;
            o7l o7lVarE2 = phw.e(o41.Y(ut3.I0(o7lVarF3, f3, f2, f3, y29.E)), 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarE2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF4, wa1Var4);
            vlf vlfVar = vlf.j;
            a8g a8gVar = a8g.SMALL;
            String strD0 = uq50.d0(wceVar, R.string.button_back_content_description);
            String strD1 = uq50.d0(wceVar, R.string.button_back_on_click_label);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar.x(bx8.l, strD0, strD1, null, false, a8gVar, null, (z7g) w5xVar4.getValue(), function0, wceVar, 16973824 | ((i7 << 9) & 234881024), 88);
            e78.d(wceVar, new uvh(1.0f, true));
            if (z) {
                wceVar.F0(1251869753);
                vlfVar.x(new w8g(R.drawable.ic_share), uq50.d0(wceVar, R.string.share_title), null, null, false, a8gVar, null, (z7g) w5xVar4.getValue(), function2, wceVar, 16974208 | ((i7 << 3) & 234881024), 88);
                z4 = false;
                wceVar.w(false);
            } else {
                z4 = false;
                wceVar.F0(1252269963);
                wceVar.w(false);
            }
            zfx.b.getClass();
            e78.d(wceVar, phw.r(l7lVar, f2));
            String strD2 = uq50.d0(wceVar, R.string.content_card_bookmark_content_description);
            vlfVar.x(fx8.i, strD2, null, null, false, a8gVar, z2 ? a9g.b : c9g.b, (z7g) w5xVar4.getValue(), function1, wceVar, 16974208 | (234881024 & (i7 << 6)), 24);
            e78.d(wceVar, phw.r(l7lVar, f2));
            if (z) {
                wceVar.F0(1253028595);
                z7g z7gVar = (z7g) w5xVar4.getValue();
                int i8 = i7 >> 18;
                int i9 = ((i7 >> 9) & SyslogConstants.LOG_ALERT) | 8 | (i8 & 896) | (i8 & 7168);
                int i10 = i6 << 12;
                D(z7gVar, bb9Var, function3, function4, function5, function6, z3, null, wceVar, i9 | (57344 & i10) | (458752 & i10) | (i10 & 3670016));
                wceVar.w(z4);
            } else {
                wceVar.F0(1253512939);
                wceVar.w(z4);
            }
            wceVar.w(r3);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new c97(w5xVar, w5xVar2, z, z2, bb9Var, function0, function1, function2, function3, function4, function5, function6, z3, o7lVar2, i2, i3);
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
    public static final void j(ze8 ze8Var, bt9 bt9Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        bt9 bt9Var2;
        o7l o7lVar2;
        ha3 ha3Var;
        l7l l7lVar;
        boolean z;
        boolean z2;
        vlf vlfVar = vlf.t;
        ze8Var.getClass();
        bt9Var.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-872356742);
        int i3 = i2 | (wceVar.j(ze8Var) ? 4 : 2) | (wceVar.h(bt9Var) ? 32 : 16) | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            l7l l7lVar2 = l7l.b;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = cn3.a(b0(bt9Var));
                wceVar.R0(objO0);
            }
            hb1 hb1Var = (hb1) objO0;
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean zJ = (i4 == 32) | wceVar.j(hb1Var);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new gw(bt9Var, hb1Var, null, (byte) 22);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, bt9Var, (Function2) objO1);
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = pqw.b(new af8(hb1Var, (byte) 0));
                wceVar.R0(objO2);
            }
            w5x w5xVar = (w5x) objO2;
            int i5 = bf8.a[bt9Var.a().ordinal()];
            if (i5 == 1) {
                ha3Var = pjf.d;
            } else {
                if (i5 != 2) {
                    k530.a();
                    return;
                }
                ha3Var = pjf.e;
            }
            mx8 mx8Var = zfx.a;
            long jD = c19.d.d(wceVar);
            o7l o7lVarD = phw.d(l7lVar2, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            fk3 fk3Var = fk3.a;
            if (((Boolean) w5xVar.getValue()).booleanValue()) {
                wceVar.F0(297272887);
                o7l o7lVarD2 = phw.d(l7lVar2, 1.0f);
                boolean zG = wceVar.g(jD) | wceVar.j(hb1Var);
                Object objO3 = wceVar.o0();
                if (zG || objO3 == pk5Var) {
                    objO3 = new bz0(jD, (Object) hb1Var, (byte) 5);
                    wceVar.R0(objO3);
                }
                o7l o7lVarX = yg8.x(o7lVarD2, (Function1) objO3);
                Object objO4 = wceVar.o0();
                if (objO4 == pk5Var) {
                    objO4 = u.d(wceVar);
                }
                lgl lglVar = (lgl) objO4;
                Object objO5 = wceVar.o0();
                if (objO5 == pk5Var) {
                    objO5 = new aj(function0, (byte) 14);
                    wceVar.R0(objO5);
                }
                rj3.a(androidx.compose.foundation.b.b(o7lVarX, lglVar, null, false, null, null, (Function0) objO5, 28), wceVar, 0);
                bx9 bx9Var = df8.a;
                lf8 lf8Var = (lf8) wceVar.n(bx9Var);
                int i6 = (i3 & 14) | 8;
                wceVar.F0(1168924315);
                Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
                lf8 lf8Var2 = (lf8) wceVar.n(bx9Var);
                uos uosVar = tos.a;
                String strM = d6e.m(uosVar.b(hkf.class).t(), "");
                Object objO6 = wceVar.o0();
                if (objO6 == pk5Var) {
                    LinkedHashMap linkedHashMap = lf8Var2.b;
                    Object favVar = linkedHashMap.get(strM);
                    if (favVar == null) {
                        favVar = new fav(b.d(Boolean.TRUE, vlfVar));
                        linkedHashMap.put(strM, favVar);
                    }
                    objO6 = (fav) favVar;
                    wceVar.R0(objO6);
                } else {
                    lf8Var = lf8Var;
                }
                fav favVar2 = (fav) objO6;
                lf8 lf8Var3 = (lf8) wceVar.n(bx9Var);
                String strM2 = d6e.m(uosVar.b(m3z.class).t(), "");
                Object objO7 = wceVar.o0();
                if (objO7 == pk5Var) {
                    LinkedHashMap linkedHashMap2 = lf8Var3.b;
                    Object favVar3 = linkedHashMap2.get(strM2);
                    if (favVar3 == null) {
                        favVar3 = new fav(b.d(Boolean.TRUE, vlfVar));
                        linkedHashMap2.put(strM2, favVar3);
                    }
                    objO7 = (fav) favVar3;
                    wceVar.R0(objO7);
                } else {
                    i4 = i4;
                }
                fav favVar4 = (fav) objO7;
                lf8 lf8Var4 = (lf8) wceVar.n(bx9Var);
                String strM3 = d6e.m(uosVar.b(ba10.class).t(), "");
                Object objO8 = wceVar.o0();
                if (objO8 == pk5Var) {
                    LinkedHashMap linkedHashMap3 = lf8Var4.b;
                    Object favVar5 = linkedHashMap3.get(strM3);
                    if (favVar5 == null) {
                        favVar5 = new fav(b.d(Boolean.TRUE, vlfVar));
                        linkedHashMap3.put(strM3, favVar5);
                    }
                    objO8 = (fav) favVar5;
                    wceVar.R0(objO8);
                }
                fav favVar6 = (fav) objO8;
                boolean zH = wceVar.h(favVar2) | ((((i6 & 14) ^ 6) > 4 && wceVar.h(ze8Var)) || (i6 & 6) == 4);
                Object objO9 = wceVar.o0();
                if (zH || objO9 == pk5Var) {
                    s9 s9Var = ze8Var.a;
                    s9Var.getClass();
                    ws10 ws10Var = s9Var.a.k;
                    ws10Var.getClass();
                    String strValueOf = String.valueOf(ws10Var.p());
                    zuy zuyVar = ze8Var.b.g;
                    zuyVar.getClass();
                    hkf hkfVar = new hkf(ze8Var.c, strValueOf, String.valueOf(zuyVar.h.get()), ze8Var.b.b.b, ze8Var.b.b.a, ze8Var.f, ze8Var.e, new p37(ze8Var, (byte) 11), context, favVar2);
                    m3z m3zVar = new m3z(ze8Var.d, favVar4);
                    nv5 nv5Var = ze8Var.d;
                    favVar6.getClass();
                    ba10 ba10Var = new ba10(favVar6);
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    z2 = false;
                    objO9 = isg.H(hkfVar, m3zVar, ba10Var);
                    wceVar.R0(objO9);
                } else {
                    z2 = false;
                }
                tfg tfgVar = (tfg) objO9;
                wceVar.w(z2);
                o7l o7lVarA = fk3Var.a(l7lVar2, ha3Var);
                boolean zJ2 = wceVar.j(hb1Var) | (i4 == 32);
                Object objO10 = wceVar.o0();
                if (zJ2 || objO10 == pk5Var) {
                    bt9Var2 = bt9Var;
                    objO10 = new yb8((Object) hb1Var, (Object) bt9Var2, (byte) 18);
                    wceVar.R0(objO10);
                } else {
                    bt9Var2 = bt9Var;
                }
                o7l o7lVarZ = o41.Z(phw.c(phw.e(yg8.n(ln1.Z(o7lVarA, (Function1) objO10), py8.d.d(wceVar), bb20.k), 0.7f), 1.0f));
                zfx.b.getClass();
                cso csoVarM = ut3.M(1, 0.0f, y29.G);
                lf8 lf8Var5 = lf8Var;
                boolean zJ3 = wceVar.j(lf8Var5) | wceVar.h(tfgVar);
                Object objO11 = wceVar.o0();
                if (zJ3 || objO11 == pk5Var) {
                    objO11 = new yb8((Object) tfgVar, (Object) lf8Var5, (byte) 19);
                    wceVar.R0(objO11);
                }
                l7lVar = l7lVar2;
                z = true;
                p45.d(o7lVarZ, null, csoVarM, null, null, null, false, null, (Function1) objO11, wceVar, 0, 506);
                wceVar.w(false);
            } else {
                bt9Var2 = bt9Var;
                l7lVar = l7lVar2;
                z = true;
                wceVar.F0(299251586);
                wceVar.w(false);
            }
            wceVar.w(z);
            o7lVar2 = l7lVar;
        } else {
            bt9Var2 = bt9Var;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((Object) ze8Var, (Object) bt9Var2, function0, (Object) o7lVar2, i2, (byte) 2);
        }
    }

    public static final void k(String str, Function0 function0, rk5 rk5Var, int i2) {
        String strC;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2065414381);
        int i3 = (wceVar.h(str) ? 4 : 2) | i2 | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            wceVar.F0(-588324475);
            if (str.equals(new bpy(R.string.trail_difficulty_easy).c(wceVar, 0))) {
                wceVar.F0(-588319548);
                strC = new bpy(R.string.trail_difficulty_easy_description).c(wceVar, 0);
                wceVar.w(false);
            } else if (str.equals(new bpy(R.string.trail_difficulty_medium).c(wceVar, 0))) {
                wceVar.F0(-588314524);
                strC = new bpy(R.string.trail_difficulty_medium_description).c(wceVar, 0);
                wceVar.w(false);
            } else if (str.equals(new bpy(R.string.trail_difficulty_hard).c(wceVar, 0))) {
                wceVar.F0(-588309628);
                strC = new bpy(R.string.trail_difficulty_hard_description).c(wceVar, 0);
                wceVar.w(false);
            } else if (str.equals(new bpy(R.string.trail_difficulty_strenuous).c(wceVar, 0))) {
                wceVar.F0(-588304412);
                strC = new bpy(R.string.trail_difficulty_strenuous_description).c(wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(-1057534325);
                wceVar.w(false);
                strC = "";
            }
            wceVar.w(false);
            jny jnyVar = new jny(new nvw(0L, 0L, (grd) null, (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, ujy.c, (fwv) null, 61439), null, null, null);
            boolean z = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new ze9(function0);
                wceVar.R0(objO0);
            }
            gdi gdiVar = new gdi("DifficultyLink", jnyVar, (ze9) objO0);
            vlf vlfVar = vlf.u;
            wceVar.F0(-588291794);
            tf1 tf1Var = new tf1();
            tiy tiyVar = tiy.Size200;
            int iH = tf1Var.h(vlf.T(tiyVar, wceVar));
            try {
                tf1Var.e(strC + ServerSentEventKt.SPACE);
                Unit unit = Unit.a;
                tf1Var.g(iH);
                sf1 sf1Var = new sf1(gdiVar, tf1Var.b.length(), 0, 12);
                ArrayList arrayList = tf1Var.c;
                arrayList.add(sf1Var);
                tf1Var.d.add(sf1Var);
                int size = arrayList.size() - 1;
                try {
                    tf1Var.e(new bpy(R.string.trail_difficulty_more_about_difficulty).c(wceVar, 0));
                    tf1Var.g(size);
                    vf1 vf1VarI = tf1Var.i();
                    wceVar.w(false);
                    vlfVar.C(new toy(vf1VarI), tiyVar, null, null, null, null, 0, 0, null, wceVar, 48, 0, 1020);
                } catch (Throwable th) {
                    tf1Var.g(size);
                    throw th;
                }
            } catch (Throwable th2) {
                tf1Var.g(iH);
                throw th2;
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yq(str, function0, i2, (byte) 1);
        }
    }

    public static final void l(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1866376863);
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            o7l o7lVarG = phw.g(phw.e(l7l.b, 1.0f), 1.0f);
            mx8 mx8Var = zfx.a;
            e78.d(wceVar, yg8.n(o7lVarG, hz8.d.d(wceVar), bb20.k));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new l07(i2, b2);
        }
    }

    public static final void m(b1a b1aVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(319537609);
        int i3 = i2 | (wceVar.h(b1aVar) ? 4 : 2);
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            zfx.b.getClass();
            float f2 = y29.E;
            j42 j42Var = new j42(f2, true, new b31((byte) 25));
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), y29.H, 0.0f, 2);
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
            x05 x05VarA2 = v05.a(new j42(y29.C, true, new b31((byte) 25)), ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf.u.I(new bpy(R.string.share_memory_elevation_graph_title), null, null, l29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            uf30.g(b1aVar.a, b1aVar.b, b1aVar.c, phw.e(l7lVar, 1.0f), wceVar, 3072);
            wceVar.w(true);
            idu iduVarA = hdu.a(new j42(f2, true, new b31((byte) 25)), jy9.l, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            wceVar.F0(-428021486);
            Iterator it = b1aVar.d.b.iterator();
            while (it.hasNext()) {
                n((ryk) it.next(), new uvh(1.0f, true), wceVar, 0);
            }
            wceVar.w(false);
            wceVar.w(true);
            tsi.B(0, 1, wceVar, null);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r07(b1aVar, i2, (byte) 9);
        }
    }

    public static final void n(ryk rykVar, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1302001588);
        int i3 = (wceVar.h(rykVar) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            vlfVar.t(p9q.T(rykVar.b, riy.Size400, wceVar, 48), viy.Size200, null, false, null, null, null, null, null, null, 0, 0, null, 0, wceVar, 48, 0, 32764);
            bpy bpyVar = rykVar.a;
            uiy uiyVar = uiy.Size50;
            mx8 mx8Var = zfx.a;
            wceVar = wceVar;
            vlfVar.I(bpyVar, null, null, g29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new z0a(rykVar, o7lVar, i2, (byte) 0);
        }
    }

    public static final void o(String str, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-377322424);
        byte b2 = 4;
        int i3 = (wceVar.h(str) ? 4 : 2) | i2;
        byte b3 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            chg.y.C(new apy("Error"), null, 0.0f, 0.0f, null, null, false, null, szr.K(641353669, wceVar, new e4b(str, b3)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v94(str, i2, b2);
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
    public static final void p(h94 h94Var, rk5 rk5Var, int i2) {
        int i3;
        gh5 gh5Var = u8o.d;
        gh5 gh5Var2 = u8o.e;
        gh5 gh5Var3 = u8o.f;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2116165169);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(h94Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.e(0.3f) ? 32 : 16;
        }
        int i4 = i2 & 384;
        l7l l7lVar = l7l.b;
        if (i4 == 0) {
            i3 |= wceVar.h(l7lVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(gh5Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.j(gh5Var2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.j(gh5Var3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            Function0 function0 = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(function0);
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
            h7z.f(wceVar, o7lVarF, wa1Var4);
            if (0.3f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            o7l o7lVarJ0 = ut3.J0(new uvh(0.3f > Float.MAX_VALUE ? Float.MAX_VALUE : 0.3f, true), 0.0f, 0.0f, 8.0f, 0.0f, 11);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(function0);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            o7l o7lVarN = jq6.n(h94Var.a / h94Var.b, l7lVar, false);
            int i5 = i3 & 7168;
            mok mokVarC2 = rj3.c(ka3Var, false);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarN);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(function0);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            gh5Var.invoke(fk3.a, wceVar, Integer.valueOf(((i5 >> 6) & SyslogConstants.LOG_ALERT) | 6));
            wceVar.w(true);
            wceVar.w(true);
            if (0.7f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar = new uvh(0.7f > Float.MAX_VALUE ? Float.MAX_VALUE : 0.7f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, uvhVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(function0);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF4, wa1Var4);
            gh5Var2.invoke(wceVar, Integer.valueOf((i3 >> 12) & 14));
            gh5Var3.invoke(wceVar, Integer.valueOf((i3 >> 15) & 14));
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(h94Var, i2);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void q(dm10 dm10Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        jy9 jy9Var = jy9.r;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2131400384);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(dm10Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            boolean z = !dm10Var.r();
            boolean z2 = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar2.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new p2a(dm10Var, function0, (byte) 28);
                wceVar2.R0(objO0);
            }
            Function0 function1 = (Function0) objO0;
            am10 am10VarS = dm10Var.s();
            if (Intrinsics.f(am10VarS, zl10.a)) {
                wceVar2.F0(248184440);
                jy9Var.E(dm10Var.q(), null, function1, o7lVar, null, false, z, null, null, 0, 0, wceVar2, ((i3 << 3) & 7168) | 48, 4016);
                wceVar = wceVar2;
                wceVar.w(false);
            } else {
                if (!Intrinsics.f(am10VarS, yl10.a)) {
                    throw yjx.p(wceVar2, 423645097, false);
                }
                wceVar2.F0(248459193);
                jy9Var.t(dm10Var.q(), null, function1, o7lVar, null, false, z, null, null, 0, 0, wceVar2, ((i3 << 3) & 7168) | 48, 0, 4016);
                wceVar = wceVar2;
                wceVar.w(false);
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jrd(dm10Var, function0, o7lVar, i2, (byte) 1);
        }
    }

    public static final void r(dm10 dm10Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        dm10Var.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1412666695);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(dm10Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (!wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.w0();
        } else if (dm10Var instanceof cm10) {
            wceVar.F0(363034555);
            H((cm10) dm10Var, function0, o7lVar, wceVar, i3 & 1022);
            wceVar.w(false);
        } else {
            if (!(dm10Var instanceof bm10)) {
                throw yjx.p(wceVar, 363032888, false);
            }
            wceVar.F0(363037563);
            u((bm10) dm10Var, function0, o7lVar, wceVar, i3 & 1022);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jrd(dm10Var, function0, o7lVar, i2, (byte) 0);
        }
    }

    public static final void s(vbf vbfVar, rk5 rk5Var, int i2) {
        vbfVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1717555766);
        int i3 = i2 | (wceVar.j(vbfVar) ? 4 : 2);
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            float fW = yg8.w(wceVar, R.dimen.space_24);
            l7l l7lVar = l7l.b;
            o7l o7lVarC = phw.c(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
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
            vlf vlfVar = vlf.u;
            o7l o7lVarJ0 = ut3.J0(l7lVar, fW, yg8.w(wceVar, R.dimen.space_24), 0.0f, 0.0f, 12);
            bpy bpyVar = new bpy(R.string.guide);
            mx8 mx8Var = zfx.a;
            l09 l09Var = l09.d;
            vlfVar.I(bpyVar, o7lVarJ0, null, l09Var, null, 0, 0, null, null, null, wceVar, 0, 0, 1012);
            eg4.l(vbfVar.c, ut3.J0(l7lVar, fW, yg8.w(wceVar, R.dimen.space_32), fW, 0.0f, 8), ((Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a)).screenHeightDp < 300 ? mcf.Small : mcf.Default, 0L, 0L, null, 0, wceVar, 0, SyslogConstants.LOG_CLOCK);
            wceVar = wceVar;
            h(0, wceVar, ut3.J0(l7lVar, fW, yg8.w(wceVar, R.dimen.space_32), 0.0f, yg8.w(wceVar, R.dimen.space_40), 4), vbfVar.d);
            rj3.a(yg8.n(phw.g(phw.e(ut3.G0(l7lVar, fW, yg8.w(wceVar, R.dimen.space_40)), 1.0f), 1.0f), vz4.c(l09Var.d(wceVar), 0.72f), bb20.k), wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r07(vbfVar, i2, (byte) 29);
        }
    }

    public static final void t(j4b j4bVar, rk5 rk5Var, int i2) {
        ufx ufxVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-146367737);
        int i3 = (wceVar.h(j4bVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            syi.m(new apy("Provider Key"), dpy.f(j4bVar.b), null, null, wceVar, 0, 12);
            String str = j4bVar.d;
            String strJ = j4bVar.c;
            if (str != null) {
                strJ = fbu.j(strJ, " (", str, ")");
            }
            syi.m(new apy("Provider"), dpy.f(strJ), null, null, wceVar, 0, 12);
            syi.m(new apy("Client Default"), dpy.f(j4bVar.e), null, null, wceVar, 0, 12);
            apy apyVar = new apy("Override");
            String str2 = j4bVar.g;
            if (str2 == null) {
                str2 = "None";
            }
            apy apyVar2 = new apy(str2);
            if (j4bVar.f) {
                mx8 mx8Var = zfx.a;
                ufxVar = g19.d;
            } else {
                mx8 mx8Var2 = zfx.a;
                ufxVar = l29.d;
            }
            syi.m(apyVar, apyVar2, null, ufxVar, wceVar, 0, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r07(j4bVar, i2, (byte) 11);
        }
    }

    public static final void u(bm10 bm10Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        l7l l7lVar;
        boolean z;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(901518455);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(bm10Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVar);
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
            l7l l7lVar2 = l7l.b;
            q(bm10Var, function0, u2j.C(phw.e(l7lVar2, 1.0f), "inline_footer_primary_button", wceVar2), wceVar2, i3 & 126);
            cpy cpyVar = bm10Var.c;
            if (cpyVar == null) {
                wceVar2.F0(1675411980);
                wceVar2.w(false);
                wceVar = wceVar2;
                l7lVar = l7lVar2;
                z = true;
            } else {
                wceVar2.F0(1675411981);
                zfx.b.getClass();
                e78.d(wceVar2, phw.g(l7lVar2, y29.E));
                l7lVar = l7lVar2;
                z = true;
                vlf.u.J(cpyVar, phw.e(l7lVar2, 1.0f), new uhy(3), bm10Var.d, viy.Size100, 0, 0, null, null, null, wceVar2, 24624, 992);
                wceVar = wceVar2;
                wceVar.w(false);
            }
            zfx.b.getClass();
            jwo.t(l7lVar, y29.H, wceVar, z);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) bm10Var, (Object) function0, (Object) o7lVar, i2, (byte) 9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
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
    public static final void v(hqg hqgVar, o7l o7lVar, rk5 rk5Var, int i2) {
        ?? r3;
        String str = hqgVar.a;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1029986941);
        int i3 = (wceVar.j(hqgVar) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarE, py8.d.d(wceVar), bb20.k);
            zfx.b.getClass();
            float f2 = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarN, f2, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
            if (mbj.h0(str)) {
                wceVar.F0(-705440325);
                vlf vlfVar = vlf.u;
                cpy cpyVarF = dpy.f(str);
                r3 = 0;
                vlfVar.y(cpyVarF, ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, f2, 7), null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
                wceVar.w(false);
            } else {
                r3 = 0;
                wceVar.F0(-705226673);
                wceVar.w(false);
            }
            wceVar.F0(-1546768404);
            for (gqg gqgVar : hqgVar.b) {
                if (gqgVar == null) {
                    throw yjx.p(wceVar, -454101609, r3);
                }
                wceVar.F0(-1192135986);
                w(gqgVar, wceVar, r3);
                wceVar.w(r3);
            }
            wceVar.w(r3);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ydc(hqgVar, o7lVar, i2, (byte) 24);
        }
    }

    public static final void w(gqg gqgVar, rk5 rk5Var, int i2) {
        boolean z;
        vlf vlfVar = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-876507930);
        int i3 = (wceVar.h(gqgVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            zfx.b.getClass();
            float f2 = y29.D;
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar, 0.0f, f2, 1);
            idu iduVarA = hdu.a(new j42(y29.E, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
            h7z.f(wceVar, o7lVarF, wa1Var4);
            String str = gqgVar.a;
            String str2 = gqgVar.c;
            String str3 = gqgVar.b;
            ofj.p.o(k4q.a0((Context) wceVar.n(AndroidCompositionLocals_androidKt.b), str), null, null, null, null, wceVar, 48, 28);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            if (mbj.h0(str3)) {
                wceVar.F0(-181229173);
                wceVar = wceVar;
                z = false;
                vlfVar.J(dpy.f(str3), ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.A, 7), null, null, viy.Size150, 0, 0, null, null, null, wceVar, 24576, 1004);
                wceVar.w(false);
            } else {
                wceVar = wceVar;
                z = false;
                wceVar.F0(-180989450);
                wceVar.w(false);
            }
            if (mbj.h0(str2)) {
                wceVar.F0(-180887491);
                vlfVar.I(dpy.f(str2), null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                wceVar.w(z);
            } else {
                wceVar.F0(-180665066);
                wceVar.w(z);
            }
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pbf(gqgVar, i2, (byte) 7);
        }
    }

    public static final void x(xtx xtxVar, Function1 function1, Function0 function0, Function0 function2, rk5 rk5Var, int i2) {
        int i3;
        Function1 function3;
        xtxVar.getClass();
        function1.getClass();
        function0.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-582341724);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(xtxVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function3 = function1;
            i3 |= wceVar.j(function3) ? 32 : 16;
        } else {
            function3 = function1;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            int i4 = i3 & 14;
            boolean z = ((i3 & 7168) == 2048) | (i4 == 4);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new uxd((Object) xtxVar, (Object) function2, (byte) 25);
                wceVar.R0(objO0);
            }
            Continuation continuation = null;
            d0f.i(xtxVar, null, (Function1) objO0, wceVar, i4);
            boolean z2 = (i4 == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((i3 & 896) == 256);
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                z1c z1cVar = new z1c((Object) xtxVar, (Object) function0, (Object) function3, continuation, (byte) 22);
                wceVar.R0(z1cVar);
                objO1 = z1cVar;
            }
            isg.k(wceVar, xtxVar, (Function2) objO1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) xtxVar, (Object) function1, (Object) function0, (b4e) function2, i2, (byte) 5);
        }
    }

    public static final void y(o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(191065503);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(-299877622, wceVar, new zrd(o7lVar, (byte) 14)), wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qk4(o7lVar, i2, b2);
        }
    }

    public static final void z(l4b l4bVar, Function1 function1, Function1 function2, Function0 function0, Function0 function3, Function1 function4, Function1 function5, rk5 rk5Var, int i2) {
        int i3;
        Function1 function6;
        Function1 function7;
        Function0 function8;
        Function1 function9;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(905502177);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar2.h(l4bVar) : wceVar2.j(l4bVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function6 = function1;
            i3 |= wceVar2.j(function6) ? 32 : 16;
        } else {
            function6 = function1;
        }
        if ((i2 & 384) == 0) {
            function7 = function2;
            i3 |= wceVar2.j(function7) ? 256 : 128;
        } else {
            function7 = function2;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.j(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            function8 = function3;
            i3 |= wceVar2.j(function8) ? 16384 : 8192;
        } else {
            function8 = function3;
        }
        if ((196608 & i2) == 0) {
            function9 = function4;
            i3 |= wceVar2.j(function9) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function9 = function4;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar2.j(function5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i4 = i3;
        if (wceVar2.t0(i4 & 1, (i4 & 599187) != 599186)) {
            chg.y.C(new apy(d6e.m(l4bVar.a.a, " Details")), null, 0.0f, 0.0f, null, null, false, null, szr.K(908360580, wceVar2, new dl4((Object) l4bVar, function6, function7, function8, function9, function5, (byte) 6)), wceVar2, 905969664, 254);
            wceVar = wceVar2;
            String str = l4bVar.e;
            if (str == null) {
                wceVar.F0(-873332509);
                wceVar.w(false);
            } else {
                wceVar.F0(-873332508);
                rzi.k(str, function0, wceVar, (i4 >> 6) & SyslogConstants.LOG_ALERT);
                wceVar.w(false);
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iq3((Object) l4bVar, (Object) function1, (Object) function2, (Object) function0, (Object) function3, (Object) function4, (Object) function5, i2, (byte) 4);
        }
    }
}

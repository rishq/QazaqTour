package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.userleap.internal.data.MobileReplaySettings;
import com.userleap.internal.data.SdkConfig;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.File;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class lwi {
    public static final void A(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-271936239);
        if (wceVar.t0(i & 1, i != 0)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, sao.d, wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xhw(i, (byte) 8);
        }
    }

    public static final void B(String str, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(695662191);
        int i2 = (wceVar.h(str) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ja3 ja3Var = jy9.m;
            j42 j42Var = new j42(4.0f, true, new b31((byte) 25));
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 54);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            b2p b2pVarO0 = cn3.o0(R.drawable.ic_daytime_sunset, wceVar, 0);
            o7l o7lVarN = phw.n(l7lVar, 16.0f);
            mx8 mx8Var = zfx.a;
            o29 o29Var = o29.d;
            oo3.h(b2pVarO0, null, o7lVarN, null, null, 0.0f, new ee3(o29Var.d(wceVar), 5), wceVar, 440, 56);
            vlf.u.I(dpy.e(R.string.live_share_settings_sunset_time, dpy.f(str)), null, null, o29Var, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v94(str, i, (byte) 9);
        }
    }

    public static final void C(xqo xqoVar, boolean z, hlz hlzVar, p900 p900Var, coz cozVar, aoz aozVar, boolean z2, doz dozVar, o7l o7lVar, rk5 rk5Var, int i) {
        doz dozVar2;
        p900 p900Var2;
        o7l o7lVar2;
        l7l l7lVar;
        wa1 wa1Var;
        wa1 wa1Var2;
        wa1 wa1Var3;
        vuh vuhVar;
        qa0 qa0Var;
        boolean z3;
        boolean z4;
        xqoVar.getClass();
        cozVar.getClass();
        aozVar.getClass();
        dozVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(839016352);
        int i2 = i | (wceVar.h(xqoVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.h(hlzVar) ? 256 : 128) | (wceVar.h(p900Var) ? 2048 : 1024) | (wceVar.h(aozVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.i(z2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | 100663296;
        if (wceVar.t0(i2 & 1, (i2 & 38347923) != 38347922)) {
            l7l l7lVar2 = l7l.b;
            o7l o7lVarE = phw.e(l7lVar2, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarE, py8.d.d(wceVar), pwt.d(24.0f, 24.0f, 0.0f, 0.0f, 12));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar2 = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar2);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var4 = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var4);
            wa1 wa1Var5 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var6 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var6);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            wa1 wa1Var7 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var7);
            o7l o7lVarE2 = phw.e(l7lVar2, 1.0f);
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarH0 = ut3.H0(ut3.J0(o7lVarE2, 0.0f, f, 0.0f, 0.0f, 13), f, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar2);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var4);
            h7z.f(wceVar, q2qVarP2, wa1Var5);
            u.A(iHashCode2, wceVar, wa1Var6, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF2, wa1Var7);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar2);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var4);
            h7z.f(wceVar, q2qVarP3, wa1Var5);
            u.A(iHashCode3, wceVar, wa1Var6, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF3, wa1Var7);
            if (z) {
                wceVar.F0(-1575014149);
                l7lVar = l7lVar2;
                wa1Var2 = wa1Var7;
                qa0Var = qa0Var2;
                wa1Var3 = wa1Var6;
                z3 = false;
                wa1Var = wa1Var4;
                vuhVar = vuhVar2;
                y8x.a.a(new bpy(R.string.multi_day_route_badge), u8x.a, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.C, 7), j8x.Mid, m8x.Sm, null, false, wceVar, 27696, 224);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                l7lVar = l7lVar2;
                wa1Var = wa1Var4;
                wa1Var2 = wa1Var7;
                wa1Var3 = wa1Var6;
                vuhVar = vuhVar2;
                qa0Var = qa0Var2;
                z3 = false;
                wceVar.F0(-1574620542);
                wceVar.w(false);
            }
            wceVar.w(true);
            int i3 = i2 >> 12;
            wce wceVar2 = wceVar;
            wgj.g(xqoVar, aozVar, z2, null, wceVar2, (i2 & 14) | (i3 & SyslogConstants.LOG_ALERT) | (i3 & 896));
            wceVar = wceVar2;
            if (hlzVar == null && p900Var == null) {
                wceVar.F0(505665830);
                wceVar.w(z3);
                p900Var2 = p900Var;
                dozVar2 = dozVar;
                z4 = true;
            } else {
                wceVar.F0(504427628);
                j42 j42Var = new j42(y29.A, true, new b31((byte) 25));
                ja3 ja3Var = jy9.m;
                o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, y29.C, 0.0f, 0.0f, 13);
                idu iduVarA2 = hdu.a(j42Var, ja3Var, wceVar, 48);
                int iHashCode4 = Long.hashCode(wceVar.T);
                q2q q2qVarP4 = wceVar.p();
                o7l o7lVarF4 = e78.F(wceVar, o7lVarJ0);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA2, wa1Var);
                h7z.f(wceVar, q2qVarP4, wa1Var5);
                u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF4, wa1Var2);
                if (hlzVar == null) {
                    wceVar.F0(1703641458);
                    wceVar.w(z3);
                } else {
                    wceVar.F0(1703641459);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        jxw jxwVar = new jxw(0, cozVar, coz.class, "onAlertTagClick", "onAlertTagClick()V", 0, (byte) 26);
                        wceVar.R0(jxwVar);
                        objO0 = jxwVar;
                    }
                    Function0 function0 = (Function0) ((dfh) objO0);
                    Object objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new jxw(0, cozVar, coz.class, "onAlertTagViewed", "onAlertTagViewed()V", 0, (byte) 27);
                        wceVar.R0(objO1);
                    }
                    pgj.u(hlzVar, function0, (Function0) ((dfh) objO1), new uvh(1.0f, z3), wceVar, 0);
                    Unit unit = Unit.a;
                    wceVar.w(z3);
                }
                if (hlzVar == null || p900Var == null) {
                    wceVar.F0(1704484039);
                    wceVar.w(z3);
                } else {
                    wceVar.F0(1704209472);
                    vlf.u.I(new bpy(R.string.list_item_separator_dot), null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                    wceVar = wceVar;
                    wceVar.w(z3);
                }
                if (p900Var == null) {
                    wceVar.F0(1704517983);
                    wceVar.w(z3);
                    p900Var2 = p900Var;
                    dozVar2 = dozVar;
                } else {
                    wceVar.F0(1704517984);
                    p900Var2 = p900Var;
                    dozVar2 = dozVar;
                    iyi.j(p900Var2, dozVar2, null, wceVar, 48);
                    Unit unit2 = Unit.a;
                    wceVar.w(z3);
                }
                z4 = true;
                wceVar.w(true);
                wceVar.w(z3);
            }
            wceVar.w(z4);
            wceVar.w(z4);
            o7lVar2 = l7lVar;
        } else {
            dozVar2 = dozVar;
            p900Var2 = p900Var;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ud1(xqoVar, z, hlzVar, p900Var2, cozVar, aozVar, z2, dozVar2, o7lVar2, i);
        }
    }

    public static final void D(f210 f210Var, Function0 function0, Function1 function1, Function2 function2, Function1 function3, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1513411898);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(f210Var) : wceVar.j(f210Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        boolean z = true;
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            Unit unit = Unit.a;
            int i3 = 57344 & i2;
            boolean z2 = i3 == 16384;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new hv1((byte) 15, null, function3);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            if (f210Var instanceof x110) {
                wceVar.F0(1782691878);
                bpy bpyVar = ((x110) f210Var).b;
                ncw ncwVar = ncw.Success;
                mx8 mx8Var = mx8.a;
                chj.t(bpyVar, ncwVar, o7lVar, null, ex8.F, wceVar, ((i2 >> 9) & 896) | 48, 8);
                wceVar.w(false);
            } else {
                int i4 = i2;
                if (f210Var instanceof z110) {
                    wceVar.F0(-1605052333);
                    z110 z110Var = (z110) f210Var;
                    boolean z3 = ((i4 & SyslogConstants.LOG_ALERT) == 32) | (i3 == 16384);
                    Object objO1 = wceVar.o0();
                    if (z3 || objO1 == pk5Var) {
                        objO1 = new p07(function3, function0, HttpConstants.CR);
                        wceVar.R0(objO1);
                    }
                    Function0 function4 = (Function0) objO1;
                    boolean zH = wceVar.h(z110Var.getKey());
                    Object objO2 = wceVar.o0();
                    if (zH || objO2 == pk5Var) {
                        objO2 = new exx();
                        wceVar.R0(objO2);
                    }
                    exx exxVar = (exx) objO2;
                    int i5 = i4 & 14;
                    boolean z4 = (i3 == 16384) | (i5 == 4 || ((i4 & 8) != 0 && wceVar.j(f210Var))) | ((i4 & 896) == 256);
                    Object objO3 = wceVar.o0();
                    if (z4 || objO3 == pk5Var) {
                        objO3 = new wrr(function3, f210Var, function1, (byte) 27);
                        wceVar.R0(objO3);
                    }
                    a(z110Var, function4, i0(o7lVar, exxVar, (Function0) objO3, wceVar), wceVar, i5);
                    wceVar.w(false);
                } else if (f210Var instanceof b210) {
                    wceVar.F0(-1605029514);
                    boolean zH2 = wceVar.h(((b210) f210Var).a);
                    Object objO4 = wceVar.o0();
                    if (zH2 || objO4 == pk5Var) {
                        objO4 = new exx();
                        wceVar.R0(objO4);
                    }
                    exx exxVar2 = (exx) objO4;
                    boolean z5 = ((i4 & 7168) == 2048) | (i3 == 16384);
                    if ((i4 & 14) != 4 && ((i4 & 8) == 0 || !wceVar.j(f210Var))) {
                        z = false;
                    }
                    boolean z6 = z5 | z;
                    Object objO5 = wceVar.o0();
                    if (z6 || objO5 == pk5Var) {
                        objO5 = new wrr(function3, function2, f210Var, (byte) 28);
                        wceVar.R0(objO5);
                    }
                    c(i0(o7lVar, exxVar2, (Function0) objO5, wceVar), wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1784094504);
                    wceVar.w(false);
                }
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr((Object) f210Var, (Object) function0, (Object) function1, (Object) function2, (Object) function3, (Object) o7lVar, i, (byte) 20);
        }
    }

    public static final void E(int i, int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-256780741);
        int i3 = (wceVar.f(i) ? 4 : 2) | i2 | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            e3o e3oVar = e3o.u;
            bpy bpyVar = new bpy(i);
            c39 c39Var = c39.LONG;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            e3oVar.f(bpyVar, function0, o7lVar, c39Var, bx8.I, null, null, null, null, null, null, false, wceVar, (i3 & SyslogConstants.LOG_ALERT) | 3072 | (i3 & 896), 0, 4064);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(o7lVar, function0, i, i2);
        }
    }

    public static final void F(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2136042554);
        if (wceVar.t0(i & 1, i != 0)) {
            o7l o7lVarR = phw.r(phw.c(ut3.H0(l7l.b, y29.G, 0.0f, 2), 1.0f), 1.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarR, hz8.d.d(wceVar), bb20.k), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xhw(i, (byte) 5);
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
    public static final void G(nv20 nv20Var, Function1 function1, Function0 function0, o7l o7lVar, Function0 function2, rk5 rk5Var, int i, int i2) {
        Function0 function3;
        int i3;
        Function0 function4;
        Function0 function5;
        boolean z;
        jy9 jy9Var = jy9.t;
        e0t e0tVar = e0t.x;
        nv20Var.getClass();
        function1.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1651716368);
        int i4 = (wceVar.h(nv20Var) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if ((i & 384) == 0) {
            i4 |= wceVar.j(function0) ? 256 : 128;
        }
        int i5 = i4 | (wceVar.h(o7lVar) ? 2048 : 1024);
        int i6 = i2 & 16;
        if (i6 != 0) {
            i3 = i5 | 24576;
            function3 = function2;
        } else {
            function3 = function2;
            i3 = i5 | (wceVar.j(function3) ? 16384 : 8192);
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            if (i6 != 0) {
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new wx10((byte) 12);
                    wceVar.R0(objO0);
                }
                function5 = (Function0) objO0;
            } else {
                function5 = function3;
            }
            boolean z2 = nv20Var.c;
            int i7 = nv20Var.e;
            tfg tfgVar = nv20Var.d;
            boolean z3 = nv20Var.b;
            if (z2 || z3) {
                wceVar.F0(-1157626777);
                int i8 = i3 >> 9;
                int i9 = i3;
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
                Function0 function6 = function5;
                vlf.u.J(new bpy(R.string.custom_route_details_waypoints_header), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 1022);
                wceVar = wceVar;
                zfx.b.getClass();
                e78.d(wceVar, phw.g(l7l.b, y29.A));
                wceVar.F0(-1830509450);
                int i10 = 0;
                for (Object obj : tfgVar.b) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        iz4.p();
                        throw null;
                    }
                    e0tVar.D((gu20) obj, function1, wceVar, (i9 & SyslogConstants.LOG_ALERT) | 384);
                    if (i10 < tfgVar.size() - 1 || i7 > 0) {
                        wceVar.F0(-54744067);
                        jy9Var.C(null, null, 0.0f, wceVar, 0, 7);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-54671031);
                        wceVar.w(false);
                    }
                    i10 = i11;
                }
                wceVar.w(false);
                if (nv20Var.f) {
                    wceVar.F0(-910804126);
                    e0tVar.w(i7, function0, wceVar, ((i9 >> 3) & SyslogConstants.LOG_ALERT) | 384);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-910618653);
                    wceVar.w(false);
                }
                if (z3) {
                    wceVar.F0(-910560032);
                    if (z2) {
                        wceVar.F0(-910528009);
                        jy9Var.C(null, null, 0.0f, wceVar, 0, 7);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-910454973);
                        wceVar.w(false);
                    }
                    function5 = function6;
                    e0tVar.c(z2 ? new bpy(R.string.waypoints_add_waypoint) : new bpy(R.string.custom_route_waypoints_mark_points_of_interest), function5, wceVar, (i8 & SyslogConstants.LOG_ALERT) | 384);
                    z = false;
                    wceVar.w(false);
                } else {
                    function5 = function6;
                    z = false;
                    wceVar.F0(-910065117);
                    wceVar.w(false);
                }
                wceVar.w(true);
                wceVar.w(z);
            } else {
                wceVar.F0(-1156232366);
                wceVar.w(false);
            }
            function4 = function5;
        } else {
            wceVar.w0();
            function4 = function3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y4b(nv20Var, function1, function0, o7lVar, function4, i, i2);
        }
    }

    public static final Rect H(int[] iArr, View view) {
        try {
            int[] iArr2 = new int[2];
            view.getLocationInWindow(iArr2);
            int i = iArr2[0] - iArr[0];
            int i2 = iArr2[1] - iArr[1];
            return new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2);
        } catch (Exception e) {
            String strConcat = "Unable to get relative rect for: ".concat(view.getClass().getSimpleName());
            String string = e.toString();
            si30 si30Var = si30.a;
            si30.c(d6e.B(strConcat, ": ", string), ezw.WARNING, 0, 4);
            return null;
        }
    }

    public static final void I(Canvas canvas, Rect rect) {
        RectF rectF = new RectF(rect);
        Paint paintE = n830.e(true);
        paintE.setColor(Color.rgb(255, 197, 102));
        paintE.setStyle(Paint.Style.FILL);
        canvas.drawRect(rectF, paintE);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(Color.rgb(210, 214, 220));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2.0f);
        canvas.drawRect(rectF, paint);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(Color.rgb(47, 46, 44));
        paint2.setTextSize(40.0f);
        paint2.setFakeBoldText(true);
        paint2.setTextAlign(Paint.Align.CENTER);
        canvas.drawText("Sprig Survey", rectF.centerX(), rectF.centerY() - ((paint2.ascent() + paint2.descent()) / 2.0f), paint2);
    }

    public static final void J(ArrayList arrayList, int[] iArr, View view) {
        Rect rectH;
        boolean zC0;
        try {
            if (view.getVisibility() == 0 && (rectH = H(iArr, view)) != null) {
                try {
                    zC0 = c0(view);
                } catch (Exception unused) {
                    zC0 = true;
                }
                arrayList.add(new al30(view.getClass().getSimpleName(), view instanceof nl30, zC0, rectH));
                if (view instanceof ViewGroup) {
                    int childCount = ((ViewGroup) view).getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        try {
                            View childAt = ((ViewGroup) view).getChildAt(i);
                            if (childAt != null) {
                                J(arrayList, iArr, childAt);
                            }
                        } catch (Exception e) {
                            String str = "Unable to access child in hierarchy (hierarchy changed): " + view.getClass().getSimpleName();
                            String string = e.toString();
                            si30 si30Var = si30.a;
                            si30.c(str + ": " + string, ezw.WARNING, 0, 4);
                        }
                    }
                }
            }
        } catch (Exception e2) {
            String strConcat = "Unexpected error traversing hierarchy for view: ".concat(view.getClass().getSimpleName());
            String string2 = e2.toString();
            si30 si30Var2 = si30.a;
            si30.c(d6e.B(strConcat, ": ", string2), ezw.ERROR, 0, 4);
        }
    }

    public static final void K(String str, StringBuilder sb, List list) {
        sb.append(jwo.j(list.size(), "-- ", str, " (", ") --"));
        sb.append('\n');
        if (list.isEmpty()) {
            sb.append("(none)");
            sb.append('\n');
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sb.append(gfj.i0((ua4) it.next()));
                sb.append('\n');
            }
        }
        sb.append('\n');
    }

    public static final void L(StringBuilder sb, String str, tfg tfgVar) {
        List list = tfgVar.b;
        sb.append(jwo.j(list.size(), "-- ", str, " (", ") --"));
        sb.append('\n');
        if (list.isEmpty()) {
            sb.append("(none)");
            sb.append('\n');
        } else {
            Iterator<E> it = tfgVar.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
                sb.append('\n');
            }
        }
        sb.append('\n');
    }

    public static final Object M(View view) {
        if (!Intrinsics.f(Looper.myLooper(), Looper.getMainLooper())) {
            si30 si30Var = si30.a;
            si30.c("asBitmap() called off main thread", ezw.ERROR, 0, 4);
            ect ectVar = gct.c;
            StringBuilder sbT = u.t(Thread.currentThread().getId(), "asBitmap() must be called on the main thread for Compose compatibility. Current thread: ", Thread.currentThread().getName(), " (id=");
            sbT.append(")");
            return new fct(new IllegalStateException(sbT.toString()));
        }
        if (!view.isAttachedToWindow()) {
            ect ectVar2 = gct.c;
            return new fct(new IllegalStateException(d6e.B("View ", view.getClass().getSimpleName(), " is not attached to window.")));
        }
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            ect ectVar3 = gct.c;
            String simpleName = view.getClass().getSimpleName();
            int width = view.getWidth();
            int height = view.getHeight();
            StringBuilder sbS = u.s(width, "View ", simpleName, " has invalid dimensions: width=", ", height=");
            sbS.append(height);
            return new fct(new IllegalStateException(sbS.toString()));
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            try {
                view.draw(canvas);
                try {
                    h0(view, canvas);
                    ect ectVar4 = gct.c;
                    return bitmapCreateBitmap;
                } catch (Exception e) {
                    String strConcat = "Redaction failed for view: ".concat(view.getClass().getSimpleName());
                    String string = e.toString();
                    si30 si30Var2 = si30.a;
                    si30.c(d6e.B(strConcat, ": ", string), ezw.ERROR, 0, 4);
                    ect ectVar5 = gct.c;
                    return new fct(new RuntimeException(strConcat, e));
                }
            } catch (Exception e2) {
                try {
                    bitmapCreateBitmap.recycle();
                } catch (Exception unused) {
                    si30 si30Var3 = si30.a;
                    si30.c("Unexpected error recycling bitmap", ezw.ERROR, 0, 4);
                }
                String strConcat2 = "Failed to draw view on canvas: ".concat(view.getClass().getSimpleName());
                String string2 = e2.toString();
                si30 si30Var4 = si30.a;
                si30.c(d6e.B(strConcat2, ": ", string2), ezw.ERROR, 0, 4);
                ect ectVar6 = gct.c;
                return new fct(new RuntimeException(strConcat2, e2));
            }
        } catch (Exception e3) {
            ect ectVar7 = gct.c;
            return new fct(new RuntimeException("Failed to create bitmap: ".concat(view.getClass().getSimpleName()), e3));
        }
    }

    public static final ArrayList N(t60 t60Var, Context context) {
        byte b;
        boolean zT;
        t60Var.getClass();
        context.getClass();
        List listJ = iz4.j(new box(StringsKt.r0(t60Var.c.c).toString(), t60Var.f.b), new fox(mcj.J(t60Var.b, context)));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listJ) {
            gox goxVar = (gox) obj;
            goxVar.getClass();
            if (goxVar instanceof eox) {
                b = 0;
            } else if (goxVar instanceof box) {
                b = 1;
            } else if (goxVar instanceof aox) {
                b = 2;
            } else if (goxVar instanceof cox) {
                b = 3;
            } else if (goxVar instanceof dox) {
                b = 4;
            } else {
                b = goxVar instanceof fox ? (byte) 5 : (byte) -2;
            }
            if (b == 0) {
                zT = StringsKt.T(((eox) goxVar).a);
            } else if (b == 1) {
                zT = StringsKt.T(((box) goxVar).a);
            } else if (b == 2) {
                zT = StringsKt.T(((aox) goxVar).a);
            } else if (b == 3) {
                zT = StringsKt.T(((cox) goxVar).a);
            } else if (b == 4) {
                zT = false;
            } else {
                if (b != 5) {
                    k530.a();
                    return null;
                }
                zT = StringsKt.T(((fox) goxVar).a);
            }
            if (!zT) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static qq8 O(long j, long j2, long j3, long j4, long j5, rk5 rk5Var, int i) {
        long jD;
        if ((i & 1) != 0) {
            jD = ((t05) ((wce) rk5Var).n(u05.a)).d();
        } else {
            jD = j;
        }
        bx9 bx9Var = u05.a;
        wce wceVar = (wce) rk5Var;
        long jC = ((t05) wceVar.n(bx9Var)).c();
        long j6 = ((vz4) wceVar.n(wa6.a)).a;
        if (((t05) wceVar.n(bx9Var)).g()) {
            uq50.R(j6);
        } else {
            uq50.R(j6);
        }
        long jU = uq50.u(vz4.c(jC, 0.38f), ((t05) wceVar.n(bx9Var)).f());
        long jD2 = (i & 4) != 0 ? ((t05) ((wce) rk5Var).n(bx9Var)).d() : j2;
        long jC2 = (i & 8) != 0 ? vz4.c(jD2, 0.24f) : j3;
        long jC3 = vz4.c(((t05) ((wce) rk5Var).n(bx9Var)).c(), 0.32f);
        long jC4 = vz4.c(jC3, 0.12f);
        long jC5 = (i & 64) != 0 ? vz4.c(u05.b(jD2, rk5Var), 0.54f) : j4;
        return new qq8(jD, jU, jD2, jC2, jC3, jC4, jC5, (i & 128) != 0 ? vz4.c(jD2, 0.54f) : j5, vz4.c(jC5, 0.12f), vz4.c(jC4, 0.12f));
    }

    public static long[] P(long[]... jArr) {
        long length = 0;
        for (long[] jArr2 : jArr) {
            length += (long) jArr2.length;
        }
        int i = (int) length;
        ln1.s(length, "the total number of elements (%s) in the arrays must fit in an int", length == ((long) i));
        long[] jArr3 = new long[i];
        int length2 = 0;
        for (long[] jArr4 : jArr) {
            System.arraycopy(jArr4, 0, jArr3, length2, jArr4.length);
            length2 += jArr4.length;
        }
        return jArr3;
    }

    public static void Q(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("k");
                String strOptString2 = jSONObjectOptJSONObject.optString("v");
                strOptString.getClass();
                if (strOptString.length() != 0) {
                    CopyOnWriteArraySet copyOnWriteArraySetA = z2l.a();
                    next.getClass();
                    List listSplit$default = StringsKt__StringsKt.split$default(strOptString, new String[]{","}, false, 0, 6, null);
                    strOptString2.getClass();
                    copyOnWriteArraySetA.add(new z2l(next, strOptString2, listSplit$default));
                }
            }
        }
    }

    public static egd R(bvt bvtVar, String[] strArr, ny10 ny10Var) {
        return T(bvtVar, strArr, ny10Var).H(fz2.LATEST);
    }

    public static final s2x S(x9l x9lVar, x9l x9lVar2) {
        x9lVar.getClass();
        x9lVar2.getClass();
        x9lVar.K().size();
        x9lVar2.K().size();
        List listK = x9lVar.K();
        listK.getClass();
        List list = listK;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((t310) it.next()).f());
        }
        List listK2 = x9lVar2.K();
        listK2.getClass();
        List list2 = listK2;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            vcw vcwVarH = ((t310) it2.next()).H();
            vcwVarH.getClass();
            arrayList2.add(new d410(vcwVarH));
        }
        Map mapL = sjk.l(CollectionsKt.U0(arrayList, arrayList2));
        mapL.getClass();
        return new s2x(mapL, (byte) 1);
    }

    public static vf3 T(bvt bvtVar, String[] strArr, Function1 function1) {
        return cn1.j(new w8b(mwr.F(bvtVar, false, strArr, function1), (byte) 3), bvtVar.m());
    }

    public static rew U(bvt bvtVar, Function1 function1) {
        return oo3.S(bvtVar.m().minusKey(hct.j), new ww7(bvtVar, function1, (Continuation) null));
    }

    public static final void V(ch10 ch10Var) {
        ch10Var.getClass();
        gjk gjkVar = gjk.u;
        synchronized (gjkVar) {
            if (gjk.v == null) {
                throw new IllegalStateException("UploadPersistence wasn't initialized. Have you called MuxUploadSdk.initialize(Context)?");
            }
            LinkedHashMap linkedHashMapW0 = gjkVar.W0();
            linkedHashMapW0.remove(ch10Var.c.getAbsolutePath());
            gjkVar.Z0(linkedHashMapW0);
        }
    }

    public static final Bitmap W(ContextThemeWrapper contextThemeWrapper, int i) {
        contextThemeWrapper.getClass();
        Drawable drawable = contextThemeWrapper.getDrawable(i);
        if (drawable != null) {
            return yqk.F(drawable);
        }
        wg3.l(fbu.f(i, "Missing drawable for resource id: "));
        return null;
    }

    public static gp30 X(Context context) {
        return new gp30(context, null, gp30.b, wfy.c, j1f.c);
    }

    public static final y5y Y(Long l, x8g x8gVar, o7l o7lVar, rk5 rk5Var) {
        mx8 mx8Var = zfx.a;
        x5y x5yVar = new x5y(x8gVar, a9g.b, o7lVar, null, f29.d, 40);
        if (l == null) {
            wce wceVar = (wce) rk5Var;
            wceVar.F0(-457713408);
            wceVar.w(false);
            return x5yVar;
        }
        wce wceVar2 = (wce) rk5Var;
        wceVar2.F0(-458263348);
        rcg rcgVarX = fti.X((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b), l.longValue(), u84.O(48.0f, wceVar2));
        l7l l7lVar = l7l.b;
        w5y w5yVar = new w5y(rcgVarX, x5yVar, new v5y(phw.n(l7lVar, 48.0f)), hzg.i(l7lVar, pwt.a));
        wceVar2.w(false);
        return w5yVar;
    }

    public static final ArrayList Z(Collection collection) {
        collection.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (obj instanceof rgy) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final void a(z110 z110Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(969666848);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(z110Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            b(o7lVar, function0, szr.K(866850905, wceVar, new x4u(z110Var, (byte) 23)), wceVar, ((i2 >> 6) & 14) | 384 | (i2 & SyslogConstants.LOG_ALERT), 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vyz(z110Var, function0, o7lVar, i, (byte) 6);
        }
    }

    public static int a0(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static final void b(o7l o7lVar, Function0 function0, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1625240000);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.j(gh5Var) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            if (i4 != 0) {
                function0 = null;
            }
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(642322422, wceVar, new zgy((Object) o7lVar, (Object) function0, (Object) gh5Var, (byte) 22)), wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        Function0 function1 = function0;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ga1(o7lVar, function1, gh5Var, i, i2);
        }
    }

    public static final boolean b0(View view) {
        view.getClass();
        if (!(view instanceof EditText)) {
            return false;
        }
        int inputType = ((EditText) view).getInputType() & 4080;
        return inputType == 128 || inputType == 224 || inputType == 16;
    }

    public static final void c(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(21068191);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(1957927306, wceVar, new cxt(o7lVar, (byte) 14)), wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, (byte) 15);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x008a  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d1 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x00af A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00c7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public static final boolean c0(View view) {
        SdkConfig sdkConfig;
        boolean z;
        Class<?> superclass;
        Class<?> superclass2;
        MobileReplaySettings mobileReplaySettings;
        MobileReplaySettings mobileReplaySettings2;
        view.getClass();
        try {
            if (!b0(view)) {
                Set<String> unmaskClasses = null;
                try {
                    SdkConfig.Companion.getClass();
                    sdkConfig = SdkConfig.instance;
                } catch (Exception unused) {
                    sdkConfig = null;
                }
                Set<String> maskClasses = (sdkConfig == null || (mobileReplaySettings2 = sdkConfig.getMobileReplaySettings()) == null) ? null : mobileReplaySettings2.getMaskClasses();
                if (sdkConfig != null && (mobileReplaySettings = sdkConfig.getMobileReplaySettings()) != null) {
                    unmaskClasses = mobileReplaySettings.getUnmaskClasses();
                }
                String simpleName = view.getClass().getSimpleName();
                if (unmaskClasses != null && unmaskClasses.contains(simpleName)) {
                    return false;
                }
                if (maskClasses == null || !maskClasses.contains(simpleName)) {
                    if (!(view instanceof EditText)) {
                        z = view instanceof TextView;
                        if (z || (view instanceof EditText) || (view instanceof Button)) {
                            if (!z && (((view instanceof EditText) || (view instanceof Button)) && maskClasses != null && maskClasses.contains("TextView"))) {
                                return false;
                            }
                            for (superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                                if (unmaskClasses == null && unmaskClasses.contains(superclass.getSimpleName())) {
                                    return false;
                                }
                            }
                            for (superclass2 = view.getClass(); superclass2 != null; superclass2 = superclass2.getSuperclass()) {
                                if (maskClasses != null || !maskClasses.contains(superclass2.getSimpleName())) {
                                }
                            }
                            if (view instanceof WebView) {
                                return false;
                            }
                        } else {
                            if (unmaskClasses != null && unmaskClasses.contains("TextView")) {
                                return false;
                            }
                            if (maskClasses == null || !maskClasses.contains("TextView")) {
                                if (!z) {
                                }
                                while (superclass != null) {
                                    if (unmaskClasses == null) {
                                    }
                                }
                                while (superclass2 != null) {
                                    if (maskClasses != null) {
                                    }
                                }
                                if (view instanceof WebView) {
                                    return false;
                                }
                            }
                        }
                    } else {
                        if (unmaskClasses != null && unmaskClasses.contains("EditText")) {
                            return false;
                        }
                        if (maskClasses == null || !maskClasses.contains("EditText")) {
                            z = view instanceof TextView;
                            if (z) {
                                if (!z) {
                                }
                                while (superclass != null) {
                                    if (unmaskClasses == null) {
                                    }
                                }
                                while (superclass2 != null) {
                                    if (maskClasses != null) {
                                    }
                                }
                                if (view instanceof WebView) {
                                    return false;
                                }
                            } else {
                                if (!z) {
                                }
                                while (superclass != null) {
                                    if (unmaskClasses == null) {
                                    }
                                }
                                while (superclass2 != null) {
                                    if (maskClasses != null) {
                                    }
                                }
                                if (view instanceof WebView) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception unused2) {
        }
        return true;
    }

    public static final void d(int i, String str, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(142545423);
        int i3 = (wceVar.f(i) ? 4 : 2) | i2 | (wceVar.h(str) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            zfx.b.getClass();
            float f = y29.E;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, f));
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7lVar);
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
            bpy bpyVar = new bpy(i);
            uiy uiyVar = uiy.Size200;
            vlfVar.I(bpyVar, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            e78.d(wceVar, phw.g(l7lVar, y29.A));
            vlfVar.I(dpy.f(str), null, null, l29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new z94(i, str, i2, (byte) 3);
        }
    }

    public static final void d0(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        String strZ = s39.z("Trail_Search_Result_Selected");
        HashMap map = new HashMap();
        String strK = fbu.k("result_name", map, str, strZ);
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(s39.z("result_object_id"), str2);
        uq50.e0(new s39(strK, map2).V("selected_from_search_history", String.valueOf(z)));
    }

    public static final void e(rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-989050747);
        if ((i & 6) == 0) {
            i2 = (wceVar.e(24.0f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        boolean z = false;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7l o7lVarH0 = ut3.H0(phw.g(phw.e(l7l.b, 1.0f), 1.0f), 24.0f, 0.0f, 2);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarH0, hz8.d.d(wceVar), bb20.k), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x25((byte) 12, i, z);
        }
    }

    public static mb20 e0(String str) {
        str.getClass();
        int length = str.length();
        int i = 0;
        if (length == 32) {
            long j = 0;
            while (i < 16) {
                long j2 = j << 4;
                char cCharAt = str.charAt(i);
                if ((cCharAt >>> '\b') == 0) {
                    long j3 = mpf.b[cCharAt];
                    if (j3 >= 0) {
                        j = j2 | j3;
                        i++;
                    }
                }
                swi.R(i, str, "a hexadecimal digit");
                throw null;
            }
            long j4 = 0;
            for (int i2 = 16; i2 < 32; i2++) {
                long j5 = j4 << 4;
                char cCharAt2 = str.charAt(i2);
                if ((cCharAt2 >>> '\b') == 0) {
                    long j6 = mpf.b[cCharAt2];
                    if (j6 >= 0) {
                        j4 = j5 | j6;
                    }
                }
                swi.R(i2, str, "a hexadecimal digit");
                throw null;
            }
            if (j != 0 || j4 != 0) {
                return new mb20(j, j4);
            }
        } else {
            if (length != 36) {
                StringBuilder sb = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
                sb.append(str.length() <= 64 ? str : str.substring(0, 64).concat("..."));
                sb.append("\" of length ");
                sb.append(str.length());
                throw new IllegalArgumentException(sb.toString());
            }
            long j7 = 0;
            while (i < 8) {
                long j8 = j7 << 4;
                char cCharAt3 = str.charAt(i);
                if ((cCharAt3 >>> '\b') == 0) {
                    long j9 = mpf.b[cCharAt3];
                    if (j9 >= 0) {
                        j7 = j8 | j9;
                        i++;
                    }
                }
                swi.R(i, str, "a hexadecimal digit");
                throw null;
            }
            if (str.charAt(8) != '-') {
                swi.R(8, str, "'-' (hyphen)");
                throw null;
            }
            long j10 = 0;
            for (int i3 = 9; i3 < 13; i3++) {
                long j11 = j10 << 4;
                char cCharAt4 = str.charAt(i3);
                if ((cCharAt4 >>> '\b') == 0) {
                    long j12 = mpf.b[cCharAt4];
                    if (j12 >= 0) {
                        j10 = j11 | j12;
                    }
                }
                swi.R(i3, str, "a hexadecimal digit");
                throw null;
            }
            if (str.charAt(13) != '-') {
                swi.R(13, str, "'-' (hyphen)");
                throw null;
            }
            long j13 = 0;
            for (int i4 = 14; i4 < 18; i4++) {
                long j14 = j13 << 4;
                char cCharAt5 = str.charAt(i4);
                if ((cCharAt5 >>> '\b') == 0) {
                    long j15 = mpf.b[cCharAt5];
                    if (j15 >= 0) {
                        j13 = j14 | j15;
                    }
                }
                swi.R(i4, str, "a hexadecimal digit");
                throw null;
            }
            if (str.charAt(18) != '-') {
                swi.R(18, str, "'-' (hyphen)");
                throw null;
            }
            long j16 = 0;
            for (int i5 = 19; i5 < 23; i5++) {
                long j17 = j16 << 4;
                char cCharAt6 = str.charAt(i5);
                if ((cCharAt6 >>> '\b') == 0) {
                    long j18 = mpf.b[cCharAt6];
                    if (j18 >= 0) {
                        j16 = j17 | j18;
                    }
                }
                swi.R(i5, str, "a hexadecimal digit");
                throw null;
            }
            if (str.charAt(23) != '-') {
                swi.R(23, str, "'-' (hyphen)");
                throw null;
            }
            long j19 = 0;
            for (int i6 = 24; i6 < 36; i6++) {
                long j20 = j19 << 4;
                char cCharAt7 = str.charAt(i6);
                if ((cCharAt7 >>> '\b') == 0) {
                    long j21 = mpf.b[cCharAt7];
                    if (j21 >= 0) {
                        j19 = j20 | j21;
                    }
                }
                swi.R(i6, str, "a hexadecimal digit");
                throw null;
            }
            long j22 = (j7 << 32) | (j10 << 16) | j13;
            long j23 = (j16 << 48) | j19;
            if (j22 != 0 || j23 != 0) {
                return new mb20(j22, j23);
            }
        }
        return mb20.d;
    }

    public static final void f(String str, String str2, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        Function0 function2;
        String str3 = str2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1869542841);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(str3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            mx8 mx8Var = zfx.a;
            gz8 gz8Var = gz8.d;
            o7l o7lVarU0 = ut3.u0(uq50.n(o7lVar, 1.0f, new wrw(gz8Var.d(wceVar)), pwt.b(8.0f)), czg.Min);
            ja3 ja3Var = jy9.m;
            h42 h42Var = al6.b;
            idu iduVarA = hdu.a(h42Var, ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarU0);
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
            boolean z = (i2 & 896) == 256;
            Object objO0 = wceVar.o0();
            boolean z2 = z;
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new hua(function0, (byte) 24);
                wceVar.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarC = u2j.C(phw.x(phw.v(ut3.G0(b.c(l7lVar, false, null, null, (Function0) objO0, 15), 16.0f, 12.0f), 3), 3), "live_share_settings_end_date_row", wceVar);
            idu iduVarA2 = hdu.a(h42Var, ja3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarC);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            oo3.h(cn3.o0(R.drawable.ic_denali_calendar, wceVar, 0), null, null, null, null, 0.0f, null, wceVar, 56, 124);
            vlf vlfVar = vlf.u;
            vlfVar.I(dpy.f(str), ut3.J0(l7lVar, 12.0f, 0.0f, 0.0f, 0.0f, 14), null, null, null, 0, 0, null, null, null, wceVar, 48, 0, 1020);
            wceVar.w(true);
            j62.i(phw.r(phw.c(l7lVar, 1.0f), 1.0f), gz8Var.d(wceVar), 0.0f, wceVar, 6, 12);
            boolean z3 = (i2 & 7168) == 2048;
            Object objO1 = wceVar.o0();
            if (z3 || objO1 == pk5Var) {
                function2 = function1;
                objO1 = new hua(function2, (byte) 25);
                wceVar.R0(objO1);
            } else {
                function2 = function1;
            }
            o7l o7lVarC2 = u2j.C(phw.e(phw.v(ut3.G0(b.c(l7lVar, false, null, null, (Function0) objO1, 15), 16.0f, 12.0f), 3), 1.0f), "live_share_settings_end_time_row", wceVar);
            idu iduVarA3 = hdu.a(h42Var, ja3Var, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarC2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA3, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            oo3.h(cn3.o0(R.drawable.ic_denali_time, wceVar, 0), null, null, null, null, 0.0f, null, wceVar, 56, 124);
            str3 = str2;
            vlfVar.I(new apy(str3), ut3.J0(l7lVar, 12.0f, 0.0f, 0.0f, 0.0f, 14), null, null, null, 0, 0, null, null, null, wceVar, 48, 0, 1020);
            wceVar = wceVar;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            function2 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob((Object) str, (Object) str3, (Object) function0, (Object) function2, (Object) o7lVar, i, (byte) 24);
        }
    }

    public static final yg10 f0(JSONObject jSONObject) throws JSONException {
        File file = new File(jSONObject.getString(Action.FILE_ATTRIBUTE));
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        int iOptInt = jSONObject2.optInt("chunk_size");
        String strOptString = jSONObject2.optString(RtspHeaders.Values.URL);
        strOptString.getClass();
        return new yg10(file, strOptString, iOptInt, jSONObject2.optInt("retries_per_chunk"), jSONObject2.optBoolean("opt_out"), jSONObject2.optLong("saved_at_local_ms"), jSONObject2.optInt("state"), jSONObject2.optLong("bytes_sent"));
    }

    public static final void g(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1609658997);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2 << 3;
            e3o.u.g(new bpy(R.string.live_share_settings_end_time_update_success), function0, o7lVar, c39.LONG, new w8g(R.drawable.ic_denali_time), null, null, null, null, null, null, false, wceVar, (i3 & SyslogConstants.LOG_ALERT) | 3072 | (i3 & 896), 0, 4064);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar, i, (byte) 10);
        }
    }

    public static final long g0(ch10 ch10Var) {
        ch10Var.getClass();
        yg10 yg10Var = (yg10) gjk.u.W0().get(ch10Var.c.getAbsolutePath());
        if (yg10Var != null) {
            return yg10Var.h;
        }
        return 0L;
    }

    public static final void h(int i, rk5 rk5Var, Function1 function1, boolean z) {
        int i2;
        Function1 function2 = function1;
        jy9 jy9Var = jy9.r;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1087952839);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.j(function2) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            pk5 pk5Var = qk5.a;
            if (z) {
                wceVar.F0(-1379596418);
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                idu iduVarA = hdu.a(new j42(y29.C, true, new e42(jy9.p, b)), jy9.l, wceVar, 0);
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
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                bpy bpyVarF = cy3.f(wceVar, o7lVarF, ik5.d, R.string.navigator_bottom_sheet_activation_report);
                int i3 = i2;
                bpy bpyVar = new bpy(R.string.accessibility_navigator_bottom_sheet_activation_report);
                xp3 xp3Var = xp3.MEDIUM;
                mx8 mx8Var = mx8.a;
                cx8 cx8Var = cx8.F;
                if (1.0f <= 0.0d) {
                    emg.a("invalid weight; must be greater than zero");
                }
                uvh uvhVar = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                float f = y29.G;
                o7l o7lVarJ0 = ut3.J0(uvhVar, f, 0.0f, 0.0f, 0.0f, 14);
                int i4 = i3 & 14;
                boolean z2 = i4 == 4;
                Object objO0 = wceVar.o0();
                if (z2 || objO0 == pk5Var) {
                    objO0 = new ksk(function2, (byte) 15);
                    wceVar.R0(objO0);
                }
                jy9Var.y(bpyVarF, bpyVar, (Function0) objO0, o7lVarJ0, xp3Var, false, false, null, cx8Var, 0, 0, wceVar, 24576, 3808);
                bpy bpyVar2 = new bpy(R.string.navigator_bottom_sheet_activation_pause);
                ex8 ex8Var = ex8.m;
                o7l o7lVarC = u2j.C(l7lVar, "navigator_activation_playpause_button", wceVar);
                if (1.0f <= 0.0d) {
                    emg.a("invalid weight; must be greater than zero");
                }
                o7l o7lVarJ1 = ut3.J0(o7lVarC.d(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true)), 0.0f, 0.0f, f, 0.0f, 11);
                boolean z3 = i4 == 4;
                Object objO1 = wceVar.o0();
                if (z3 || objO1 == pk5Var) {
                    function2 = function1;
                    objO1 = new ksk(function2, (byte) 16);
                    wceVar.R0(objO1);
                } else {
                    function2 = function1;
                }
                jy9Var.E(bpyVar2, null, (Function0) objO1, o7lVarJ1, xp3Var, false, false, null, ex8Var, 0, 0, wceVar, 24624, 3808);
                wceVar.w(true);
                wceVar.w(false);
            } else {
                bpy bpyVarH = yjx.h(-1378180462, R.string.navigator_bottom_sheet_activation_pause, wceVar);
                xp3 xp3Var2 = xp3.MEDIUM;
                o7l o7lVarR = phw.r(u2j.C(l7lVar, "navigator_activation_playpause_button", wceVar), 190.0f);
                boolean z4 = (i2 & 14) == 4;
                Object objO2 = wceVar.o0();
                if (z4 || objO2 == pk5Var) {
                    objO2 = new ksk(function2, (byte) 17);
                    wceVar.R0(objO2);
                }
                function2 = function2;
                jy9Var.E(bpyVarH, null, (Function0) objO2, o7lVarR, xp3Var2, true, false, null, null, 0, 0, wceVar, 221232, 4032);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clg(i, function2, z);
        }
    }

    public static final void h0(View view, Canvas canvas) {
        Paint paint = new Paint();
        paint.setColor(-16777216);
        paint.setStyle(Paint.Style.FILL);
        ArrayList<al30> arrayList = new ArrayList();
        int[] iArr = new int[2];
        try {
            view.getLocationInWindow(iArr);
            J(arrayList, iArr, view);
        } catch (Exception e) {
            String strConcat = "Unable to get location in window: ".concat(view.getClass().getSimpleName());
            String string = e.toString();
            si30 si30Var = si30.a;
            si30.c(d6e.B(strConcat, ": ", string), ezw.WARNING, 0, 4);
        }
        for (al30 al30Var : arrayList) {
            if (al30Var.c) {
                try {
                    boolean z = al30Var.b;
                    Rect rect = al30Var.d;
                    if (z) {
                        I(canvas, rect);
                    } else {
                        canvas.drawRect(rect, paint);
                    }
                } catch (Exception e2) {
                    String strConcat2 = "Unexpected error redacting details for: ".concat(view.getClass().getSimpleName());
                    String string2 = e2.toString();
                    si30 si30Var2 = si30.a;
                    si30.c(d6e.B(strConcat2, ": ", string2), ezw.ERROR, 0, 4);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x043c  */
    /* JADX WARN: Code duplicated, block: B:108:0x045c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0464  */
    /* JADX WARN: Code duplicated, block: B:111:0x0466  */
    /* JADX WARN: Code duplicated, block: B:115:0x046f  */
    /* JADX WARN: Code duplicated, block: B:118:0x047d  */
    /* JADX WARN: Code duplicated, block: B:119:0x047f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0488  */
    /* JADX WARN: Code duplicated, block: B:126:0x049f  */
    /* JADX WARN: Code duplicated, block: B:69:0x02da  */
    /* JADX WARN: Code duplicated, block: B:72:0x030e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0310  */
    /* JADX WARN: Code duplicated, block: B:76:0x0396  */
    /* JADX WARN: Code duplicated, block: B:77:0x0398  */
    /* JADX WARN: Code duplicated, block: B:81:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:84:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:91:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:93:0x0411  */
    /* JADX WARN: Code duplicated, block: B:95:0x041e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0428  */
    /* JADX WARN: Code duplicated, block: B:98:0x0431  */
    /* JADX WARN: Code duplicated, block: B:99:0x0433  */
    public static final void i(mwi mwiVar, Function0 function0, Function0 function1, Function1 function2, rk5 rk5Var, int i, int i2) {
        Function1 function3;
        int i3;
        mwi mwiVar2;
        Function1 function4;
        Function1 function5;
        pk5 pk5Var;
        Function1 function6;
        String str;
        boolean z;
        boolean z2;
        Object objO0;
        boolean z3;
        fk3 fk3Var;
        boolean z4;
        Integer num;
        boolean z5;
        Object objO1;
        boolean z6;
        Object objO2;
        boolean z7;
        Object objO3;
        boolean z8;
        Object objO4;
        ka3 ka3Var = jy9.j;
        mwiVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-167366173);
        int i4 = (wceVar.h(mwiVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i4 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= wceVar.j(function1) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 = i4 | 3072;
            function3 = function2;
        } else {
            function3 = function2;
            i3 = i4 | (wceVar.j(function3) ? 2048 : 1024);
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            pk5 pk5Var2 = qk5.a;
            if (i5 != 0) {
                Object objO5 = wceVar.o0();
                if (objO5 == pk5Var2) {
                    objO5 = new y5i((byte) 28);
                    wceVar.R0(objO5);
                }
                function5 = (Function1) objO5;
            } else {
                function5 = function3;
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarO = o41.O(o41.Y(l7lVar));
            mx8 mx8Var = zfx.a;
            o7l o7lVarD = phw.d(yg8.n(o7lVarO, py8.d.d(wceVar), bb20.k), 1.0f);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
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
            d19 d19Var = d19.d;
            Function1 function7 = function5;
            int i6 = i3;
            fk1.d(hj30.d, null, szr.K(-811128493, wceVar, new de(function5, (byte) 15)), null, d19Var.d(wceVar), 0L, 0.0f, wceVar, 1573254, 42);
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarD2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            o7l o7lVarH0 = ut3.H0(l7lVar, 24.0f, 0.0f, 2);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarH0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            e78.d(wceVar, phw.n(l7lVar, 16.0f));
            h1r h1rVar = i1r.Companion;
            mwiVar2 = mwiVar;
            i1r i1rVar = mwiVar2.i;
            h1rVar.getClass();
            h1r.a(i1rVar).e(k1r.Large, wceVar, 6);
            e78.d(wceVar, phw.n(l7lVar, 16.0f));
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.live_share_settings_header), null, null, null, riy.Size500, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            e78.d(wceVar, phw.n(l7lVar, 16.0f));
            bpy bpyVar = new bpy(R.string.live_share_settings_description);
            tiy tiyVar = tiy.Size200;
            vlfVar.C(bpyVar, tiyVar, null, null, null, o29.d, 0, 0, null, wceVar, 48, 0, 988);
            e78.d(wceVar, phw.n(l7lVar, 24.0f));
            jy9 jy9Var = jy9.r;
            o7l o7lVarC = u2j.C(phw.e(l7lVar, 1.0f), "live_share_settings_share_button", wceVar);
            bpy bpyVar2 = new bpy(R.string.live_share_settings_share);
            boolean z9 = mwiVar2.a;
            int i7 = i6 & 7168;
            boolean z10 = i7 == 2048;
            Object objO6 = wceVar.o0();
            if (z10) {
                pk5Var = pk5Var2;
            } else {
                pk5Var = pk5Var2;
                if (objO6 != pk5Var) {
                    function6 = function7;
                }
                pk5 pk5Var3 = pk5Var;
                jy9Var.E(bpyVar2, null, (Function0) objO6, o7lVarC, null, z9, false, null, null, 0, 0, wceVar, 48, 4048);
                e78.d(wceVar, phw.n(l7lVar, 24.0f));
                jy9.t.D(ut3.H0(l7lVar, 0.0f, 4.0f, 1), null, 0.0f, wceVar, 6, 6);
                e78.d(wceVar, phw.n(l7lVar, 24.0f));
                vlfVar.C(new bpy(R.string.live_share_settings_end_time), tiyVar, null, null, null, null, 0, 0, null, wceVar, 48, 0, 1020);
                String str2 = mwiVar2.o;
                str = mwiVar2.m;
                if (str == null) {
                    str = "";
                }
                int i8 = i6 << 3;
                f(str2, str, function0, function1, ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 8.0f, 0.0f, 0.0f, 13), wceVar, (i8 & 896) | 24576 | (i8 & 7168));
                e78.d(wceVar, phw.n(l7lVar, 16.0f));
                if (mwiVar2.p != null) {
                    z = true;
                } else {
                    z = false;
                }
                gh5 gh5VarK = szr.K(-1856890579, wceVar, new pqg((Object) mwiVar2, (byte) 4));
                y05 y05Var = y05.a;
                j740.b(y05Var, z, null, null, null, null, gh5VarK, wceVar, 1572870, 30);
                e78.d(wceVar, y05Var.b(1.0f, l7lVar, true));
                bpy bpyVar3 = new bpy(R.string.live_share_turn_off_live_share);
                d29 d29Var = d29.d;
                c29 c29Var = c29.d;
                zp3 zp3Var = new zp3(d29Var, c29Var);
                float f = bq3.a;
                pl8 pl8VarA = bq3.a(d19Var.d(wceVar), l29.d.d(wceVar), ey8.d.d(wceVar), c29Var.d(wceVar), wceVar, 0);
                xp3 xp3Var = xp3.MEDIUM;
                o7l o7lVarC2 = u2j.C(ut3.G0(phw.v(phw.e(l7lVar, 1.0f), 3), 16.0f, 16.0f), "live_share_settings_turn_off_button", wceVar);
                if (i7 == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO0 = wceVar.o0();
                if (z2 || objO0 == pk5Var3) {
                    objO0 = new fsf(function6, HttpConstants.CR);
                    wceVar.R0(objO0);
                }
                jy9Var.v(bpyVar3, null, (Function0) objO0, zp3Var, pl8VarA, xp3Var, true, o7lVarC2, null, false, null, null, 0, 0, wceVar, 1769520, 0, 32512);
                wceVar = wceVar;
                wceVar.w(true);
                z3 = mwiVar2.d;
                fk3Var = fk3.a;
                if (z3) {
                    wceVar.F0(-1602921538);
                    if (i7 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO4 = wceVar.o0();
                    if (z8 || objO4 == pk5Var3) {
                        objO4 = new fsf(function6, (byte) 14);
                        wceVar.R0(objO4);
                    }
                    g(0, wceVar, fk3Var.a(l7lVar, ka3Var), (Function0) objO4);
                    wceVar.w(false);
                    Unit unit = Unit.a;
                } else {
                    z4 = false;
                    wceVar.F0(-1602639407);
                    num = mwiVar2.e;
                    if (num == null) {
                        wceVar.F0(-1602639408);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-1602639407);
                        int iIntValue = num.intValue();
                        if (i7 == 2048) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objO1 = wceVar.o0();
                        if (z5 || objO1 == pk5Var3) {
                            objO1 = new fsf(function6, (byte) 15);
                            wceVar.R0(objO1);
                        }
                        z4 = false;
                        E(iIntValue, 0, wceVar, fk3Var.a(l7lVar, ka3Var), (Function0) objO1);
                        Unit unit2 = Unit.a;
                        wceVar.w(false);
                    }
                    wceVar.w(z4);
                }
                if (mwiVar2.g) {
                    wceVar.F0(-1602280148);
                    if (i7 == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO2 = wceVar.o0();
                    if (z6 || objO2 == pk5Var3) {
                        objO2 = new fsf(function6, (byte) 16);
                        wceVar.R0(objO2);
                    }
                    Function0 function8 = (Function0) objO2;
                    if (i7 == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO3 = wceVar.o0();
                    if (z7 || objO3 == pk5Var3) {
                        objO3 = new fsf(function6, (byte) 17);
                        wceVar.R0(objO3);
                    }
                    syi.w(0, wceVar, function8, (Function0) objO3, mwiVar2.h);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1601981277);
                    wceVar.w(false);
                }
                wceVar.w(true);
                wceVar.w(true);
                function4 = function6;
            }
            function6 = function7;
            objO6 = new fsf(function6, (byte) 12);
            wceVar.R0(objO6);
            pk5 pk5Var4 = pk5Var;
            jy9Var.E(bpyVar2, null, (Function0) objO6, o7lVarC, null, z9, false, null, null, 0, 0, wceVar, 48, 4048);
            e78.d(wceVar, phw.n(l7lVar, 24.0f));
            jy9.t.D(ut3.H0(l7lVar, 0.0f, 4.0f, 1), null, 0.0f, wceVar, 6, 6);
            e78.d(wceVar, phw.n(l7lVar, 24.0f));
            vlfVar.C(new bpy(R.string.live_share_settings_end_time), tiyVar, null, null, null, null, 0, 0, null, wceVar, 48, 0, 1020);
            String str3 = mwiVar2.o;
            str = mwiVar2.m;
            if (str == null) {
                str = "";
            }
            int i9 = i6 << 3;
            f(str3, str, function0, function1, ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 8.0f, 0.0f, 0.0f, 13), wceVar, (i9 & 896) | 24576 | (i9 & 7168));
            e78.d(wceVar, phw.n(l7lVar, 16.0f));
            if (mwiVar2.p != null) {
                z = true;
            } else {
                z = false;
            }
            gh5 gh5VarK2 = szr.K(-1856890579, wceVar, new pqg((Object) mwiVar2, (byte) 4));
            y05 y05Var2 = y05.a;
            j740.b(y05Var2, z, null, null, null, null, gh5VarK2, wceVar, 1572870, 30);
            e78.d(wceVar, y05Var2.b(1.0f, l7lVar, true));
            bpy bpyVar4 = new bpy(R.string.live_share_turn_off_live_share);
            d29 d29Var2 = d29.d;
            c29 c29Var2 = c29.d;
            zp3 zp3Var2 = new zp3(d29Var2, c29Var2);
            float f2 = bq3.a;
            pl8 pl8VarA2 = bq3.a(d19Var.d(wceVar), l29.d.d(wceVar), ey8.d.d(wceVar), c29Var2.d(wceVar), wceVar, 0);
            xp3 xp3Var2 = xp3.MEDIUM;
            o7l o7lVarC3 = u2j.C(ut3.G0(phw.v(phw.e(l7lVar, 1.0f), 3), 16.0f, 16.0f), "live_share_settings_turn_off_button", wceVar);
            if (i7 == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO0 = wceVar.o0();
            if (z2) {
                objO0 = new fsf(function6, HttpConstants.CR);
                wceVar.R0(objO0);
            } else {
                objO0 = new fsf(function6, HttpConstants.CR);
                wceVar.R0(objO0);
            }
            jy9Var.v(bpyVar4, null, (Function0) objO0, zp3Var2, pl8VarA2, xp3Var2, true, o7lVarC3, null, false, null, null, 0, 0, wceVar, 1769520, 0, 32512);
            wceVar = wceVar;
            wceVar.w(true);
            z3 = mwiVar2.d;
            fk3Var = fk3.a;
            if (z3) {
                wceVar.F0(-1602921538);
                if (i7 == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objO4 = wceVar.o0();
                if (z8) {
                    objO4 = new fsf(function6, (byte) 14);
                    wceVar.R0(objO4);
                } else {
                    objO4 = new fsf(function6, (byte) 14);
                    wceVar.R0(objO4);
                }
                g(0, wceVar, fk3Var.a(l7lVar, ka3Var), (Function0) objO4);
                wceVar.w(false);
                Unit unit3 = Unit.a;
            } else {
                z4 = false;
                wceVar.F0(-1602639407);
                num = mwiVar2.e;
                if (num == null) {
                    wceVar.F0(-1602639408);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1602639407);
                    int iIntValue2 = num.intValue();
                    if (i7 == 2048) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z5) {
                        objO1 = new fsf(function6, (byte) 15);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new fsf(function6, (byte) 15);
                        wceVar.R0(objO1);
                    }
                    z4 = false;
                    E(iIntValue2, 0, wceVar, fk3Var.a(l7lVar, ka3Var), (Function0) objO1);
                    Unit unit4 = Unit.a;
                    wceVar.w(false);
                }
                wceVar.w(z4);
            }
            if (mwiVar2.g) {
                wceVar.F0(-1602280148);
                if (i7 == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objO2 = wceVar.o0();
                if (z6) {
                    objO2 = new fsf(function6, (byte) 16);
                    wceVar.R0(objO2);
                } else {
                    objO2 = new fsf(function6, (byte) 16);
                    wceVar.R0(objO2);
                }
                Function0 function9 = (Function0) objO2;
                if (i7 == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objO3 = wceVar.o0();
                if (z7) {
                    objO3 = new fsf(function6, (byte) 17);
                    wceVar.R0(objO3);
                } else {
                    objO3 = new fsf(function6, (byte) 17);
                    wceVar.R0(objO3);
                }
                syi.w(0, wceVar, function9, (Function0) objO3, mwiVar2.h);
                wceVar.w(false);
            } else {
                wceVar.F0(-1601981277);
                wceVar.w(false);
            }
            wceVar.w(true);
            wceVar.w(true);
            function4 = function6;
        } else {
            mwiVar2 = mwiVar;
            wceVar.w0();
            function4 = function3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gq5((Object) mwiVar2, (Object) function0, (Object) function1, function4, i, i2, (byte) 2);
        }
    }

    public static final o7l i0(o7l o7lVar, exx exxVar, Function0 function0, rk5 rk5Var) {
        return e78.p(o7lVar, new x9w(exxVar, function0, (byte) 15));
    }

    public static final void j(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1918899628);
        int i2 = (i & 6) == 0 ? (wceVar.e(24.0f) ? 4 : 2) | i : i;
        boolean z = false;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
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
            wceVar.F0(-260044417);
            for (int i3 = 0; i3 < 3; i3++) {
                zfx.b.getClass();
                j42 j42Var = new j42(y29.D, true, new b31((byte) 25));
                ja3 ja3Var = jy9.m;
                o7l o7lVarG0 = ut3.G0(phw.e(l7lVar, 1.0f), 24.0f, y29.E);
                idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarG0);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                bx9 bx9Var = biw.a;
                jy9 jy9Var = jy9.G;
                jy9Var.F(phw.n(l7lVar, 48.0f), 24.0f, false, wceVar, 54, 4);
                jy9Var.G(6, wceVar, phw.o(l7lVar, 84.0f, 16.0f), false);
                wceVar.w(true);
                if (i3 < 2) {
                    wceVar.F0(1213811469);
                    e(wceVar, i2 & 14);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1213898920);
                    wceVar.w(false);
                }
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x25((byte) 11, i, z);
        }
    }

    public static final ffp j0(vrb vrbVar, Context context, ma4 ma4Var) {
        context.getClass();
        ma4Var.getClass();
        long j = vrbVar.a;
        ri1.a.getClass();
        String strA = ri1.a(context);
        long j2 = vrbVar.a;
        return new ffp(j, new oeg(strA, d6e.j(j2, "areas/", "/profile_photo"), feg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p, vrbVar.b, ma4Var);
    }

    public static final void k(final kpl kplVar, final boolean z, final wm9 wm9Var, final boolean z2, final float f, final Function1 function1, final Function0 function0, final Function1 function2, final Function1 function3, rk5 rk5Var, final int i) {
        boolean z3;
        kplVar.getClass();
        wm9Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1159125244);
        int i2 = i | (wceVar.h(kplVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.h(wm9Var) ? 256 : 128) | (wceVar.i(z2) ? 2048 : 1024) | (wceVar.e(f) ? 16384 : 8192) | (wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function0) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(function2) ? 8388608 : 4194304) | (wceVar.j(function3) ? 67108864 : 33554432);
        if (wceVar.t0(i2 & 1, (38347923 & i2) != 38347922)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            mx8 mx8Var = zfx.a;
            boolean z4 = true;
            o7l o7lVarO = o41.O(ut3.J0(yg8.n(o7lVarE, py8.d.d(wceVar), bb20.k), 0.0f, y29.E, 0.0f, f, 5));
            mok mokVarC = rj3.c(jy9.g, false);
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
            int i3 = q1m.a[kplVar.a.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    wceVar.F0(-56940572);
                    h(((i2 >> 6) & SyslogConstants.LOG_ALERT) | ((i2 >> 15) & 14), wceVar, function1, z2);
                    wceVar.w(false);
                } else {
                    if (i3 != 3) {
                        throw yjx.p(wceVar, -56973888, false);
                    }
                    wceVar.F0(-56933567);
                    m(function1, wceVar, (i2 >> 15) & 14);
                    wceVar.w(false);
                }
                z4 = true;
            } else {
                wceVar.F0(-1766094054);
                if (kplVar.b) {
                    wceVar.F0(-1766032085);
                    z3 = false;
                    waj.o(kplVar.c, function1, function0, function2, function3, wceVar, (i2 >> 12) & 65520);
                    wceVar = wceVar;
                    wceVar.w(false);
                } else {
                    z3 = false;
                    wceVar.F0(-1765583236);
                    q(z, function1, wm9Var, function0, wceVar, ((i2 >> 3) & 14) | ((i2 >> 12) & SyslogConstants.LOG_ALERT) | (i2 & 896) | ((i2 >> 9) & 7168));
                    wceVar.w(false);
                }
                wceVar.w(z3);
            }
            wceVar.w(z4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(z, wm9Var, z2, f, function1, function0, function2, function3, i) { // from class: o1m
                public final /* synthetic */ boolean c;
                public final /* synthetic */ wm9 d;
                public final /* synthetic */ boolean e;
                public final /* synthetic */ float f;
                public final /* synthetic */ Function1 g;
                public final /* synthetic */ Function0 h;
                public final /* synthetic */ Function1 i;
                public final /* synthetic */ Function1 j;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    lwi.k(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final cs0 k0(dpb dpbVar) {
        dpbVar.getClass();
        switch (c4v.a[dpbVar.ordinal()]) {
            case 1:
                return cs0.Area;
            case 2:
                return cs0.Place;
            case 3:
                return cs0.Trail;
            case 4:
                return cs0.Poi;
            case 5:
                return cs0.Attribute;
            case 6:
                return cs0.Guide;
            case 7:
                return cs0.GuideIndex;
            case 8:
                return cs0.SponsoredList;
            case 9:
                return cs0.ExploreCollection;
            case 10:
                return cs0.Unknown;
            default:
                k530.a();
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void l(dk2 dk2Var, gw2 gw2Var, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        vlf vlfVar = vlf.t;
        dk2Var.getClass();
        gw2Var.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1730368863);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(dk2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.f(gw2Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 2048 : 1024;
        }
        byte b = 1;
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(dk2Var.e, vlfVar);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = androidx.compose.runtime.b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO1);
            }
            uhl uhlVar2 = (uhl) objO1;
            cpy cpyVar = dk2Var.f;
            boolean z = dk2Var.b;
            mxt mxtVar = null;
            Object[] objArr = 0;
            if (((Boolean) uhlVar2.getValue()).booleanValue()) {
                cpyVar = null;
            }
            boolean z2 = (i2 & 896) == 256;
            Object objO2 = wceVar2.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new s3a(function1, uhlVar2, uhlVar, (byte) 1);
                wceVar2.R0(objO2);
            }
            Function0 function0 = (Function0) objO2;
            boolean z3 = cpyVar == null && ((String) uhlVar.getValue()).length() > 0 && !z;
            vlf vlfVar2 = vlf.v;
            o7l o7lVarT = e78.T(o7lVar, "input_password");
            cpy bpyVar = new bpy(R.string.input_password);
            String str = (String) uhlVar.getValue();
            if (cpyVar != null) {
                mxtVar = new mxt(cpyVar, (cpy) (objArr == true ? 1 : 0), 6);
            }
            boolean z4 = !z;
            boolean zH = wceVar2.h(function0);
            Object objO3 = wceVar2.o0();
            if (zH || objO3 == pk5Var) {
                objO3 = new zik(function0, (byte) 4);
                wceVar2.R0(objO3);
            }
            dih dihVar = new dih((Function1) objO3, null, null, null, 62);
            List listC = a.c(gw2Var);
            Object objO4 = wceVar2.o0();
            if (objO4 == pk5Var) {
                objO4 = new t3a(uhlVar, uhlVar2, b);
                wceVar2.R0(objO4);
            }
            wceVar = wceVar2;
            vlfVar2.D(o7lVarT, bpyVar, str, mxtVar, null, 7, dihVar, z4, (Function1) objO4, listC, null, wceVar, 1572864);
            jy9.r.E(new bpy(R.string.auth_continue_cta), null, function0, phw.e(l7l.b, 1.0f), null, z3, dk2Var.b, null, null, 0, 0, wceVar, 3120, 3984);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) dk2Var, (Object) gw2Var, (Object) function1, (Object) o7lVar, i, (byte) 23);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [xm10] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [vm10] */
    /* JADX WARN: Type inference failed for: r2v7, types: [um10] */
    /* JADX WARN: Type inference failed for: r2v9, types: [qm10] */
    public static ArrayList l0(List list, ArrayList arrayList, y20 y20Var) {
        woy woyVarA;
        y20Var.getClass();
        List<??> list2 = list;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
        for (?? D : list2) {
            if (D instanceof vm10) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList) {
                    if (obj instanceof pnv) {
                        arrayList3.add(obj);
                    }
                }
                pnv pnvVar = (pnv) CollectionsKt.firstOrNull(arrayList3);
                onv onvVar = pnvVar != null ? (onv) pnvVar.b(y20Var) : null;
                D = (vm10) D;
                if (onvVar != null) {
                    String str = onvVar.b;
                    tm10 tm10VarA = D.a();
                    if (Intrinsics.f(str, "")) {
                        tm10VarA = null;
                    } else if (str != null && (woyVarA = jnv.a(str, y20Var)) != null) {
                        tm10VarA = tm10VarA instanceof rm10 ? new rm10(woyVarA) : new sm10(woyVarA);
                    }
                    String str2 = onvVar.a;
                    cpy cpyVarA = str2 != null ? jnv.a(str2, y20Var) : null;
                    if (D instanceof qm10) {
                        qm10 qm10Var = (qm10) D;
                        if (cpyVarA == null) {
                            cpyVarA = qm10Var.a;
                        }
                        D = qm10.d(qm10Var, cpyVarA, tm10VarA, 10);
                    } else {
                        if (!(D instanceof um10)) {
                            k530.a();
                            return null;
                        }
                        um10 um10Var = (um10) D;
                        if (cpyVarA == null) {
                            cpyVarA = um10Var.a;
                        }
                        D = um10.d(um10Var, cpyVarA, tm10VarA, 58);
                    }
                } else {
                    continue;
                }
            }
            arrayList2.add(D);
        }
        return arrayList2;
    }

    public static final void m(Function1 function1, rk5 rk5Var, int i) {
        int i2;
        Function1 function2 = function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(667519526);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.j(function2) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.f, jy9.l, wceVar, 6);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            int i3 = i2;
            jy9 jy9Var = jy9.r;
            o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar, 0.5f), 24.0f, 0.0f, 0.0f, 0.0f, 14);
            bpy bpyVar = new bpy(R.string.navigator_bottom_sheet_activation_resume);
            xp3 xp3Var = xp3.MEDIUM;
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new ksk(function2, HttpConstants.CR);
                wceVar.R0(objO0);
            }
            jy9Var.E(bpyVar, null, (Function0) objO0, o7lVarJ0, xp3Var, false, false, null, null, 0, 0, wceVar, 27696, 4064);
            e78.d(wceVar, phw.r(l7lVar, 8.0f));
            o7l o7lVarJ1 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 0.0f, 24.0f, 0.0f, 11);
            bpy bpyVar2 = new bpy(R.string.navigator_bottom_sheet_activation_finish);
            boolean z2 = i4 == 4;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                function2 = function1;
                objO1 = new ksk(function2, (byte) 14);
                wceVar.R0(objO1);
            } else {
                function2 = function1;
            }
            jy9Var.y(bpyVar2, null, (Function0) objO1, o7lVarJ1, xp3Var, false, false, null, null, 0, 0, wceVar, 27696, 4064);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p1m(function2, i, (byte) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void n(o7l o7lVar, final qt qtVar, final Function1 function1, Function0 function0, Float f, long j, gh5 gh5Var, rk5 rk5Var, int i) {
        gh5 gh5Var2;
        Function0 function2;
        long j2;
        wce wceVar;
        int i2;
        long jD;
        int i3;
        boolean z;
        final byte b;
        wce wceVar2;
        boolean z2;
        wce wceVar3;
        yh6 yh6Var = ofj.g;
        ka3 ka3Var = jy9.g;
        wce wceVar4 = (wce) rk5Var;
        wceVar4.H0(1438206454);
        int i4 = i | (wceVar4.j(qtVar) ? 32 : 16) | (wceVar4.j(function1) ? 256 : 128) | (wceVar4.j(function0) ? 2048 : 1024) | 524288;
        if (wceVar4.t0(i4 & 1, (4793491 & i4) != 4793490)) {
            wceVar4.y0();
            if ((i & 1) == 0 || wceVar4.R()) {
                mx8 mx8Var = zfx.a;
                i2 = i4 & (-3670017);
                jD = d19.d.d(wceVar4);
            } else {
                wceVar4.w0();
                i2 = i4 & (-3670017);
                jD = j;
            }
            wceVar4.x();
            o7l o7lVarN = yg8.n(hzg.i(o7lVar, pwt.b(y29.l)), jD, bb20.k);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar4.T);
            q2q q2qVarP = wceVar4.p();
            o7l o7lVarF = e78.F(wceVar4, o7lVarN);
            jk5.j0.getClass();
            Function0 function3 = ik5.b;
            wceVar4.J0();
            if (wceVar4.S) {
                wceVar4.o(function3);
            } else {
                wceVar4.U0();
            }
            h7z.f(wceVar4, mokVarC, ik5.g);
            h7z.f(wceVar4, q2qVarP, ik5.f);
            h7z.b(wceVar4, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar4, ik5.k);
            h7z.f(wceVar4, o7lVarF, ik5.d);
            if (qtVar == null) {
                wceVar4.F0(-1384372820);
                wceVar4.w(false);
                gh5Var2 = gh5Var;
                function2 = function0;
                j2 = jD;
                z2 = 1;
                wceVar3 = wceVar4;
            } else {
                wceVar4.F0(-1384372819);
                boolean z3 = qtVar instanceof nt;
                byte b2 = 3;
                l7l l7lVar = l7l.b;
                Object obj = qk5.a;
                fk3 fk3Var = fk3.a;
                if (z3) {
                    wceVar4.F0(1147947757);
                    o7l o7lVarA = fk3Var.a(l7lVar, ka3Var);
                    Object objO0 = wceVar4.o0();
                    if (objO0 == obj) {
                        objO0 = new wwp(b2);
                        wceVar4.R0(objO0);
                    }
                    o7l o7lVarR = yg8.R(o7lVarA, f, (Function2) objO0);
                    boolean z4 = ((i2 & 896) == 256) | ((i2 & SyslogConstants.LOG_ALERT) == 32 || wceVar4.j(qtVar));
                    Object objO1 = wceVar4.o0();
                    if (z4 || objO1 == obj) {
                        final byte b3 = 0;
                        objO1 = new Function0() { // from class: p7q
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b3;
                                qt qtVar2 = qtVar;
                                Function1 function4 = function1;
                                switch (b4) {
                                    case 0:
                                        function4.invoke(qtVar2);
                                        break;
                                    default:
                                        function4.invoke(qtVar2);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar4.R0(objO1);
                    }
                    o7l o7lVarC = b.c(o7lVarR, false, null, null, (Function0) objO1, 15);
                    String str = ((nt) qtVar).d;
                    wceVar4.G0(236159766);
                    j2 = jD;
                    n72 n72VarN = e78.N(str, ut3.s0(r5j.a, wceVar4), n72.u, null, yh6Var, 1, doj.h, wceVar4, 0);
                    wceVar4.w(false);
                    i3 = 3;
                    oo3.h(n72VarN, null, o7lVarC, null, yh6Var, 0.0f, null, wceVar4, 24624, SyslogConstants.LOG_AUDIT);
                    wceVar4.w(false);
                    Unit unit = Unit.a;
                    z = false;
                    b = 1;
                    wceVar2 = wceVar4;
                } else {
                    j2 = jD;
                    i3 = 3;
                    z = false;
                    b = 1;
                    if (qtVar instanceof ot) {
                        wceVar4.F0(1148603407);
                        String str2 = ((ot) qtVar).d;
                        o7l o7lVarA2 = fk3Var.a(l7lVar, ka3Var);
                        Object objO2 = wceVar4.o0();
                        if (objO2 == obj) {
                            objO2 = new wwp((byte) 4);
                            wceVar4.R0(objO2);
                        }
                        o7l o7lVarR2 = yg8.R(o7lVarA2, f, (Function2) objO2);
                        boolean z5 = ((i2 & 896) == 256) | ((i2 & SyslogConstants.LOG_ALERT) == 32 || wceVar4.j(qtVar));
                        Object objO3 = wceVar4.o0();
                        if (z5 || objO3 == obj) {
                            objO3 = new Function0() { // from class: p7q
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b4 = b;
                                    qt qtVar2 = qtVar;
                                    Function1 function4 = function1;
                                    switch (b4) {
                                        case 0:
                                            function4.invoke(qtVar2);
                                            break;
                                        default:
                                            function4.invoke(qtVar2);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar4.R0(objO3);
                        }
                        p45.c(str2, null, b.c(o7lVarR2, false, null, null, (Function0) objO3, 15), null, yh6Var, wceVar4, 1572912, 4024);
                        wce wceVar5 = wceVar4;
                        wceVar5.w(false);
                        Unit unit2 = Unit.a;
                        wceVar2 = wceVar5;
                    } else {
                        wceVar4.F0(1149131461);
                        wceVar4.w(false);
                        Unit unit3 = Unit.a;
                        wceVar2 = wceVar4;
                    }
                }
                wceVar2.F0(1149309959);
                wceVar2.w(z);
                gh5Var2 = gh5Var;
                wce wceVar6 = wceVar2;
                z2 = b;
                j740.g(qtVar.a(), null, bpa.f(null, i3), bpa.g(null, i3), null, szr.K(1136968179, wceVar2, new l9(gh5Var2, (byte) 9)), wceVar6, 200064, 18);
                function2 = function0;
                b39.a(sao.z((Context) wceVar6.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1764121125, wceVar6, new fgp(function2, (byte) 6)), wceVar6, 3072, 6);
                wce wceVar7 = wceVar6;
                wceVar7.w(z);
                wceVar3 = wceVar7;
            }
            wceVar3.w(z2);
            wceVar = wceVar3;
        } else {
            gh5Var2 = gh5Var;
            function2 = function0;
            wceVar4.w0();
            j2 = j;
            wceVar = wceVar4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qbf(o7lVar, qtVar, function1, function2, f, j2, gh5Var2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void o(irq irqVar, ypq ypqVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        int i3;
        x8g x8gVar = bx8.z;
        e0t e0tVar = e0t.u;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2097990988);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(irqVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(ypqVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.e(24.0f) ? 256 : 128;
        }
        int i4 = 0;
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            mx8 mx8Var = zfx.a;
            long jD = v09.d.d(wceVar2);
            owt owtVar = pwt.a;
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(l7lVar, jD, owtVar);
            zfx.b.getClass();
            o7l o7lVarF0 = ut3.F0(o7lVarN, y29.D);
            wceVar2.F0(1829687730);
            Iterator it = irqVar.a.iterator();
            int i5 = 0;
            while (true) {
                boolean zHasNext = it.hasNext();
                Object obj = qk5.a;
                if (!zHasNext) {
                    wce wceVar3 = wceVar2;
                    l7l l7lVar2 = l7lVar;
                    boolean z = i4;
                    wceVar3.w(z);
                    hrq hrqVar = irqVar.c;
                    if (hrqVar != null) {
                        wceVar3.F0(886633957);
                        e(wceVar3, (i2 >> 6) & 14);
                        cpy apyVar = new apy(hrqVar.c);
                        y5y y5yVarY = Y(hrqVar.a, hrqVar.b, o7lVarF0, wceVar3);
                        zfx.a.getClass();
                        mx8 mx8Var2 = mx8.a;
                        String strD0 = uq50.d0(wceVar3, R.string.trail_details_poi_overflow_click_label);
                        put putVar = new put(0);
                        boolean z2 = (i2 & SyslogConstants.LOG_ALERT) == 32;
                        Object objO0 = wceVar3.o0();
                        if (z2 || objO0 == obj) {
                            Object xypVar = new xyp(0, ypqVar, ypq.class, "onOverflowClick", "onOverflowClick()V", 0, (byte) 14);
                            wceVar3.R0(xypVar);
                            objO0 = xypVar;
                        }
                        e0tVar.e(apyVar, y5yVarY, b.c(l7lVar2, false, strD0, putVar, (Function0) ((dfh) objO0), 9), 0, null, x8gVar, null, null, wceVar3, 0, 440);
                        wce wceVar4 = wceVar3;
                        wceVar4.w(false);
                        wceVar = wceVar4;
                        break;
                    }
                    wceVar3.F0(886633956);
                    wceVar3.w(z);
                    wceVar = wceVar3;
                    break;
                }
                Object next = it.next();
                int i6 = i5 + 1;
                if (i5 < 0) {
                    iz4.p();
                    throw null;
                }
                ilq ilqVar = (ilq) next;
                cpy cpyVarF = dpy.f(ilqVar.b);
                String str = ilqVar.e;
                cpy apyVar2 = str != null ? new apy(str) : null;
                l7l l7lVar3 = l7lVar;
                y5y y5yVarY2 = Y(ilqVar.i ? Long.valueOf(ilqVar.a) : null, swi.N(ilqVar.d), o7lVarF0, wceVar2);
                zfx.a.getClass();
                mx8 mx8Var3 = mx8.a;
                String strD1 = uq50.d0(wceVar2, R.string.trail_details_poi_click_label);
                put putVar2 = new put(i4);
                boolean zJ = ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar2.j(ilqVar);
                Object objO1 = wceVar2.o0();
                if (zJ || objO1 == obj) {
                    objO1 = new o0o(ypqVar, ilqVar, (byte) 24);
                    wceVar2.R0(objO1);
                }
                int i7 = i5;
                wce wceVar5 = wceVar2;
                e0tVar.e(cpyVarF, y5yVarY2, b.c(l7lVar3, false, strD1, putVar2, (Function0) objO1, 9), 0, apyVar2, x8gVar, null, null, wceVar5, 0, 424);
                if (i7 != iz4.i(irqVar.a)) {
                    wceVar5.F0(-1194069702);
                    e(wceVar5, (i2 >> 6) & 14);
                    i3 = 0;
                    wceVar5.w(false);
                } else {
                    i3 = 0;
                    wceVar5.F0(-1194009159);
                    wceVar5.w(false);
                }
                i4 = i3;
                wceVar2 = wceVar5;
                l7lVar = l7lVar3;
                i5 = i6;
            }
        } else {
            wce wceVar6 = wceVar2;
            wceVar6.w0();
            wceVar = wceVar6;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(irqVar, ypqVar, i, (byte) 11);
        }
    }

    public static final void p(jrq jrqVar, ypq ypqVar, oxz oxzVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        l7l l7lVar;
        boolean z;
        jrq jrqVar2 = jrqVar;
        jrqVar2.getClass();
        ypqVar.getClass();
        oxzVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-307581405);
        int i2 = i | (wceVar.h(jrqVar2) ? 4 : 2) | (wceVar.e(24.0f) ? 256 : 128) | (wceVar.h(oxzVar) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            boolean z2 = jrqVar2 instanceof grq;
            l7l l7lVar2 = l7l.b;
            if (z2) {
                wceVar.F0(767021157);
                j(wceVar, (i2 >> 6) & 14);
                wceVar.w(false);
                l7lVar = l7lVar2;
            } else if (jrqVar2 instanceof irq) {
                wceVar.F0(-1992047808);
                boolean z3 = (i2 & 14) == 4;
                Object objO0 = wceVar.o0();
                if (z3 || objO0 == qk5.a) {
                    objO0 = new o0o(ypqVar, jrqVar2, (byte) 23);
                    wceVar.R0(objO0);
                }
                o7l o7lVarC = oy2.C(l7lVar2, null, (Function0) objO0);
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
                bpy bpyVar = new bpy(R.string.trail_details_poi_section_title);
                riy riyVar = riy.Size300;
                zfx.b.getClass();
                l7lVar = l7lVar2;
                vlfVar.y(bpyVar, ut3.H0(ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, y29.E, 7), 24.0f, 0.0f, 2), null, null, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
                if (oxzVar instanceof jxz) {
                    wceVar.F0(-1546329024);
                    thj.j((irq) jrqVar, ypqVar, 24.0f, wceVar, i2 & 1022);
                    z = false;
                    wceVar.w(false);
                } else {
                    z = false;
                    if (!oxzVar.equals(gxz.a) && !(oxzVar instanceof nxz)) {
                        throw yjx.p(wceVar, -1546331184, false);
                    }
                    wceVar.F0(-1546323204);
                    o((irq) jrqVar, ypqVar, wceVar, i2 & 1022);
                    wceVar.w(false);
                }
                wceVar.w(true);
                wceVar.w(z);
                jrqVar2 = jrqVar;
            } else {
                l7lVar = l7lVar2;
                if (!(jrqVar2 instanceof frq)) {
                    throw yjx.p(wceVar, 767020618, false);
                }
                wceVar.F0(767058215);
                wceVar.w(false);
            }
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p((Object) jrqVar2, (Object) ypqVar, (Object) oxzVar, (Object) o7lVar2, i, (byte) 22);
        }
    }

    public static final void q(boolean z, Function1 function1, wm9 wm9Var, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        wm9 wm9Var2 = wm9Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1111811204);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(wm9Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function0) ? 2048 : 1024;
        }
        int i3 = i2;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), 24.0f, 0.0f, 2);
            idu iduVarA = hdu.a(al6.f, jy9.l, wceVar, 6);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            if (z) {
                wceVar.F0(1730570541);
                int i4 = i3 >> 6;
                dl5.l(wm9Var2, function0, phw.e(l7lVar, 0.5f), false, wceVar, (i4 & 14) | 384 | (i4 & SyslogConstants.LOG_ALERT), 8);
                e78.d(wceVar, phw.r(l7lVar, 8.0f));
                wceVar.w(false);
            } else {
                wceVar.F0(1730867490);
                wceVar.w(false);
            }
            bpy bpyVar = new bpy(R.string.navigator_bottom_sheet_activation_start);
            boolean z2 = !wm9Var2.e;
            mx8 mx8Var = mx8.a;
            ex8 ex8Var = ex8.k;
            o7l o7lVarQ = yg8.Q(phw.r(u2j.C(l7lVar, "navigator_button_start", wceVar), 190.0f), z, new ti5((byte) 23), wceVar, (i3 << 3) & SyslogConstants.LOG_ALERT);
            boolean z3 = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new ksk(function1, (byte) 18);
                wceVar.R0(objO0);
            }
            zvz.d(bpyVar, (Function0) objO0, z2, o7lVarQ, ex8Var, a9g.b, false, false, null, wceVar, 196608, 448);
            wceVar.w(true);
        } else {
            wm9Var2 = wm9Var2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1(z, function1, wm9Var2, function0, i);
        }
    }

    public static final void r(v9r v9rVar, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-430904219);
        int i2 = i | (wceVar.h(v9rVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarJ0 = ut3.J0(ut3.H0(o7lVarE, f, 0.0f, 2), 0.0f, f, 0.0f, y29.E, 5);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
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
            vlf.u.y(new bpy(R.string.private_land_details_title), new uvh(1.0f, true), null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            vlfVar.r(bx8.D, cy3.h(R.string.accessibility_private_land_details_close, 0, wceVar), cy3.h(R.string.accessibility_private_land_details_close, 0, wceVar), null, false, a8g.SMALL, null, null, function0, wceVar, ((i2 << 21) & 234881024) | 196608, 216);
            wceVar.w(true);
            String str = v9rVar.a;
            if (str == null) {
                wceVar.F0(1800276501);
            } else {
                wceVar.F0(1800276502);
                d(R.string.private_land_details_land_use, str, wceVar, 0);
            }
            wceVar.w(false);
            String str2 = v9rVar.b;
            if (str2 == null) {
                wceVar.F0(1800362774);
            } else {
                wceVar.F0(1800362775);
                d(R.string.private_land_details_address, str2, wceVar, 0);
            }
            wceVar.w(false);
            Double d = v9rVar.c;
            if (d == null) {
                wceVar.F0(1800450504);
            } else {
                wceVar.F0(1800450505);
                double dDoubleValue = d.doubleValue();
                NumberFormat numberInstance = NumberFormat.getNumberInstance();
                numberInstance.setMaximumFractionDigits(1);
                String str3 = numberInstance.format(dDoubleValue);
                str3.getClass();
                d(R.string.private_land_details_acreage, str3, wceVar, 0);
            }
            wceVar.w(false);
            String str4 = v9rVar.d;
            if (StringsKt.T(str4)) {
                str4 = null;
            }
            if (str4 == null) {
                wceVar.F0(1800593042);
            } else {
                wceVar.F0(1800593043);
                d(R.string.private_land_details_coordinates, str4, wceVar, 0);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new w9r(v9rVar, function0, i);
        }
    }

    public static final void s(v9r v9rVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        Function0 function1 = function0;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(154531308);
        int i2 = i | (wceVar.h(v9rVar) ? 4 : 2) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ks ksVarL = doj.L(f7w.MidExpanded, wceVar, 0);
            chg chgVar = chg.d;
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new yyq(v9rVar, function1, (byte) 3);
                wceVar.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            chgVar.d(true, ksVarL, function1, l7lVar, null, null, null, null, (Function1) objO0, wceVar, 3462, 240);
            function1 = function1;
            yg8.b(48, 1, wceVar, function1, false);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n8q((Object) v9rVar, (Object) function1, (Object) o7lVar2, i, (byte) 10);
        }
    }

    public static final void t(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(282021472);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            zfx.b.getClass();
            float f = y29.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(ut3.F0(l7lVar, f), 1.0f);
            x05 x05VarA = v05.a(al6.f, jy9.p, wceVar, 54);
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
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(ax8.o, null, phw.n(l7lVar, 96.0f), null, null, wceVar, 432, 24);
            e78.d(wceVar, phw.g(l7lVar, 24.0f));
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.recently_viewed_empty_title), ut3.H0(l7lVar, 8.0f, 0.0f, 2), new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, 24624, 0, 1000);
            e78.d(wceVar, phw.g(l7lVar, 8.0f));
            vlfVar.C(new bpy(R.string.recently_viewed_empty_body), tiy.Size200, ut3.H0(l7lVar, 8.0f, 0.0f, 2), null, new uhy(3), null, 0, 0, null, wceVar, 432, 0, 1000);
            wceVar = wceVar;
            e78.d(wceVar, phw.g(l7lVar, 24.0f));
            jy9.r.E(new bpy(R.string.recently_viewed_empty_cta), null, function0, null, null, false, false, null, null, 0, 0, wceVar, ((i3 << 6) & 896) | 48, 4088);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar2, i, (byte) 20);
        }
    }

    public static final void u(tfg tfgVar, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-744930316);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function2) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            zfx.b.getClass();
            float f = y29.G;
            cso csoVar = new cso(f, f, f, f);
            boolean z = ((i2 & 14) == 4) | ((i2 & 896) == 256) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new z4s(tfgVar, function2, function1);
                wceVar.R0(objO0);
            }
            p45.d(o7lVarD, null, csoVar, null, null, null, false, null, (Function1) objO0, wceVar, 6, 506);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((Object) tfgVar, (Object) function1, (Object) function2, i, (byte) 25);
        }
    }

    public static final void v(c6x c6xVar, Function0 function0, Function1 function1, Function1 function2, Function0 function3, Function0 function4, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        Unit unit;
        c6xVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(880921458);
        int i2 = i | (wceVar2.h(c6xVar) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128) | (wceVar2.j(function2) ? 2048 : 1024) | (wceVar2.j(function3) ? 16384 : 8192) | (wceVar2.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar2.t0(i2 & 1, (599187 & i2) != 599186)) {
            b5s b5sVar = (b5s) hvo.u(c6xVar, wceVar2, i2 & 14).getValue();
            if (b5sVar == null) {
                wceVar2.F0(1281517669);
                wceVar2.w(false);
                wceVar = wceVar2;
                unit = null;
            } else {
                tfg tfgVar = b5sVar.b;
                wceVar2.F0(1281517670);
                o7l o7lVarD = phw.d(o7lVar, 1.0f);
                mx8 mx8Var = zfx.a;
                o7l o7lVarO = a930.o(yg8.n(o7lVarD, py8.d.d(wceVar2), bb20.k));
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                int iHashCode = Long.hashCode(wceVar2.T);
                q2q q2qVarP = wceVar2.p();
                o7l o7lVarF = e78.F(wceVar2, o7lVarO);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                wa1 wa1Var = ik5.g;
                h7z.f(wceVar2, x05VarA, wa1Var);
                wa1 wa1Var2 = ik5.f;
                h7z.f(wceVar2, q2qVarP, wa1Var2);
                Integer numValueOf = Integer.valueOf(iHashCode);
                wa1 wa1Var3 = ik5.j;
                h7z.b(wceVar2, numValueOf, wa1Var3);
                qa0 qa0Var = ik5.k;
                h7z.e(wceVar2, qa0Var);
                wa1 wa1Var4 = ik5.d;
                h7z.f(wceVar2, o7lVarF, wa1Var4);
                idu iduVarA = hdu.a(al6.b, jy9.m, wceVar2, 48);
                int iHashCode2 = Long.hashCode(wceVar2.T);
                q2q q2qVarP2 = wceVar2.p();
                l7l l7lVar = l7l.b;
                o7l o7lVarF2 = e78.F(wceVar2, l7lVar);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA, wa1Var);
                h7z.f(wceVar2, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF2, wa1Var4);
                vlf vlfVar = vlf.j;
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                bx8 bx8Var = bx8.l;
                String strD0 = uq50.d0(wceVar2, R.string.close_button_content_description);
                String strD1 = uq50.d0(wceVar2, R.string.close_button_content_description);
                x7g x7gVar = x7g.b;
                zfx.b.getClass();
                vlfVar.x(bx8Var, strD0, strD1, ut3.J0(l7lVar, y29.E, 0.0f, 0.0f, 0.0f, 14), false, null, null, x7gVar, function0, wceVar2, ((i2 << 21) & 234881024) | 12582912, SyslogConstants.LOG_ALERT);
                vlf.u.y(new bpy(R.string.recently_viewed_title), ut3.J0(l7lVar, y29.G, 0.0f, 0.0f, 0.0f, 14), null, null, riy.Size200, null, null, 0, 0, null, wceVar2, 24576, 0, 1004);
                wceVar = wceVar2;
                wceVar.w(true);
                if (tfgVar.b.isEmpty()) {
                    wceVar.F0(-1666707340);
                    t((i2 >> 15) & 14, wceVar, null, function4);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1666937174);
                    u(tfgVar, function1, function2, wceVar, (i2 >> 3) & 1008);
                    wceVar.w(false);
                }
                wceVar.w(true);
                Unit unit2 = Unit.a;
                wceVar.w(false);
                unit = Unit.a;
            }
            if (unit == null) {
                function3.invoke();
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yf((Object) c6xVar, (Object) function0, (Object) function1, (Object) function2, (Object) function3, (b4e) function4, (Object) o7lVar, i, (byte) 16);
        }
    }

    public static final void w(x5t x5tVar, l5t l5tVar, Function2 function2, Function0 function0, Function0 function1, Function0 function3, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2;
        uhl uhlVar;
        int i2;
        Object n4lVar;
        x5t x5tVar2;
        vlf vlfVar = vlf.t;
        x5tVar.getClass();
        l5tVar.getClass();
        function2.getClass();
        function0.getClass();
        function1.getClass();
        function3.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-724388517);
        int i3 = i | (wceVar3.h(x5tVar) ? 4 : 2) | (wceVar3.h(l5tVar) ? 32 : 16) | (wceVar3.j(function2) ? 256 : 128) | (wceVar3.j(function0) ? 2048 : 1024) | (wceVar3.j(function1) ? 16384 : 8192) | (wceVar3.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar3.t0(i3 & 1, (74899 & i3) != 74898)) {
            Object objO0 = wceVar3.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlfVar);
                wceVar3.R0(objO0);
            }
            uhl uhlVar2 = (uhl) objO0;
            if (((Boolean) uhlVar2.getValue()).booleanValue()) {
                wceVar3.F0(1952767049);
                ss4 ss4Var = ss4.i;
                bpy bpyVar = new bpy(R.string.sorry);
                bpy bpyVar2 = new bpy(R.string.send_feedback_error);
                bpy bpyVar3 = new bpy(R.string.button_ok);
                int i4 = 57344 & i3;
                boolean z = i4 == 16384;
                Object objO1 = wceVar3.o0();
                if (z || objO1 == pk5Var) {
                    objO1 = new kw1(function1, uhlVar2, HttpConstants.CR);
                    wceVar3.R0(objO1);
                }
                tb60 tb60Var = new tb60(bpyVar3, (Function0) objO1);
                boolean z2 = i4 == 16384;
                Object objO2 = wceVar3.o0();
                if (z2 || objO2 == pk5Var) {
                    objO2 = new kw1(function1, uhlVar2, (byte) 14);
                    wceVar3.R0(objO2);
                }
                i2 = 0;
                uhlVar = uhlVar2;
                ss4Var.k(bpyVar, tb60Var, null, bpyVar2, null, (Function0) objO2, null, null, wceVar3, 0, 212);
                wceVar2 = wceVar3;
                wceVar2.w(false);
            } else {
                wceVar2 = wceVar3;
                uhlVar = uhlVar2;
                i2 = 0;
                wceVar2.F0(1953263111);
                wceVar2.w(false);
            }
            Object[] objArr = new Object[i2];
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = new lws((byte) 9);
                wceVar2.R0(objO3);
            }
            uhl uhlVar3 = (uhl) al6.M0(objArr, (Function0) objO3, wceVar2, 48);
            Object objO4 = wceVar2.o0();
            if (objO4 == pk5Var) {
                objO4 = androidx.compose.runtime.b.d(y9a.b, vlfVar);
                wceVar2.R0(objO4);
            }
            uhl uhlVar4 = (uhl) objO4;
            int i5 = ((i3 & 14) == 4 ? 1 : i2) | ((458752 & i3) != 131072 ? i2 : 1);
            Object objO5 = wceVar2.o0();
            if (i5 != 0 || objO5 == pk5Var) {
                x5tVar2 = x5tVar;
                n4lVar = new n4l(x5tVar2, function3, uhlVar, null, (byte) 22);
                wceVar2.R0(n4lVar);
            } else {
                n4lVar = objO5;
                x5tVar2 = x5tVar;
            }
            isg.k(wceVar2, x5tVar2, (Function2) n4lVar);
            mx8 mx8Var = zfx.a;
            wceVar = wceVar2;
            rtu.a(o41.I(o41.Z(l7l.b)), null, szr.K(727304032, wceVar2, new n8q((Object) x5tVar2, (Object) function0, (Object) l5tVar, (byte) 22)), null, null, null, 0, false, null, 0.0f, 0L, 0L, 0L, py8.d.d(wceVar2), 0L, szr.K(2057809305, wceVar2, new lb((Object) x5tVar2, (Object) function2, (Object) uhlVar3, (Object) l5tVar, (Object) uhlVar4, (byte) 15)), wceVar, 384, 98298);
        } else {
            wceVar = wceVar3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fm(x5tVar, l5tVar, function2, function0, function1, function3, i, (byte) 27);
        }
    }

    public static final void x(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2070379742);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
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
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            l7l l7lVar = l7l.b;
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
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.review_leave_a_review), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            zfx.b.getClass();
            e78.d(wceVar, phw.n(l7lVar, y29.A));
            vlfVar.t(new bpy(R.string.review_help_others_find_right_trail), uiy.Size100, null, false, null, null, null, o29.d, null, null, 0, 0, null, 0, wceVar, 48, 0, 32508);
            wceVar = wceVar;
            e78.d(wceVar, phw.n(l7lVar, y29.C));
            wceVar.w(true);
            e78.d(wceVar, new uvh(1.0f, true));
            vlf vlfVar2 = vlf.j;
            mx8 mx8Var = mx8.a;
            vlfVar2.r(bx8.D, uq50.d0(wceVar, R.string.close_button_content_description), uq50.d0(wceVar, R.string.close_button_content_description), u2j.C(l7lVar, "review_sheet_header_close_button", wceVar), false, a8g.SMALL, null, null, function0, wceVar, ((i2 << 24) & 234881024) | 196608, 208);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar, i, (byte) 29);
        }
    }

    public static final void y(cpy cpyVar, cpy cpyVar2, o7l o7lVar, cpy cpyVar3, rk5 rk5Var, int i) {
        o7l o7lVar2;
        vlf vlfVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2068082495);
        int i2 = i | (wceVar.h(cpyVar) ? 4 : 2) | (wceVar.h(cpyVar2) ? 32 : 16) | 384 | (wceVar.h(cpyVar3) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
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
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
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
            vlf vlfVar2 = vlf.u;
            riy riyVar = riy.Size200;
            g0g g0gVar = dz.a;
            vlfVar2.y(cpyVar, new i730(g0gVar), null, null, riyVar, null, null, 2, 1, null, wceVar, (i2 & 14) | 113270784, 0, 620);
            wceVar = wceVar;
            if (cpyVar3 != null) {
                wceVar.F0(-1964819202);
                zfx.b.getClass();
                e78.d(wceVar, phw.n(l7lVar, y29.A));
                int i3 = ((i2 >> 9) & 14) | 113270784;
                vlfVar = vlfVar2;
                vlfVar.y(cpyVar3, new i730(g0gVar), null, null, riyVar, null, null, 2, 1, null, wceVar, i3, 0, 620);
                wceVar.w(false);
            } else {
                vlfVar = vlfVar2;
                wceVar.F0(-1964451139);
                wceVar.w(false);
            }
            wceVar.w(true);
            e78.d(wceVar, phw.g(r1, y29.A));
            uiy uiyVar = uiy.Size150;
            mx8 mx8Var = zfx.a;
            vlfVar.I(cpyVar2, null, null, o29.d, uiyVar, 2, 2, null, null, null, wceVar, ((i2 >> 3) & 14) | 1794048, 0, 902);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr(cpyVar, cpyVar2, false, o7lVar2, cpyVar3, i, (byte) 23);
        }
    }

    public static final void z(tfg tfgVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1732654907);
        int i2 = (i & 6) == 0 ? (wceVar.h(tfgVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7l o7lVarU0 = ut3.u0(o7lVar, czg.Min);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarU0);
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
            wceVar.F0(-2006807145);
            int i3 = 0;
            for (Object obj : tfgVar.b) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    iz4.p();
                    throw null;
                }
                b5x b5xVar = (b5x) obj;
                l7l l7lVar = l7l.b;
                if (i3 == 0) {
                    wceVar.F0(1649110999);
                    zfx.b.getClass();
                    e78.d(wceVar, phw.n(l7lVar, y29.G));
                    wceVar.w(false);
                } else {
                    wceVar.F0(1649184035);
                    wceVar.w(false);
                }
                y(b5xVar.a, b5xVar.b, null, b5xVar.c, wceVar, 0);
                if (i3 < tfgVar.size() - 1) {
                    wceVar.F0(1649368206);
                    F(wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1649419139);
                    wceVar.w(false);
                }
                if (i3 == tfgVar.size() - 1) {
                    wceVar.F0(1649464151);
                    zfx.b.getClass();
                    e78.d(wceVar, phw.n(l7lVar, y29.G));
                    wceVar.w(false);
                } else {
                    wceVar.F0(1649537187);
                    wceVar.w(false);
                }
                i3 = i4;
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jzp(tfgVar, o7lVar, i, b);
        }
    }
}

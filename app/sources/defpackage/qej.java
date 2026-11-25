package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.sse.ServerSentEventKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qej {
    public static final /* synthetic */ int a = 0;
    public static final /* synthetic */ int b = 0;

    public static final void A(adv advVar, float f, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1458012689);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(advVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.e(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            owt owtVarA = pwt.a(50);
            o7l o7lVarI = hzg.i(isg.X(o7lVar, 4.0f, owtVarA, false, 28), owtVarA);
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar);
            ejs ejsVar = bb20.k;
            o7l o7lVarG0 = ut3.G0(b.c(yg8.n(o7lVarI, jD, ejsVar), false, null, null, function0, 15), y29.E, y29.D);
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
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
            l7l l7lVar = l7l.b;
            rj3.a(yg8.n(hzg.i(phw.n(l7lVar, 12.0f), pwt.a), advVar.a.a(wceVar, 0).a, ejsVar), wceVar, 0);
            vlf.u.J(advVar.b, null, null, l29.d, viy.Size100, 0, 0, null, null, null, wceVar, 24576, 998);
            wceVar = wceVar;
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(bx8.u, uq50.d0(wceVar, f > 90.0f ? R.string.accessibility_bottomsheet_collapse : R.string.accessibility_bottomsheet_expand), a930.P(l7lVar, f), m8g.ExtraSmall, null, wceVar, 3072, 16);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ov1((Object) advVar, f, (Object) function0, (Object) o7lVar, i, (byte) 7);
        }
    }

    public static final void B(final adv advVar, final tcv tcvVar, final Function1 function1, final Function0 function0, o7l o7lVar, rk5 rk5Var, final int i) {
        Function1 function2;
        Function0 function3;
        wce wceVar;
        final o7l o7lVar2;
        f6s f6sVarE;
        Function2 function4;
        tcvVar.getClass();
        function1.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1678482759);
        int i2 = i | (wceVar2.h(advVar) ? 4 : 2) | (wceVar2.h(tcvVar) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128) | (wceVar2.j(function0) ? 2048 : 1024) | 24576;
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            boolean z = advVar.c;
            final l7l l7lVar = l7l.b;
            if (z) {
                function2 = function1;
                function3 = function0;
                Object objO0 = wceVar2.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                    wceVar2.R0(objO0);
                }
                uhl uhlVar = (uhl) objO0;
                w5x w5xVarB = ub1.b(((Boolean) uhlVar.getValue()).booleanValue() ? 180.0f : 0.0f, null, "chevron_rotation", wceVar2, 3072, 22);
                Object objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = androidx.compose.runtime.b.b(0);
                    wceVar2.R0(objO1);
                }
                hqw hqwVar = (hqw) objO1;
                mok mokVarC = rj3.c(jy9.c, false);
                int iHashCode = Long.hashCode(wceVar2.T);
                q2q q2qVarP = wceVar2.p();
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
                float fFloatValue = ((Number) w5xVarB.getValue()).floatValue();
                Object objO2 = wceVar2.o0();
                if (objO2 == pk5Var) {
                    objO2 = new kmt(uhlVar, (byte) 12);
                    wceVar2.R0(objO2);
                }
                Function0 function5 = (Function0) objO2;
                Object objO3 = wceVar2.o0();
                if (objO3 == pk5Var) {
                    objO3 = new kht(hqwVar, (byte) 3);
                    wceVar2.R0(objO3);
                }
                A(advVar, fFloatValue, function5, eo1.F(l7lVar, (Function1) objO3), wceVar2, (i2 & 14) | 3456);
                boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                int iG = hqwVar.g();
                Object objO4 = wceVar2.o0();
                if (objO4 == pk5Var) {
                    objO4 = new kmt(uhlVar, HttpConstants.CR);
                    wceVar2.R0(objO4);
                }
                Function0 function6 = (Function0) objO4;
                boolean z2 = (i2 & 896) == 256;
                Object objO5 = wceVar2.o0();
                if (z2 || objO5 == pk5Var) {
                    objO5 = new ou(function2, uhlVar, (byte) 9);
                    wceVar2.R0(objO5);
                }
                Function1 function7 = (Function1) objO5;
                boolean z3 = (i2 & 7168) == 2048;
                Object objO6 = wceVar2.o0();
                if (z3 || objO6 == pk5Var) {
                    objO6 = new kw1(function3, uhlVar, (byte) 18);
                    wceVar2.R0(objO6);
                }
                z(zBooleanValue, tcvVar, iG, function6, function7, (Function0) objO6, wceVar2, (i2 & SyslogConstants.LOG_ALERT) | 3072);
                wceVar = wceVar2;
                wceVar.w(true);
                o7lVar2 = l7lVar;
            } else {
                f6sVarE = wceVar2.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b2 = 0;
                function4 = new Function2(advVar, tcvVar, function1, function0, l7lVar, i, b2) { // from class: xcv
                    public final /* synthetic */ byte b;
                    public final /* synthetic */ adv c;
                    public final /* synthetic */ tcv d;
                    public final /* synthetic */ Function1 e;
                    public final /* synthetic */ Function0 f;
                    public final /* synthetic */ o7l g;

                    {
                        this.b = b2;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.b) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(1);
                                qej.B(this.c, this.d, this.e, this.f, this.g, (rk5) obj, iI0);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iI1 = p45.i0(1);
                                qej.B(this.c, this.d, this.e, this.f, this.g, (rk5) obj, iI1);
                                break;
                        }
                        return Unit.a;
                    }
                };
            }
            f6sVarE.d = function4;
        }
        function2 = function1;
        function3 = function0;
        wceVar = wceVar2;
        wceVar.w0();
        o7lVar2 = o7lVar;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b3 = 1;
            final Function1 function8 = function2;
            final Function0 function9 = function3;
            function4 = new Function2(advVar, tcvVar, function8, function9, o7lVar2, i, b3) { // from class: xcv
                public final /* synthetic */ byte b;
                public final /* synthetic */ adv c;
                public final /* synthetic */ tcv d;
                public final /* synthetic */ Function1 e;
                public final /* synthetic */ Function0 f;
                public final /* synthetic */ o7l g;

                {
                    this.b = b3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.b) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(1);
                            qej.B(this.c, this.d, this.e, this.f, this.g, (rk5) obj, iI0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iI1 = p45.i0(1);
                            qej.B(this.c, this.d, this.e, this.f, this.g, (rk5) obj, iI1);
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function4;
        }
    }

    public static final void C(cpy cpyVar, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        x8g w8gVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1362033193);
        int i2 = i | (wceVar.h(cpyVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            int i3 = i2 & 14;
            o7l o7lVarH0 = ut3.H0(b.c(phw.e(l7lVar, 1.0f), false, cpyVar.c(wceVar, i3), null, function0, 13), 0.0f, y29.E, 1);
            idu iduVarA = hdu.a(new j42(y29.D, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            o7l o7lVarN = phw.n(l7lVar, 36.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN2 = yg8.n(o7lVarN, vy8.d.d(wceVar), pwt.a);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarN2);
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
            ofj ofjVar = ofj.p;
            if (z) {
                mx8 mx8Var2 = mx8.a;
                w8gVar = gx8.l;
            } else {
                w8gVar = new w8g(R.drawable.ic_denali_minus);
            }
            ofjVar.o(w8gVar, null, null, m8g.Small, l29.d, wceVar, 3120, 4);
            wceVar.w(true);
            vlf.u.I(cpyVar, null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar, i3 | 24576, 0, 1006);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj((Object) cpyVar, z, (Object) function0, (Object) o7lVar2, i, (byte) 19);
        }
    }

    public static final void D(boolean z, lf7 lf7Var, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        pk5 pk5Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1962937826);
        int i3 = i | (wceVar.i(z) ? 4 : 2) | (wceVar.h(lf7Var) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            float f = y29.E;
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            l7l l7lVar = l7l.b;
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
            vlf.u.y(new bpy(R.string.custom_routes_choose_split), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.D;
            String strD0 = uq50.d0(wceVar, R.string.close_button_content_description);
            String strD1 = uq50.d0(wceVar, R.string.close_button_content_description);
            a8g a8gVar = a8g.SMALL;
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z2 = i4 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z2 || objO0 == pk5Var2) {
                i2 = i4;
                pk5Var = pk5Var2;
                djv djvVar = new djv(0, lf7Var, lf7.class, "onSplitMethodPickerCloseClick", "onSplitMethodPickerCloseClick()V", 0, (byte) 29);
                wceVar.R0(djvVar);
                objO0 = djvVar;
            } else {
                i2 = i4;
                pk5Var = pk5Var2;
            }
            vlfVar.r(bx8Var, strD0, strD1, null, false, a8gVar, null, null, (Function0) ((dfh) objO0), wceVar, 196608, 216);
            wceVar = wceVar;
            wceVar.w(true);
            String strD2 = uq50.d0(wceVar, R.string.custom_routes_split_method_equally_title);
            String strD3 = uq50.d0(wceVar, R.string.custom_routes_split_method_equally_description);
            boolean z3 = i2 == 32;
            Object objO1 = wceVar.o0();
            pk5 pk5Var3 = pk5Var;
            if (z3 || objO1 == pk5Var3) {
                objO1 = new jxw(0, lf7Var, lf7.class, "onSplitMethodEquallyClick", "onSplitMethodEquallyClick()V", 0, (byte) 0);
                wceVar.R0(objO1);
            }
            scj.n(384, wceVar, null, strD2, strD3, (Function0) ((dfh) objO1), false);
            String strD4 = uq50.d0(wceVar, R.string.custom_routes_split_method_suggested_title);
            String strD5 = uq50.d0(wceVar, R.string.custom_routes_split_method_suggested_description);
            boolean z4 = i2 == 32;
            Object objO2 = wceVar.o0();
            if (z4 || objO2 == pk5Var3) {
                objO2 = new jxw(0, lf7Var, lf7.class, "onSplitMethodSuggestedClick", "onSplitMethodSuggestedClick()V", 0, (byte) 1);
                wceVar.R0(objO2);
            }
            scj.n(384, wceVar, null, strD4, strD5, (Function0) ((dfh) objO2), true);
            if (z) {
                wceVar.F0(434111262);
                String strD6 = uq50.d0(wceVar, R.string.custom_routes_split_method_describe_title);
                String strD7 = uq50.d0(wceVar, R.string.custom_routes_split_method_describe_description);
                boolean z5 = i2 == 32;
                Object objO3 = wceVar.o0();
                if (z5 || objO3 == pk5Var3) {
                    jxw jxwVar = new jxw(0, lf7Var, lf7.class, "onSplitMethodDescribeClick", "onSplitMethodDescribeClick()V", 0, (byte) 2);
                    wceVar.R0(jxwVar);
                    objO3 = jxwVar;
                }
                scj.n(384, wceVar, null, strD6, strD7, (Function0) ((dfh) objO3), true);
                wceVar.w(false);
            } else {
                wceVar.F0(434464910);
                wceVar.w(false);
            }
            zfx.b.getClass();
            e78.d(wceVar, phw.g(l7lVar, f));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new q1r(z, (Object) lf7Var, (Object) o7lVar, i, (byte) 3);
        }
    }

    public static final void E(boolean z, lf7 lf7Var, o7l o7lVar, Function1 function1, rk5 rk5Var, int i) {
        Function1 function2;
        lf7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-370756291);
        int i2 = (wceVar.i(z) ? 4 : 2) | i | (wceVar.h(lf7Var) ? 32 : 16) | 384 | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            w2l.k.N0(szr.K(-885847079, wceVar, new gi3(z, lf7Var, szr.L(wceVar))), null, function1, 0L, wceVar, ((i2 >> 3) & 896) | 24582);
            function2 = function1;
            o7lVar = l7l.b;
        } else {
            function2 = function1;
            wceVar.w0();
        }
        o7l o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zbv(z, lf7Var, o7lVar2, function2, i);
        }
    }

    public static final void F(xb00 xb00Var, Function0 function0, Function0 function1, Function0 function2, o7l o7lVar, rk5 rk5Var, int i) {
        Function0 function3;
        Function0 function4;
        wce wceVar;
        o7l o7lVar2;
        nf5 nf5Var = xb00Var.i;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-817402295);
        int i2 = i | (wceVar2.h(xb00Var) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128) | (wceVar2.j(function2) ? 2048 : 1024) | 24576;
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            owt owtVarB = pwt.b(16.0f);
            l7l l7lVar = l7l.b;
            o7l o7lVarI = hzg.i(isg.X(ut3.u0(phw.i(phw.e(l7lVar, 1.0f), 113.0f, 0.0f, 2), czg.Min), 12.0f, owtVarB, false, 28), owtVarB);
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar2);
            ejs ejsVar = bb20.k;
            o7l o7lVarC = b.c(yg8.n(o7lVarI, jD, ejsVar), false, null, null, function0, 15);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            o7l o7lVarC2 = phw.c(phw.r(l7lVar, 80.0f), 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarC2);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            int i3 = i2 & 14;
            feg fegVar = tb00.a;
            wceVar2.F0(-43499130);
            ri1 ri1Var = ri1.a;
            Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
            ri1Var.getClass();
            String strA = ri1.a(context);
            long j = xb00Var.a;
            feg fegVar2 = tb00.a;
            fegVar2.getClass();
            oeg oegVar = new oeg(strA, d6e.j(j, "trails/", "/photos/0"), fegVar2, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520);
            wceVar2.w(false);
            wceVar = wceVar2;
            o7lVar2 = l7lVar;
            p45.c(oegVar.p, null, yg8.n(phw.d(l7lVar, 1.0f), wy8.d.d(wceVar2), ejsVar), null, ofj.g, wceVar, 1572912, 4024);
            if (nf5Var instanceof lf5) {
                wceVar.F0(868581389);
                zfx.b.getClass();
                oo3.d(nf5Var, false, null, ut3.F0(o7lVar2, y29.C), wceVar, 432);
                wceVar.w(false);
            } else {
                wceVar.F0(868848547);
                wceVar.w(false);
            }
            wceVar.w(true);
            uvh uvhVar = new uvh(1.0f, true);
            zfx.b.getClass();
            float f = y29.E;
            f(xb00Var, ut3.I0(uvhVar, f, f, y29.C, f), wceVar, i3);
            function3 = function1;
            function4 = function2;
            e((i2 >> 3) & 1008, wceVar, function3, function4, xb00Var.h);
            wceVar.w(true);
        } else {
            function3 = function1;
            function4 = function2;
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wlx((Object) xb00Var, (Object) function0, (Object) function3, (Object) function4, (Object) o7lVar2, i, (byte) 8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    public static final void G(euy euyVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        wce wceVar2;
        int i3;
        pk5 pk5Var;
        l7l l7lVar;
        boolean z;
        Object lhyVar;
        List list;
        boolean z2;
        pk5 pk5Var2;
        e1i e1iVar;
        function1.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(308669747);
        if ((i & 6) == 0) {
            i2 = (wceVar3.j(euyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar3.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar3.h(o7lVar) ? 256 : 128;
        }
        if (wceVar3.t0(i2 & 1, (i2 & 147) != 146)) {
            int i4 = euyVar != null ? euyVar.b : 0;
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar3, 0);
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            o7l o7lVarF = e78.F(wceVar3, o7lVar);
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
            int i5 = i2 & SyslogConstants.LOG_ALERT;
            boolean zJ = (i5 == 32) | wceVar3.j(euyVar);
            Object objO0 = wceVar3.o0();
            pk5 pk5Var3 = qk5.a;
            if (zJ || objO0 == pk5Var3) {
                objO0 = new zd00(euyVar, function1, (byte) 14);
                wceVar3.R0(objO0);
            }
            float f = ew00.a;
            l7l l7lVar2 = l7l.b;
            b(i4, 0, wceVar3, ut3.H0(l7lVar2, f, 0.0f, 2), (Function1) objO0);
            if (i4 >= 10) {
                wceVar3.F0(-1346773150);
                vlf vlfVar = vlf.u;
                apy apyVarF = dpy.f(uq50.c0(R.string.trip_assistant_time_of_year_days_limit_warning, new Object[]{10}, wceVar3));
                uiy uiyVar = uiy.Size100;
                mx8 mx8Var = zfx.a;
                d29 d29Var = d29.d;
                zfx.b.getClass();
                i3 = 0;
                l7lVar = l7lVar2;
                pk5Var = pk5Var3;
                z = true;
                vlfVar.I(apyVarF, ut3.J0(l7lVar2, f, y29.C, f, 0.0f, 8), null, d29Var, uiyVar, 0, 0, null, null, null, wceVar3, 24576, 0, 996);
                wceVar2 = wceVar3;
                wceVar2.w(false);
            } else {
                wceVar2 = wceVar3;
                i3 = 0;
                pk5Var = pk5Var3;
                l7lVar = l7lVar2;
                z = true;
                wceVar2.F0(-1346176059);
                wceVar2.w(false);
            }
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                int iOrdinal = LocalDate.now().getMonth().ordinal();
                yra yraVar = tu00.a;
                objO1 = CollectionsKt.s0(CollectionsKt.Q(iOrdinal, yraVar), CollectionsKt.F0(iOrdinal, yraVar));
                wceVar2.R0(objO1);
            }
            List list2 = (List) objO1;
            e1i e1iVarA = h1i.a(i3, i3, wceVar2, 3);
            Unit unit = Unit.a;
            boolean zJ2 = wceVar2.j(euyVar) | wceVar2.h(e1iVarA) | wceVar2.j(list2);
            Object objO2 = wceVar2.o0();
            if (zJ2 || objO2 == pk5Var) {
                list = list2;
                z2 = z;
                pk5Var2 = pk5Var;
                lhyVar = new lhy(euyVar, e1iVarA, list, null, (byte) 19);
                e1iVar = e1iVarA;
                wceVar2.R0(lhyVar);
            } else {
                z2 = z;
                lhyVar = objO2;
                pk5Var2 = pk5Var;
                list = list2;
                e1iVar = e1iVarA;
            }
            isg.k(wceVar2, unit, (Function2) lhyVar);
            zfx.b.getClass();
            j42 j42Var = new j42(y29.C, z2, new b31((byte) 25));
            cso csoVarM = ut3.M(2, f, 0.0f);
            o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, y29.E, 0.0f, 0.0f, 13);
            ?? r0 = ((((wceVar2.j(list) ? 1 : 0) | (wceVar2.j(euyVar) ? 1 : 0)) | (i5 == 32 ? z2 : i3)) == true ? 1 : 0) | (wceVar2.f(i4) ? 1 : 0);
            Object objO3 = wceVar2.o0();
            if (r0 != 0 || objO3 == pk5Var2) {
                ur urVar = new ur((Object) list, (Object) euyVar, (Object) function1, i4, (byte) 6);
                wceVar2.R0(urVar);
                objO3 = urVar;
            }
            wce wceVar4 = wceVar2;
            p45.f(o7lVarJ0, e1iVar, csoVarM, j42Var, null, null, false, null, (Function1) objO3, wceVar4, 0, 488);
            wceVar = wceVar4;
            wceVar.w(z2);
        } else {
            wceVar = wceVar3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vyz(euyVar, function1, o7lVar, i, (byte) 4);
        }
    }

    public static final void H(tfg tfgVar, hai haiVar, o7l o7lVar, rk5 rk5Var, int i) {
        f6s f6sVarE;
        lb30 lb30Var;
        o7l o7lVarE0;
        fb20 fb20Var = fb20.v;
        ia3 ia3Var = jy9.q;
        tfgVar.getClass();
        List<yb30> list = tfgVar.b;
        haiVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(851080830);
        int i2 = (i & 6) == 0 ? (wceVar.h(tfgVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= wceVar.h(haiVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        byte b2 = 1;
        byte b3 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            if (list.isEmpty()) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    lb30Var = new lb30(tfgVar, haiVar, o7lVar, i, (byte) 2);
                }
            } else {
                o7l o7lVarM = ga20.m(o7lVar, 1.0f);
                x05 x05VarA = v05.a(fb20Var, ia3Var, wceVar, 54);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarM);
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
                wceVar.F0(37266724);
                Iterator it = list.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    o7lVarE0 = l7l.b;
                    if (!zHasNext) {
                        break;
                    }
                    cpy label = ((yb30) it.next()).getLabel();
                    ufx ufxVar = haiVar.h;
                    uiy uiyVar = haiVar.j;
                    aso asoVar = haiVar.l;
                    if (asoVar != null) {
                        o7lVarE0 = ut3.E0(o7lVarE0, asoVar);
                    }
                    nn1.c(label, ufxVar, uiyVar, o7lVarE0, wceVar, 0);
                }
                wceVar.w(false);
                wceVar.w(true);
                x05 x05VarA2 = v05.a(fb20Var, ia3Var, wceVar, 54);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVar);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA2, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                wceVar.F0(426891297);
                for (yb30 yb30Var : list) {
                    if (yb30Var instanceof vb30) {
                        wceVar.F0(-482958442);
                        o7l o7lVarE = phw.e(o7lVarE0, 1.0f);
                        o7lVarE.getClass();
                        rj3.a(e78.p(o7lVarE, new p7l(haiVar, b2)), wceVar, 0);
                        wceVar.w(false);
                    } else if (yb30Var instanceof wb30) {
                        wceVar.F0(-482951947);
                        o7l o7lVarE2 = phw.e(o7lVarE0, 1.0f);
                        o7lVarE2.getClass();
                        rj3.a(e78.p(o7lVarE2, new p7l(haiVar, b3)), wceVar, 0);
                        wceVar.w(false);
                    } else {
                        if (!(yb30Var instanceof xb30)) {
                            throw yjx.p(wceVar, -482959974, false);
                        }
                        wceVar.F0(-482943899);
                        rj3.a(phw.g(phw.e(o7lVarE0, 1.0f), 1.0f), wceVar, 6);
                        wceVar.w(false);
                    }
                }
                wceVar.w(false);
                wceVar.w(true);
            }
            f6sVarE.d = lb30Var;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            lb30Var = new lb30(tfgVar, haiVar, o7lVar, i, (byte) 3);
            f6sVarE.d = lb30Var;
        }
    }

    public static final Map I(fn20 fn20Var, String str) {
        return sjk.e(new Pair("[Amplitude] Action", "touch"), new Pair("[Amplitude] Target Class", fn20Var.b), new Pair("[Amplitude] Target Resource", fn20Var.c), new Pair("[Amplitude] Target Tag", fn20Var.d), new Pair("[Amplitude] Target Text", fn20Var.e), new Pair("[Amplitude] Target Accessibility Label", fn20Var.f), new Pair("[Amplitude] Target Source", CollectionsKt.b0(StringsKt__StringsKt.split$default(c.q(fn20Var.g, "_", ServerSentEventKt.SPACE, false), new String[]{ServerSentEventKt.SPACE}, false, 0, 6, null), ServerSentEventKt.SPACE, null, null, vxr.r, 30)), new Pair("[Amplitude] Hierarchy", fn20Var.h), new Pair("[Amplitude] Screen Name", str));
    }

    public static void J(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalStateException(String.format(str, objArr));
        }
    }

    public static twr K(rk5 rk5Var) {
        mx8 mx8Var = zfx.a;
        long jD = c09.d.d(rk5Var);
        long jD2 = gz8.d.d(rk5Var);
        long jD3 = dz8.d.d(rk5Var);
        boolean zG = ((wce) rk5Var).g(jD) | ((wce) rk5Var).g(jD2) | ((wce) rk5Var).g(jD3);
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (zG || objO0 == qk5.a) {
            objO0 = new twr(jD, jD2, jD3);
            wceVar.R0(objO0);
        }
        return (twr) objO0;
    }

    public static final bry L(qtg qtgVar) {
        qtgVar.getClass();
        xs5 xs5Var = qtgVar.a;
        if (!((zs5) xs5Var).j.c.isThreadBlockageCaptureEnabled()) {
            return null;
        }
        v2y v2yVarB = myh.b(new qw(qtgVar, (byte) 25));
        v2y v2yVarB2 = myh.b(new ekx((byte) 28));
        ecf ecfVar = ((zs5) xs5Var).n;
        v2y v2yVarB3 = myh.b(new wrr(qtgVar, ecfVar, v2yVarB2, (byte) 18));
        return new bry(qtgVar, (te3) myh.b(new n9e(qtgVar, ecfVar, v2yVarB, v2yVarB2, v2yVarB3, (byte) 8)).getValue(), (vy2) v2yVarB.getValue(), (zqy) v2yVarB3.getValue());
    }

    public static final boolean M(String str, String str2) {
        str.getClass();
        if (Intrinsics.f(str, str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                int i4 = i3 + 1;
                if (i3 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i2++;
                    } else if (cCharAt == ')' && (i2 = i2 - 1) == 0 && i3 != str.length() - 1) {
                    }
                    i++;
                    i3 = i4;
                }
            }
            if (i2 == 0) {
                return Intrinsics.f(StringsKt.r0(str.substring(1, str.length() - 1)).toString(), str2);
            }
        }
        return false;
    }

    public static final String N(Collection collection) {
        collection.getClass();
        return !collection.isEmpty() ? ndx.b(CollectionsKt.b0(collection, ",\n", "\n", "\n", null, 56)).concat("},") : " }";
    }

    public static final String O(Map map) {
        if (map == null) {
            return null;
        }
        t8h t8hVar = u8h.d;
        t8hVar.getClass();
        gdx gdxVar = gdx.a;
        return t8hVar.c(new ydi(gdxVar, gdxVar), map);
    }

    public static final Integer P(qlo qloVar) {
        switch (tlo.a[qloVar.ordinal()]) {
            case 1:
                return 2131232533;
            case 2:
                return 2131232536;
            case 3:
                return 2131232543;
            case 4:
                return 2131232541;
            case 5:
                return 2131232544;
            case 6:
                return 2131232532;
            case 7:
                return 2131232545;
            case 8:
                return 2131232538;
            case 9:
                return 2131232537;
            case 10:
                return 2131232539;
            case 11:
                return 2131232534;
            default:
                return null;
        }
    }

    public static void Q(File file, InputStream inputStream) throws Throwable {
        byte[] bArr = new byte[8192];
        GZIPOutputStream gZIPOutputStream = null;
        try {
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(new FileOutputStream(file));
            while (true) {
                try {
                    int i = inputStream.read(bArr);
                    if (i <= 0) {
                        gZIPOutputStream2.finish();
                        p45.u(gZIPOutputStream2);
                        return;
                    }
                    gZIPOutputStream2.write(bArr, 0, i);
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    p45.u(gZIPOutputStream);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final String R(Collection collection) {
        return ndx.b(CollectionsKt.b0(collection, ",", null, null, null, 62)).concat(ndx.b(" }"));
    }

    public static final String S(Collection collection) {
        return ndx.b(CollectionsKt.b0(collection, ",", null, null, null, 62)).concat(ndx.b("},"));
    }

    public static void T(File file, ArrayList arrayList) {
        String str;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            fs3 fs3Var = (fs3) it.next();
            InputStream inputStreamB = null;
            try {
                inputStreamB = fs3Var.b();
                if (inputStreamB != null) {
                    switch (fs3Var.a) {
                        case 0:
                            str = fs3Var.c;
                            break;
                        default:
                            str = fs3Var.c;
                            break;
                    }
                    Q(new File(file, str), inputStreamB);
                }
            } catch (IOException unused) {
            } finally {
                p45.u(null);
            }
        }
    }

    public static final j89 U(String str, nfx nfxVar) {
        String strA = nfxVar != null ? nfxVar.a() : null;
        if (strA == null) {
            return new j89(str, nfxVar != null ? "Mapbox-owned — not in the AllTrails Studio account" : "unknown style id", l9a.Caution);
        }
        return new j89(str, strA);
    }

    public static final c720 V(d820 d820Var, ofy ofyVar) {
        Iterable iterable;
        Iterable iterable2;
        a720 a720Var;
        d820Var.getClass();
        ofyVar.getClass();
        Map activities = d820Var.getActivities();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : activities.entrySet()) {
            String str = (String) entry.getKey();
            Map map = (Map) entry.getValue();
            Integer intOrNull = StringsKt.toIntOrNull(str);
            if (intOrNull == null) {
                tfj.k(ofyVar.a(), "UserStatsV2Mapper", d6e.B("Unable to convert year \"", str, "\" to int"), null, null, null, 28);
                iterable = y9a.b;
            } else {
                int iIntValue = intOrNull.intValue();
                ArrayList arrayList2 = new ArrayList();
                for (Map.Entry entry2 : map.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    Map map2 = (Map) entry2.getValue();
                    Integer intOrNull2 = StringsKt.toIntOrNull(str2);
                    if (intOrNull2 == null) {
                        tfj.k(ofyVar.a(), "UserStatsV2Mapper", d6e.B("Unable to convert month \"", str2, "\" to int"), null, null, null, 28);
                        iterable2 = y9a.b;
                    } else {
                        int iIntValue2 = intOrNull2.intValue();
                        ArrayList arrayList3 = new ArrayList();
                        for (Map.Entry entry3 : map2.entrySet()) {
                            String str3 = (String) entry3.getKey();
                            List list = (List) entry3.getValue();
                            Integer intOrNull3 = StringsKt.toIntOrNull(str3);
                            if (intOrNull3 == null) {
                                tfj.k(ofyVar.a(), "UserStatsV2Mapper", d6e.B("Unable to convert day \"", str3, "\" to int"), null, null, null, 28);
                                a720Var = null;
                            } else {
                                int iIntValue3 = intOrNull3.intValue();
                                List list2 = list;
                                ArrayList arrayList4 = new ArrayList(jz4.q(10, list2));
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    arrayList4.add(db.b((r7x) it.next()));
                                }
                                a720Var = new a720(iIntValue, iIntValue2, iIntValue3, arrayList4);
                            }
                            if (a720Var != null) {
                                arrayList3.add(a720Var);
                            }
                        }
                        iterable2 = arrayList3;
                    }
                    oz4.w(arrayList2, iterable2);
                }
                iterable = arrayList2;
            }
            oz4.w(arrayList, iterable);
        }
        return new c720(arrayList);
    }

    public static final ai0 W(f7w f7wVar) {
        f7wVar.getClass();
        int i = g7w.a[f7wVar.ordinal()];
        if (i == 1 || i == 2) {
            return ai0.Map;
        }
        if (i == 3) {
            return ai0.SplitView;
        }
        if (i == 4) {
            return ai0.List;
        }
        k530.a();
        return null;
    }

    public static final Map X(String str) {
        Object fctVar;
        if (str == null) {
            return null;
        }
        try {
            ect ectVar = gct.c;
            t8h t8hVar = u8h.d;
            t8hVar.getClass();
            gdx gdxVar = gdx.a;
            fctVar = (Map) t8hVar.b(new ydi(gdxVar, gdxVar), str);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        return (Map) (fctVar instanceof fct ? null : fctVar);
    }

    public static final SpannableString Y(String str) {
        str.getClass();
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 0);
        return spannableString;
    }

    public static final String Z(Integer num, Integer num2) {
        if (num == null && num2 == null) {
            return "zooms not declared";
        }
        return d6e.l("z", num != null ? num.intValue() : 0, num2 != null ? num2.intValue() : 24, "-");
    }

    public static final void a(Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1792857580);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarC = b.c(phw.e(l7lVar, 1.0f), false, null, null, function0, 15);
            float f = y29.D;
            o7l o7lVarH0 = ut3.H0(ut3.H0(o7lVarC, 0.0f, f, 1), y29.E, 0.0f, 2);
            idu iduVarA = hdu.a(new j42(f, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(gx8.l, uq50.d0(wceVar, R.string.accessibility_custom_route_add_segment), ut3.F0(yg8.n(hzg.i(l7lVar, pwt.a), wy8.d.d(wceVar), bb20.k), y29.A), m8g.ExtraSmall, null, wceVar, 3072, 16);
            vlf.u.J(new bpy(R.string.custom_route_add_segment_short), null, null, l29.d, viy.Size150, 0, 0, null, null, null, wceVar, 24576, 998);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fgp(function0, i, (byte) 20);
        }
    }

    public static int a0(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            case 13:
                return 14;
            default:
                return 0;
        }
    }

    public static final void b(int i, int i2, rk5 rk5Var, o7l o7lVar, Function1 function1) {
        Function1 function2 = function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1060136990);
        int i3 = i2 | (wceVar.f(i) ? 4 : 2) | (wceVar.j(function2) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            ja3 ja3Var = jy9.m;
            ofj ofjVar = al6.h;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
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
            vlf vlfVar = vlf.u;
            vlfVar.C(new bpy(R.string.trip_assistant_time_of_year_days_label), tiy.Size200, null, null, null, null, 0, 0, null, wceVar, 48, 0, 1020);
            zfx.b.getClass();
            idu iduVarA2 = hdu.a(new j42(y29.D, true, new b31((byte) 25)), ja3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7l.b);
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
            String strD0 = uq50.d0(wceVar, R.string.trip_assistant_time_of_year_days_decrement_content_description);
            vlf vlfVar2 = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            fx8 fx8Var = fx8.z;
            a8g a8gVar = a8g.SMALL;
            boolean z = i > 0;
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            int i5 = i3 & 14;
            boolean z2 = (i4 == 32) | (i5 == 4);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new wth(function2, i, (byte) 6);
                wceVar.R0(objO0);
            }
            vlfVar2.r(fx8Var, strD0, strD0, null, z, a8gVar, null, null, (Function0) objO0, wceVar, 196608, 200);
            String strD1 = uq50.d0(wceVar, R.string.trip_assistant_time_of_year_days_increment_content_description);
            boolean z3 = i < 10;
            vlfVar.J(dpy.f(String.valueOf(i)), null, null, null, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 1006);
            wceVar = wceVar;
            gx8 gx8Var = gx8.l;
            boolean z4 = (i4 == 32) | (i5 == 4);
            Object objO1 = wceVar.o0();
            if (z4 || objO1 == pk5Var) {
                function2 = function1;
                objO1 = new wth(function2, i, (byte) 7);
                wceVar.R0(objO1);
            } else {
                function2 = function1;
            }
            vlfVar2.r(gx8Var, strD1, strD1, null, z3, a8gVar, null, null, (Function0) objO1, wceVar, 196608, 200);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a8o(i, i2, o7lVar, function2);
        }
    }

    public static final void c(final int i, final long j, final ufx ufxVar, final jsn jsnVar, rk5 rk5Var, final int i2) {
        int i3;
        ufxVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1076807147);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.f(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.g(j) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(ufxVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(jsnVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            o7l o7lVarY = o41.Y(yg8.n(l7l.b, j, bb20.k));
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarY);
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
            fk1.b(null, j, 0L, 0.0f, null, szr.K(983720742, wceVar, new bw9(jsnVar, ufxVar, i, b2)), wceVar, (i3 & SyslogConstants.LOG_ALERT) | 199680);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: yjq
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    qej.c(i, j, ufxVar, jsnVar, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void d(zvs zvsVar, Function0 function0, rk5 rk5Var, int i) {
        zvs zvsVar2;
        Function0 function1 = function0;
        zvsVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1338953285);
        int i2 = i | (wceVar.h(zvsVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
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
            ka3 ka3Var = jy9.g;
            o7l o7lVarN = yg8.n(phw.n(l7lVar, 48.0f), qqs.a, pwt.b(8.0f));
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarN);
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
            oo3.h(cn3.o0(2131232669, wceVar, 0), null, l7lVar, null, ofj.i, 0.0f, null, wceVar, 25016, SyslogConstants.LOG_AUDIT);
            wceVar.w(true);
            zfx.b.getClass();
            e78.d(wceVar, phw.r(l7lVar, y29.D));
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, uvhVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.I(new bpy(R.string.rei_status_member_number), null, null, o29.d, uiy.Size150, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            zvsVar2 = zvsVar;
            vlfVar.y(zvsVar2.a, null, null, null, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            wceVar.w(true);
            if (zvsVar2.b) {
                bpy bpyVarH = yjx.h(975015545, R.string.rei_status_disconnect_cta, wceVar);
                function1 = function0;
                jy9.r.B(bpyVarH, bpyVarH, function1, null, xp3.SMALL, false, false, null, 0, 0, wceVar, ((i2 << 3) & 896) | 24576, 4072);
                wceVar.w(false);
            } else {
                function1 = function0;
                wceVar.F0(975340363);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            zvsVar2 = zvsVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new voh(zvsVar2, function1, i, (byte) 23);
        }
    }

    public static final void e(int i, rk5 rk5Var, Function0 function0, Function0 function1, boolean z) {
        int i2;
        Function0 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1750909952);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            function2 = function0;
            i2 |= wceVar.j(function2) ? 32 : 16;
        } else {
            function2 = function0;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarC = phw.c(l7l.b, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.q, wceVar, 48);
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
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.D;
            String strD0 = uq50.d0(wceVar, R.string.close_button_content_description);
            a8g a8gVar = a8g.SMALL;
            x7g x7gVar = x7g.b;
            int i3 = i2;
            vlfVar.x(bx8Var, strD0, null, null, false, a8gVar, null, x7gVar, function1, wceVar, ((i2 << 18) & 234881024) | 12779904, 88);
            e78.d(wceVar, new uvh(1.0f, true));
            vlfVar.x(fx8.i, uq50.d0(wceVar, z ? R.string.saved : R.string.save_to_a_list), null, null, false, a8gVar, z ? a9g.b : c9g.b, x7gVar, function2, wceVar, ((i3 << 21) & 234881024) | 12779904, 24);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rz5(z, function0, function1, i, (byte) 4);
        }
    }

    public static final void f(xb00 xb00Var, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        String strC;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(781782999);
        int i2 = (i & 6) == 0 ? i | (wceVar2.h(xb00Var) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 32 : 16;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            zfx.b.getClass();
            float f = y29.A;
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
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
            vlf vlfVar = vlf.u;
            apy apyVar = xb00Var.b;
            sf9 sf9Var = xb00Var.d;
            wceVar = wceVar2;
            vlfVar.y(apyVar, null, null, null, riy.Size200, null, null, 2, 1, null, wceVar, 113270784, 0, 622);
            v(xb00Var.c, wceVar, 0);
            idu iduVarA = hdu.a(new j42(f, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7l.b);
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
            ofj.p.o(sf9Var.getIconSource(), null, null, m8g.ExtraSmall, sf9Var.getIconTint(), wceVar, 3120, 4);
            v(new bpy(sf9Var.toLabelResourceId()), wceVar, 0);
            wgj.q(xb00Var.e, null, null, 0, null, wceVar, 0, 30);
            wceVar.w(true);
            String strC2 = xb00Var.f.c(wceVar, 0);
            cpy cpyVar = xb00Var.g;
            if (cpyVar == null) {
                wceVar.F0(1480359663);
                wceVar.w(false);
                strC = null;
            } else {
                wceVar.F0(601942866);
                strC = cpyVar.c(wceVar, 0);
                wceVar.w(false);
            }
            ArrayList arrayListV = w52.v(new String[]{strC2, strC});
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayListV) {
                if (!StringsKt.T((String) obj)) {
                    arrayList.add(obj);
                }
            }
            v(new apy(CollectionsKt.b0(arrayList, d6e.B(ServerSentEventKt.SPACE, uq50.d0(wceVar, R.string.list_item_separator_dot), ServerSentEventKt.SPACE), null, null, null, 62)), wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lux(xb00Var, o7lVar, i, (byte) 10);
        }
    }

    public static final void g(Month month, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        o7l o7lVarM;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1104308988);
        int i2 = i | (wceVar.f(month.ordinal()) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            String displayName = month.getDisplayName(TextStyle.FULL, Locale.getDefault());
            String displayName2 = month.getDisplayName(TextStyle.SHORT, Locale.getDefault());
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.l);
            displayName.getClass();
            String strC0 = uq50.c0(R.string.trip_assistant_time_of_year_month_chip_click_label, new Object[]{displayName}, wceVar);
            ia3 ia3Var = jy9.p;
            j42 j42Var = new j42(y29.C, false, new pt3((byte) 25));
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(hzg.i(phw.r(phw.g(l7lVar, 109.0f), 92.0f), owtVarB), ry8.d.d(wceVar), bb20.k);
            if (z) {
                wceVar.F0(981290630);
                o7lVarM = uq50.m(l7lVar, 1.5f, cz8.d.d(wceVar), owtVarB);
                wceVar.w(false);
            } else {
                wceVar.F0(981413390);
                wceVar.w(false);
                o7lVarM = l7lVar;
            }
            o7l o7lVarG0 = ut3.G0(b.c(o7lVarN.d(o7lVarM), false, strC0, new put(0), function0, 9), y29.E, y29.D);
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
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
            ofjVar.o(ax8.s, null, null, m8g.ExtraSmall, null, wceVar, 3120, 20);
            vlf.u.J(yjx.g(displayName2, displayName2), null, null, null, viy.Size100, 0, 0, null, null, null, wceVar, 24576, 1006);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zbv((Object) month, z, (Object) function0, (Object) o7lVar2, i, (byte) 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0234  */
    /* JADX WARN: Code duplicated, block: B:105:0x0244  */
    /* JADX WARN: Code duplicated, block: B:108:0x024e  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0099  */
    /* JADX WARN: Code duplicated, block: B:43:0x009c  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00da  */
    /* JADX WARN: Code duplicated, block: B:59:0x011c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0120  */
    /* JADX WARN: Code duplicated, block: B:65:0x0148  */
    /* JADX WARN: Code duplicated, block: B:69:0x0155  */
    /* JADX WARN: Code duplicated, block: B:73:0x0185  */
    /* JADX WARN: Code duplicated, block: B:75:0x018d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0191  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d2  */
    public static final void h(iom iomVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        boolean z;
        o7l o7lVar3;
        f6s f6sVarE;
        o7l o7lVar4;
        Object objO0;
        pk5 pk5Var;
        uhl uhlVar;
        List listF0;
        eom eomVar;
        int size;
        eom eomVar2;
        boolean z2;
        boolean z3;
        cpy cpyVarI;
        int i3;
        vuh vuhVar;
        cpy cpyVar;
        boolean zH;
        Object objO1;
        int i4;
        int i5;
        hom homVar;
        hom homVar2;
        boolean z4;
        boolean zH2;
        Object objO2;
        jy9 jy9Var = jy9.t;
        iomVar.getClass();
        tfg tfgVar = iomVar.b;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1815446741);
        int i6 = (i & 6) == 0 ? (wceVar.h(iomVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i6 |= wceVar.j(function1) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                o7lVar2 = o7lVar;
                i6 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            if ((i6 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i6 & 1, z)) {
                if (i7 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                Object[] objArr = new Object[0];
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new m4m((byte) 14);
                    wceVar.R0(objO0);
                }
                uhlVar = (uhl) al6.M0(objArr, (Function0) objO0, wceVar, 48);
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    listF0 = tfgVar;
                } else {
                    listF0 = CollectionsKt.F0(3, tfgVar);
                }
                eomVar = iomVar.c;
                size = tfgVar.b.size() - listF0.size();
                eomVar2 = eom.HeaderLink;
                if (eomVar == eomVar2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (tfgVar.b.size() > 3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (size == 0) {
                    cpyVarI = new bpy(R.string.navigator_segments_show_less);
                } else if (eomVar == eomVar2) {
                    cpyVarI = new bpy(R.string.show_all);
                } else {
                    cpyVarI = dpy.i(R.plurals.navigator_segments_show_more, size, dpy.f(String.valueOf(size)));
                }
                o7l o7lVarE = phw.e(o7lVar4, 1.0f);
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                boolean z5 = z3;
                i3 = i6;
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarE);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                cpy cpyVar2 = iomVar.a;
                if (z2 || !z5) {
                    cpyVar = null;
                } else {
                    cpyVar = cpyVarI;
                }
                zH = wceVar.h(uhlVar);
                objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var) {
                    objO1 = new dmf(uhlVar, (byte) 24);
                    wceVar.R0(objO1);
                }
                w(cpyVar2, cpyVar, (Function0) objO1, null, wceVar, 0);
                wceVar.F0(-1484108743);
                i4 = 0;
                for (Object obj : listF0) {
                    i5 = i4 + 1;
                    if (i4 >= 0) {
                        iz4.p();
                        throw null;
                    }
                    homVar = (hom) obj;
                    if (i4 > 0) {
                        wceVar.F0(96190419);
                        wce wceVar2 = wceVar;
                        homVar2 = homVar;
                        jy9Var.C(null, null, 0.0f, wceVar2, 0, 7);
                        wceVar = wceVar2;
                        wceVar.w(false);
                    } else {
                        homVar2 = homVar;
                        wceVar.F0(96255767);
                        wceVar.w(false);
                    }
                    boolean z6 = iomVar.d;
                    if ((i3 & SyslogConstants.LOG_ALERT) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zH2 = z4 | wceVar.h(homVar2);
                    objO2 = wceVar.o0();
                    if (zH2 || objO2 == pk5Var) {
                        objO2 = new nam(function1, homVar2, (byte) 11);
                        wceVar.R0(objO2);
                    }
                    mcj.f(homVar2, null, z6, (Function0) objO2, wceVar, 0);
                    i4 = i5;
                }
                wceVar.w(false);
                if (z2 && z5) {
                    wceVar.F0(1237648572);
                    wce wceVar3 = wceVar;
                    jy9Var.C(null, null, 0.0f, wceVar3, 0, 7);
                    wceVar = wceVar3;
                    boolean z7 = size > 0;
                    boolean zH3 = wceVar.h(uhlVar);
                    Object objO3 = wceVar.o0();
                    if (zH3 || objO3 == pk5Var) {
                        objO3 = new dmf(uhlVar, (byte) 25);
                        wceVar.R0(objO3);
                    }
                    C(cpyVarI, z7, (Function0) objO3, null, wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1237870563);
                    wceVar.w(false);
                }
                wceVar.w(true);
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ga1((byte) 4, i, i2, o7lVar3, (Object) iomVar, (Object) function1);
            }
        }
        i6 |= 384;
        o7lVar2 = o7lVar;
        if ((i6 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i6 & 1, z)) {
            if (i7 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            Object[] objArr2 = new Object[0];
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new m4m((byte) 14);
                wceVar.R0(objO0);
            }
            uhlVar = (uhl) al6.M0(objArr2, (Function0) objO0, wceVar, 48);
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                listF0 = tfgVar;
            } else {
                listF0 = CollectionsKt.F0(3, tfgVar);
            }
            eomVar = iomVar.c;
            size = tfgVar.b.size() - listF0.size();
            eomVar2 = eom.HeaderLink;
            if (eomVar == eomVar2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (tfgVar.b.size() > 3) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (size == 0) {
                cpyVarI = new bpy(R.string.navigator_segments_show_less);
            } else if (eomVar == eomVar2) {
                cpyVarI = new bpy(R.string.show_all);
            } else {
                cpyVarI = dpy.i(R.plurals.navigator_segments_show_more, size, dpy.f(String.valueOf(size)));
            }
            o7l o7lVarE2 = phw.e(o7lVar4, 1.0f);
            x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar, 0);
            boolean z8 = z3;
            i3 = i6;
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            cpy cpyVar3 = iomVar.a;
            if (z2) {
                cpyVar = null;
            } else {
                cpyVar = null;
            }
            zH = wceVar.h(uhlVar);
            objO1 = wceVar.o0();
            if (zH) {
                objO1 = new dmf(uhlVar, (byte) 24);
                wceVar.R0(objO1);
            } else {
                objO1 = new dmf(uhlVar, (byte) 24);
                wceVar.R0(objO1);
            }
            w(cpyVar3, cpyVar, (Function0) objO1, null, wceVar, 0);
            wceVar.F0(-1484108743);
            i4 = 0;
            while (r16.hasNext()) {
                i5 = i4 + 1;
                if (i4 >= 0) {
                    iz4.p();
                    throw null;
                }
                homVar = (hom) obj;
                if (i4 > 0) {
                    wceVar.F0(96190419);
                    wce wceVar4 = wceVar;
                    homVar2 = homVar;
                    jy9Var.C(null, null, 0.0f, wceVar4, 0, 7);
                    wceVar = wceVar4;
                    wceVar.w(false);
                } else {
                    homVar2 = homVar;
                    wceVar.F0(96255767);
                    wceVar.w(false);
                }
                boolean z9 = iomVar.d;
                if ((i3 & SyslogConstants.LOG_ALERT) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zH2 = z4 | wceVar.h(homVar2);
                objO2 = wceVar.o0();
                if (zH2) {
                    objO2 = new nam(function1, homVar2, (byte) 11);
                    wceVar.R0(objO2);
                } else {
                    objO2 = new nam(function1, homVar2, (byte) 11);
                    wceVar.R0(objO2);
                }
                mcj.f(homVar2, null, z9, (Function0) objO2, wceVar, 0);
                i4 = i5;
            }
            wceVar.w(false);
            if (z2) {
                wceVar.F0(1237870563);
                wceVar.w(false);
            } else {
                wceVar.F0(1237870563);
                wceVar.w(false);
            }
            wceVar.w(true);
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ga1((byte) 4, i, i2, o7lVar3, (Object) iomVar, (Object) function1);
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
    public static final void i(String str, Function0 function0, rk5 rk5Var, int i) {
        String str2 = str;
        str2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1766746716);
        int i2 = i | (wceVar.h(str2) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z = i3 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new k6k(function0, (byte) 14);
                wceVar.R0(objO0);
            }
            yg8.b(0, 1, wceVar, (Function0) objO0, false);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarT = o41.T(yg8.n(o7lVarD, c19.d.d(wceVar), bb20.k));
            x05 x05VarA = v05.a(al6.h, jy9.o, wceVar, 6);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarT);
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
            vlf vlfVar = vlf.j;
            zfx.b.getClass();
            float f = y29.E;
            o7l o7lVarF0 = ut3.F0(l7lVar, f);
            mx8 mx8Var2 = mx8.a;
            vlfVar.o(true, bx8.D, cy3.h(R.string.close_button_content_description, 0, wceVar), uq50.d0(wceVar, R.string.observation_close_reference_click_action), l29.d, py8.d, a8g.SMALL, c9g.b, y7g.b, o7lVarF0, function0, wceVar, 920125446, i3);
            String strD0 = uq50.d0(wceVar, R.string.observation_pinch_to_zoom_content_description);
            yh6 yh6Var = ofj.h;
            byte b2 = 1;
            o7l o7lVarJ0 = ut3.J0(phw.e(new uvh(1.0f, true), 1.0f), 0.0f, f, 0.0f, 0.0f, 13);
            boolean zH = wceVar.h(strD0);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new nln(strD0, b2);
                wceVar.R0(objO1);
            }
            str2 = str;
            p45.c(str2, null, sm30.M(yhv.c(o7lVarJ0, false, (Function1) objO1), mri.R(new if30(2), wceVar)), null, yh6Var, wceVar, (i2 & 14) | 1572912, 4024);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yq(str2, function0, i, (byte) 4);
        }
    }

    public static final void j(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1101621952);
        if (wceVar.t0(i & 1, i != 0)) {
            eo1.b(phw.o(l7l.b, 302.0f, 368.0f), pwt.b(32.0f), 0L, 0L, null, 4.0f, coj.e, wceVar, 1769472, 28);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsn(i, (byte) 22);
        }
    }

    public static final void k(h0q h0qVar, Function1 function1, Function2 function2, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1870581479);
        int i2 = i | (wceVar.h(h0qVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128) | 3072;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            f0q f0qVar = h0qVar.d;
            jy9 jy9Var = jy9.r;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            bpy bpyVar = new bpy(f0qVar == null ? R.string.permit_reminder_set : R.string.permit_reminder_cancel);
            xp3 xp3Var = xp3.SMALL;
            boolean z = h0qVar.e;
            boolean zH = ((i2 & 14) == 4) | wceVar.h(f0qVar) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                f32 f32Var = new f32(f0qVar, function1, h0qVar, function2, (byte) 22);
                wceVar.R0(f32Var);
                objO0 = f32Var;
            }
            jy9Var.y(bpyVar, null, (Function0) objO0, o7lVarE, xp3Var, false, z, null, null, 0, 0, wceVar, 24624, 4000);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p((Object) h0qVar, (Object) function1, (Object) function2, (Object) o7lVar2, i, (byte) 15);
        }
    }

    public static final void l(int i, rk5 rk5Var, o7l o7lVar, String str) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-343247169);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            rj3.a(yg8.n(phw.n(l7lVar, y29.C), v29.d.d(wceVar), pwt.a), wceVar, 0);
            vlf.u.J(dpy.f(str), null, null, null, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 1006);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe4(str, o7lVar2, i, (byte) 5);
        }
    }

    public static final void m(h0q h0qVar, Function1 function1, Function2 function2, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        h0qVar.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1133835313);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(h0qVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function2) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            z7j.g(szr.K(-171411946, wceVar, new d5p((Object) h0qVar, (Object) function1, (Object) function2, (Object) c8j.c0(wceVar), (byte) 14)), wceVar, ((i3 >> 9) & 14) | 48);
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        o7l o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) h0qVar, (Object) function1, (Object) function2, (Object) o7lVar2, i, (byte) 24);
        }
    }

    public static final void n(int i, rk5 rk5Var, o7l o7lVar, bpy bpyVar, cpy cpyVar) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1957243393);
        int i2 = i | (wceVar.h(bpyVar) ? 4 : 2) | (wceVar.h(cpyVar) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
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
            vlf vlfVar = vlf.u;
            uiy uiyVar = uiy.Size100;
            vlfVar.I(bpyVar, null, null, null, uiyVar, 0, 0, null, null, null, wceVar, (i2 & 14) | 24576, 0, 1006);
            mx8 mx8Var = zfx.a;
            vlfVar.I(cpyVar, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, ((i2 >> 3) & 14) | 24576, 0, 998);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zj2(bpyVar, cpyVar, o7lVar2, i, (byte) 2);
        }
    }

    public static final void o(long j, final ArrayList arrayList, final int i, final Function1 function1, final Function1 function2, rk5 rk5Var, final int i2) {
        final long j2 = j;
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2119992154);
        int i3 = i2 | (wceVar.g(j2) ? 4 : 2) | (wceVar.h(arrayList) ? 32 : 16) | (wceVar.f(i) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.j(function2) ? 16384 : 8192);
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z = i4 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new gf4(arrayList, (byte) 3);
                wceVar.R0(objO0);
            }
            yp8 yp8VarB = k0p.b(i, (i3 >> 6) & 14, 2, wceVar, (Function0) objO0);
            boolean zH = wceVar.h(yp8VarB) | ((57344 & i3) == 16384);
            Object objO1 = wceVar.o0();
            Continuation continuation = null;
            if (zH || objO1 == pk5Var) {
                objO1 = new dg(yp8VarB, function2, continuation, b2);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, yp8VarB, (Function2) objO1);
            l7l l7lVar = l7l.b;
            o7l o7lVarO = o41.O(phw.d(l7lVar, 1.0f));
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
            scj.f(yp8VarB, arrayList, j, function1, phw.d(l7lVar, 1.0f), wceVar, i4 | 24576 | ((i3 << 6) & 896) | (i3 & 7168));
            j2 = j;
            int size = arrayList.size();
            fk3 fk3Var = fk3.a;
            if (size > 1) {
                wceVar.F0(1654528676);
                scj.g(ut3.J0(fk3Var.a(l7lVar, jy9.j), 0.0f, 0.0f, 0.0f, 16.0f, 7), yp8VarB, arrayList.size(), wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(1654803522);
                wceVar.w(false);
            }
            rj3.a(fk3Var.a(yg8.m(phw.e(phw.g(l7lVar, 24.0f), 1.0f), ofj.M(iz4.j(new vz4(j2), new vz4(vz4.c(j2, 0.0f))), 0.0f, 0.0f, 14), null, 0.0f, 6), jy9.d), wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(j2, arrayList, i, function1, function2, i2) { // from class: zjq
                public final /* synthetic */ long b;
                public final /* synthetic */ ArrayList c;
                public final /* synthetic */ int d;
                public final /* synthetic */ Function1 e;
                public final /* synthetic */ Function1 f;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    qej.o(this.b, this.c, this.d, this.e, this.f, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void p(jsn jsnVar, ujq ujqVar, Function0 function0, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        Pair pair;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1579106117);
        int i2 = i | (wceVar.j(jsnVar) ? 4 : 2) | (wceVar.f(ujqVar.ordinal()) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.j(function2) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            Unit unit = Unit.a;
            boolean z = (i2 & 896) == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new zik(function0, (byte) 8);
                wceVar.R0(objO0);
            }
            isg.f(unit, (Function1) objO0, wceVar);
            ujq[] ujqVarArrValues = ujq.values();
            ArrayList arrayList = new ArrayList();
            for (ujq ujqVar2 : ujqVarArrValues) {
                if (ujqVar2.getSection() == ujqVar.getSection()) {
                    arrayList.add(ujqVar2);
                }
            }
            int iIndexOf = arrayList.indexOf(ujqVar);
            if (ujqVar.getSection() == gkq.Basics) {
                mx8 mx8Var = zfx.a;
                pair = new Pair(ry8.d, l29.d);
            } else {
                mx8 mx8Var2 = zfx.a;
                pair = new Pair(l19.d, z09.d);
            }
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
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
            int titleRes = ujqVar.getSection().getTitleRes();
            tfx tfxVar = (tfx) pair.b;
            c(titleRes, tfxVar.d(wceVar), (ufx) pair.c, jsnVar, wceVar, (i2 << 9) & 7168);
            long jD = tfxVar.d(wceVar);
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ujq) it.next()).getDetailContent());
            }
            boolean zJ = ((57344 & i2) == 16384) | wceVar.j(arrayList);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new agm((byte) 27, (Object) arrayList, function2);
                wceVar.R0(objO1);
            }
            o(jD, arrayList2, iIndexOf, function1, (Function1) objO1, wceVar, i2 & 7168);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bli(jsnVar, ujqVar, function0, function1, function2, i, (byte) 15);
        }
    }

    public static final void q(Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-500962182);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.j(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ss4.i.a(new bpy(R.string.base_user_offline_sheet_cta), new tb60(new bpy(R.string.pro_upsell_remind_me_button), function0), new tb60(new bpy(R.string.cancel), function1), null, null, new bpy(R.string.base_user_offline_sheet_dialog_description), null, function1, null, null, wceVar, (i2 << 18) & 29360128, 0, 856);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dsu(function0, function1, i, (byte) 0);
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
    public static final void r(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-729678978);
        int i3 = i & 6;
        fk3 fk3Var = fk3.a;
        if (i3 == 0) {
            i2 = (wceVar.h(fk3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        int i4 = i2 | 384;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            e3o e3oVar = e3o.u;
            ka3 ka3Var = jy9.j;
            l7l l7lVar = l7l.b;
            e3oVar.e(iwy.a, function0, fk3Var.a(l7lVar, ka3Var), c39.SHORT, null, lwy.b, null, null, false, null, nie.g, wceVar, (i4 & SyslogConstants.LOG_ALERT) | 224262, 960);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar2, i, (byte) 22);
        }
    }

    public static final void s(boolean z, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-40300276);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar);
            ejs ejsVar = bb20.k;
            l7l l7lVar = l7l.b;
            k71.a(z, function0, yg8.n(l7lVar, jD, ejsVar), 0L, null, null, szr.K(1815025401, wceVar, new uli(function1, function0, b2)), wceVar, (i3 & 14) | 1572864 | (i3 & SyslogConstants.LOG_ALERT), 56);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new t6f(z, function0, function1, o7lVar2, i, (byte) 1);
        }
    }

    public static final void t(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1692203496);
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            owt owtVar = ujt.a;
            o7l o7lVarN = yg8.n(isg.X(o7lVar, 8.0f, owtVar, false, 28), ujt.a(wceVar), owtVar);
            mok mokVarC = rj3.c(jy9.c, false);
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
            bx9 bx9Var = biw.a;
            jy9.G.F(phw.d(l7l.b, 1.0f), 16.0f, false, wceVar, 6, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar, i, (byte) 24);
        }
    }

    public static final void u(mpm mpmVar, boolean z, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        int i2;
        mpmVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1847887979);
        int i3 = i | (wceVar.f(mpmVar.ordinal()) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            if (mpmVar == mpm.SegmentSwitch) {
                i2 = R.string.navigator_bottom_sheet_action_switch_route;
            } else {
                i2 = z ? R.string.navigator_bottom_sheet_action_change_route : R.string.navigator_bottom_sheet_action_add_route;
            }
            boolean z2 = mpmVar != mpm.Loading;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarE, py8.d.d(wceVar), bb20.k);
            zfx.b.getClass();
            float f = y29.E;
            o7l o7lVarO = o41.O(ut3.J0(o7lVarN, 0.0f, f, 0.0f, f, 5));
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
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.f, jy9.l, wceVar, 6);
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
            jy9 jy9Var = jy9.r;
            int i4 = i2;
            bpy bpyVar = new bpy(R.string.cancel);
            o7l o7lVarJ0 = ut3.J0(phw.e(u2j.C(l7lVar, "navigator_button_route_preview_cancel", wceVar), 0.5f), 24.0f, 0.0f, 0.0f, 0.0f, 14);
            bpy bpyVar2 = new bpy(R.string.cancel);
            xp3 xp3Var = xp3.MEDIUM;
            jy9Var.y(bpyVar2, bpyVar, function1, o7lVarJ0, xp3Var, false, false, null, null, 0, 0, wceVar, ((i3 >> 3) & 896) | 24576, 4064);
            e78.d(wceVar, phw.r(l7lVar, y29.C));
            jy9Var.t(new bpy(i4), new bpy(i4), function0, ut3.J0(phw.e(u2j.C(l7lVar, "navigator_button_route_preview_add", wceVar), 1.0f), 0.0f, 0.0f, 24.0f, 0.0f, 11), xp3Var, z2, false, null, null, 0, 0, wceVar, (i3 & 896) | 24576, 0, 4032);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj((Object) mpmVar, z, (Object) function0, (Object) function1, i, (byte) 27);
        }
    }

    public static final void v(cpy cpyVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1677452205);
        int i2 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.I(cpyVar, null, null, o29.d, uiyVar, 2, 1, null, null, null, wceVar, (i2 & 14) | 1794048, 0, 902);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yyc(cpyVar, i, (byte) 9);
        }
    }

    public static final void w(cpy cpyVar, cpy cpyVar2, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2053957143);
        int i2 = i | (wceVar.h(cpyVar) ? 4 : 2) | (wceVar.h(cpyVar2) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, y29.C, 0.0f, 0.0f, 13);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.y(cpyVar, null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, (i2 & 14) | 24576, 0, 1006);
            if (cpyVar2 != null) {
                wceVar.F0(-1049299470);
                egc.p.u(cpyVar2, null, null, null, function0, 0, 0, wceVar, ((i2 >> 3) & 14) | ((i2 << 6) & 57344), 110);
                wceVar.w(false);
            } else {
                wceVar.F0(-1049156281);
                wceVar.w(false);
            }
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) cpyVar, (Object) cpyVar2, (Object) function0, (Object) o7lVar2, i, (byte) 23);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void x(ufx ufxVar, boolean z, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-581836844);
        byte b2 = 16;
        int i2 = (wceVar.h(ufxVar) ? 4 : 2) | i | (wceVar.i(z) ? 32 : 16);
        byte b3 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            rj3.a(yg8.n(hzg.i(ut3.F0(yg8.Q(phw.n(l7l.b, z ? 22.0f : 24.0f), z, new o1r(b2), wceVar, i2 & SyslogConstants.LOG_ALERT), y29.A), pwt.a), ((tfx) ufxVar).a(wceVar, i2 & 14).a, bb20.k), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qcv(ufxVar, z, i, b3);
        }
    }

    public static final void y(ecv ecvVar, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar;
        vlf vlfVar = vlf.u;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2103368009);
        int i2 = (wceVar2.h(ecvVar) ? 4 : 2) | i | (wceVar2.j(function0) ? 32 : 16);
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            o7l o7lVarH0 = ut3.H0(ut3.H0(phw.e(b.c(l7l.b, false, null, null, function0, 15), 1.0f), 0.0f, y29.C, 1), y29.E, 0.0f, 2);
            idu iduVarA = hdu.a(new j42(y29.D, true, new b31((byte) 25)), jy9.m, wceVar2, 48);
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
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            ufx ufxVar = ecvVar.b;
            apy apyVar = ecvVar.j;
            boolean z = ecvVar.e;
            x(ufxVar, z, wceVar2, 0);
            if (z) {
                wceVar2.F0(-734672840);
                mx8 mx8Var = zfx.a;
                vlfVar.J(apyVar, null, null, l29.d, viy.Size100, 2, 2, null, null, null, wceVar2, 1794048, 902);
                wceVar = wceVar2;
                wceVar.w(false);
            } else {
                wceVar = wceVar2;
                wceVar.F0(-734334785);
                mx8 mx8Var2 = zfx.a;
                vlfVar.I(apyVar, null, null, r29.d, uiy.Size100, 2, 2, null, null, null, wceVar, 1794048, 0, 902);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y3s(ecvVar, function0, i, (byte) 24);
        }
    }

    public static final void z(final boolean z, final tcv tcvVar, final int i, final Function0 function0, final Function1 function1, final Function0 function2, rk5 rk5Var, final int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(99745902);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.i(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(tcvVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.f(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.j(function1) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            vxv vxvVar = (vxv) wceVar.n(wxv.a);
            s2j.i(null, null, new vxv(vxvVar.a, pwt.b(y29.m), vxvVar.c), szr.K(-996883134, wceVar, new ac5(i, z, (b4e) function0, (Object) tcvVar, (b4e) function2, (Object) function1, (byte) 10)), wceVar, 3072, 3);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: zcv
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    qej.z(z, tcvVar, i, function0, function1, function2, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }
}

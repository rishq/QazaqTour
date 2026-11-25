package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.photo.TrailPhotoEditFragment;
import com.google.android.filament.Engine;
import com.google.android.filament.Renderer;
import com.google.android.filament.Scene;
import com.google.android.filament.View;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapView;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class egj {
    public static final void A(final String str, final String str2, final String str3, final String str4, final Integer num, final boolean z, final cpy cpyVar, final boolean z2, final boolean z3, Function0 function0, Function0 function1, Function0 function2, y3e y3eVar, int i, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        String str5;
        String str6;
        Function0 function3;
        int i5;
        char c;
        int i6;
        int i7;
        int i8;
        final Function0 function4;
        final Function0 function5;
        final y3e y3eVar2;
        final Function0 function6;
        final int i9;
        Function0 function7;
        Function0 function8;
        Function0 function9;
        d6e.z(str, str2, str3, str4);
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1606526331);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            str5 = str3;
            i4 |= wceVar.h(str5) ? 256 : 128;
        } else {
            str5 = str3;
        }
        if ((i2 & 3072) == 0) {
            str6 = str4;
            i4 |= wceVar.h(str6) ? 2048 : 1024;
        } else {
            str6 = str4;
        }
        int i10 = i4 | (wceVar.h(num) ? 16384 : 8192);
        if ((i2 & 196608) == 0) {
            i10 |= wceVar.i(z) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i11 = i10 | (wceVar.h(cpyVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if ((i2 & 12582912) == 0) {
            i11 |= wceVar.i(z2) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i11 |= wceVar.i(z3) ? 67108864 : 33554432;
        }
        int i12 = i3 & 512;
        if (i12 != 0) {
            i5 = i11 | 805306368;
            function3 = function0;
        } else {
            function3 = function0;
            i5 = i11 | (wceVar.j(function3) ? 536870912 : 268435456);
        }
        int i13 = i3 & 1024;
        if (i13 != 0) {
            c = 6;
        } else {
            c = wceVar.j(function1) ? (char) 4 : (char) 2;
        }
        int i14 = i3 & 2048;
        if (i14 != 0) {
            i6 = c | '0';
        } else {
            i6 = c | (wceVar.j(function2) ? ' ' : (char) 16);
        }
        int i15 = i6;
        int i16 = i3 & 4096;
        if (i16 != 0) {
            i7 = i15 | 384;
        } else {
            i7 = i15 | (wceVar.j(y3eVar) ? 256 : 128);
        }
        int i17 = i3 & 8192;
        if (i17 != 0) {
            i8 = i7 | 3072;
        } else {
            i8 = i7 | (wceVar.f(i) ? 2048 : 1024);
        }
        if (wceVar.t0(i5 & 1, ((i5 & 306783379) == 306783378 && (i8 & 1171) == 1170) ? false : true)) {
            pk5 pk5Var = qk5.a;
            if (i12 != 0) {
                Object objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new lws(HttpConstants.CR);
                    wceVar.R0(objO0);
                }
                function7 = (Function0) objO0;
            } else {
                function7 = function3;
            }
            if (i13 != 0) {
                Object objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new lws((byte) 14);
                    wceVar.R0(objO1);
                }
                function8 = (Function0) objO1;
            } else {
                function8 = function1;
            }
            if (i14 != 0) {
                Object objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new lws((byte) 15);
                    wceVar.R0(objO2);
                }
                function9 = (Function0) objO2;
            } else {
                function9 = function2;
            }
            y3e y3eVar3 = i16 != 0 ? gn1.d : y3eVar;
            int i18 = i17 != 0 ? -1 : i;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            wceVar.F0(-1003410150);
            wceVar.F0(212064437);
            wceVar.w(false);
            j39 j39Var = (j39) wceVar.n(lm5.h);
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new xok(j39Var);
                wceVar.R0(objO3);
            }
            xok xokVar = (xok) objO3;
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = new x76();
                wceVar.R0(objO4);
            }
            x76 x76Var = (x76) objO4;
            Object objO5 = wceVar.o0();
            if (objO5 == pk5Var) {
                objO5 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO5);
            }
            uhl uhlVar = (uhl) objO5;
            Object objO6 = wceVar.o0();
            if (objO6 == pk5Var) {
                objO6 = new n86(x76Var);
                wceVar.R0(objO6);
            }
            n86 n86Var = (n86) objO6;
            Object objO7 = wceVar.o0();
            if (objO7 == pk5Var) {
                objO7 = b.d(Unit.a, jy9.B);
                wceVar.R0(objO7);
            }
            uhl uhlVar2 = (uhl) objO7;
            boolean zJ = wceVar.j(xokVar) | wceVar.f(257);
            Object objO8 = wceVar.o0();
            if (zJ || objO8 == pk5Var) {
                objO8 = new bk7(uhlVar2, xokVar, n86Var, uhlVar, (byte) 2);
                wceVar.R0(objO8);
            }
            mok mokVar = (mok) objO8;
            Object objO9 = wceVar.o0();
            if (objO9 == pk5Var) {
                objO9 = new ck7(uhlVar, n86Var, (byte) 2);
                wceVar.R0(objO9);
            }
            Function0 function10 = (Function0) objO9;
            boolean zJ2 = wceVar.j(xokVar);
            Object objO10 = wceVar.o0();
            if (zJ2 || objO10 == pk5Var) {
                objO10 = new dk7(xokVar, (byte) 2);
                wceVar.R0(objO10);
            }
            bb20.e(yhv.c(o7lVarE, false, (Function1) objO10), szr.K(1200550679, wceVar, new xjt(uhlVar2, x76Var, function10, num, z, cpyVar, z2, z3, function8, function9, i18, str, function7, str2, str5, str6, y3eVar3)), mokVar, wceVar, 48);
            wceVar.w(false);
            function4 = function8;
            function5 = function9;
            i9 = i18;
            function6 = function7;
            y3eVar2 = y3eVar3;
        } else {
            wceVar.w0();
            function4 = function1;
            function5 = function2;
            y3eVar2 = y3eVar;
            function6 = function3;
            i9 = i;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: wjt
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    egj.A(str, str2, str3, str4, num, z, cpyVar, z2, z3, function6, function4, function5, y3eVar2, i9, (rk5) obj, iI0, i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void B(o5u o5uVar, lf7 lf7Var, o7l o7lVar, rk5 rk5Var, int i) {
        boolean z;
        int i2;
        n5u n5uVar;
        String str;
        o5uVar.getClass();
        lf7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(24711266);
        int i3 = i | (wceVar.h(o5uVar) ? 4 : 2) | (wceVar.h(lf7Var) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            j42 j42Var = new j42(y29.G, true, new b31((byte) 25));
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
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
            n5u n5uVar2 = o5uVar.a;
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            g(n5uVar2, lf7Var, wceVar, i4);
            ja3 ja3Var = jy9.m;
            ofj ofjVar = al6.h;
            l7l l7lVar = l7l.b;
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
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
            x05 x05VarA2 = v05.a(new j42(y29.A, true, new b31((byte) 25)), ia3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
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
            vlf vlfVar = vlf.u;
            vlfVar.y(dpy.e(R.string.custom_routes_split_segments_count, dpy.f(String.valueOf(o5uVar.b))), null, null, null, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            uoy uoyVarE = dpy.e(R.string.custom_routes_split_distance_each, o5uVar.c);
            uiy uiyVar = uiy.Size150;
            mx8 mx8Var = zfx.a;
            o29 o29Var = o29.d;
            vlfVar.I(uoyVarE, null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            int i5 = (i3 << 3) & 896;
            E(o5uVar.g, o5uVar.f, lf7Var, wceVar, i5);
            wceVar.w(true);
            if (n5uVar2 instanceof k5u) {
                wceVar.F0(1357380854);
                String str2 = o5uVar.e;
                boolean z2 = i4 == 32;
                Object objO0 = wceVar.o0();
                if (z2 || objO0 == qk5.a) {
                    str = str2;
                    sfs sfsVar = new sfs(1, lf7Var, lf7.class, "onSplitRoutePromptChange", "onSplitRoutePromptChange(Ljava/lang/String;)V", 0, (byte) 21);
                    wceVar.R0(sfsVar);
                    objO0 = sfsVar;
                } else {
                    str = str2;
                }
                z = false;
                c(str, (Function1) ((dfh) objO0), wceVar, 0);
                wceVar.w(false);
            } else {
                z = false;
                wceVar.F0(1357553834);
                wceVar.w(false);
            }
            cpy description = n5uVar2.getDescription();
            if (description == null) {
                wceVar.F0(1357610129);
                wceVar.w(z);
                i2 = i5;
                n5uVar = n5uVar2;
            } else {
                wceVar.F0(1357610130);
                i2 = i5;
                n5uVar = n5uVar2;
                vlfVar.I(description, null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                wceVar = wceVar;
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            a(n5uVar, o5uVar.h, lf7Var, wceVar, i2);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n8q((Object) o5uVar, (Object) lf7Var, (Object) o7lVar, i, (byte) 27);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void C(final o7l o7lVar, final Engine engine, t6l t6lVar, final wlk wlkVar, final ssa ssaVar, final View view, final boolean z, Renderer renderer, Scene scene, rsa rsaVar, g9i g9iVar, final w34 w34Var, final List list, final uz4 uz4Var, final b34 b34Var, final jke jkeVar, ComponentActivity componentActivity, m7i m7iVar, final Function1 function1, final Function1 function2, final Function1 function3, rk5 rk5Var, final int i) {
        boolean z2;
        int i2;
        g9i g9iVar2;
        m7i lifecycle;
        int i3;
        ComponentActivity componentActivity2;
        t6l t6lVar2;
        Scene scene2;
        final rsa rsaVar2;
        Renderer renderer2;
        Object obj;
        wce wceVar;
        final m7i m7iVar2;
        pk5 pk5Var;
        final ComponentActivity componentActivity3;
        final g9i g9iVar3;
        t6l t6lVar3;
        rsa rsaVar3;
        Scene scene3;
        Renderer renderer3;
        wce wceVar2;
        final rsa rsaVar4;
        final t6l t6lVar4;
        final Scene scene4;
        final Renderer renderer4;
        final jke jkeVar2 = jkeVar;
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(1963949793);
        int i4 = i | (wceVar3.h(o7lVar) ? 4 : 2) | (wceVar3.j(engine) ? 32 : 16) | 128 | (wceVar3.j(wlkVar) ? 2048 : 1024) | (wceVar3.j(ssaVar) ? 16384 : 8192) | (wceVar3.j(view) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | 306184192;
        int i5 = (wceVar3.j(list) ? (char) 256 : (char) 128) | (wceVar3.j(w34Var) ? ' ' : (char) 16) | 28738 | (wceVar3.j(uz4Var) ? (char) 2048 : (char) 1024) | 196608 | (wceVar3.h(jkeVar2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | 314572800;
        boolean z3 = 432 | (wceVar3.j(function1) ? (char) 4 : (char) 2);
        if ((i4 & 306783379) == 306783378 && (i5 & 306783379) == 306783378 && ((z3 ? 1 : 0) & 147) == 146 && wceVar3.W()) {
            wceVar3.w0();
            renderer4 = renderer;
            scene4 = scene;
            rsaVar4 = rsaVar;
            g9iVar3 = g9iVar;
            componentActivity3 = componentActivity;
            m7iVar2 = m7iVar;
            wceVar2 = wceVar3;
            t6lVar4 = t6lVar;
        } else {
            wceVar3.y0();
            int i6 = i & 1;
            pk5 pk5Var2 = qk5.a;
            if (i6 == 0 || wceVar3.R()) {
                t6l t6lVarZ = Z(engine, wceVar3);
                engine.getClass();
                wceVar3.F0(1740505567);
                wceVar3.F0(200319220);
                boolean zJ = wceVar3.j(engine);
                Object objO0 = wceVar3.o0();
                if (zJ || objO0 == pk5Var2) {
                    objO0 = new d6g(engine, (byte) 3);
                    wceVar3.R0(objO0);
                }
                Function0 function0 = (Function0) objO0;
                wceVar3.w(false);
                wceVar3.F0(200320521);
                boolean zH = wceVar3.h(engine);
                Object objO1 = wceVar3.o0();
                if (zH || objO1 == pk5Var2) {
                    objO1 = function0.invoke();
                    wceVar3.R0(objO1);
                }
                Renderer renderer5 = (Renderer) objO1;
                wceVar3.w(false);
                wceVar3.F0(-256251451);
                boolean zJ2 = wceVar3.j(engine) | wceVar3.j(renderer5);
                Object objO2 = wceVar3.o0();
                if (zJ2 || objO2 == pk5Var2) {
                    objO2 = new suu((Object) engine, (Object) renderer5, (byte) 4);
                    wceVar3.R0(objO2);
                }
                wceVar3.w(false);
                isg.f(renderer5, (Function1) objO2, wceVar3);
                wceVar3.w(false);
                engine.getClass();
                wceVar3.F0(811073491);
                wceVar3.F0(-457238208);
                boolean zJ3 = wceVar3.j(engine);
                Object objO3 = wceVar3.o0();
                if (zJ3 || objO3 == pk5Var2) {
                    objO3 = new d6g(engine, (byte) 2);
                    wceVar3.R0(objO3);
                }
                Function0 function4 = (Function0) objO3;
                wceVar3.w(false);
                wceVar3.F0(-457236904);
                boolean zH2 = wceVar3.h(engine);
                Object objO4 = wceVar3.o0();
                if (zH2 || objO4 == pk5Var2) {
                    objO4 = function4.invoke();
                    wceVar3.R0(objO4);
                }
                Scene scene5 = (Scene) objO4;
                wceVar3.w(false);
                wceVar3.F0(1725817694);
                boolean zJ4 = wceVar3.j(engine) | wceVar3.j(scene5);
                Object objO5 = wceVar3.o0();
                if (zJ4 || objO5 == pk5Var2) {
                    objO5 = new suu((Object) engine, (Object) scene5, (byte) 3);
                    wceVar3.R0(objO5);
                }
                wceVar3.w(false);
                isg.f(scene5, (Function1) objO5, wceVar3);
                wceVar3.w(false);
                ssaVar.getClass();
                wceVar3.F0(1360460147);
                wceVar3.F0(-715947922);
                boolean zJ5 = wceVar3.j(ssaVar);
                Object objO6 = wceVar3.o0();
                if (zJ5 || objO6 == pk5Var2) {
                    objO6 = new ru5((Object) ssaVar, z, (byte) 5);
                    wceVar3.R0(objO6);
                }
                Function0 function5 = (Function0) objO6;
                wceVar3.w(false);
                wceVar3.F0(-715945480);
                boolean zH3 = wceVar3.h(ssaVar);
                Object objO7 = wceVar3.o0();
                if (zH3 || objO7 == pk5Var2) {
                    objO7 = function5.invoke();
                    wceVar3.R0(objO7);
                }
                rsa rsaVar5 = (rsa) objO7;
                wceVar3.w(false);
                wceVar3.F0(-297190017);
                boolean zJ6 = wceVar3.j(ssaVar) | wceVar3.j(rsaVar5);
                Object objO8 = wceVar3.o0();
                if (zJ6 || objO8 == pk5Var2) {
                    objO8 = new suu((Object) ssaVar, (Object) rsaVar5, (byte) 2);
                    wceVar3.R0(objO8);
                }
                wceVar3.w(false);
                isg.f(rsaVar5, (Function1) objO8, wceVar3);
                wceVar3.w(false);
                int i7 = i4 & (-2143290241);
                engine.getClass();
                wceVar3.F0(-1486373907);
                wceVar3.F0(157785236);
                Object objO9 = wceVar3.o0();
                if (objO9 == pk5Var2) {
                    objO9 = new gru((byte) 10);
                    wceVar3.R0(objO9);
                }
                Function1 function6 = (Function1) objO9;
                wceVar3.w(false);
                wceVar3.F0(-107354941);
                wceVar3.F0(-1808990112);
                Object objO10 = wceVar3.o0();
                if (objO10 == pk5Var2) {
                    vbd vbdVar = ivu.K;
                    objO10 = evu.c(engine);
                    function6.invoke(objO10);
                    wceVar3.R0(objO10);
                }
                l4n l4nVar = (l4n) objO10;
                wceVar3.w(false);
                wceVar3.F0(-21021666);
                boolean zJ7 = wceVar3.j(l4nVar);
                Object objO11 = wceVar3.o0();
                if (zJ7 || objO11 == pk5Var2) {
                    z2 = false;
                    objO11 = new wuu(l4nVar, 0 == true ? 1 : 0);
                    wceVar3.R0(objO11);
                } else {
                    z2 = false;
                }
                wceVar3.w(z2);
                isg.f(l4nVar, (Function1) objO11, wceVar3);
                wceVar3.w(z2);
                g9i g9iVar4 = (g9i) l4nVar;
                wceVar3.w(z2);
                Object objN = wceVar3.n(AndroidCompositionLocals_androidKt.b);
                ComponentActivity componentActivity4 = objN instanceof ComponentActivity ? (ComponentActivity) objN : null;
                i2 = i7;
                g9iVar2 = g9iVar4;
                lifecycle = ((l8i) wceVar3.n(s5j.a)).getLifecycle();
                i3 = i5 & (-2113929231);
                componentActivity2 = componentActivity4;
                t6lVar2 = t6lVarZ;
                scene2 = scene5;
                rsaVar2 = rsaVar5;
                renderer2 = renderer5;
            } else {
                wceVar3.w0();
                g9iVar2 = g9iVar;
                i2 = i4 & (-2143290241);
                i3 = (-2113929231) & i5;
                componentActivity2 = componentActivity;
                lifecycle = m7iVar;
                t6lVar2 = t6lVar;
                rsaVar2 = rsaVar;
                renderer2 = renderer;
                scene2 = scene;
            }
            wceVar3.x();
            m7i m7iVar3 = lifecycle;
            if (((Boolean) wceVar3.n(jog.a)).booleanValue()) {
                wceVar3.F0(1038909840);
                D(o7lVar, wceVar3, i2 & 14);
                wceVar3.w(false);
                g9i g9iVar5 = g9iVar2;
                renderer3 = renderer2;
                scene3 = scene2;
                g9iVar3 = g9iVar5;
                wceVar2 = wceVar3;
                rsaVar3 = rsaVar2;
                m7iVar2 = m7iVar3;
                t6lVar3 = t6lVar2;
                componentActivity3 = componentActivity2;
            } else {
                wceVar3.F0(1039005134);
                wceVar3.F0(1557538585);
                int i8 = (i3 & 3670016) ^ 1572864;
                boolean zJ8 = wceVar3.j(engine) | wceVar3.j(t6lVar2) | wceVar3.j(wlkVar) | wceVar3.j(ssaVar) | wceVar3.j(scene2) | wceVar3.j(view) | wceVar3.j(renderer2) | wceVar3.j(w34Var) | wceVar3.j(g9iVar2) | wceVar3.j(rsaVar2) | wceVar3.j(uz4Var) | wceVar3.j(null) | ((i8 > 1048576 && wceVar3.j(jkeVar2)) || (i3 & 1572864) == 1048576) | wceVar3.j(componentActivity2) | wceVar3.j(m7iVar3);
                Object objO12 = wceVar3.o0();
                if (zJ8) {
                    wceVar = wceVar3;
                    m7iVar2 = m7iVar3;
                    pk5Var = pk5Var2;
                    componentActivity3 = componentActivity2;
                    final Renderer renderer6 = renderer2;
                    final t6l t6lVar5 = t6lVar2;
                    final Scene scene6 = scene2;
                    g9iVar3 = g9iVar2;
                    obj = new Function1(t6lVar5, wlkVar, ssaVar, scene6, view, renderer6, w34Var, g9iVar3, rsaVar2, z, uz4Var, b34Var, jkeVar2, componentActivity3, m7iVar2, function2) { // from class: tuu
                        public final /* synthetic */ t6l c;
                        public final /* synthetic */ wlk d;
                        public final /* synthetic */ ssa e;
                        public final /* synthetic */ Scene f;
                        public final /* synthetic */ View g;
                        public final /* synthetic */ Renderer h;
                        public final /* synthetic */ w34 i;
                        public final /* synthetic */ g9i j;
                        public final /* synthetic */ rsa k;
                        public final /* synthetic */ boolean l;
                        public final /* synthetic */ uz4 m;
                        public final /* synthetic */ jke n;
                        public final /* synthetic */ ComponentActivity o;
                        public final /* synthetic */ m7i p;
                        public final /* synthetic */ Function1 q;

                        {
                            this.n = jkeVar2;
                            this.o = componentActivity3;
                            this.p = m7iVar2;
                            this.q = function2;
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Context context = (Context) obj2;
                            context.getClass();
                            ivu ivuVar = new ivu(context, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, null, this.n, this.o, this.p);
                            Function1 function7 = this.q;
                            if (function7 != null) {
                                function7.invoke(ivuVar);
                            }
                            return ivuVar;
                        }
                    };
                    rsa rsaVar6 = rsaVar2;
                    t6lVar3 = t6lVar5;
                    rsaVar3 = rsaVar6;
                    scene3 = scene6;
                    renderer3 = renderer6;
                    jkeVar2 = jkeVar2;
                    wceVar.R0(obj);
                } else if (objO12 == pk5Var2) {
                    pk5Var2 = pk5Var2;
                    wceVar = wceVar3;
                    m7iVar2 = m7iVar3;
                    pk5Var = pk5Var2;
                    componentActivity3 = componentActivity2;
                    final Renderer renderer7 = renderer2;
                    final t6l t6lVar6 = t6lVar2;
                    final Scene scene7 = scene2;
                    g9iVar3 = g9iVar2;
                    obj = new Function1(t6lVar6, wlkVar, ssaVar, scene7, view, renderer7, w34Var, g9iVar3, rsaVar2, z, uz4Var, b34Var, jkeVar2, componentActivity3, m7iVar2, function2) { // from class: tuu
                        public final /* synthetic */ t6l c;
                        public final /* synthetic */ wlk d;
                        public final /* synthetic */ ssa e;
                        public final /* synthetic */ Scene f;
                        public final /* synthetic */ View g;
                        public final /* synthetic */ Renderer h;
                        public final /* synthetic */ w34 i;
                        public final /* synthetic */ g9i j;
                        public final /* synthetic */ rsa k;
                        public final /* synthetic */ boolean l;
                        public final /* synthetic */ uz4 m;
                        public final /* synthetic */ jke n;
                        public final /* synthetic */ ComponentActivity o;
                        public final /* synthetic */ m7i p;
                        public final /* synthetic */ Function1 q;

                        {
                            this.n = jkeVar2;
                            this.o = componentActivity3;
                            this.p = m7iVar2;
                            this.q = function2;
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Context context = (Context) obj2;
                            context.getClass();
                            ivu ivuVar = new ivu(context, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, null, this.n, this.o, this.p);
                            Function1 function7 = this.q;
                            if (function7 != null) {
                                function7.invoke(ivuVar);
                            }
                            return ivuVar;
                        }
                    };
                    rsa rsaVar7 = rsaVar2;
                    t6lVar3 = t6lVar6;
                    rsaVar3 = rsaVar7;
                    scene3 = scene7;
                    renderer3 = renderer7;
                    jkeVar2 = jkeVar2;
                    wceVar.R0(obj);
                } else {
                    pk5Var = pk5Var2;
                    rsaVar3 = rsaVar2;
                    m7iVar2 = m7iVar3;
                    obj = objO12;
                    wceVar = wceVar3;
                    t6lVar3 = t6lVar2;
                    scene3 = scene2;
                    g9iVar3 = g9iVar2;
                    componentActivity3 = componentActivity2;
                    renderer3 = renderer2;
                }
                Function1 function7 = (Function1) obj;
                wceVar.w(false);
                wceVar.F0(1557586318);
                Object objO13 = wceVar.o0();
                if (objO13 == pk5Var) {
                    objO13 = new gru((byte) 8);
                    wceVar.R0(objO13);
                }
                Function1 function8 = (Function1) objO13;
                wceVar.w(false);
                wceVar.F0(1557587276);
                Object objO14 = wceVar.o0();
                if (objO14 == pk5Var) {
                    objO14 = new gru((byte) 9);
                    wceVar.R0(objO14);
                }
                Function1 function9 = (Function1) objO14;
                wceVar.w(false);
                wceVar.F0(1557566142);
                boolean zJ9 = wceVar.j(scene3) | wceVar.j(rsaVar3) | wceVar.j(g9iVar3) | wceVar.j(w34Var) | wceVar.j(list) | wceVar.j(null) | ((i8 > 1048576 && wceVar.j(jkeVar2)) || (i3 & 1572864) == 1048576) | (((z3 ? 1 : 0) & 14) == 4);
                Object objO15 = wceVar.o0();
                if (zJ9 || objO15 == pk5Var) {
                    g9i g9iVar6 = g9iVar3;
                    bkq bkqVar = new bkq(scene3, rsaVar3, g9iVar6, w34Var, list, b34Var, jkeVar2, function1, function3);
                    g9iVar3 = g9iVar6;
                    wceVar.R0(bkqVar);
                    objO15 = bkqVar;
                }
                wceVar.w(false);
                wce wceVar4 = wceVar;
                szr.d(function7, o7lVar, function8, function9, (Function1) objO15, wceVar4, ((i2 << 3) & SyslogConstants.LOG_ALERT) | 3456, 0);
                wceVar2 = wceVar4;
                wceVar2.w(false);
            }
            rsaVar4 = rsaVar3;
            t6lVar4 = t6lVar3;
            scene4 = scene3;
            renderer4 = renderer3;
        }
        f6s f6sVarE = wceVar2.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(engine, t6lVar4, wlkVar, ssaVar, view, z, renderer4, scene4, rsaVar4, g9iVar3, w34Var, list, uz4Var, b34Var, jkeVar, componentActivity3, m7iVar2, function1, function2, function3, i) { // from class: uuu
                public final /* synthetic */ Engine c;
                public final /* synthetic */ t6l d;
                public final /* synthetic */ wlk e;
                public final /* synthetic */ ssa f;
                public final /* synthetic */ View g;
                public final /* synthetic */ boolean h;
                public final /* synthetic */ Renderer i;
                public final /* synthetic */ Scene j;
                public final /* synthetic */ rsa k;
                public final /* synthetic */ g9i l;
                public final /* synthetic */ w34 m;
                public final /* synthetic */ List n;
                public final /* synthetic */ uz4 o;
                public final /* synthetic */ jke p;
                public final /* synthetic */ ComponentActivity q;
                public final /* synthetic */ m7i r;
                public final /* synthetic */ Function1 s;
                public final /* synthetic */ Function1 t;
                public final /* synthetic */ Function1 u;

                {
                    this.p = jkeVar;
                    this.q = componentActivity3;
                    this.r = m7iVar2;
                    this.s = function1;
                    this.t = function2;
                    this.u = function3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iI0 = p45.i0(1609729);
                    egj.C(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, null, this.p, this.q, this.r, this.s, this.t, this.u, (rk5) obj2, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void D(o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2099502723);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && wceVar.W()) {
            wceVar.w0();
        } else {
            rj3.a(yg8.n(o7lVar, vz4.c, bb20.k), wceVar, 0);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qk4(o7lVar, i, (byte) 10);
        }
    }

    public static final void E(boolean z, boolean z2, lf7 lf7Var, rk5 rk5Var, int i) {
        int i2;
        lf7 lf7Var2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1652684432);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            lf7Var2 = lf7Var;
            i2 |= wceVar.h(lf7Var2) ? 256 : 128;
        } else {
            lf7Var2 = lf7Var;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            e0t e0tVar = e0t.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            lx8 lx8Var = lx8.o;
            String strD0 = uq50.d0(wceVar, R.string.accessibility_custom_routes_split_decrement_count);
            String strD1 = uq50.d0(wceVar, R.string.accessibility_custom_routes_split_decrement_count);
            int i3 = i2 & 896;
            boolean z3 = i3 == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z3 || objO0 == pk5Var) {
                objO0 = new pbs(0, lf7Var2, lf7.class, "onSplitRouteSegmentCountDecrement", "onSplitRouteSegmentCountDecrement()V", 0, (byte) 27);
                wceVar.R0(objO0);
            }
            f8g f8gVar = new f8g(lx8Var, strD0, strD1, (Function0) ((dfh) objO0), z2, null, 96);
            gx8 gx8Var = gx8.l;
            String strD2 = uq50.d0(wceVar, R.string.accessibility_custom_routes_split_increment_count);
            String strD3 = uq50.d0(wceVar, R.string.accessibility_custom_routes_split_increment_count);
            boolean z4 = i3 == 256;
            Object objO1 = wceVar.o0();
            if (z4 || objO1 == pk5Var) {
                objO1 = new pbs(0, lf7Var, lf7.class, "onSplitRouteSegmentCountIncrement", "onSplitRouteSegmentCountIncrement()V", 0, (byte) 28);
                wceVar.R0(objO1);
            }
            tfg tfgVarH = isg.H(f8gVar, new f8g(gx8Var, strD2, strD3, (Function0) ((dfh) objO1), z, null, 96));
            g8g g8gVar = g8g.Horizontal;
            zfx.b.getClass();
            y29 y29Var = y29.a;
            e0tVar.K(tfgVarH, uq50.m(l7l.b, 1.0f, hz8.d.d(wceVar), pwt.a(100)), g8gVar, mwv.b, true, wceVar, 28032, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new meb((byte) 1, i, lf7Var, z, z2);
        }
    }

    public static final void F(onx onxVar, o7l o7lVar, float f, rk5 rk5Var, int i) {
        int i2;
        float f2;
        bbt bbtVar;
        onxVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1425346492);
        int i3 = i & 6;
        fk3 fk3Var = fk3.a;
        if (i3 == 0) {
            i2 = (wceVar.h(fk3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(onxVar) : wceVar.j(onxVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        int i4 = i2 | 3072;
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            if (onxVar.equals(jnx.INSTANCE)) {
                mx8 mx8Var = zfx.a;
                bbtVar = ry8.d;
            } else if (onxVar.equals(mnx.INSTANCE)) {
                mx8 mx8Var2 = zfx.a;
                bbtVar = oy8.d;
            } else if (!onxVar.equals(lnx.INSTANCE)) {
                k530.a();
                return;
            } else {
                mx8 mx8Var3 = zfx.a;
                bbtVar = ny8.d;
            }
            o7l o7lVarA = fk3Var.a(phw.r(yg8.n(o7lVar, bbtVar.a(wceVar, 0).a, bb20.k), 44.0f), jy9.e);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.w(true);
            f2 = 44.0f;
        } else {
            wceVar.w0();
            f2 = f;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gc4((Object) onxVar, (Object) o7lVar, f2, i, (byte) 6);
        }
    }

    public static final void G(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(170600165);
        if (wceVar.t0(i & 1, i != 0)) {
            bx9 bx9Var = biw.a;
            jy9.G.F(phw.g(phw.e(l7l.b, 1.0f), 16.0f), 0.0f, false, wceVar, 6, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xhw(i, (byte) 24);
        }
    }

    public static final void H(gaw gawVar, o7l o7lVar, Function0 function0, rk5 rk5Var, int i) {
        gawVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(288917384);
        int i2 = (wceVar.f(gawVar.ordinal()) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            int i3 = faw.a[gawVar.ordinal()];
            if (i3 == 1) {
                wceVar.F0(-1523261595);
                J((i2 & 896) | (i2 & SyslogConstants.LOG_ALERT) | 6, wceVar, o7lVar, function0, false);
                wceVar.w(false);
            } else if (i3 == 2) {
                wceVar.F0(-1523256348);
                J((i2 & 896) | (i2 & SyslogConstants.LOG_ALERT) | 6, wceVar, o7lVar, function0, true);
                wceVar.w(false);
            } else {
                if (i3 != 3) {
                    throw yjx.p(wceVar, -1523263433, false);
                }
                wceVar.F0(-1523251225);
                I(o7lVar, wceVar, (i2 >> 3) & 14);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((Object) gawVar, (Object) o7lVar, (Object) function0, i, (byte) 14);
        }
    }

    public static final void I(o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1610507885);
        byte b = 4;
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(-2022914013, wceVar, new cxt(o7lVar, b)), wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qk4(o7lVar, i, (byte) 11);
        }
    }

    public static final void J(int i, rk5 rk5Var, o7l o7lVar, Function0 function0, boolean z) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-80517390);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            mx8 mx8Var = zfx.a;
            long jD = (z ? py8.d : z09.d).d(wceVar);
            String strD0 = uq50.d0(wceVar, R.string.observation_shutter_content_description);
            owt owtVar = pwt.a;
            o7l o7lVarM = uq50.m(o7lVar, 2.0f, jD, owtVar);
            String strD1 = uq50.d0(wceVar, R.string.observation_shutter_click_label);
            boolean z2 = (i2 & 896) == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new eaw(function0, (byte) 0);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = androidx.compose.foundation.b.c(o7lVarM, z, strD1, null, (Function0) objO0, 12);
            boolean zH = wceVar.h(strD0);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new nln(strD0, (byte) 20);
                wceVar.R0(objO1);
            }
            o7l o7lVarC2 = yhv.c(o7lVarC, false, (Function1) objO1);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC2);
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
            zfx.b.getClass();
            rj3.a(yg8.n(hzg.i(phw.n(ut3.F0(l7l.b, y29.A), y29.J), owtVar), jD, bb20.k), wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xx2(i, o7lVar, function0, z);
        }
    }

    public static final void K(String str, String str2, Value value, rk5 rk5Var, int i) {
        str.getClass();
        str2.getClass();
        value.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-809104639);
        b1 b1Var = wceVar.a;
        boolean z = b1Var instanceof toj;
        Unit unit = null;
        toj tojVar = z ? (toj) b1Var : null;
        Object objD = d6e.d(773894976, -492369756, wceVar);
        if (objD == qk5.a) {
            mm5 mm5Var = new mm5(isg.y(h.b, wceVar));
            wceVar.R0(mm5Var);
            objD = mm5Var;
        }
        wceVar.w(false);
        to6 to6Var = ((mm5) objD).b;
        wceVar.w(false);
        if (tojVar != null) {
            k51 k51Var = new k51(str, str2, tojVar, to6Var, (byte) 3);
            wceVar.G0(1886828752);
            if (!z) {
                al6.s0();
                throw null;
            }
            wceVar.B0();
            byte b = 12;
            if (wceVar.S) {
                wceVar.o(new dcs(k51Var, b));
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, value, new a2(value, b));
            wceVar.w(true);
            wceVar.w(false);
            unit = Unit.a;
        }
        if (unit == null) {
            k530.f("Illegal use of StyleConfig composable outside of MapboxMapComposable");
            return;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new puh(str, str2, value, i, (byte) 2);
    }

    public static final void L(b7y b7yVar, Function0 function0, Function2 function2, Function1 function1, o7l o7lVar, Function1 function3, y3e y3eVar, rk5 rk5Var, int i) {
        Function0 function4;
        wce wceVar;
        uvh uvhVar;
        b7yVar.getClass();
        function0.getClass();
        function2.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-389495238);
        int i2 = (wceVar2.j(y3eVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | i | (wceVar2.h(b7yVar) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16) | (wceVar2.j(function2) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar2.t0(i2 & 1, (599187 & i2) != 599186)) {
            int i3 = i2 >> 12;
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
            f(wceVar2, 0);
            l7l l7lVar = l7l.b;
            e78.d(wceVar2, phw.n(l7lVar, 20.0f));
            j42 j42Var = new j42(24.0f, true, new b31((byte) 25));
            uvh uvhVar2 = new uvh(1.0f, true);
            boolean z = ((i2 & 14) == 4) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | ((458752 & i2) == 131072);
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                uvhVar = uvhVar2;
                wbl wblVar = new wbl(b7yVar, function3, function2, function1, (byte) 20);
                wceVar2.R0(wblVar);
                objO0 = wblVar;
            } else {
                uvhVar = uvhVar2;
            }
            p45.d(uvhVar, null, null, j42Var, null, null, false, null, (Function1) objO0, wceVar2, 24576, 494);
            wceVar = wceVar2;
            if (b7yVar.b) {
                wceVar.F0(1822689296);
                e78.d(wceVar, phw.n(l7lVar, 32.0f));
                function4 = function0;
                e(function4, !b7yVar.c, y3eVar, wceVar, ((i2 >> 3) & 14) | (i3 & 896));
                e78.d(wceVar, phw.n(l7lVar, 12.0f));
                wceVar.w(false);
            } else {
                function4 = function0;
                wceVar.F0(1822979518);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            function4 = function0;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yf((Object) b7yVar, function4, (b4e) function2, (b4e) function1, o7lVar, function3, (b4e) y3eVar, i, (byte) 22);
        }
    }

    public static final void M(int i, rk5 rk5Var, o7l o7lVar, String str, String str2) {
        str.getClass();
        str2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-322399404);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.h(str2) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            idu iduVarA = hdu.a(new j42(y29.A, false, null), jy9.m, wceVar, 48);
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
            vlf vlfVar = vlf.u;
            apy apyVar = new apy(str);
            mx8 mx8Var = zfx.a;
            o29 o29Var = o29.d;
            uiy uiyVar = uiy.Size100;
            vlfVar.I(apyVar, null, null, o29Var, uiyVar, 0, 1, null, null, null, wceVar, 1597440, 0, 934);
            if (StringsKt.T(str2)) {
                wceVar.F0(1263336042);
                wceVar.w(false);
            } else {
                vlfVar.I(jg3.d(wceVar, 1262836322, "·"), null, null, o29Var, uiyVar, 0, 1, null, null, null, wceVar, 1597440, 0, 934);
                vlfVar.I(new apy(str2), null, null, o29Var, uiyVar, 0, 1, null, null, null, wceVar, 1597440, 0, 934);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rsd(str, str2, o7lVar, i, (byte) 3);
        }
    }

    public static final void N(final clz clzVar, final o7l o7lVar, rk5 rk5Var, final int i) {
        final byte b;
        f6s f6sVarE;
        Function2 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1768470133);
        int i2 = (wceVar.h(clzVar) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        final byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            if ((clzVar instanceof blz) && StringsKt.T(((blz) clzVar).a)) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    function2 = new Function2(clzVar, o7lVar, i, b2) { // from class: zkz
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ clz c;
                        public final /* synthetic */ o7l d;

                        {
                            this.b = b2;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b3 = this.b;
                            o7l o7lVar2 = this.d;
                            clz clzVar2 = this.c;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    egj.N(clzVar2, o7lVar2, rk5Var2, p45.i0(1));
                                    break;
                                default:
                                    egj.N(clzVar2, o7lVar2, rk5Var2, p45.i0(1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                }
            } else {
                zfx.b.getClass();
                x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
                b = 1;
                vlf.u.y(new bpy(R.string.trail_details_plan_your_visit_section_title), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
                O(clzVar, null, wceVar, i2 & 14);
                wceVar.w(true);
            }
            f6sVarE.d = function2;
        }
        b = 1;
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            function2 = new Function2(clzVar, o7lVar, i, b) { // from class: zkz
                public final /* synthetic */ byte b;
                public final /* synthetic */ clz c;
                public final /* synthetic */ o7l d;

                {
                    this.b = b;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = this.b;
                    o7l o7lVar2 = this.d;
                    clz clzVar2 = this.c;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            egj.N(clzVar2, o7lVar2, rk5Var2, p45.i0(1));
                            break;
                        default:
                            egj.N(clzVar2, o7lVar2, rk5Var2, p45.i0(1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public static final void O(clz clzVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1079062596);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(clzVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            boolean z = clzVar instanceof alz;
            l7l l7lVar = l7l.b;
            if (z) {
                wceVar.F0(1892042240);
                i(l7lVar, wceVar, (i3 >> 3) & 14);
                wceVar.w(false);
            } else {
                if (!(clzVar instanceof blz)) {
                    throw yjx.p(wceVar, 1892040320, false);
                }
                wceVar.F0(1892044716);
                d(i3 & SyslogConstants.LOG_ALERT, wceVar, l7lVar, ((blz) clzVar).a);
                wceVar.w(false);
            }
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lux(clzVar, o7lVar, i, (byte) 6);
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
    public static final void P(int i, rk5 rk5Var, o7l o7lVar, Function0 function0, Function1 function1) {
        byte b;
        boolean z;
        Function1 function2 = function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1993249265);
        int i2 = i | (wceVar.h(o7lVar) ? 4 : 2) | (wceVar.j(function2) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarN = yg8.n(hzg.i(o7lVarE, pwt.b(y29.m)), ry8.d.d(wceVar), bb20.k);
            float f = y29.E;
            float f2 = y29.D;
            o7l o7lVarI0 = ut3.I0(o7lVarN, f, f2, f2, f2);
            byte b2 = 25;
            j42 j42Var = new j42(y29.C, true, new b31(b2));
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI0);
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
            j42 j42Var2 = new j42(f, true, new b31(b2));
            ja3 ja3Var = jy9.l;
            idu iduVarA = hdu.a(j42Var2, ja3Var, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            uvh uvhVarC = sh5.c(wceVar, o7lVarF2, wa1Var4, 1.0f, true);
            x05 x05VarA2 = v05.a(al6.d, ia3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, uvhVarC);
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
            vlf vlfVar = vlf.u;
            vlfVar.J(new bpy(R.string.trip_assistant_result_feedback_title), null, null, null, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 1006);
            vlfVar.C(new bpy(R.string.trip_assistant_result_feedback_subtitle), tiy.Size100, null, null, null, o29.d, 0, 0, null, wceVar, 48, 0, 988);
            wceVar.w(true);
            vlf vlfVar2 = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.D;
            a8g a8gVar = a8g.SMALL;
            vlfVar2.r(bx8Var, uq50.d0(wceVar, R.string.trip_assistant_result_feedback_dismiss), uq50.d0(wceVar, R.string.trip_assistant_result_feedback_dismiss), null, false, a8gVar, null, null, function0, wceVar, ((i2 << 18) & 234881024) | 196608, 216);
            wceVar.w(true);
            idu iduVarA2 = hdu.a(new j42(f, true, new b31((byte) 25)), ja3Var, wceVar, 0);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF4, wa1Var4);
            hx8 hx8Var = hx8.k;
            String strD0 = uq50.d0(wceVar, R.string.trip_assistant_result_feedback_helpful);
            String strD1 = uq50.d0(wceVar, R.string.trip_assistant_result_feedback_helpful);
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z2 = i3 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                b = 0;
                objO0 = new hv00(function1, b);
                wceVar.R0(objO0);
            } else {
                b = 0;
            }
            byte b3 = b;
            vlfVar2.O(hx8Var, strD0, strD1, null, false, a8gVar, null, (Function0) objO0, wceVar, 196608, 88);
            hx8 hx8Var2 = hx8.j;
            String strD2 = uq50.d0(wceVar, R.string.trip_assistant_result_feedback_not_helpful);
            String strD3 = uq50.d0(wceVar, R.string.trip_assistant_result_feedback_not_helpful);
            byte b4 = i3 == 32 ? (byte) 1 : b3;
            Object objO1 = wceVar.o0();
            if (b4 != 0 || objO1 == pk5Var) {
                function2 = function1;
                z = true;
                objO1 = new hv00(function2, 1 == true ? 1 : 0);
                wceVar.R0(objO1);
            } else {
                function2 = function1;
                z = true;
            }
            vlfVar2.O(hx8Var2, strD2, strD3, null, false, a8gVar, null, (Function0) objO1, wceVar, 196608, 88);
            wceVar = wceVar;
            wceVar.w(z);
            wceVar.w(z);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kxt(i, o7lVar, function0, function2);
        }
    }

    public static final void Q(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1547771836);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(-539220303, wceVar, new xhw((byte) 28)), wceVar, 48, 1);
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, (byte) 16);
        }
    }

    public static void R() {
        oo3.D("Not in application's main thread", S());
    }

    public static boolean S() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static TrailPhotoEditFragment T(long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("MAP_PHOTO_LOCAL_ID", j);
        TrailPhotoEditFragment trailPhotoEditFragment = new TrailPhotoEditFragment();
        trailPhotoEditFragment.setArguments(bundle);
        return trailPhotoEditFragment;
    }

    public static TrailPhotoEditFragment U(long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("TRAIL_PHOTO_LOCAL_ID", j);
        TrailPhotoEditFragment trailPhotoEditFragment = new TrailPhotoEditFragment();
        trailPhotoEditFragment.setArguments(bundle);
        return trailPhotoEditFragment;
    }

    public static void V(q0e q0eVar, int i, int i2, ofy ofyVar) {
        y.a("UsersTable", "   upgrading table users");
        if (i < 2) {
            try {
                q0eVar.g("CREATE TABLE IF NOT EXISTS users (_id INTEGER PRIMARY KEY, remote_id INTEGER, created_at TEXT, updated_at TEXT, private INTEGER, pro INTEGER, user_name STRING, first_name STRING, last_name STRING, reputation_score INTEGER, review_count INTEGER, completed_count INTEGER, follower_count INTEGER, following_count INTEGER, track_count INTEGER, map_count INTEGER, list_count INTEGER, photo_count INTEGER, location_id INTEGER);");
            } catch (Exception e) {
                y.i("UsersTable", "UsersTable.onUpgrade exception", e);
            }
        } else if (i < 10) {
            try {
                nie.F(q0eVar, "ALTER TABLE users ADD list_count INTEGER");
            } catch (Exception e2) {
                y.i("UsersTable", "UsersTable.onUpgrade exception", e2);
            }
        }
        if (i < 21) {
            try {
                nie.F(q0eVar, "ALTER TABLE users ADD metric INTEGER");
                nie.F(q0eVar, "ALTER TABLE users ADD isMarkedForSync INTEGER DEFAULT(0)");
            } catch (Exception e3) {
                y.b("UsersTable", "Error adding metric and sync colums to user table", e3);
            }
        }
        if (i < 25) {
            try {
                nie.F(q0eVar, "ALTER TABLE users ADD slug TEXT");
            } catch (Exception e4) {
                y.b("UsersTable", "Error adding slug to user table", e4);
            }
        }
        if (i < 34) {
            try {
                nie.F(q0eVar, "ALTER TABLE users ADD garmin_connected INTEGER DEFAULT(0)");
            } catch (Exception e5) {
                y.b("UsersTable", "Error adding garmin_connected to user table", e5);
            }
        }
        if (i < 35) {
            try {
                nie.F(q0eVar, "ALTER TABLE users ADD facebook_connected INTEGER DEFAULT(0)");
            } catch (Exception e6) {
                y.b("UsersTable", "Error adding facebook_connected to user table", e6);
            }
        }
        if (i < 36) {
            try {
                nie.F(q0eVar, "ALTER TABLE users ADD calorie_info TEXT");
            } catch (Exception e7) {
                y.b("UsersTable", "Error adding facebook_connected to user table", e7);
            }
        }
        if (i < 61) {
            try {
                nie.F(q0eVar, "ALTER TABLE users ADD referral_link TEXT");
                nie.F(q0eVar, "ALTER TABLE users ADD trees_planted INTEGER");
            } catch (Exception e8) {
                y.b("UsersTable", "Error adding referral_link and trees_planted to user table", e8);
            }
        }
        if (i < 63) {
            try {
                nie.F(q0eVar, "ALTER TABLE users ADD is_promo_eligible INTEGER DEFAULT(0)");
            } catch (Exception e9) {
                y.b("UsersTable", "Error adding is_promo_eligible to user table", e9);
            }
        }
        if (i < 66) {
            try {
                nie.F(q0eVar, "ALTER TABLE users ADD feature_audiences TEXT");
            } catch (Exception e10) {
                y.b("UsersTable", "Error adding feature_audiences to user table", e10);
            }
        }
        if (i <= 69 && i2 >= 70) {
            new k1t(ofyVar).a(q0eVar);
        }
        if (i < 76) {
            try {
                nie.F(q0eVar, "ALTER TABLE users ADD referral_code TEXT");
            } catch (Exception e11) {
                y.b("UsersTable", "Error adding referral_code to user table", e11);
            }
        }
        if (i < 93) {
            try {
                nie.F(q0eVar, "ALTER TABLE users ADD subscription_tier TEXT");
                nie.F(q0eVar, "ALTER TABLE users ADD feature_entitlements TEXT");
                nie.F(q0eVar, "ALTER TABLE users ADD server_feature_previews TEXT");
                nie.F(q0eVar, "ALTER TABLE users ADD can_purchase_new_subscription  INTEGER DEFAULT(0)");
                nie.F(q0eVar, "ALTER TABLE users ADD is_plus_to_peak_discount_eligible  INTEGER DEFAULT(0)");
            } catch (Exception e12) {
                y.b("UsersTable", "Error adding multi tier subscription fields to user table", e12);
            }
        }
        if (i < 105 && i2 >= 105) {
            try {
                nie.F(q0eVar, "ALTER TABLE users ADD rei_member_id INTEGER");
            } catch (Exception e13) {
                y.b("UsersTable", "Error adding rei_member_id to user table", e13);
            }
        }
        if (i >= 107 || i2 < 107) {
            return;
        }
        try {
            nie.F(q0eVar, "ALTER TABLE users ADD phone_number TEXT");
        } catch (Exception e14) {
            y.b("UsersTable", "Error adding phone_number to user table", e14);
        }
    }

    public static final void W(bqj bqjVar, ewx ewxVar, Object obj) {
        String string;
        if (obj == null || (string = obj.toString()) == null) {
            return;
        }
    }

    public static final String X() {
        return UUID.randomUUID().toString();
    }

    public static final void Y(qjj qjjVar, zd00 zd00Var) {
        pgj.N(qjjVar, true, zd00Var);
    }

    public static final t6l Z(Engine engine, rk5 rk5Var) {
        engine.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.F0(791967990);
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        wceVar.F0(2061001451);
        boolean zJ = wceVar.j(engine) | wceVar.j(context);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (zJ || objO0 == pk5Var) {
            objO0 = new puu(engine, context, (byte) 1);
            wceVar.R0(objO0);
        }
        Function0 function0 = (Function0) objO0;
        byte b = 0;
        wceVar.w(false);
        wceVar.F0(2061003505);
        boolean zH = wceVar.h(context) | wceVar.h(engine);
        Object objO1 = wceVar.o0();
        if (zH || objO1 == pk5Var) {
            objO1 = function0.invoke();
            wceVar.R0(objO1);
        }
        t6l t6lVar = (t6l) objO1;
        wceVar.w(false);
        wceVar.F0(1742010890);
        boolean zJ2 = wceVar.j(engine) | wceVar.j(t6lVar);
        Object objO2 = wceVar.o0();
        if (zJ2 || objO2 == pk5Var) {
            objO2 = new suu(engine, t6lVar, b);
            wceVar.R0(objO2);
        }
        wceVar.w(false);
        isg.f(t6lVar, (Function1) objO2, wceVar);
        wceVar.w(false);
        return t6lVar;
    }

    public static final void a(n5u n5uVar, boolean z, lf7 lf7Var, rk5 rk5Var, int i) {
        int i2;
        bpy bpyVar;
        pk5 pk5Var;
        float f;
        boolean z2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1144169568);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(n5uVar) : wceVar.j(n5uVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(lf7Var) ? 256 : 128;
        }
        int i3 = i2;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            j42 j42Var = new j42(y29.D, true, new b31((byte) 25));
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            idu iduVarA = hdu.a(j42Var, jy9.l, wceVar, 0);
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
            jy9 jy9Var = jy9.r;
            bpy bpyVar2 = new bpy(R.string.custom_routes_menu_back);
            bpy bpyVar3 = new bpy(R.string.custom_routes_menu_back);
            int i4 = i3 & 896;
            boolean z3 = i4 == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z3 || objO0 == pk5Var2) {
                bpyVar = bpyVar2;
                pk5Var = pk5Var2;
                f = 1.0f;
                z2 = true;
                pbs pbsVar = new pbs(0, lf7Var, lf7.class, "onSplitRouteBackClick", "onSplitRouteBackClick()V", 0, (byte) 25);
                wceVar.R0(pbsVar);
                objO0 = pbsVar;
            } else {
                bpyVar = bpyVar2;
                f = 1.0f;
                pk5Var = pk5Var2;
                z2 = true;
            }
            dfh dfhVar = (dfh) objO0;
            if (f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            boolean z4 = false;
            float f2 = f;
            jy9Var.y(bpyVar3, bpyVar, (Function0) dfhVar, new uvh(f > Float.MAX_VALUE ? Float.MAX_VALUE : f, z2), null, false, false, null, null, 0, 0, wceVar, 0, 4080);
            bpy bpyVar4 = new bpy(R.string.apply);
            if (f2 <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            if (f2 > Float.MAX_VALUE) {
                f2 = Float.MAX_VALUE;
            }
            uvh uvhVar = new uvh(f2, true);
            boolean z5 = i4 == 256;
            if ((i3 & 14) == 4 || ((i3 & 8) != 0 && wceVar.j(n5uVar))) {
                z4 = true;
            }
            boolean z6 = z5 | z4;
            Object objO1 = wceVar.o0();
            if (z6 || objO1 == pk5Var) {
                objO1 = new ngr(lf7Var, n5uVar, (byte) 17);
                wceVar.R0(objO1);
            }
            jy9Var.t(bpyVar4, null, (Function0) objO1, uvhVar, null, z, false, null, null, 0, 0, wceVar, ((i3 << 12) & 458752) | 48, 0, 4048);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wf((Object) n5uVar, z, (Object) lf7Var, i, (byte) 10);
        }
    }

    public static final void a0(uwl uwlVar, ad30 ad30Var, ad30 ad30Var2) {
        if (Intrinsics.f(uwlVar.a(), ad30Var)) {
            SnapshotStateList snapshotStateList = uwlVar.a;
            snapshotStateList.set(iz4.i(snapshotStateList), ad30Var2);
        }
    }

    public static final void b(boolean z, a1o a1oVar, mex mexVar, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1314304071);
        int i2 = i | (wceVar.i(z) ? 4 : 2) | (wceVar.h(a1oVar) ? 32 : 16) | (wceVar.h(mexVar) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            chg.y.C(new apy("Map Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(744567580, wceVar, new ml((byte) 7, (b4e) function1, (Object) a1oVar, (Object) mexVar, z)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj(z, (Object) a1oVar, (Object) mexVar, (Object) function1, i, (byte) 15);
        }
    }

    public static void b0(Runnable runnable) {
        if (S()) {
            runnable.run();
        } else {
            oo3.D("Unable to post to main thread", new Handler(Looper.getMainLooper()).post(runnable));
        }
    }

    public static final void c(String str, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1172189895);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            x05 x05VarA = v05.a(new j42(y29.A, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7l.b);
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
            vlf.u.J(new bpy(R.string.custom_routes_describe_ideal_route_label), null, null, null, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 1006);
            wceVar = wceVar;
            vlf.v.L(null, null, str, new bpy(R.string.custom_routes_describe_ideal_route_placeholder), new fih(0, 1, 1, 115), null, 0, tiy.Size200, false, function1, null, null, wceVar, ((i2 << 6) & 896) | 100663296, (i2 >> 3) & 14, 6859);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sgk(str, function1, i, (byte) 3);
        }
    }

    public static final void c0(android.view.View view, yul yulVar) {
        view.getClass();
        view.setTag(R.id.view_tree_navigation_event_dispatcher_owner, yulVar);
    }

    public static final void d(int i, rk5 rk5Var, o7l o7lVar, String str) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1687842756);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Object[] objArr = new Object[0];
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new e3z((byte) 14);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO0, wceVar, 48);
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ml6.n(szr.K(-1985454491, wceVar, new zgy((Object) str, (Object) uhlVar, (Object) context, (byte) 9)), wceVar, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oet(str, o7lVar, i);
        }
    }

    public static final qlo d0(fqo fqoVar) {
        int i = fqoVar == null ? -1 : lqo.a[fqoVar.ordinal()];
        if (i != -1) {
            if (i == 1) {
                return qlo.TemperatureOverlay;
            }
            if (i == 2) {
                return qlo.PrecipitationOverlay;
            }
            if (i == 3) {
                return qlo.SnowDepthOverlay;
            }
            if (i == 4) {
                return qlo.HeatmapOverlay;
            }
            if (i != 5) {
                k530.a();
                return null;
            }
        }
        return null;
    }

    public static final void e(Function0 function0, boolean z, y3e y3eVar, rk5 rk5Var, int i) {
        Function0 function1;
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-820067809);
        if ((i & 6) == 0) {
            function1 = function0;
            i2 = (wceVar2.j(function1) ? 4 : 2) | i;
        } else {
            function1 = function0;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(y3eVar) ? 256 : 128;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            zfx.b.getClass();
            j42 j42Var = new j42(y29.C, true, new b31((byte) 25));
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(j42Var, jy9.l, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE);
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
            jy9 jy9Var = jy9.r;
            bpy bpyVar = new bpy(R.string.tagalong_drawer_cta_tag_friend);
            kdu kduVar = kdu.a;
            jy9Var.y(bpyVar, null, function1, kduVar.a(1.0f, l7lVar, true), null, z, false, null, null, 0, 0, wceVar2, ((i2 << 6) & 896) | 48 | ((i2 << 12) & 458752), 4048);
            wceVar = wceVar2;
            if (y3eVar == null) {
                wceVar.F0(-1145734438);
            } else {
                wceVar.F0(-1699527161);
                y3eVar.invoke(kduVar, wceVar, Integer.valueOf(((i2 >> 3) & SyslogConstants.LOG_ALERT) | 6));
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wf((Object) function0, z, (Object) y3eVar, i, (byte) 15);
        }
    }

    public static final wb10 e0(cqo cqoVar) {
        String str = cqoVar.b;
        List<List> list = cqoVar.a;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        for (List list2 : list) {
            Float f = (Float) CollectionsKt.W(0, list2);
            if (f == null) {
                k530.f("Offset is required");
                return null;
            }
            float fFloatValue = f.floatValue();
            Float f2 = (Float) CollectionsKt.W(1, list2);
            if (f2 == null) {
                k530.f("Unit value is required");
                return null;
            }
            arrayList.add(new vb10(fFloatValue, f2.floatValue()));
        }
        return new wb10(str, arrayList);
    }

    public static final void f(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1424556551);
        if (wceVar.t0(i & 1, i != 0)) {
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.tagalong_drawer_title);
            riy riyVar = riy.Size200;
            mx8 mx8Var = zfx.a;
            vlfVar.y(bpyVar, null, null, n29.d, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 998);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xhw(i, (byte) 12);
        }
    }

    public static int f0(String str) {
        byte[] bytes;
        int length;
        int i;
        int i2;
        int i3;
        try {
            bytes = str.getBytes("UTF-8");
            while (true) {
                i3 = length & (-4);
                if (i >= i3) {
                    break;
                }
                int i4 = ((bytes[i] & 255) | ((bytes[i + 1] & 255) << 8) | ((bytes[i + 2] & 255) << 16) | (bytes[i + 3] << 24)) * (-862048943);
                int i5 = i2 ^ (((i4 >>> 17) | (i4 << 15)) * 461845907);
                i2 = (((i5 >>> 19) | (i5 << 13)) * 5) - 430675100;
                i += 4;
            }
        } catch (UnsupportedEncodingException unused) {
            bytes = str.getBytes();
        }
        length = bytes.length;
        int i6 = 0;
        i = 0;
        i2 = 0;
        int i7 = length & 3;
        if (i7 == 1) {
            int i8 = ((bytes[i3] & 255) | i6) * (-862048943);
            i2 ^= ((i8 >>> 17) | (i8 << 15)) * 461845907;
        } else {
            if (i7 != 2) {
                i6 = i7 == 3 ? (bytes[i3 + 2] & 255) << 16 : 0;
            }
            i6 |= (bytes[i3 + 1] & 255) << 8;
            int i9 = ((bytes[i3] & 255) | i6) * (-862048943);
            i2 ^= ((i9 >>> 17) | (i9 << 15)) * 461845907;
        }
        int i10 = i2 ^ length;
        int i11 = (i10 ^ (i10 >>> 16)) * (-2048144789);
        int i12 = (i11 ^ (i11 >>> 13)) * (-1028477387);
        return i12 ^ (i12 >>> 16);
    }

    public static final void g(n5u n5uVar, lf7 lf7Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        byte b;
        boolean z;
        boolean z2;
        byte b2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1975129001);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(n5uVar) : wceVar2.j(n5uVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(lf7Var) ? 32 : 16;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            ofj ofjVar = al6.h;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            idu iduVarA = hdu.a(ofjVar, jy9.l, wceVar2, 6);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE);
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
            zfx.b.getClass();
            float f = y29.C;
            j42 j42Var = new j42(f, true, new b31((byte) 25));
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar2, 0);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, uvhVar);
            wceVar2.J0();
            int i3 = i2;
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            if (n5uVar.a()) {
                wceVar2.F0(-2014668502);
                z = true;
                z2 = false;
                z7j.n(null, new j42(f, true, new b31((byte) 25)), wceVar2, 0, 1);
                wceVar2.w(false);
            } else {
                z = true;
                z2 = false;
                wceVar2.F0(-2014550299);
                wceVar2.w(false);
            }
            boolean z3 = z;
            vlf.u.y(n5uVar.getTitle(), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar2, 24576, 0, 1006);
            wceVar2.w(z3);
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.D;
            String strD0 = uq50.d0(wceVar2, R.string.close_button_content_description);
            String strD1 = uq50.d0(wceVar2, R.string.close_button_content_description);
            a8g a8gVar = a8g.SMALL;
            boolean z4 = (i3 & SyslogConstants.LOG_ALERT) == 32 ? z3 : z2;
            Object objO0 = wceVar2.o0();
            if (z4 || objO0 == qk5.a) {
                b2 = 16;
                pbs pbsVar = new pbs(0, lf7Var, lf7.class, "onSplitRouteCancelClick", "onSplitRouteCancelClick()V", 0, (byte) 26);
                wceVar2.R0(pbsVar);
                objO0 = pbsVar;
            } else {
                b2 = 16;
            }
            b = b2;
            vlfVar.r(bx8Var, strD0, strD1, null, false, a8gVar, null, null, (Function0) ((dfh) objO0), wceVar2, 196608, 216);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            b = 16;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(n5uVar, lf7Var, i, b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:69:0x0100 A[DONT_INVERT] */
    public static String[] g0(String str, boolean z) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        char[] charArray = str.toCharArray();
        int i = 0;
        boolean z2 = false;
        int i2 = 0;
        while (i < str.length()) {
            int iCodePointAt = Character.codePointAt(charArray, i);
            int iCharCount = Character.charCount(iCodePointAt);
            if (Character.isLetter(iCodePointAt)) {
                Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(iCodePointAt);
                if (unicodeBlockOf.equals(Character.UnicodeBlock.BOPOMOFO) || unicodeBlockOf.equals(Character.UnicodeBlock.BOPOMOFO_EXTENDED) || unicodeBlockOf.equals(Character.UnicodeBlock.CJK_COMPATIBILITY) || unicodeBlockOf.equals(Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS) || unicodeBlockOf.equals(Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS_SUPPLEMENT) || unicodeBlockOf.equals(Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS) || unicodeBlockOf.equals(Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A) || unicodeBlockOf.equals(Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B) || unicodeBlockOf.equals(Character.UnicodeBlock.ENCLOSED_CJK_LETTERS_AND_MONTHS) || unicodeBlockOf.equals(Character.UnicodeBlock.HANGUL_JAMO) || unicodeBlockOf.equals(Character.UnicodeBlock.HANGUL_SYLLABLES) || unicodeBlockOf.equals(Character.UnicodeBlock.HIRAGANA) || unicodeBlockOf.equals(Character.UnicodeBlock.KATAKANA) || unicodeBlockOf.equals(Character.UnicodeBlock.KATAKANA_PHONETIC_EXTENSIONS) || ((iCodePointAt >= 65382 && iCodePointAt <= 65437) || (iCodePointAt >= 65441 && iCodePointAt <= 65500))) {
                    if (z2) {
                        arrayList.add(new String(charArray, i2, i - i2));
                    }
                    arrayList.add(new String(charArray, i, iCharCount));
                } else {
                    if (!Character.isLetterOrDigit(iCodePointAt) || Character.getType(iCodePointAt) == 6 || Character.getType(iCodePointAt) == 8) {
                        if (true != z2) {
                            i2 = i;
                        }
                    } else if (z && Character.charCount(iCodePointAt) == 1 && Character.toChars(iCodePointAt)[0] == '\'') {
                        if (true != z2) {
                            i2 = i;
                        }
                    } else if (z2) {
                        arrayList.add(new String(charArray, i2, i - i2));
                    }
                    z2 = true;
                }
                z2 = false;
            } else {
                if (Character.isLetterOrDigit(iCodePointAt)) {
                    if (true != z2) {
                        i2 = i;
                    }
                } else if (true != z2) {
                    i2 = i;
                }
                z2 = true;
            }
            i += iCharCount;
        }
        if (z2) {
            arrayList.add(new String(charArray, i2, i - i2));
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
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
    public static final void h(int i, rk5 rk5Var, Function0 function0, Function1 function1) {
        pk5 pk5Var;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1337101205);
        int i2 = (i & 6) == 0 ? i | (wceVar.j(function0) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        int i3 = i2;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                objO0 = iz4.j(xon.a, uon.a, von.a, won.a);
                wceVar.R0(objO0);
            }
            List<yon> list = (List) objO0;
            l7l l7lVar = l7l.b;
            o7l o7lVarZ = o41.Z(l7lVar);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarZ);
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
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.l;
            zfx.b.getClass();
            float f = y29.C;
            pk5 pk5Var3 = pk5Var2;
            vlfVar.x(bx8Var, null, null, ut3.J0(l7lVar, f, 0.0f, 0.0f, 0.0f, 14), false, null, null, null, function0, wceVar, ((i3 << 24) & 234881024) | 432, 240);
            float f2 = y29.G;
            e78.d(wceVar, phw.g(l7lVar, f2));
            vlf vlfVar2 = vlf.u;
            vlfVar2.y(new bpy(R.string.observation_report_issue_report_an_issue), ut3.H0(l7lVar, f2, 0.0f, 2), null, l29.d, riy.Size400, null, null, 0, 0, Boolean.TRUE, wceVar, 805330944, 0, 484);
            vlfVar2.I(jwo.g(l7lVar, f, wceVar, R.string.observation_report_issue_what_to_report), ut3.H0(l7lVar, f2, 0.0f, 2), null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1020);
            e78.d(wceVar, phw.g(l7lVar, y29.I));
            o7l o7lVarH0 = ut3.H0(l7lVar, f2, 0.0f, 2);
            float f3 = y29.E;
            x05 x05VarA2 = v05.a(new j42(f3 + f3, true, new b31((byte) 25)), ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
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
            wceVar.F0(-1437800132);
            for (yon yonVar : list) {
                boolean zJ = ((i3 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(yonVar);
                Object objO1 = wceVar.o0();
                if (zJ) {
                    pk5Var = pk5Var3;
                } else {
                    pk5Var = pk5Var3;
                    if (objO1 == pk5Var) {
                    }
                    z(yonVar, (Function0) objO1, wceVar, 0);
                    pk5Var3 = pk5Var;
                }
                objO1 = new nam(function1, yonVar, (byte) 20);
                wceVar.R0(objO1);
                z(yonVar, (Function0) objO1, wceVar, 0);
                pk5Var3 = pk5Var;
            }
            jwo.r(wceVar, false, true, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hrn(function0, function1, i);
        }
    }

    public static final void i(o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1369837163);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            x05 x05VarA = v05.a(new j42(8.0f, true, new b31((byte) 25)), jy9.o, wceVar, 6);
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
            G(wceVar, 0);
            G(wceVar, 0);
            G(wceVar, 0);
            G(wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qk4(o7lVar, i, (byte) 12);
        }
    }

    public static final void j(fgj fgjVar, Function1 function1, rk5 rk5Var, int i) {
        m1r m1rVarA;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1734182880);
        int i2 = (wceVar.h(fgjVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        byte b = 18;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            mx8 mx8Var = zfx.a;
            long jD = ry8.d.d(wceVar);
            zfx.b.getClass();
            float f = y29.E;
            o7l o7lVarI = hzg.i(yg8.n(o7lVarE, jD, pwt.b(f)), pwt.b(f));
            String strD0 = uq50.d0(wceVar, R.string.observation_logbook_entry_click_action);
            put putVar = new put(0);
            boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new fsf(function1, b);
                wceVar.R0(objO0);
            }
            o7l o7lVarI0 = ut3.I0(androidx.compose.foundation.b.c(o7lVarI, false, strD0, putVar, (Function0) objO0, 9), f, f, f, y29.G);
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI0);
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
            i1r i1rVar = fgjVar.a;
            if (i1rVar != null) {
                i1r.Companion.getClass();
                m1rVarA = h1r.a(i1rVar);
            } else {
                m1rVarA = null;
            }
            k(m1rVarA, wceVar, 0);
            if (fgjVar.b.isEmpty()) {
                wceVar.F0(695693208);
                wceVar.w(false);
            } else {
                wceVar.F0(695452958);
                l(fgjVar.b, fgjVar.e, fgjVar.d, function1, wceVar, (i2 << 6) & 7168);
                wceVar.w(false);
            }
            bpn bpnVar = fgjVar.c;
            if (bpnVar == null) {
                wceVar.F0(695723339);
                wceVar.w(false);
            } else {
                wceVar.F0(695723340);
                m(bpnVar, wceVar, 0);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new voh(fgjVar, function1, i, (byte) 14);
        }
    }

    public static final void k(m1r m1rVar, rk5 rk5Var, int i) {
        m1r m1rVar2;
        byte b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2067081934);
        int i2 = i | (wceVar.h(m1rVar) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            String strD0 = uq50.d0(wceVar, R.string.observation_logbook_entry_content_description);
            ja3 ja3Var = jy9.m;
            ofj ofjVar = al6.h;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            boolean zH = wceVar.h(strD0);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new zac(strD0, (byte) 25);
                wceVar.R0(objO0);
            }
            o7l o7lVarB = yhv.b(o7lVarE, (Function1) objO0);
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarB);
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
            h42 h42Var = al6.b;
            idu iduVarA2 = hdu.a(h42Var, ja3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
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
            ofj ofjVar2 = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            gx8 gx8Var = gx8.j;
            String strD1 = uq50.d0(wceVar, R.string.observation_logbook_button_explore);
            l29 l29Var = l29.d;
            ofjVar2.o(gx8Var, strD1, null, null, l29Var, wceVar, 0, 12);
            zfx.b.getClass();
            float f = y29.D;
            e78.d(wceVar, phw.r(l7lVar, f));
            vlf.u.y(new bpy(R.string.observation_logbook_button_explore), null, null, l29Var, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 998);
            wceVar = wceVar;
            wceVar.w(true);
            idu iduVarA3 = hdu.a(h42Var, ja3Var, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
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
            if (m1rVar == null) {
                wceVar.F0(860981012);
                b = 0;
                wceVar.w(false);
                m1rVar2 = m1rVar;
            } else {
                b = 0;
                wceVar.F0(27773581);
                m1rVar2 = m1rVar;
                m1rVar2.e(k1r.Small, wceVar, ((i2 << 3) & SyslogConstants.LOG_ALERT) | 6);
                wceVar.w(false);
                Unit unit = Unit.a;
            }
            e78.d(wceVar, phw.r(l7lVar, f));
            ofjVar2.o(bx8.k, null, null, null, l29Var, wceVar, 48, 12);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            m1rVar2 = m1rVar;
            b = 0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cgj(m1rVar2, i, b);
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
    public static final void l(List list, boolean z, boolean z2, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        Function1 function2;
        pk5 pk5Var;
        boolean z3;
        Function1 function3 = function1;
        ka3 ka3Var = jy9.c;
        list.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-506722819);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(list) : wceVar.j(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.i(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function3) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            float f = (((Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a)).screenWidthDp - 104.0f) / 4.0f;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.l, wceVar, 0);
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
            wceVar.F0(1391239357);
            Iterator it = list.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                pk5Var = qk5.a;
                if (!zHasNext) {
                    break;
                }
                agj agjVar = (agj) it.next();
                String strD0 = uq50.d0(wceVar, R.string.observation_open_result_click_action);
                boolean zJ = ((i2 & 7168) == 2048) | wceVar.j(agjVar);
                Object objO0 = wceVar.o0();
                if (zJ || objO0 == pk5Var) {
                    objO0 = new xfi((Object) function3, (Object) agjVar, (byte) 7);
                    wceVar.R0(objO0);
                }
                o7l o7lVarC = androidx.compose.foundation.b.c(l7lVar, false, strD0, null, (Function0) objO0, 13);
                zfx.b.getClass();
                float f2 = y29.l;
                o7l o7lVarN = phw.n(yg8.n(hzg.i(o7lVarC, pwt.b(f2)), wy8.d.d(wceVar), pwt.b(f2)), f);
                mok mokVarC = rj3.c(ka3Var, false);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarN);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                j61.n(agjVar, z2, f2, wceVar, (i2 >> 3) & SyslogConstants.LOG_ALERT);
                wceVar.w(true);
                function3 = function1;
            }
            wceVar.w(false);
            if (z) {
                wceVar.F0(179701041);
                zfx.b.getClass();
                o7l o7lVarN2 = phw.n(yg8.n(hzg.i(l7lVar, pwt.b(y29.l)), wy8.d.d(wceVar), bb20.k), f);
                String strD1 = uq50.d0(wceVar, R.string.observation_open_camera_click_action);
                boolean z4 = (i2 & 7168) == 2048;
                Object objO1 = wceVar.o0();
                if (z4 || objO1 == pk5Var) {
                    function2 = function1;
                    objO1 = new fsf(function2, (byte) 19);
                    wceVar.R0(objO1);
                } else {
                    function2 = function1;
                }
                o7l o7lVarC2 = androidx.compose.foundation.b.c(o7lVarN2, false, strD1, null, (Function0) objO1, 13);
                mok mokVarC2 = rj3.c(ka3Var, false);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarC2);
                jk5.j0.getClass();
                vuh vuhVar3 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar3);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC2, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF3, ik5.d);
                ofj ofjVar = ofj.p;
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                ofjVar.o(gx8.l, uq50.d0(wceVar, R.string.observation_plus_button_content_description), fk3.a.a(l7lVar, jy9.g), m8g.Medium, l29.d, wceVar, 3072, 0);
                z3 = true;
                wceVar.w(true);
                wceVar.w(false);
            } else {
                function2 = function1;
                z3 = true;
                wceVar.F0(180615913);
                wceVar.w(false);
            }
            wceVar.w(z3);
        } else {
            function2 = function3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dgj(list, z, z2, function2, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x01a0  */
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
    public static final void m(bpn bpnVar, rk5 rk5Var, int i) {
        byte b;
        pk5 pk5Var;
        String str;
        boolean z;
        Object obj;
        vlf vlfVar = vlf.u;
        bpnVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1928747721);
        int i2 = i | (wceVar.h(bpnVar) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            float f = y29.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarI = phw.i(l7lVar, 0.0f, f, 1);
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            Object obj2 = objO0;
            if (objO0 == pk5Var2) {
                r3j r3jVar = new r3j((byte) 5);
                wceVar.R0(r3jVar);
                obj2 = r3jVar;
            }
            o7l o7lVarC = yhv.c(o7lVarI, true, (Function1) obj2);
            idu iduVarA = hdu.a(al6.b, jy9.n, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            String strD0 = uq50.d0(wceVar, R.string.and_word);
            Integer num = bpnVar.a;
            if (num == null) {
                wceVar.F0(233560406);
                wceVar.w(false);
                str = strD0;
                z = false;
                pk5Var = pk5Var2;
            } else {
                wceVar.F0(233560407);
                pk5Var = pk5Var2;
                str = strD0;
                z = false;
                vlfVar.J(dpy.f(String.valueOf(num.intValue())), ut3.J0(l7lVar, 0.0f, 0.0f, y29.A, 0.0f, 11), null, l29.d, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 996);
                vlfVar.I(dpy.f(uq50.V(R.plurals.observation_sighting, num != null ? num.intValue() : 0, new Object[]{Integer.valueOf(num != null ? num.intValue() : 0)}, wceVar)), null, null, o29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                wceVar.w(false);
            }
            Integer num2 = bpnVar.b;
            if (num2 == null) {
                wceVar.F0(234375706);
                wceVar.w(z);
            } else {
                wceVar.F0(234375707);
                int iIntValue = num2.intValue();
                o7l o7lVarN = yg8.n(ut3.J0(ut3.H0(l7lVar, y29.E, 0.0f, 2), 0.0f, 6.0f, 0.0f, 0.0f, 13).d((o7l) hk9.Vertical.getModifier().invoke(new fp9(1.0f))), hz8.d.d(wceVar), bb20.k);
                String str2 = str;
                boolean zH = wceVar.h(str2);
                Object objO1 = wceVar.o0();
                if (zH) {
                    zac zacVar = new zac(str2, (byte) 24);
                    wceVar.R0(zacVar);
                    obj = zacVar;
                } else {
                    obj = objO1;
                    if (objO1 == pk5Var) {
                        zac zacVar2 = new zac(str2, (byte) 24);
                        wceVar.R0(zacVar2);
                        obj = zacVar2;
                    }
                }
                rj3.a(e78.w(yhv.c(o7lVarN, z, (Function1) obj)), wceVar, z ? 1 : 0);
                vlfVar.J(dpy.f(String.valueOf(iIntValue)), ut3.J0(l7lVar, 0.0f, 0.0f, y29.A, 0.0f, 11), null, l29.d, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 996);
                vlfVar.I(dpy.f(uq50.V(R.plurals.observation_species, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, wceVar)), null, null, o29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                wceVar.w(z);
            }
            wceVar.w(true);
            b = z;
        } else {
            b = 0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bgj(bpnVar, i, b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:53:0x0109  */
    public static final void n(int i, rk5 rk5Var, Function1 function1, boolean z) {
        pk5 pk5Var;
        boolean z2;
        Object objO0;
        Function1 function2 = function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(429205984);
        int i2 = i | (wceVar.i(z) ? 4 : 2) | (wceVar.j(function2) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            apy apyVar = new apy("Disconnect Mapbox from Network");
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z3 = i3 == 32;
            Object objO1 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z3 || objO1 == pk5Var2) {
                objO1 = new k5a(function2, (byte) 19);
                wceVar.R0(objO1);
            }
            syi.p(apyVar, z, (Function1) objO1, null, wceVar, (i2 << 3) & SyslogConstants.LOG_ALERT, 8);
            jy9 jy9Var = jy9.r;
            apy apyVar2 = new apy("Clear Tile Cache");
            boolean z4 = i3 == 32;
            Object objO2 = wceVar.o0();
            if (z4 || objO2 == pk5Var2) {
                objO2 = new fsf(function2, (byte) 29);
                wceVar.R0(objO2);
            }
            jy9Var.y(apyVar2, null, (Function0) objO2, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
            apy apyVar3 = new apy("Clear Offline Store");
            boolean z5 = i3 == 32;
            Object objO3 = wceVar.o0();
            if (z5) {
                pk5Var = pk5Var2;
            } else {
                pk5Var = pk5Var2;
                if (objO3 == pk5Var) {
                }
                pk5 pk5Var3 = pk5Var;
                jy9Var.y(apyVar3, null, (Function0) objO3, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
                apy apyVar4 = new apy("Print Offline Stats");
                z2 = i3 == 32;
                objO0 = wceVar.o0();
                if (z2 || objO0 == pk5Var3) {
                    objO0 = new fsf(function1, (byte) 24);
                    wceVar.R0(objO0);
                }
                function2 = function1;
                jy9Var.y(apyVar4, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
                p2j.A(new apy("Mapbox Debug Mode Enabled"), uvj.IsMapboxDebugModeEnabled, null, wceVar, 48);
            }
            objO3 = new fsf(function1, (byte) 23);
            wceVar.R0(objO3);
            pk5 pk5Var4 = pk5Var;
            jy9Var.y(apyVar3, null, (Function0) objO3, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
            apy apyVar5 = new apy("Print Offline Stats");
            if (i3 == 32) {
            }
            objO0 = wceVar.o0();
            if (z2) {
                objO0 = new fsf(function1, (byte) 24);
                wceVar.R0(objO0);
            } else {
                objO0 = new fsf(function1, (byte) 24);
                wceVar.R0(objO0);
            }
            function2 = function1;
            jy9Var.y(apyVar5, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
            p2j.A(new apy("Mapbox Debug Mode Enabled"), uvj.IsMapboxDebugModeEnabled, null, wceVar, 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mdk(i, function2, z);
        }
    }

    public static final void o(boolean z, rk5 rk5Var, int i) {
        f6s f6sVarE;
        e54 e54Var;
        Window window;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(722605648);
        byte b = 4;
        int i2 = (wceVar.i(z) ? 4 : 2) | i;
        boolean z2 = false;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Activity activity = (Activity) wceVar.n(s3j.a);
            if (activity == null || (window = activity.getWindow()) == null) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    e54Var = new e54(b, i, z);
                }
            } else {
                android.view.View view = (android.view.View) wceVar.n(AndroidCompositionLocals_androidKt.f);
                if (z) {
                    wceVar.F0(768958447);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1360668250);
                    boolean z3 = !szr.D(wceVar);
                    wceVar.w(false);
                    z2 = z3;
                }
                Boolean boolValueOf = Boolean.valueOf(z2);
                boolean zJ = wceVar.j(window) | wceVar.j(view) | wceVar.i(z2);
                Object objO0 = wceVar.o0();
                if (zJ || objO0 == qk5.a) {
                    objO0 = new v3k(window, view, z2, (Continuation) null);
                    wceVar.R0(objO0);
                }
                isg.l(window, view, boolValueOf, (Function2) objO0, wceVar);
            }
            f6sVarE.d = e54Var;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            e54Var = new e54((byte) 5, i, z);
            f6sVarE.d = e54Var;
        }
    }

    public static final void p(final Integer num, final boolean z, final cpy cpyVar, final boolean z2, final boolean z3, final o7l o7lVar, final Function0 function0, final Function0 function1, final int i, rk5 rk5Var, final int i2) {
        boolean z4;
        boolean z5;
        o7l o7lVarT;
        String strC;
        ofj ofjVar = ofj.p;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1696484034);
        int i3 = i2 | (wceVar.h(num) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.h(cpyVar) ? 256 : 128) | (wceVar.i(z2) ? 2048 : 1024) | (wceVar.i(z3) ? 16384 : 8192) | (wceVar.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function0) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(function1) ? 8388608 : 4194304) | (wceVar.f(i) ? 67108864 : 33554432);
        if (wceVar.t0(i3 & 1, (38347923 & i3) != 38347922)) {
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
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
            o7l o7lVarT2 = l7l.b;
            if (z) {
                wceVar.F0(1449095046);
                if (num == null) {
                    wceVar.F0(1972273467);
                    z4 = false;
                    wceVar.w(false);
                    z5 = true;
                } else {
                    wceVar.F0(1972273468);
                    int iIntValue = num.intValue();
                    o7l o7lVarF0 = ut3.F0(o7lVarT2, y29.D);
                    boolean z6 = ((i3 & 7168) == 2048) | ((3670016 & i3) == 1048576);
                    Object objO0 = wceVar.o0();
                    if (z6 || objO0 == qk5.a) {
                        objO0 = new qu5(z2, function0, (byte) 5);
                        wceVar.R0(objO0);
                    }
                    o7l o7lVarK = a930.k(androidx.compose.foundation.b.c(o7lVarF0, false, null, null, (Function0) objO0, 15), z2 ? 0.5f : 1.0f);
                    if (i >= 0) {
                        o7lVarT = e78.T(o7lVarT2, "trail_details_review_add_" + i);
                    } else {
                        o7lVarT = o7lVarT2;
                    }
                    o7l o7lVarD = o7lVarK.d(o7lVarT);
                    l8g l8gVar = new l8g(iIntValue);
                    if (cpyVar == null) {
                        wceVar.F0(1561548183);
                        z4 = false;
                        wceVar.w(false);
                        strC = null;
                    } else {
                        z4 = false;
                        wceVar.F0(50372522);
                        strC = cpyVar.c(wceVar, (i3 >> 6) & 14);
                        wceVar.w(false);
                    }
                    String str = strC;
                    z5 = true;
                    ofjVar.g(l8gVar, str, o7lVarD, null, null, wceVar, 0, 24);
                    wceVar.w(z4);
                }
                wceVar.w(z4);
            } else {
                z4 = false;
                z5 = true;
                wceVar.F0(1972967620);
                wceVar.w(false);
            }
            if (z3) {
                wceVar.F0(1973050545);
                o7l o7lVarC = androidx.compose.foundation.b.c(ut3.F0(o7lVarT2, y29.D), false, null, null, function1, 15);
                if (i >= 0) {
                    o7lVarT2 = e78.T(o7lVarT2, "trail_details_review_overflow_" + i);
                }
                ofjVar.g(new l8g(R.drawable.ic_denali_overflow), uq50.d0(wceVar, R.string.overflow_menu_button_content_description), o7lVarC.d(o7lVarT2), null, null, wceVar, 0, 24);
                wceVar.w(z4);
            } else {
                wceVar.F0(1973509252);
                wceVar.w(z4);
            }
            wceVar.w(z5);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(num, z, cpyVar, z2, z3, o7lVar, function0, function1, i, i2) { // from class: vjt
                public final /* synthetic */ Integer b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ cpy d;
                public final /* synthetic */ boolean e;
                public final /* synthetic */ boolean f;
                public final /* synthetic */ o7l g;
                public final /* synthetic */ Function0 h;
                public final /* synthetic */ Function0 i;
                public final /* synthetic */ int j;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    egj.p(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void q(thm thmVar, ks ksVar, iim iimVar, yom yomVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(844492393);
        int i2 = i | (wceVar2.h(thmVar) ? 4 : 2) | (wceVar2.h(ksVar) ? 32 : 16) | (wceVar2.h(iimVar) ? 256 : 128) | (wceVar2.h(yomVar) ? 2048 : 1024) | 24576;
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            int i3 = i2 & 14;
            boolean z = ((i2 & 896) == 256) | (i3 == 4);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new rhm(thmVar, iimVar, null, (byte) 3);
                wceVar2.R0(objO0);
            }
            isg.m(thmVar, iimVar, (Function2) objO0, wceVar2);
            boolean z2 = thmVar.c() == null && ksVar.g() != f7w.Collapsed;
            boolean z3 = i3 == 4;
            Object objO1 = wceVar2.o0();
            byte b = 17;
            if (z3 || objO1 == pk5Var) {
                objO1 = new tck(thmVar, b);
                wceVar2.R0(objO1);
            }
            yg8.b(0, 0, wceVar2, (Function0) objO1, z2);
            SnapshotStateList snapshotStateList = thmVar.b.a;
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = new i1m(b);
                wceVar2.R0(objO2);
            }
            byte b2 = 12;
            oq9 oq9Var = new oq9(new sra((Function1) objO2), b2);
            boolean z4 = (i3 == 4) | ((i2 & 7168) == 2048);
            Object objO3 = wceVar2.o0();
            if (z4 || objO3 == pk5Var) {
                objO3 = new nam(thmVar, yomVar, b2);
                wceVar2.R0(objO3);
            }
            wceVar = wceVar2;
            wgj.e(snapshotStateList, o7lVarD, null, (Function0) objO3, null, null, null, null, null, null, oq9Var, wceVar, 0, 0, 4084);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bli(thmVar, ksVar, iimVar, yomVar, o7lVar2, i, (byte) 6);
        }
    }

    public static final void r(Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(171153475);
        int i2 = (wceVar.j(function1) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            p2j.A(new apy("Draw Explore server bounding boxes on maps"), kdk.MapServerBoundingBoxEnabled, null, wceVar, 48);
            p2j.A(new apy("Show zoom level on maps"), kdk.MapZoomLevelEnabled, null, wceVar, 48);
            jy9 jy9Var = jy9.r;
            apy apyVar = new apy("Show Map Migration Dialog on Explore");
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new fsf(function1, (byte) 28);
                wceVar.R0(objO0);
            }
            jy9Var.y(apyVar, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new de(function1, i, (byte) 17);
        }
    }

    public static final void s(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-961810155);
        int i2 = i | 6 | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7lVar2 = l7l.b;
            o7l o7lVarO = o41.O(phw.d(o7lVar2, 1.0f));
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
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVar2);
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
            r9j.l(null, wceVar, 0);
            tsi.l(null, wceVar, 0);
            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
            waj.n(null, wceVar, 0);
            wceVar.w(true);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new vpo((byte) 21);
                wceVar.R0(objO0);
            }
            nie.j(function0, (Function0) objO0, null, null, false, wceVar, ((i2 >> 3) & 14) | 48, 28);
            gfj.o(0, 0, wceVar, fk3.a.a(o7lVar2, jy9.j));
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(o7lVar2, function0, i, (byte) 17);
        }
    }

    public static final void t(Function0 function0, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1221678835);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ss4.i.e(new bpy(R.string.permit_reminder_set_badge), null, new bpy(R.string.permit_reminder_set_dialog_body), c5q.d, szr.K(-1337916939, wceVar, new fgp(function0, (byte) 5)), null, null, function0, null, null, wceVar, ((i2 << 21) & 29360128) | 27648, 0, 866);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ug4(function0, i, (byte) 11);
        }
    }

    public static final void u(aso asoVar, List list, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        boolean z;
        vlf vlfVar = vlf.u;
        list.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1346316649);
        int i3 = (i & 6) == 0 ? (wceVar.h(asoVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? wceVar.h(list) : wceVar.j(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            zyu zyuVarL = szr.L(wceVar);
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(ut3.E0(phw.d(szr.V(l7lVar, zyuVarL, 14), 1.0f), asoVar), 24.0f, 0.0f, 2);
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
            float f = 24.0f;
            vlfVar.y(new bpy(R.string.plus_ed_menu_title), ut3.J0(l7lVar, 0.0f, 24.0f, 0.0f, 8.0f, 5), null, null, riy.Size500, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            wceVar = wceVar;
            e78.d(wceVar, phw.g(l7lVar, 40.0f));
            wceVar.F0(647270692);
            int i4 = 0;
            for (Object obj : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    iz4.p();
                    throw null;
                }
                rzk rzkVar = (rzk) obj;
                if (rzkVar != null) {
                    if (rzkVar instanceof qzk) {
                        wceVar.F0(-413296715);
                        if (i4 > 0) {
                            jwo.q(wceVar, -413268226, l7lVar, f, wceVar);
                            wceVar.w(false);
                        } else {
                            wceVar.F0(-413182697);
                            wceVar.w(false);
                        }
                        wce wceVar2 = wceVar;
                        i2 = i5;
                        vlfVar.y(new bpy(((qzk) rzkVar).a.getTitleRes()), null, null, null, riy.Size200, null, null, 0, 0, null, wceVar2, 24576, 0, 1006);
                        wceVar = wceVar2;
                        wceVar.w(false);
                    } else {
                        i2 = i5;
                        if (rzkVar instanceof pzk) {
                            wceVar.F0(-412897435);
                            pzk pzkVar = (pzk) rzkVar;
                            boolean zJ = wceVar.j(rzkVar) | ((i3 & 896) == 256);
                            Object objO0 = wceVar.o0();
                            if (zJ || objO0 == qk5.a) {
                                objO0 = new o0o(function1, rzkVar, (byte) 22);
                                wceVar.R0(objO0);
                            }
                            zfj.n(pzkVar, (Function0) objO0, wceVar, 0);
                            if (i4 >= list.size() - 1 || !(list.get(i2) instanceof pzk)) {
                                z = false;
                                wceVar.F0(-412467465);
                                wceVar.w(false);
                            } else {
                                wceVar.F0(-412544345);
                                jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
                                z = false;
                                wceVar.w(false);
                            }
                            wceVar.w(z);
                        }
                    }
                    i4 = i2;
                    f = 24.0f;
                }
                throw yjx.p(wceVar, 1233592285, false);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((byte) 16, i, (Object) asoVar, (Object) list, function1);
        }
    }

    public static final void v(List list, Function0 function0, Function1 function1, Function0 function2, rk5 rk5Var, int i) {
        wce wceVar;
        list.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1075342300);
        byte b = 4;
        int i2 = (wceVar2.h(list) ? 4 : 2) | i;
        byte b2 = 16;
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function2) ? 2048 : 1024;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            Unit unit = Unit.a;
            boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new mc5(function0, null, b2);
                wceVar2.R0(objO0);
            }
            isg.k(wceVar2, unit, (Function2) objO0);
            wceVar = wceVar2;
            rtu.a(null, null, szr.K(-1458533449, wceVar2, new fgp(function2, (byte) 10)), null, null, null, 0, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, szr.K(-1716966690, wceVar2, new xun(list, function1, b)), wceVar, 384, 131067);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yz1(list, function0, function1, function2, i);
        }
    }

    public static final void w(boolean z, Function2 function2, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1818896922);
        int i2 = (wceVar.i(z) ? 4 : 2) | i | (wceVar.j(function2) ? 32 : 16);
        if ((i2 & 19) == 18 && wceVar.W()) {
            wceVar.w0();
        } else {
            zfj.p(z, function2, wceVar, i2 & 126);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new b5g(z, function2, i);
        }
    }

    public static final void x(final long j, final ArrayList arrayList, final int i, final int i2, rk5 rk5Var, final int i3) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-699509489);
        int i4 = i3 | (wceVar.g(j) ? 4 : 2) | (wceVar.h(arrayList) ? 32 : 16) | (wceVar.f(i) ? 256 : 128) | (wceVar.f(i2) ? 2048 : 1024);
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            Object[] objArr = new Object[0];
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new ryp((byte) 19);
                wceVar.R0(objO0);
            }
            HashSet hashSet = (HashSet) al6.K0(objArr, null, "Keys.PreloadedGuideIds", (Function0) objO0, wceVar, 3072, 2);
            Long lValueOf = Long.valueOf(j);
            boolean zJ = ((i4 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(hashSet) | ((i4 & 896) == 256) | ((i4 & 7168) == 2048) | wceVar.j(context);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                b1r b1rVar = new b1r(arrayList, hashSet, i, i2, context, null);
                wceVar.R0(b1rVar);
                objO1 = b1rVar;
            }
            isg.k(wceVar, lValueOf, (Function2) objO1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(j, arrayList, i, i2, i3) { // from class: a1r
                public final /* synthetic */ long b;
                public final /* synthetic */ ArrayList c;
                public final /* synthetic */ int d;
                public final /* synthetic */ int e;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    egj.x(this.b, this.c, this.d, this.e, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void y(ntw ntwVar, String str, mxr mxrVar, rk5 rk5Var, int i) {
        ntwVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1491422872);
        b1 b1Var = wceVar.a;
        boolean z = b1Var instanceof toj;
        toj tojVar = z ? (toj) b1Var : null;
        if (tojVar == null) {
            k530.f("Illegal use of RasterLayer inside unsupported composable function");
            return;
        }
        MapView mapView = tojVar.f;
        Object objD = d6e.d(773894976, -492369756, wceVar);
        pk5 pk5Var = qk5.a;
        if (objD == pk5Var) {
            mm5 mm5Var = new mm5(isg.y(h.b, wceVar));
            wceVar.R0(mm5Var);
            objD = mm5Var;
        }
        wceVar.w(false);
        to6 to6Var = ((mm5) objD).b;
        wceVar.w(false);
        wceVar.G0(-492369756);
        Object objO0 = wceVar.o0();
        if (objO0 == pk5Var) {
            objO0 = new nth(mapView.getMapboxMapDeprecated(), "raster", str, ntwVar, to6Var);
            wceVar.R0(objO0);
        }
        wceVar.w(false);
        nth nthVar = (nth) objO0;
        wceVar.G0(1157296644);
        boolean zH = wceVar.h(nthVar);
        Object objO1 = wceVar.o0();
        byte b = 3;
        if (zH || objO1 == pk5Var) {
            objO1 = new hm4(nthVar, b);
            wceVar.R0(objO1);
        }
        wceVar.w(false);
        Function0 function0 = (Function0) objO1;
        wceVar.G0(-548224868);
        if (!z) {
            al6.s0();
            throw null;
        }
        wceVar.B0();
        if (wceVar.S) {
            wceVar.o(function0);
        } else {
            wceVar.U0();
        }
        h7z.h(wceVar, ntwVar, new hyc(ntwVar, (byte) 2));
        h7z.h(wceVar, str, new jm4(str, b));
        wceVar.G0(268835743);
        wceVar.A0(-1065224945, mxrVar);
        mxrVar.a(nthVar, wceVar, ((i >> 3) & SyslogConstants.LOG_ALERT) | 6);
        uhl uhlVar = mxrVar.a;
        wceVar.w(false);
        wceVar.w(false);
        wceVar.w(true);
        wceVar.w(false);
        ntwVar.a(wceVar, 8);
        wceVar.A0(-1117638042, (vsh) ((nqw) uhlVar).getValue());
        ((vsh) ((nqw) uhlVar).getValue()).f(mapView.getMapboxMapDeprecated(), str, wceVar, 8 | (i & SyslogConstants.LOG_ALERT));
        wceVar.w(false);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new lj9(ntwVar, str, mxrVar, i, (byte) 5);
    }

    public static final void z(yon yonVar, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1991762214);
        int i2 = (wceVar.h(yonVar) ? 4 : 2) | i | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new k6k(function0, (byte) 15);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = androidx.compose.foundation.b.c(o7lVarE, false, null, null, (Function0) objO0, 15);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.I(new bpy(yonVar.a()), new uvh(1.0f, true), null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1020);
            ofj ofjVar = ofj.p;
            mx8 mx8Var = mx8.a;
            ofjVar.o(bx8.k, null, null, null, null, wceVar, 48, 28);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(yonVar, function0, i, (byte) 20);
        }
    }
}

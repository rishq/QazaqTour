package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.format.DateUtils;
import android.text.style.TtsSpan;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.feature.sunset.UpgradeRequiredActivity;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.MapView;
import com.userleap.SurveyState;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class bti implements liw {
    public static final /* synthetic */ int a = 0;

    public static final void A(String str, String str2, boolean z, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1315322568);
        int i2 = i | (wceVar2.h(str) ? 4 : 2) | (wceVar2.h(str2) ? 32 : 16) | (wceVar2.i(z) ? 256 : 128) | 3072;
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            owt owtVar = v6z.a;
            l7l l7lVar = l7l.b;
            o7l o7lVarO = phw.o(l7lVar, 326.0f, 245.0f);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar2, mokVarC, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            pcg pcgVar = new pcg((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = str2;
            p45.c(pcgVar.a(), null, o7lVarD, null, ofj.g, wceVar2, 1573296, 4024);
            b0f.e(phw.d(l7lVar, 1.0f), 0.0f, null, false, wceVar2, 6, 14);
            wceVar = wceVar2;
            o7l o7lVarA = fk3.a.a(l7lVar, jy9.i);
            zfx.b.getClass();
            float f = y29.G;
            x(((i2 >> 3) & SyslogConstants.LOG_ALERT) | (i2 & 14), wceVar, ut3.J0(o7lVarA, f, 0.0f, f, f, 2), str, z);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new blp(str, str2, z, o7lVar2, i, (byte) 0);
        }
    }

    public static final void B(String str, tfg tfgVar, Function2 function2, Function0 function0, boolean z, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        Function0 function1;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1433257757);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(tfgVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function1 = function0;
            i2 |= wceVar2.j(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.i(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar2.t0(i2 & 1, (74899 & i2) != 74898)) {
            e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            if (e1iVarA.j.b()) {
                function1.invoke();
            }
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVar, 0.0f, y29.I, 1);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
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
            vlf vlfVar = vlf.u;
            float f = y29.G;
            l7l l7lVar = l7l.b;
            vlfVar.y(new apy(str), ut3.H0(l7lVar, f, 0.0f, 2), null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar2, 24576, 0, 996);
            o7l o7lVarJ0 = ut3.J0(e78.T(l7lVar, "TopSightsSection.Carousel"), 0.0f, 24.0f, 0.0f, 0.0f, 13);
            hpw hpwVarW = oy2.W(e1iVarA, wceVar2, 0);
            cso csoVarM = ut3.M(2, f, 0.0f);
            j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
            boolean z2 = ((i2 & 896) == 256) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 57344) == 16384);
            Object objO0 = wceVar2.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new e43((Object) tfgVar, (Object) function2, z, (byte) 5);
                wceVar2.R0(objO0);
            }
            p45.f(o7lVarJ0, e1iVarA, csoVarM, j42Var, null, hpwVarW, false, null, (Function1) objO0, wceVar2, 6, 424);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq((Object) str, (Object) tfgVar, (Object) function2, (Object) function0, z, o7lVar, i, (byte) 14);
        }
    }

    public static final void C(yp8 yp8Var, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(447237967);
        byte b = 4;
        int i2 = i | (wceVar.h(yp8Var) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            zfx.b.getClass();
            float f = y29.G;
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.p, wceVar, 48);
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
            e250.c(sh5.c(wceVar, o7lVarF, ik5.d, 1.0f, true), null, false, szr.K(3065091, wceVar, new iy6(f, yp8Var, gh5Var, b)), wceVar, 3072, 6);
            ofj.v.k(yp8Var, null, yp8Var.m(), null, gzo.a, 0.0f, 0.0f, wceVar, (i2 & 14) | 24576, 106);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(yp8Var, o7lVar, gh5Var, i, (byte) 18);
        }
    }

    public static final void D(final qk00 qk00Var, final float f, Function1 function1, rk5 rk5Var, final int i) {
        int i2;
        qk00 qk00Var2;
        float f2;
        f6s f6sVarE;
        Function2 function2;
        final Function1 function3 = function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1683846238);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(fk3.a) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(qk00Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.e(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function3) ? 2048 : 1024;
        }
        int i3 = i2;
        byte b = 1;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new h0x(qk00Var, (byte) 21);
                wceVar.R0(objO0);
            }
            yp8 yp8VarB = k0p.b(0, 0, 3, wceVar, (Function0) objO0);
            tfg tfgVar = qk00Var.c;
            boolean z2 = qk00Var.e;
            yj00 yj00Var = (yj00) CollectionsKt.W(yp8VarB.d.c(), tfgVar);
            if (yj00Var == null) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b2 = 0;
                function2 = new Function2() { // from class: gk00
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b3 = b2;
                        rk5 rk5Var2 = (rk5) obj;
                        ((Integer) obj2).getClass();
                        switch (b3) {
                            case 0:
                                bti.D(qk00Var, f, function3, rk5Var2, p45.i0(i | 1));
                                break;
                            default:
                                bti.D(qk00Var, f, function3, rk5Var2, p45.i0(i | 1));
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                qk00Var2 = qk00Var;
                f2 = f;
                zj00 zj00Var = qk00Var2.g;
                cpy cpyVar = zj00Var.c;
                if (cpyVar == null) {
                    cpyVar = yj00Var.c;
                }
                k3w k3wVar = new k3w(new tjf(zj00Var.a, cpyVar, tjf.d), yj00Var.b, 0, 0, 0.0f, 252);
                boolean z3 = !z2;
                boolean zH = ((i3 & 7168) == 2048) | wceVar.h(yp8VarB);
                Object objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var) {
                    objO1 = new zd00(function3, yp8VarB, (byte) 5);
                    wceVar.R0(objO1);
                }
                l3j.s(k3wVar, function3, true, z3, (Function1) objO1, szr.K(394931113, wceVar, new htz(yp8VarB, qk00Var2, function3, b)), wceVar, ((i3 >> 6) & SyslogConstants.LOG_ALERT) | 196992, 0);
                function3 = function3;
                if (z2) {
                    wceVar.F0(-1752786625);
                    a3j.q(0, 1, wceVar, false);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1752751068);
                    wceVar.w(false);
                }
                lk00 lk00Var = qk00Var2.f;
                if (lk00Var == null) {
                    wceVar.F0(-1752722859);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1752722858);
                    F(lk00Var, f2, function3, wceVar, i3 & 8078);
                    wceVar.w(false);
                }
            }
            f6sVarE.d = function2;
        }
        qk00Var2 = qk00Var;
        f2 = f;
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b3 = 1;
            final qk00 qk00Var3 = qk00Var2;
            final float f3 = f2;
            function2 = new Function2() { // from class: gk00
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = b3;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            bti.D(qk00Var3, f3, function3, rk5Var2, p45.i0(i | 1));
                            break;
                        default:
                            bti.D(qk00Var3, f3, function3, rk5Var2, p45.i0(i | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public static final void E(rk00 rk00Var, Function1 function1, rk5 rk5Var, int i) {
        Function1 function2;
        rk00Var.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(617693509);
        int i2 = (wceVar.h(rk00Var) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            WeakHashMap weakHashMap = p530.x;
            float fA = uq50.j(wsy.a(wceVar).e, wceVar).a();
            View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
            boolean zJ = wceVar.j(view);
            Object objO0 = wceVar.o0();
            byte b = 6;
            if (zJ || objO0 == qk5.a) {
                objO0 = new p9e(view, b);
                wceVar.R0(objO0);
            }
            wceVar.l0((Function0) objO0);
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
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
            if (rk00Var instanceof pk00) {
                wceVar.F0(-1914200541);
                tfg tfgVarH = isg.H(new vyv[0]);
                zj00 zj00Var = ((pk00) rk00Var).a;
                function2 = function1;
                l3j.s(new j3w(new tjf(zj00Var.a, zj00Var.b, tjf.d), tfgVarH), function2, false, false, null, null, wceVar, i2 & SyslogConstants.LOG_ALERT, 60);
                wceVar.w(false);
            } else {
                function2 = function1;
                if (!(rk00Var instanceof qk00)) {
                    throw yjx.p(wceVar, -1914202328, false);
                }
                wceVar.F0(-1914186869);
                D((qk00) rk00Var, fA, function2, wceVar, ((i2 << 6) & 7168) | ((i2 << 3) & SyslogConstants.LOG_ALERT) | 6);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            function2 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kjy(rk00Var, function2, i, (byte) 12);
        }
    }

    public static final void F(lk00 lk00Var, float f, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        boolean z;
        e3o e3oVar = e3o.u;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2126779098);
        int i3 = i & 6;
        fk3 fk3Var = fk3.a;
        if (i3 == 0) {
            i2 = (wceVar2.h(fk3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.f(lk00Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.e(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            o7l o7lVarA = fk3Var.a(l7l.b, jy9.j);
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(o7lVarA, 0.0f, 0.0f, 0.0f, f + y29.G, 7);
            int i4 = hk00.a[lk00Var.ordinal()];
            pk5 pk5Var = qk5.a;
            if (i4 == 1) {
                bpy bpyVarH = yjx.h(-481080178, R.string.share_memory_saved_to_phone, wceVar2);
                c39 c39Var = c39.LONG;
                boolean z2 = true;
                bpy bpyVar = new bpy(R.string.share_memory_open);
                int i5 = i2 & 7168;
                boolean z3 = i5 == 2048;
                Object objO0 = wceVar2.o0();
                if (z3 || objO0 == pk5Var) {
                    objO0 = new itz(function1, (byte) 25);
                    wceVar2.R0(objO0);
                }
                Function0 function0 = (Function0) objO0;
                if (i5 != 2048) {
                    z2 = false;
                }
                Object objO1 = wceVar2.o0();
                if (z2 || objO1 == pk5Var) {
                    objO1 = new itz(function1, (byte) 26);
                    wceVar2.R0(objO1);
                }
                e3oVar.g(bpyVarH, function0, o7lVarJ0, c39Var, null, null, bpyVar, null, null, (Function0) objO1, null, false, wceVar2, 3072, 0, 3504);
                wceVar = wceVar2;
                wceVar.w(false);
            } else if (i4 == 2) {
                bpy bpyVarH2 = yjx.h(-480590254, R.string.copied, wceVar2);
                c39 c39Var2 = c39.SHORT;
                z = (i2 & 7168) == 2048;
                Object objO2 = wceVar2.o0();
                if (z || objO2 == pk5Var) {
                    objO2 = new itz(function1, (byte) 27);
                    wceVar2.R0(objO2);
                }
                e3oVar.g(bpyVarH2, (Function0) objO2, o7lVarJ0, c39Var2, null, null, null, null, null, null, null, false, wceVar2, 3072, 0, 4080);
                wceVar = wceVar2;
                wceVar.w(false);
            } else if (i4 == 3) {
                bpy bpyVarH3 = yjx.h(-480283137, R.string.share_copied_to_clipboard, wceVar2);
                c39 c39Var3 = c39.SHORT;
                z = (i2 & 7168) == 2048;
                Object objO3 = wceVar2.o0();
                if (z || objO3 == pk5Var) {
                    objO3 = new itz(function1, (byte) 23);
                    wceVar2.R0(objO3);
                }
                e3oVar.g(bpyVarH3, (Function0) objO3, o7lVarJ0, c39Var3, null, null, null, null, null, null, null, false, wceVar2, 3072, 0, 4080);
                wceVar = wceVar2;
                wceVar.w(false);
            } else {
                if (i4 != 4) {
                    throw yjx.p(wceVar2, -569709248, false);
                }
                bpy bpyVarH4 = yjx.h(-479958722, R.string.message_cannot_share_photo, wceVar2);
                c39 c39Var4 = c39.LONG;
                z = (i2 & 7168) == 2048;
                Object objO4 = wceVar2.o0();
                if (z || objO4 == pk5Var) {
                    objO4 = new itz(function1, (byte) 24);
                    wceVar2.R0(objO4);
                }
                e3oVar.f(bpyVarH4, (Function0) objO4, o7lVarJ0, c39Var4, null, null, null, null, null, null, null, false, wceVar2, 3072, 0, 4080);
                wceVar = wceVar2;
                wceVar.w(false);
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gc4((Enum) lk00Var, f, function1, i, (byte) 9);
        }
    }

    public static final void G(w5x w5xVar, qj7 qj7Var, w5x w5xVar2, lf7 lf7Var, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        w5xVar.getClass();
        qj7Var.getClass();
        w5xVar2.getClass();
        lf7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(233682133);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(w5xVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(qj7Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(w5xVar2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(lf7Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            o7lVar2 = o7lVar;
            i2 |= wceVar.h(o7lVar2) ? 16384 : 8192;
        } else {
            o7lVar2 = o7lVar;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            j740.g(qj7Var instanceof oj7, o7lVar2, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-960200275, wceVar, new htz(w5xVar, lf7Var, w5xVar2, (byte) 7)), wceVar, ((i2 >> 9) & SyslogConstants.LOG_ALERT) | 200064, 16);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s6p((Object) w5xVar, (Object) qj7Var, (Object) w5xVar2, (Object) lf7Var, (Object) o7lVar, i, (byte) 15);
        }
    }

    public static final void H(dey deyVar, ley leyVar, String str) {
        mey.i.fine(leyVar.b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + deyVar.a);
    }

    public static final void I(igl iglVar, int i) {
        if (iglVar.b == 0 || !(iglVar.e(0) == i || iglVar.e(iglVar.b - 1) == i)) {
            int i2 = iglVar.b;
            iglVar.b(i);
            while (i2 > 0) {
                int i3 = ((i2 + 1) >>> 1) - 1;
                int iE = iglVar.e(i3);
                if (i <= iE) {
                    break;
                }
                iglVar.i(i2, iE);
                i2 = i3;
            }
            iglVar.i(i2, i);
        }
    }

    public static final SurveyState J(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode == 108386723) {
            if (str.equals("ready")) {
                return SurveyState.READY;
            }
            return null;
        }
        if (iHashCode == 270940796) {
            if (str.equals("disabled")) {
                return SurveyState.DISABLED;
            }
            return null;
        }
        if (iHashCode == 666187417) {
            if (str.equals("no survey")) {
                return SurveyState.NO_SURVEY;
            }
            return null;
        }
        if (iHashCode == 2146764774 && str.equals("previous survey ready")) {
            return SurveyState.PREVIOUS_SURVEY_READY;
        }
        return null;
    }

    public static Intent K(Context context) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) UpgradeRequiredActivity.class);
        intent.setFlags(268533760);
        return intent;
    }

    public static String L(wq10 wq10Var, Context context) {
        if (wq10Var == null) {
            return "";
        }
        long remoteId = wq10Var.getRemoteId();
        ri1.a.getClass();
        String str = new oeg(ri1.a(context), d6e.j(remoteId, "v3/profile_photos/", "/image"), feg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p;
        return str == null ? "" : str;
    }

    public static String M(wq10 wq10Var, Context context) {
        String firstName;
        String lastName;
        String username;
        context.getClass();
        if (wq10Var == null || (firstName = wq10Var.getFirstName()) == null) {
            firstName = "";
        }
        if (wq10Var == null || (lastName = wq10Var.getLastName()) == null) {
            lastName = "";
        }
        if (wq10Var == null || (username = wq10Var.getUsername()) == null) {
            username = "";
        }
        boolean zT = StringsKt.T(firstName);
        boolean zT2 = StringsKt.T(lastName);
        boolean zT3 = StringsKt.T(username);
        if (!zT && !zT2) {
            String string = context.getResources().getString(R.string.user_full_name, firstName, lastName);
            string.getClass();
            return string;
        }
        if (!zT) {
            return firstName;
        }
        if (zT2) {
            return !zT3 ? username : "";
        }
        return lastName;
    }

    public static final p0p N(p0p p0pVar, Function2 function2) {
        p0pVar.getClass();
        return new p0p(new oed(p0pVar.a, function2, (byte) 1), p0pVar.b, p0pVar.c, bw2.q);
    }

    public static final String O(long j) {
        String strR;
        if (j <= -999500000) {
            strR = d6e.r(new StringBuilder(), " s ", (j - 500000000) / 1000000000);
        } else if (j <= -999500) {
            strR = d6e.r(new StringBuilder(), " ms", (j - 500000) / 1000000);
        } else if (j <= 0) {
            strR = d6e.r(new StringBuilder(), " µs", (j - 500) / 1000);
        } else if (j < 999500) {
            strR = d6e.r(new StringBuilder(), " µs", (j + 500) / 1000);
        } else {
            strR = j < 999500000 ? d6e.r(new StringBuilder(), " ms", (j + 500000) / 1000000) : d6e.r(new StringBuilder(), " s ", (j + 500000000) / 1000000000);
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{strR}, 1));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0071  */
    public static l6q P(pd00 pd00Var, Context context) {
        String description;
        boolean z;
        String string;
        context.getClass();
        boolean zR = q6c.r(pd00Var.getTitle());
        boolean zR2 = q6c.r(pd00Var.getDescription());
        if (zR) {
            description = pd00Var.getTitle();
        } else {
            description = zR2 ? pd00Var.getDescription() : "";
        }
        String str = description == null ? "" : description;
        String strL = L(pd00Var.getUser(), context);
        String strM = M(pd00Var.getUser(), context);
        i2l metadata = pd00Var.getMetadata();
        String str2 = (metadata == null || (string = DateUtils.getRelativeTimeSpanString(hyg.c(metadata.getCreatedAt()), System.currentTimeMillis(), CoreConstants.MILLIS_IN_ONE_DAY, 786432).toString()) == null) ? "" : string;
        wq10 user = pd00Var.getUser();
        if (user != null) {
            z = user.isPro();
        }
        return new l6q(strL, strM, str2, z, str, q6c.r(str));
    }

    public static final bpy S(nnx nnxVar) {
        nnxVar.getClass();
        if (nnxVar.equals(lnx.INSTANCE)) {
            return new bpy(R.string.peak_display_name);
        }
        if (nnxVar.equals(mnx.INSTANCE)) {
            return new bpy(R.string.plus_display_name);
        }
        k530.a();
        return null;
    }

    public static void T() {
        bjj bjjVar = bjj.d;
    }

    public static final String U(Constructor constructor) {
        constructor.getClass();
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        parameterTypes.getClass();
        return w52.H(parameterTypes, "", "<init>(", ")V", mxn.C, 24);
    }

    public static final String V(Field field) {
        field.getClass();
        String name = field.getName();
        name.getClass();
        StringBuilder sb = new StringBuilder(abh.a(name));
        sb.append("()");
        Class<?> type = field.getType();
        type.getClass();
        sb.append(zms.b(type));
        return sb.toString();
    }

    public static final String W(Method method) {
        method.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        parameterTypes.getClass();
        sb.append(w52.H(parameterTypes, "", "(", ")", mxn.D, 24));
        Class<?> returnType = method.getReturnType();
        returnType.getClass();
        sb.append(zms.b(returnType));
        return sb.toString();
    }

    public static p0p Y(p0p p0pVar, y3e y3eVar) {
        egy egyVar = egy.FULLY_COMPLETE;
        egyVar.getClass();
        ycd ycdVar = p0pVar.a;
        ycdVar.getClass();
        byte b = 29;
        return new p0p(new d1o(ycdVar, new llv(egyVar, new k1g(y3eVar, (Continuation) null, b)), b), p0pVar.b, p0pVar.c, bw2.q);
    }

    public static int Z(ByteBuffer byteBuffer) {
        int i = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            byte b = byteBuffer.get();
            i |= (b & 127) << (i2 * 7);
            if ((b & 128) == 0) {
                return i;
            }
        }
        return i;
    }

    public static final void a0(String str, Throwable th) {
        Log.e("ComposeInternal", str, th);
    }

    public static final p0p b0(p0p p0pVar, Function2 function2) {
        p0pVar.getClass();
        return new p0p(new oed(p0pVar.a, function2, (byte) 2), p0pVar.b, p0pVar.c, bw2.q);
    }

    public static final void c(bpy bpyVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-983119347);
        int i2 = i | (wceVar.h(bpyVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            e3o e3oVar = e3o.u;
            c39 c39Var = c39.LONG;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            e3oVar.f(bpyVar, function0, o7lVar, c39Var, bx8.I, null, null, null, mwy.b, null, null, false, wceVar, (i2 & 14) | 100666368 | (i2 & SyslogConstants.LOG_ALERT) | (i2 & 896), 0, 3808);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bjv(bpyVar, function0, o7lVar, i, (byte) 1);
        }
    }

    public static final void c0(els elsVar, to6 to6Var, MapView mapView, uhl uhlVar) {
        m7h m7hVar = (m7h) elsVar.b;
        Continuation continuation = null;
        if (m7hVar != null) {
            m7hVar.a(null);
        }
        elsVar.b = ln1.f0(to6Var, null, null, new moq(mapView, uhlVar, continuation, (byte) 0), 3);
    }

    public static final void d(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(114749526);
        if (wceVar.t0(i & 1, i != 0)) {
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.list_item_separator_dot);
            mx8 mx8Var = zfx.a;
            vlfVar.I(bpyVar, null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wwp(i, (byte) 25);
        }
    }

    public static ArrayList d0(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayList = new ArrayList();
        while (byteBufferAsReadOnlyBuffer.hasRemaining()) {
            ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
            try {
                byte b = byteBufferAsReadOnlyBuffer.get();
                int i = (b >> 3) & 15;
                if (((b >> 2) & 1) != 0) {
                    byteBufferAsReadOnlyBuffer.get();
                }
                int iZ = ((b >> 1) & 1) != 0 ? Z(byteBufferAsReadOnlyBuffer) : byteBufferAsReadOnlyBuffer.remaining();
                if (byteBufferAsReadOnlyBuffer.position() + iZ > byteBufferAsReadOnlyBuffer.limit()) {
                    break;
                }
                byteBufferDuplicate.limit(byteBufferAsReadOnlyBuffer.position());
                ByteBuffer byteBufferDuplicate2 = byteBufferAsReadOnlyBuffer.duplicate();
                byteBufferDuplicate2.limit(byteBufferAsReadOnlyBuffer.position() + iZ);
                arrayList.add(new tzn(i, byteBufferDuplicate2));
                byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + iZ);
            } catch (BufferUnderflowException unused) {
            }
        }
        return arrayList;
    }

    public static final void e(o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        jy9 jy9Var = jy9.G;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(454230453);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            py8 py8Var = py8.d;
            long jD = py8Var.d(wceVar);
            ejs ejsVar = bb20.k;
            o7l o7lVarN = yg8.n(o7lVarE, jD, ejsVar);
            zfx.b.getClass();
            float f = y29.E;
            byte b = 25;
            j42 j42Var = new j42(f, true, new b31(b));
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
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
            ja3 ja3Var = jy9.m;
            j42 j42Var2 = new j42(f, true, new b31(b));
            o7lVar2 = l7lVar;
            o7l o7lVarN2 = yg8.n(phw.e(l7lVar, 1.0f), py8Var.d(wceVar), ejsVar);
            idu iduVarA = hdu.a(j42Var2, ja3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarN2);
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
            bx9 bx9Var = biw.a;
            jy9Var.w(0, wceVar, phw.n(o7lVar2, y29.I), false);
            float f2 = y29.C;
            x05 x05VarA2 = v05.a(new j42(f2, true, new b31((byte) 25)), ia3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVar2);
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
            jy9Var.F(phw.i(phw.t(o7lVar2, 183.0f, 0.0f, 2), f2, 0.0f, 2), 0.0f, false, wceVar, 0, 6);
            jy9Var.F(phw.i(phw.t(o7lVar2, 125.0f, 0.0f, 2), f2, 0.0f, 2), 0.0f, false, wceVar, 0, 6);
            wceVar.w(true);
            wceVar.w(true);
            o7l o7lVarE2 = phw.e(o7lVar2, 1.0f);
            x05 x05VarA3 = v05.a(new j42(y29.D, true, new b31((byte) 25)), ia3Var, wceVar, 0);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarE2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA3, wa1Var);
            h7z.f(wceVar, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF4, wa1Var4);
            wceVar.F0(1582636798);
            for (int i3 = 0; i3 < 5; i3++) {
                jy9Var.F(phw.i(phw.e(o7lVar2, 1.0f), 18.0f, 0.0f, 2), 0.0f, false, wceVar, 6, 6);
            }
            jwo.r(wceVar, false, true, true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar2, i, (byte) 29);
        }
    }

    public static final int e0(igl iglVar) {
        int iE;
        int i = iglVar.b;
        int iE2 = iglVar.e(0);
        while (iglVar.b != 0 && iglVar.e(0) == iE2) {
            iglVar.i(0, iglVar.f());
            iglVar.h(iglVar.b - 1);
            int i2 = iglVar.b;
            int i3 = i2 >>> 1;
            int i4 = 0;
            while (i4 < i3) {
                int iE3 = iglVar.e(i4);
                int i5 = (i4 + 1) * 2;
                int i6 = i5 - 1;
                int iE4 = iglVar.e(i6);
                if (i5 < i2 && (iE = iglVar.e(i5)) > iE4) {
                    if (iE <= iE3) {
                        break;
                    }
                    iglVar.i(i4, iE);
                    iglVar.i(i5, iE3);
                    i4 = i5;
                } else {
                    if (iE4 <= iE3) {
                        break;
                    }
                    iglVar.i(i4, iE4);
                    iglVar.i(i6, iE3);
                    i4 = i6;
                }
            }
        }
        return iE2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0042  */
    /* JADX WARN: Code duplicated, block: B:26:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0092  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:81:0x012e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0134  */
    /* JADX WARN: Code duplicated, block: B:85:0x015b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0168  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public static final void f(cpy cpyVar, o7l o7lVar, xp3 xp3Var, boolean z, Function0 function0, Function2 function2, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        int i4;
        int iOrdinal;
        int i5;
        int i6;
        boolean z2;
        int i7;
        boolean z3;
        o7l o7lVar3;
        boolean z4;
        xp3 xp3Var2;
        f6s f6sVarE;
        o7l o7lVar4;
        xp3 xp3Var3;
        boolean z5;
        vuh vuhVar;
        ufx ufxVar;
        int i8;
        int i9;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1146077260);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                if (xp3Var == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = xp3Var.ordinal();
                }
                if (wceVar.f(iOrdinal)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    z2 = z;
                    if (wceVar.i(z2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    if (wceVar.j(function0)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((196608 & i) == 0) {
                    if (wceVar.j(function2)) {
                        i8 = 131072;
                    } else {
                        i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i8;
                }
                if ((74899 & i3) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar.t0(i3 & 1, z3)) {
                    if (i10 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        xp3Var3 = xp3.MEDIUM;
                    } else {
                        xp3Var3 = xp3Var;
                    }
                    boolean z6 = i6 == 0 ? z2 : true;
                    o7l o7lVar5 = o7lVar4;
                    z5 = z6;
                    o7l o7lVarG = phw.g(b.c(o7lVar4, z6, null, null, function0, 14), xp3Var3.m671getButtonVisualHeightD9Ej5fM());
                    x05 x05VarA = v05.a(al6.i, jy9.p, wceVar, 54);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarG);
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
                    function2.invoke(wceVar, Integer.valueOf((i3 >> 15) & 14));
                    vlf vlfVar = vlf.u;
                    uiy uiyVar = uiy.Size50;
                    if (z5) {
                        mx8 mx8Var = zfx.a;
                        ufxVar = l29.d;
                    } else {
                        mx8 mx8Var2 = zfx.a;
                        ufxVar = c29.d;
                    }
                    vlfVar.I(cpyVar, null, null, ufxVar, uiyVar, 2, 1, null, null, null, wceVar, (i3 & 14) | 1794048, 0, 902);
                    wceVar.w(true);
                    xp3Var2 = xp3Var3;
                    o7lVar3 = o7lVar5;
                    z4 = z5;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    z4 = z2;
                    xp3Var2 = xp3Var;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new j71(cpyVar, o7lVar3, xp3Var2, z4, function0, function2, i, i2);
                }
            }
            i3 |= 3072;
            z2 = z;
            if ((i & 24576) == 0) {
                if (wceVar.j(function0)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            if ((196608 & i) == 0) {
                if (wceVar.j(function2)) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i3 |= i8;
            }
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i3 & 1, z3)) {
                if (i10 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i4 != 0) {
                    xp3Var3 = xp3.MEDIUM;
                } else {
                    xp3Var3 = xp3Var;
                }
                if (i6 == 0) {
                }
                o7l o7lVar6 = o7lVar4;
                z5 = z6;
                o7l o7lVarG2 = phw.g(b.c(o7lVar4, z6, null, null, function0, 14), xp3Var3.m671getButtonVisualHeightD9Ej5fM());
                x05 x05VarA2 = v05.a(al6.i, jy9.p, wceVar, 54);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarG2);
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
                function2.invoke(wceVar, Integer.valueOf((i3 >> 15) & 14));
                vlf vlfVar2 = vlf.u;
                uiy uiyVar2 = uiy.Size50;
                if (z5) {
                    mx8 mx8Var3 = zfx.a;
                    ufxVar = l29.d;
                } else {
                    mx8 mx8Var4 = zfx.a;
                    ufxVar = c29.d;
                }
                vlfVar2.I(cpyVar, null, null, ufxVar, uiyVar2, 2, 1, null, null, null, wceVar, (i3 & 14) | 1794048, 0, 902);
                wceVar.w(true);
                xp3Var2 = xp3Var3;
                o7lVar3 = o7lVar6;
                z4 = z5;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                z4 = z2;
                xp3Var2 = xp3Var;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new j71(cpyVar, o7lVar3, xp3Var2, z4, function0, function2, i, i2);
            }
        }
        i3 |= 48;
        o7lVar2 = o7lVar;
        i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (xp3Var == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = xp3Var.ordinal();
            }
            if (wceVar.f(iOrdinal)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i3 |= i5;
        }
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                if (wceVar.i(z2)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i & 24576) == 0) {
                if (wceVar.j(function0)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            if ((196608 & i) == 0) {
                if (wceVar.j(function2)) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i3 |= i8;
            }
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i3 & 1, z3)) {
                if (i10 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i4 != 0) {
                    xp3Var3 = xp3.MEDIUM;
                } else {
                    xp3Var3 = xp3Var;
                }
                if (i6 == 0) {
                }
                o7l o7lVar7 = o7lVar4;
                z5 = z6;
                o7l o7lVarG3 = phw.g(b.c(o7lVar4, z6, null, null, function0, 14), xp3Var3.m671getButtonVisualHeightD9Ej5fM());
                x05 x05VarA3 = v05.a(al6.i, jy9.p, wceVar, 54);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarG3);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA3, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF3, ik5.d);
                function2.invoke(wceVar, Integer.valueOf((i3 >> 15) & 14));
                vlf vlfVar3 = vlf.u;
                uiy uiyVar3 = uiy.Size50;
                if (z5) {
                    mx8 mx8Var5 = zfx.a;
                    ufxVar = l29.d;
                } else {
                    mx8 mx8Var6 = zfx.a;
                    ufxVar = c29.d;
                }
                vlfVar3.I(cpyVar, null, null, ufxVar, uiyVar3, 2, 1, null, null, null, wceVar, (i3 & 14) | 1794048, 0, 902);
                wceVar.w(true);
                xp3Var2 = xp3Var3;
                o7lVar3 = o7lVar7;
                z4 = z5;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                z4 = z2;
                xp3Var2 = xp3Var;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new j71(cpyVar, o7lVar3, xp3Var2, z4, function0, function2, i, i2);
            }
        }
        i3 |= 3072;
        z2 = z;
        if ((i & 24576) == 0) {
            if (wceVar.j(function0)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            i3 |= i9;
        }
        if ((196608 & i) == 0) {
            if (wceVar.j(function2)) {
                i8 = 131072;
            } else {
                i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i3 |= i8;
        }
        if ((74899 & i3) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i3 & 1, z3)) {
            if (i10 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            if (i4 != 0) {
                xp3Var3 = xp3.MEDIUM;
            } else {
                xp3Var3 = xp3Var;
            }
            if (i6 == 0) {
            }
            o7l o7lVar8 = o7lVar4;
            z5 = z6;
            o7l o7lVarG4 = phw.g(b.c(o7lVar4, z6, null, null, function0, 14), xp3Var3.m671getButtonVisualHeightD9Ej5fM());
            x05 x05VarA4 = v05.a(al6.i, jy9.p, wceVar, 54);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarG4);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA4, ik5.g);
            h7z.f(wceVar, q2qVarP4, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode4), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF4, ik5.d);
            function2.invoke(wceVar, Integer.valueOf((i3 >> 15) & 14));
            vlf vlfVar4 = vlf.u;
            uiy uiyVar4 = uiy.Size50;
            if (z5) {
                mx8 mx8Var7 = zfx.a;
                ufxVar = l29.d;
            } else {
                mx8 mx8Var8 = zfx.a;
                ufxVar = c29.d;
            }
            vlfVar4.I(cpyVar, null, null, ufxVar, uiyVar4, 2, 1, null, null, null, wceVar, (i3 & 14) | 1794048, 0, 902);
            wceVar.w(true);
            xp3Var2 = xp3Var3;
            o7lVar3 = o7lVar8;
            z4 = z5;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
            z4 = z2;
            xp3Var2 = xp3Var;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j71(cpyVar, o7lVar3, xp3Var2, z4, function0, function2, i, i2);
        }
    }

    public static final ArrayList f0(List list, boolean z, lqq lqqVar) {
        List listB0 = CollectionsKt.B0(list, new y0o((byte) 5));
        ArrayList arrayList = new ArrayList(jz4.q(10, listB0));
        int i = 0;
        for (Object obj : listB0) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            joq joqVar = (joq) obj;
            Feature featureS = kf60.S(joqVar);
            featureS.addNumberProperty("key_index", Integer.valueOf(i));
            featureS.addBooleanProperty("key_has_profile_photo", Boolean.valueOf(joqVar.o));
            if (joqVar.l == lqqVar) {
                featureS.addBooleanProperty("key_prioritized", Boolean.TRUE);
            }
            if (z) {
                featureS.addBooleanProperty("key_on_trail", Boolean.TRUE);
            } else {
                featureS.addBooleanProperty("key_off_trail", Boolean.TRUE);
            }
            arrayList.add(featureS);
            i = i2;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x007b  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x008f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    public static final void g(cpy cpyVar, o7l o7lVar, x8g x8gVar, e9g e9gVar, xp3 xp3Var, Function0 function0, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        int i4;
        int i5;
        e9g e9gVar2;
        int i6;
        int i7;
        boolean z;
        e9g e9gVar3;
        xp3 xp3Var2;
        f6s f6sVarE;
        o7l o7lVar3;
        e9g e9gVar4;
        int i8;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(850495653);
        int i9 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                o7lVar2 = o7lVar;
                i9 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            if (wceVar.h(x8gVar)) {
                i3 = 256;
            } else {
                i3 = 128;
            }
            i4 = i9 | i3;
            i5 = i2 & 8;
            if (i5 != 0) {
                if ((i & 3072) == 0) {
                    e9gVar2 = e9gVar;
                    if (wceVar.h(e9gVar2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i4 | 24576;
                if ((i & 196608) == 0) {
                    if (wceVar.j(function0)) {
                        i8 = 131072;
                    } else {
                        i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i7 |= i8;
                }
                if ((74899 & i7) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i7 & 1, z)) {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i5 != 0) {
                        e9gVar4 = c9g.b;
                    } else {
                        e9gVar4 = e9gVar2;
                    }
                    xp3 xp3Var3 = xp3.MEDIUM;
                    f(cpyVar, o7lVar3, xp3Var3, false, function0, szr.K(-967869502, wceVar, new voh(x8gVar, e9gVar4, (byte) 25)), wceVar, (i7 & 14) | 196608 | (i7 & SyslogConstants.LOG_ALERT) | 384 | ((i7 >> 3) & 57344), 8);
                    e9gVar3 = e9gVar4;
                    o7lVar2 = o7lVar3;
                    xp3Var2 = xp3Var3;
                } else {
                    wceVar.w0();
                    e9gVar3 = e9gVar2;
                    xp3Var2 = xp3Var;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new zr(cpyVar, o7lVar2, x8gVar, e9gVar3, xp3Var2, function0, i, i2, (byte) 8);
                }
            }
            i4 |= 3072;
            e9gVar2 = e9gVar;
            i7 = i4 | 24576;
            if ((i & 196608) == 0) {
                if (wceVar.j(function0)) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i7 |= i8;
            }
            if ((74899 & i7) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i7 & 1, z)) {
                if (i10 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i5 != 0) {
                    e9gVar4 = c9g.b;
                } else {
                    e9gVar4 = e9gVar2;
                }
                xp3 xp3Var4 = xp3.MEDIUM;
                f(cpyVar, o7lVar3, xp3Var4, false, function0, szr.K(-967869502, wceVar, new voh(x8gVar, e9gVar4, (byte) 25)), wceVar, (i7 & 14) | 196608 | (i7 & SyslogConstants.LOG_ALERT) | 384 | ((i7 >> 3) & 57344), 8);
                e9gVar3 = e9gVar4;
                o7lVar2 = o7lVar3;
                xp3Var2 = xp3Var4;
            } else {
                wceVar.w0();
                e9gVar3 = e9gVar2;
                xp3Var2 = xp3Var;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zr(cpyVar, o7lVar2, x8gVar, e9gVar3, xp3Var2, function0, i, i2, (byte) 8);
            }
        }
        i9 |= 48;
        o7lVar2 = o7lVar;
        if (wceVar.h(x8gVar)) {
            i3 = 256;
        } else {
            i3 = 128;
        }
        i4 = i9 | i3;
        i5 = i2 & 8;
        if (i5 != 0) {
            if ((i & 3072) == 0) {
                e9gVar2 = e9gVar;
                if (wceVar.h(e9gVar2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i4 | 24576;
            if ((i & 196608) == 0) {
                if (wceVar.j(function0)) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i7 |= i8;
            }
            if ((74899 & i7) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i7 & 1, z)) {
                if (i10 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i5 != 0) {
                    e9gVar4 = c9g.b;
                } else {
                    e9gVar4 = e9gVar2;
                }
                xp3 xp3Var5 = xp3.MEDIUM;
                f(cpyVar, o7lVar3, xp3Var5, false, function0, szr.K(-967869502, wceVar, new voh(x8gVar, e9gVar4, (byte) 25)), wceVar, (i7 & 14) | 196608 | (i7 & SyslogConstants.LOG_ALERT) | 384 | ((i7 >> 3) & 57344), 8);
                e9gVar3 = e9gVar4;
                o7lVar2 = o7lVar3;
                xp3Var2 = xp3Var5;
            } else {
                wceVar.w0();
                e9gVar3 = e9gVar2;
                xp3Var2 = xp3Var;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zr(cpyVar, o7lVar2, x8gVar, e9gVar3, xp3Var2, function0, i, i2, (byte) 8);
            }
        }
        i4 |= 3072;
        e9gVar2 = e9gVar;
        i7 = i4 | 24576;
        if ((i & 196608) == 0) {
            if (wceVar.j(function0)) {
                i8 = 131072;
            } else {
                i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i7 |= i8;
        }
        if ((74899 & i7) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i7 & 1, z)) {
            if (i10 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            if (i5 != 0) {
                e9gVar4 = c9g.b;
            } else {
                e9gVar4 = e9gVar2;
            }
            xp3 xp3Var6 = xp3.MEDIUM;
            f(cpyVar, o7lVar3, xp3Var6, false, function0, szr.K(-967869502, wceVar, new voh(x8gVar, e9gVar4, (byte) 25)), wceVar, (i7 & 14) | 196608 | (i7 & SyslogConstants.LOG_ALERT) | 384 | ((i7 >> 3) & 57344), 8);
            e9gVar3 = e9gVar4;
            o7lVar2 = o7lVar3;
            xp3Var2 = xp3Var6;
        } else {
            wceVar.w0();
            e9gVar3 = e9gVar2;
            xp3Var2 = xp3Var;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zr(cpyVar, o7lVar2, x8gVar, e9gVar3, xp3Var2, function0, i, i2, (byte) 8);
        }
    }

    public static final TtsSpan g0(ze20 ze20Var) {
        if (ze20Var instanceof ze20) {
            return new TtsSpan.VerbatimBuilder(ze20Var.a).build();
        }
        k530.a();
        return null;
    }

    public static final void h(gvl gvlVar, boolean z, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        Function0 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1220469155);
        int i2 = i | (wceVar.h(gvlVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | 384 | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new prl((byte) 26);
                wceVar.R0(objO0);
            }
            Function0 function3 = (Function0) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new prl((byte) 27);
                wceVar.R0(objO1);
            }
            Function0 function4 = (Function0) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new prl((byte) 28);
                wceVar.R0(objO2);
            }
            int i3 = (i2 & 14) | 3504;
            int i4 = i2 << 9;
            i(gvlVar, false, function4, (Function0) objO2, z, function3, function1, wceVar, i3 | (57344 & i4) | 196608 | (i4 & 3670016));
            function2 = function3;
        } else {
            wceVar.w0();
            function2 = function0;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj((Object) gvlVar, z, (Object) function2, (Object) function1, i, (byte) 16);
        }
    }

    public static final uex h0(Feature feature, boolean z, u1s u1sVar, boolean z2, boolean z3, rk5 rk5Var, int i) {
        kpq kpqVar;
        b2p b2pVarO0;
        wce wceVar = (wce) rk5Var;
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        String stringProperty = feature.getStringProperty(p9d.Id.getKey());
        String stringProperty2 = feature.getStringProperty(p9d.PoiType.getKey());
        kqq kqqVar = lqq.Companion;
        stringProperty2.getClass();
        kqqVar.getClass();
        lqq lqqVarA = kqq.a(stringProperty2);
        lqqVarA.getClass();
        switch (woq.a[lqqVarA.ordinal()]) {
            case 1:
                kpqVar = roq.a;
                break;
            case 2:
                kpqVar = soq.a;
                break;
            case 3:
                kpqVar = toq.a;
                break;
            case 4:
                kpqVar = uoq.a;
                break;
            case 5:
                kpqVar = voq.a;
                break;
            case 6:
                kpqVar = xoq.a;
                break;
            case 7:
                kpqVar = yoq.a;
                break;
            case 8:
                kpqVar = apq.a;
                break;
            case 9:
                kpqVar = zoq.a;
                break;
            case 10:
                kpqVar = bpq.a;
                break;
            case 11:
                kpqVar = dpq.a;
                break;
            case 12:
                kpqVar = epq.a;
                break;
            case 13:
                kpqVar = fpq.a;
                break;
            case 14:
                kpqVar = gpq.a;
                break;
            case 15:
                kpqVar = hpq.a;
                break;
            case 16:
                kpqVar = ipq.a;
                break;
            case 17:
                kpqVar = jpq.a;
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
            case 30:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
            case 32:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
            case 40:
            case 41:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
            case ct10.UUID_FIELD_NUMBER /* 43 */:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case SyslogConstants.LOG_NEWS /* 56 */:
                kpqVar = cpq.a;
                break;
            default:
                k530.a();
                return null;
        }
        Boolean booleanProperty = feature.getBooleanProperty("key_has_profile_photo");
        int iB = z ? kpqVar.b() : kpqVar.a();
        boolean zBooleanValue = booleanProperty.booleanValue();
        pk5 pk5Var = qk5.a;
        if (zBooleanValue && z2 && z3) {
            wceVar.F0(-300110541);
            stringProperty.getClass();
            long j = Long.parseLong(stringProperty);
            int i2 = i << 3;
            qoq qoqVar = z ? poq.b : ooq.b;
            int iO = u84.O(qoqVar.a(), wceVar);
            int iO2 = u84.O(qoqVar.b(), wceVar);
            int iO3 = u84.O(72.0f, wceVar);
            ri1.a.getClass();
            oeg oegVar = new oeg(ri1.a(context), d6e.j(j, "points_of_interest/", "/profile_photo"), new xdg(iO3, iO3), tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520);
            boolean zG = ((((i2 & 896) ^ 384) > 256 && wceVar.i(z)) || (i2 & 384) == 256) | wceVar.g(j) | wceVar.h(context);
            Object objO0 = wceVar.o0();
            if (zG || objO0 == pk5Var) {
                pcg pcgVar = new pcg(context);
                pcgVar.c = oegVar.p;
                pcgVar.e(iO, iO2);
                pcgVar.q = Integer.valueOf(iB);
                pcgVar.r = Integer.valueOf(iB);
                pcgVar.m = Boolean.FALSE;
                vei veiVarB = a.b();
                veiVarB.add(new dm4());
                if (z) {
                    veiVarB.add(new ppq());
                } else {
                    veiVarB.add(new npq());
                }
                pcgVar.i = cn3.u0(a.a(veiVarB));
                objO0 = pcgVar.a();
                wceVar.R0(objO0);
            }
            b2pVarO0 = e78.N((rcg) objO0, u1sVar, null, null, null, 0, null, wceVar, 124);
            wceVar.w(false);
        } else {
            wceVar.F0(-299944598);
            b2pVarO0 = cn3.o0(iB, wceVar, 0);
            wceVar.w(false);
        }
        b2p b2pVar = b2pVarO0;
        n72 n72Var = b2pVar instanceof n72 ? (n72) b2pVar : null;
        boolean zH = wceVar.h(n72Var != null ? (l72) ((nqw) n72Var.r).getValue() : null) | wceVar.h(b2pVar);
        Object objO1 = wceVar.o0();
        if (zH || objO1 == pk5Var) {
            b2pVar.getClass();
            m74 m74Var = new m74();
            l61 l61VarF = eo1.f((int) Float.intBitsToFloat((int) (b2pVar.g() >> 32)), (int) Float.intBitsToFloat((int) (b2pVar.g() & 4294967295L)), 0, 28);
            d31 d31VarA = e31.a(l61VarF);
            m39 m39VarE = eo1.e();
            huh huhVar = huh.Ltr;
            long jG = b2pVar.g();
            l74 l74Var = m74Var.b;
            j39 j39Var = l74Var.a;
            huh huhVar2 = l74Var.b;
            k74 k74Var = l74Var.c;
            long j2 = l74Var.d;
            l74Var.a = m39VarE;
            l74Var.b = huhVar;
            l74Var.c = d31VarA;
            l74Var.d = jG;
            d31VarA.q();
            b2p.f(b2pVar, m74Var, b2pVar.g(), null, 6);
            d31VarA.i();
            l74Var.a = j39Var;
            l74Var.b = huhVar2;
            l74Var.c = k74Var;
            l74Var.d = j2;
            Bitmap bitmapO = oo3.o(l61VarF);
            ms9 ms9Var = ms9.POI_MARKER;
            bitmapO.getClass();
            ms9Var.getClass();
            objO1 = szr.z(bitmapO, ms9Var);
            wceVar.R0(objO1);
        }
        return wgj.S(d6e.m(stringProperty, z ? "-selected" : ""), new l61((Bitmap) objO1), null, wceVar, 124);
    }

    public static final void i(gvl gvlVar, final boolean z, final Function0 function0, final Function0 function1, final boolean z2, final Function0 function2, final Function0 function3, rk5 rk5Var, final int i) {
        int i2;
        final boolean z3;
        Function0 function4;
        Function0 function5;
        boolean z4;
        Function0 function6;
        Function0 function7;
        final gvl gvlVar2 = gvlVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(898330592);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(gvlVar2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            z3 = z;
            i2 |= wceVar.i(z3) ? 32 : 16;
        } else {
            z3 = z;
        }
        if ((i & 384) == 0) {
            function4 = function0;
            i2 |= wceVar.j(function4) ? 256 : 128;
        } else {
            function4 = function0;
        }
        if ((i & 3072) == 0) {
            function5 = function1;
            i2 |= wceVar.j(function5) ? 2048 : 1024;
        } else {
            function5 = function1;
        }
        if ((i & 24576) == 0) {
            z4 = z2;
            i2 |= wceVar.i(z4) ? 16384 : 8192;
        } else {
            z4 = z2;
        }
        if ((196608 & i) == 0) {
            function6 = function2;
            i2 |= wceVar.j(function6) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function6 = function2;
        }
        if ((1572864 & i) == 0) {
            function7 = function3;
            i2 |= wceVar.j(function7) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            function7 = function3;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 599187) != 599186)) {
            wceVar.w0();
        } else {
            if (((Boolean) wceVar.n(jog.a)).booleanValue()) {
                f6s f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    final byte b = 0;
                    final Function0 function8 = function4;
                    final Function0 function9 = function5;
                    final boolean z5 = z4;
                    final Function0 function10 = function6;
                    final Function0 function11 = function7;
                    f6sVarE.d = new Function2() { // from class: avl
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (b) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    bti.i(gvlVar2, z3, function8, function9, z5, function10, function11, (rk5) obj, p45.i0(i | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    bti.i(gvlVar2, z3, function8, function9, z5, function10, function11, (rk5) obj, p45.i0(i | 1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            yul yulVarA = w5j.a(wceVar);
            if (yulVarA == null) {
                k530.f("No NavigationEventDispatcher was provided via LocalNavigationEventDispatcherOwner");
                return;
            }
            xul navigationEventDispatcher = yulVarA.getNavigationEventDispatcher();
            int i3 = i2 & 14;
            boolean z6 = i3 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z6 || objO0 == pk5Var) {
                objO0 = new oj5((dvl) ((nqw) gvlVar2.c).getValue(), new qyj((Object) gvlVar2, (byte) 18));
                wceVar.R0(objO0);
            }
            final oj5 oj5Var = (oj5) objO0;
            boolean zJ = ((i2 & 3670016) == 1048576) | wceVar.j(oj5Var) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | ((57344 & i2) == 16384) | ((458752 & i2) == 131072) | (i3 == 4);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                Function0 function12 = new Function0() { // from class: bvl
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        oj5 oj5Var2 = oj5Var;
                        boolean z7 = oj5Var2.f;
                        boolean z8 = z;
                        if (z7 != z8) {
                            oj5Var2.f = z8;
                            xul xulVar = oj5Var2.g;
                            if (xulVar != null) {
                                xulVar.b.b();
                            }
                        }
                        oj5Var2.i = function0;
                        oj5Var2.j = function1;
                        oj5Var2.g(z2);
                        oj5Var2.k = function2;
                        oj5Var2.l = function3;
                        gvl gvlVar3 = gvlVar2;
                        dvl dvlVar = (dvl) ((nqw) gvlVar3.c).getValue();
                        List list = (List) ((nqw) gvlVar3.b).getValue();
                        List list2 = (List) ((nqw) gvlVar3.d).getValue();
                        dvlVar.getClass();
                        list.getClass();
                        list2.getClass();
                        oj5Var2.a = dvlVar;
                        oj5Var2.b = list;
                        oj5Var2.c = list2;
                        xul xulVar2 = oj5Var2.g;
                        if (xulVar2 != null) {
                            xulVar2.b.d(oj5Var2);
                        }
                        return Unit.a;
                    }
                };
                oj5Var = oj5Var;
                gvlVar2 = gvlVar2;
                wceVar.R0(function12);
                objO1 = function12;
            }
            wceVar.l0((Function0) objO1);
            boolean zJ2 = (i3 == 4) | wceVar.j(oj5Var) | wceVar.j(navigationEventDispatcher);
            Object objO2 = wceVar.o0();
            if (zJ2 || objO2 == pk5Var) {
                objO2 = new voi(gvlVar2, oj5Var, navigationEventDispatcher, HttpConstants.CR);
                wceVar.R0(objO2);
            }
            isg.f(gvlVar2, (Function1) objO2, wceVar);
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            final byte b2 = 1;
            f6sVarE2.d = new Function2() { // from class: avl
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (b2) {
                        case 0:
                            ((Integer) obj2).getClass();
                            bti.i(gvlVar2, z, function0, function1, z2, function2, function3, (rk5) obj, p45.i0(i | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            bti.i(gvlVar2, z, function0, function1, z2, function2, function3, (rk5) obj, p45.i0(i | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:36:0x0158  */
    /* JADX WARN: Code duplicated, block: B:39:0x0162  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    public static final void j(bpy bpyVar, bpy bpyVar2, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        boolean z;
        o7l o7lVar3;
        f6s f6sVarE;
        l7l l7lVar;
        o7l o7lVar4;
        vuh vuhVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1871540157);
        int i3 = (wceVar.h(bpyVar) ? 4 : 2) | i | (wceVar.h(bpyVar2) ? 32 : 16);
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                l7lVar = l7l.b;
                if (i4 != 0) {
                    o7lVar4 = l7lVar;
                } else {
                    o7lVar4 = o7lVar2;
                }
                ia3 ia3Var = jy9.p;
                zfx.b.getClass();
                o7l o7lVarH0 = ut3.H0(o7lVar4, y29.G, 0.0f, 2);
                x05 x05VarA = v05.a(al6.d, ia3Var, wceVar, 48);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
                e78.d(wceVar, phw.g(l7lVar, y29.J));
                o7l o7lVar5 = o7lVar4;
                oo3.h(cn3.o0(R.drawable.illustration_denali_binoculars, wceVar, 0), uq50.d0(wceVar, R.string.shared_search_no_results_title), ut3.F0(phw.n(l7lVar, 96.0f), 16.0f), null, null, 0.0f, null, wceVar, 392, SyslogConstants.LOG_CLOCK);
                vlf vlfVar = vlf.u;
                vlfVar.y(bpyVar, ut3.J0(l7lVar, 32.0f, 0.0f, 32.0f, 8.0f, 2), new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, (i3 & 14) | 24624, 0, 1000);
                vlfVar.C(bpyVar2, tiy.Size200, ut3.H0(l7lVar, 32.0f, 0.0f, 2), null, new uhy(3), o29.d, 0, 0, null, wceVar, ((i3 >> 3) & 14) | 432, 0, 968);
                wceVar = wceVar;
                wceVar.w(true);
                o7lVar3 = o7lVar5;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new z9c(bpyVar, bpyVar2, o7lVar3, i, i2);
            }
        }
        i3 |= 384;
        o7lVar2 = o7lVar;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            l7lVar = l7l.b;
            if (i4 != 0) {
                o7lVar4 = l7lVar;
            } else {
                o7lVar4 = o7lVar2;
            }
            ia3 ia3Var2 = jy9.p;
            zfx.b.getClass();
            o7l o7lVarH1 = ut3.H0(o7lVar4, y29.G, 0.0f, 2);
            x05 x05VarA2 = v05.a(al6.d, ia3Var2, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH1);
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
            e78.d(wceVar, phw.g(l7lVar, y29.J));
            o7l o7lVar6 = o7lVar4;
            oo3.h(cn3.o0(R.drawable.illustration_denali_binoculars, wceVar, 0), uq50.d0(wceVar, R.string.shared_search_no_results_title), ut3.F0(phw.n(l7lVar, 96.0f), 16.0f), null, null, 0.0f, null, wceVar, 392, SyslogConstants.LOG_CLOCK);
            vlf vlfVar2 = vlf.u;
            vlfVar2.y(bpyVar, ut3.J0(l7lVar, 32.0f, 0.0f, 32.0f, 8.0f, 2), new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, (i3 & 14) | 24624, 0, 1000);
            vlfVar2.C(bpyVar2, tiy.Size200, ut3.H0(l7lVar, 32.0f, 0.0f, 2), null, new uhy(3), o29.d, 0, 0, null, wceVar, ((i3 >> 3) & 14) | 432, 0, 968);
            wceVar = wceVar;
            wceVar.w(true);
            o7lVar3 = o7lVar6;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new z9c(bpyVar, bpyVar2, o7lVar3, i, i2);
        }
    }

    public static final void k(nkp nkpVar, Function2 function2, Function0 function0, boolean z, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        boolean z2;
        Function0 function1;
        Function2 function3;
        o7l o7lVar2;
        nkpVar.getClass();
        function2.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1204451495);
        int i4 = (wceVar.h(nkpVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i4 |= wceVar.j(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= wceVar.i(z) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 = i4 | 24576;
        } else {
            i3 = i4 | (wceVar.h(o7lVar) ? 16384 : 8192);
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            if (i5 != 0) {
                o7lVar = l7l.b;
            }
            o7l o7lVar3 = o7lVar;
            z2 = z;
            B(nkpVar.a, nkpVar.b, function2, function0, z2, o7lVar3, wceVar, (i3 << 3) & 524160);
            function3 = function2;
            function1 = function0;
            o7lVar2 = o7lVar3;
        } else {
            z2 = z;
            function1 = function0;
            function3 = function2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new abb(nkpVar, function3, function1, z2, o7lVar2, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0161 A[LOOP:0: B:100:0x015b->B:102:0x0161, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x0185 A[LOOP:1: B:104:0x017f->B:106:0x0185, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:114:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:117:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:120:0x01e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:124:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:125:0x0205  */
    /* JADX WARN: Code duplicated, block: B:129:0x0224  */
    /* JADX WARN: Code duplicated, block: B:131:0x0242  */
    /* JADX WARN: Code duplicated, block: B:135:0x024c  */
    /* JADX WARN: Code duplicated, block: B:140:0x0298  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:146:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:148:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:152:0x030b  */
    /* JADX WARN: Code duplicated, block: B:155:0x0321 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x0323  */
    /* JADX WARN: Code duplicated, block: B:159:0x033c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x033e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0360 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:166:0x0365  */
    /* JADX WARN: Code duplicated, block: B:169:0x0385  */
    /* JADX WARN: Code duplicated, block: B:172:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:175:0x03c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:176:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:179:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:180:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:183:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:184:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:187:0x03fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:188:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:191:0x0414  */
    /* JADX WARN: Code duplicated, block: B:194:0x042b  */
    /* JADX WARN: Code duplicated, block: B:197:0x053a  */
    /* JADX WARN: Code duplicated, block: B:198:0x0545  */
    /* JADX WARN: Code duplicated, block: B:202:0x05ae A[LOOP:4: B:200:0x05ab->B:202:0x05ae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:205:0x067f  */
    /* JADX WARN: Code duplicated, block: B:208:0x0696  */
    /* JADX WARN: Code duplicated, block: B:212:0x06c6 A[LOOP:5: B:210:0x06c3->B:212:0x06c6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:215:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:218:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:227:0x02f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:93:0x0114 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x0116  */
    /* JADX WARN: Code duplicated, block: B:97:0x0135 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:98:0x0137  */
    public static final void l(List list, List list2, joq joqVar, boolean z, boolean z2, lqq lqqVar, rk5 rk5Var, int i, int i2) {
        boolean z3;
        int i3;
        boolean z4;
        int i4;
        int i5;
        int iOrdinal;
        int i6;
        int i7;
        int i8;
        boolean z5;
        boolean z6;
        boolean z7;
        lqq lqqVar2;
        f6s f6sVarE;
        boolean z8;
        lqq lqqVar3;
        boolean z9;
        int i9;
        boolean z10;
        boolean z11;
        Object objO0;
        pk5 pk5Var;
        List list3;
        boolean z12;
        boolean z13;
        boolean z14;
        Object objO1;
        List list4;
        boolean zH;
        Object objO2;
        List list5;
        Context context;
        boolean zH2;
        Object objO3;
        u1s u1sVar;
        ptv ptvVar;
        Iterator it;
        Iterator it2;
        ptv ptvVarA;
        boolean zH3;
        Object objO4;
        uhl uhlVar;
        Object objO5;
        to6 to6Var;
        boolean zJ;
        Object objO6;
        boolean z15;
        Set set;
        String strValueOf;
        List<Feature> list6;
        ArrayList arrayList;
        boolean z16;
        pk5 pk5Var2;
        ArrayList arrayList2;
        tfg tfgVarC0;
        Object objO7;
        uhl uhlVar2;
        boolean zH4;
        Object objO8;
        xje xjeVar;
        Continuation continuation;
        boolean zH5;
        Object objO9;
        xje xjeVar2;
        boolean zH6;
        Object objO10;
        xje xjeVar3;
        Object objO11;
        Object obj;
        ValueAnimator valueAnimator;
        Object objO12;
        uhl uhlVar3;
        boolean zJ2;
        Object objO13;
        Long lValueOf;
        boolean z17;
        boolean zJ3;
        Object objO14;
        Object objO15;
        Object objD;
        b5c b5cVarC;
        b5c[] b5cVarArr;
        y4c y4cVar;
        int i10;
        Object objO16;
        Object objD2;
        b5c[] b5cVarArr2;
        y4c y4cVar2;
        int i11;
        String stringProperty;
        ArrayList arrayList3;
        uex uexVarH0;
        String stringProperty2;
        boolean z18;
        vlf vlfVar = vlf.t;
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(326394750);
        int i12 = ((i & 6) == 0 ? (wceVar.h(list) ? 4 : 2) | i : i) | (wceVar.h(list2) ? 32 : 16) | (wceVar.h(joqVar) ? 256 : 128);
        int i13 = i2 & 8;
        if (i13 == 0) {
            if ((i & 3072) == 0) {
                z3 = z;
                i12 |= wceVar.i(z3) ? 2048 : 1024;
            }
            i3 = i2 & 16;
            if (i3 != 0) {
                if ((i & 24576) == 0) {
                    z4 = z2;
                    if (wceVar.i(z4)) {
                        i4 = 16384;
                    } else {
                        i4 = 8192;
                    }
                    i12 |= i4;
                }
                i5 = i2 & 32;
                if (i5 != 0) {
                    i7 = i12 | 196608;
                } else {
                    if (lqqVar == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = lqqVar.ordinal();
                    }
                    if (wceVar.f(iOrdinal)) {
                        i6 = 131072;
                    } else {
                        i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i7 = i12 | i6;
                }
                i8 = i7;
                if ((74899 & i8) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i8 & 1, z5)) {
                    if (i13 != 0) {
                        z3 = false;
                    }
                    if (i3 != 0) {
                        z8 = true;
                    } else {
                        z8 = z4;
                    }
                    if (i5 != 0) {
                        lqqVar3 = null;
                    } else {
                        lqqVar3 = lqqVar;
                    }
                    if ((i8 & 14) != 4) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                    i9 = 458752 & i8;
                    if (i9 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z9 | z10;
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (z11 || objO0 == pk5Var) {
                        objO0 = f0(list, true, lqqVar3);
                        wceVar.R0(objO0);
                    }
                    list3 = (List) objO0;
                    if ((i8 & SyslogConstants.LOG_ALERT) != 32) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (i9 == 131072) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = z12 | z13;
                    objO1 = wceVar.o0();
                    if (z14 || objO1 == pk5Var) {
                        objO1 = f0(list2, false, lqqVar3);
                        wceVar.R0(objO1);
                    }
                    list4 = (List) objO1;
                    zH = wceVar.h(list3) | wceVar.h(list4);
                    objO2 = wceVar.o0();
                    if (zH || objO2 == pk5Var) {
                        objO2 = CollectionsKt.s0(list3, list4);
                        wceVar.R0(objO2);
                    }
                    list5 = (List) objO2;
                    context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
                    zH2 = wceVar.h(context);
                    objO3 = wceVar.o0();
                    if (zH2 || objO3 == pk5Var) {
                        u1s u1sVarD = ofj.D(context);
                        u1sVarD.getClass();
                        dr5 dr5Var = new dr5(u1sVarD);
                        dr5Var.b(false);
                        objO3 = dr5Var.a();
                        wceVar.R0(objO3);
                    }
                    u1sVar = (u1s) objO3;
                    ptvVar = new ptv();
                    it = list.iterator();
                    while (it.hasNext()) {
                        ptvVar.add(Long.valueOf(((joq) it.next()).i));
                    }
                    for (it2 = list2.iterator(); it2.hasNext(); it2 = it2) {
                        ptvVar.add(Long.valueOf(((joq) it2.next()).i));
                    }
                    ptvVarA = luv.a(ptvVar);
                    wceVar.F0(-968030630);
                    if (z8) {
                        zH3 = wceVar.h(ptvVarA);
                        objO4 = wceVar.o0();
                        if (zH3 || objO4 == pk5Var) {
                            objO4 = androidx.compose.runtime.b.d(jaa.b, vlfVar);
                            wceVar.R0(objO4);
                        }
                        uhlVar = (uhl) objO4;
                        objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = isg.y(h.b, wceVar);
                            wceVar.R0(objO5);
                        }
                        to6Var = (to6) objO5;
                        zJ = wceVar.j(to6Var) | wceVar.h(uhlVar);
                        objO6 = wceVar.o0();
                        if (zJ || objO6 == pk5Var) {
                            objO6 = new clo(to6Var, uhlVar, (byte) 18);
                            wceVar.R0(objO6);
                        }
                        z15 = false;
                        wv7.h(ptvVarA, (Function2) objO6, wceVar, 0);
                        set = (Set) uhlVar.getValue();
                    } else {
                        set = jaa.b;
                        z15 = false;
                    }
                    wceVar.w(z15);
                    if (joqVar != null) {
                        strValueOf = String.valueOf(joqVar.i);
                    } else {
                        strValueOf = null;
                    }
                    wceVar.F0(132792022);
                    list6 = list5;
                    arrayList = new ArrayList(jz4.q(10, list6));
                    for (Feature feature : list6) {
                        stringProperty2 = feature.getStringProperty(p9d.Id.getKey());
                        ArrayList arrayList4 = arrayList;
                        wceVar.A0(549341892, stringProperty2);
                        if (!set.contains(stringProperty2) || Intrinsics.f(strValueOf, stringProperty2)) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        uex uexVarH1 = h0(feature, false, u1sVar, z8, z18, wceVar, ((i8 >> 3) & 7168) | 48);
                        wceVar.w(false);
                        arrayList4.add(uexVarH1);
                        z3 = z3;
                        arrayList = arrayList4;
                        pk5Var = pk5Var;
                        list6 = list6;
                        lqqVar3 = lqqVar3;
                    }
                    z16 = z3;
                    List<Feature> list7 = list6;
                    lqqVar = lqqVar3;
                    ArrayList arrayList5 = arrayList;
                    pk5Var2 = pk5Var;
                    wceVar.w(false);
                    wceVar.F0(132810334);
                    arrayList2 = new ArrayList();
                    for (Feature feature2 : list7) {
                        stringProperty = feature2.getStringProperty(p9d.Id.getKey());
                        if (!set.contains(stringProperty) || Intrinsics.f(stringProperty, strValueOf)) {
                            wceVar.F0(-488852351);
                            wceVar.A0(-292863671, stringProperty);
                            arrayList3 = arrayList2;
                            uexVarH0 = h0(feature2, true, u1sVar, z8, true, wceVar, ((i8 >> 3) & 7168) | 24624);
                            wceVar.w(false);
                            wceVar.w(false);
                        } else {
                            wceVar.F0(-488564919);
                            wceVar.w(false);
                            arrayList3 = arrayList2;
                            uexVarH0 = null;
                        }
                        if (uexVarH0 != null) {
                            arrayList3.add(uexVarH0);
                        }
                        arrayList2 = arrayList3;
                        z8 = z8;
                        set = set;
                    }
                    boolean z19 = z8;
                    wceVar.w(false);
                    tfgVarC0 = isg.c0(CollectionsKt.s0(arrayList5, arrayList2));
                    objO7 = wceVar.o0();
                    if (objO7 == pk5Var2) {
                        objO7 = androidx.compose.runtime.b.d(tfgVarC0, vlfVar);
                        wceVar.R0(objO7);
                    }
                    uhlVar2 = (uhl) objO7;
                    zH4 = wceVar.h(null);
                    objO8 = wceVar.o0();
                    if (zH4 || objO8 == pk5Var2) {
                        objO8 = new xje("pois");
                        Unit unit = Unit.a;
                        wceVar.R0(objO8);
                    }
                    xjeVar = (xje) objO8;
                    continuation = null;
                    zH5 = wceVar.h(null);
                    objO9 = wceVar.o0();
                    if (zH5 || objO9 == pk5Var2) {
                        objO9 = new xje("pois-selected");
                        Unit unit2 = Unit.a;
                        wceVar.R0(objO9);
                    }
                    xjeVar2 = (xje) objO9;
                    zH6 = wceVar.h(tfgVarC0) | wceVar.h(xjeVar) | wceVar.j(list5);
                    objO10 = wceVar.o0();
                    if (!zH6 || objO10 == pk5Var2) {
                        objO10 = new loq(tfgVarC0, xjeVar, list5, uhlVar2, null);
                        xjeVar3 = xjeVar;
                        wceVar.R0(objO10);
                    } else {
                        xjeVar3 = xjeVar;
                    }
                    f6j.b(tfgVarC0, (y3e) objO10, wceVar, 0);
                    objO11 = wceVar.o0();
                    obj = objO11;
                    if (objO11 == pk5Var2) {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.6792453f, 1.0f);
                        valueAnimatorOfFloat.setDuration(300L);
                        wceVar.R0(valueAnimatorOfFloat);
                        obj = valueAnimatorOfFloat;
                    }
                    valueAnimator = (ValueAnimator) obj;
                    objO12 = wceVar.o0();
                    if (objO12 == pk5Var2) {
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        animatedValue.getClass();
                        objO12 = androidx.compose.runtime.b.d(Double.valueOf(((Float) animatedValue).floatValue()), vlfVar);
                        wceVar.R0(objO12);
                    }
                    uhlVar3 = (uhl) objO12;
                    zJ2 = wceVar.j(valueAnimator);
                    objO13 = wceVar.o0();
                    if (zJ2 || objO13 == pk5Var2) {
                        objO13 = new agm((Object) valueAnimator, (Object) uhlVar3, (byte) 29);
                        wceVar.R0(objO13);
                    }
                    isg.f(valueAnimator, (Function1) objO13, wceVar);
                    if (joqVar != null) {
                        lValueOf = Long.valueOf(joqVar.i);
                    } else {
                        lValueOf = null;
                    }
                    if ((i8 & 896) == 256) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    zJ3 = z17 | wceVar.j(valueAnimator) | wceVar.h(xjeVar2);
                    objO14 = wceVar.o0();
                    if (zJ3 || objO14 == pk5Var2) {
                        n4l n4lVar = new n4l(joqVar, valueAnimator, xjeVar2, continuation, HttpConstants.CR);
                        wceVar.R0(n4lVar);
                        objO14 = n4lVar;
                    }
                    isg.k(wceVar, lValueOf, (Function2) objO14);
                    objO15 = wceVar.o0();
                    if (objO15 == pk5Var2) {
                        objO15 = msh.OffTrail.getId();
                        wceVar.R0(objO15);
                    }
                    String str = (String) objO15;
                    objD = d6e.d(830656548, -492369756, wceVar);
                    if (objD == pk5Var2) {
                        objD = new cyx();
                        wceVar.R0(objD);
                    }
                    wceVar.w(false);
                    cyx cyxVar = (cyx) objD;
                    ((nqw) cyxVar.e).setValue(new peg(e78.y(p9d.Id.getKey()), null));
                    cyxVar.b(t7g.h);
                    y4c y4cVar3 = new y4c("step");
                    y4cVar3.n();
                    y4c y4cVar4 = new y4c("case");
                    y4cVar4.d(new v3q((byte) 26));
                    jg3.l(p9d.Name, y4cVar4, "");
                    Unit unit3 = Unit.a;
                    y4cVar3.b.add(y4cVar4.c());
                    y4cVar3.g(8L);
                    y4cVar3.e(p9d.Name.getKey());
                    Unit unit4 = Unit.a;
                    Unit unit5 = Unit.a;
                    ((nqw) cyxVar.z).setValue(new sud((Value) y4cVar3.c()));
                    ((nqw) cyxVar.b).setValue(new lg3(z16));
                    ((nqw) cyxVar.d).setValue(new lg3(z16));
                    b5c[] b5cVarArr3 = {e78.y(p9d.Selected.getKey())};
                    y4c y4cVar5 = new y4c("!");
                    y4cVar5.a(b5cVarArr3[0]);
                    b5c b5cVarC2 = y4cVar5.c();
                    b5c b5cVarC3 = e78.C("key_prioritized");
                    b5c b5cVarC4 = e78.C("key_on_trail");
                    y4c y4cVar6 = new y4c("step");
                    y4cVar6.n();
                    y4cVar6.j(false);
                    y4cVar6.g(4L);
                    y4cVar6.k(new v3q((byte) 25));
                    Unit unit6 = Unit.a;
                    y4cVar6.g(8L);
                    y4cVar6.k(new v3q((byte) 23));
                    Unit unit7 = Unit.a;
                    y4cVar6.g(15L);
                    y4cVar6.j(true);
                    Unit unit8 = Unit.a;
                    Pair pair = new Pair(b5cVarC4, y4cVar6.c());
                    b5c b5cVarC5 = e78.C("key_off_trail");
                    if (z16) {
                        b5cVarC = new b5c(true);
                    } else {
                        y4c y4cVar7 = new y4c("step");
                        y4cVar7.n();
                        y4c y4cVar8 = new y4c("<");
                        y4cVar8.e("key_index");
                        y4cVar8.g(10L);
                        Unit unit9 = Unit.a;
                        y4cVar7.b.add(y4cVar8.c());
                        y4cVar7.g(4L);
                        y4cVar7.k(new v3q((byte) 24));
                        Unit unit10 = Unit.a;
                        y4cVar7.g(15L);
                        y4cVar7.j(true);
                        b5cVarC = y4cVar7.c();
                    }
                    b5cVarArr = new b5c[]{b5cVarC3, e78.S(new Pair[]{pair, new Pair(b5cVarC5, b5cVarC)}, new b5c(false))};
                    y4cVar = new y4c("any");
                    for (i10 = 0; i10 < 2; i10++) {
                        y4cVar.a(b5cVarArr[i10]);
                    }
                    ((nqw) cyxVar.U0).setValue(new lyc((Value) e78.g(b5cVarC2, y4cVar.c())));
                    ((nqw) cyxVar.t).setValue(new rl9((Value) e78.S(new Pair[]{new Pair(e78.y(p9d.Selected.getKey()), new b5c(Long.MIN_VALUE))}, e78.y(p9d.Priority.getKey()))));
                    yhy yhyVar = yhy.g;
                    cyxVar.c(yhyVar);
                    qoq.a.getClass();
                    long j = noq.c;
                    ((nqw) cyxVar.x0).setValue(new s05(j));
                    long j2 = noq.d;
                    ((nqw) cyxVar.E0).setValue(new s05(j2));
                    ((nqw) cyxVar.H0).setValue(new rl9(2.0d));
                    ((nqw) cyxVar.P).setValue(new rl9(13.0d));
                    ((nqw) cyxVar.A).setValue(new cdx(a.c("AllTrails Aeonik Medium")));
                    ((nqw) cyxVar.I).setValue(new ml9(noq.b));
                    ((nqw) cyxVar.J).setValue(new lg3(z16));
                    Unit unit11 = Unit.a;
                    e9j.z(xjeVar3, str, cyxVar, wceVar, 56);
                    wceVar.w(false);
                    objO16 = wceVar.o0();
                    if (objO16 == pk5Var2) {
                        objO16 = msh.Selected.getId();
                        wceVar.R0(objO16);
                    }
                    String str2 = (String) objO16;
                    objD2 = d6e.d(830656548, -492369756, wceVar);
                    if (objD2 == pk5Var2) {
                        objD2 = new cyx();
                        wceVar.R0(objD2);
                    }
                    wceVar.w(false);
                    cyx cyxVar2 = (cyx) objD2;
                    b5cVarArr2 = new b5c[]{e78.y(p9d.Id.getKey()), new b5c("-selected")};
                    y4cVar2 = new y4c("concat");
                    for (i11 = 0; i11 < 2; i11++) {
                        y4cVar2.a(b5cVarArr2[i11]);
                    }
                    ((nqw) cyxVar2.e).setValue(new peg(y4cVar2.c(), null));
                    ((nqw) cyxVar2.m).setValue(new rl9(((Number) uhlVar3.getValue()).doubleValue()));
                    cyxVar2.b(t7g.h);
                    ((nqw) cyxVar2.d).setValue(new lg3(z16));
                    y4c y4cVar9 = new y4c("step");
                    y4cVar9.n();
                    y4c y4cVar10 = new y4c("case");
                    y4cVar10.d(new v3q((byte) 26));
                    jg3.l(p9d.Name, y4cVar10, "");
                    Unit unit12 = Unit.a;
                    y4cVar9.b.add(y4cVar10.c());
                    y4cVar9.g(8L);
                    y4cVar9.e(p9d.Name.getKey());
                    Unit unit13 = Unit.a;
                    Unit unit14 = Unit.a;
                    ((nqw) cyxVar2.z).setValue(new sud((Value) y4cVar9.c()));
                    cyxVar2.c(yhyVar);
                    ((nqw) cyxVar2.x0).setValue(new s05(j));
                    ((nqw) cyxVar2.E0).setValue(new s05(j2));
                    ((nqw) cyxVar2.H0).setValue(new rl9(2.0d));
                    ((nqw) cyxVar2.P).setValue(new rl9(13.0d));
                    ((nqw) cyxVar2.A).setValue(new cdx(a.c("AllTrails Aeonik Medium")));
                    ((nqw) cyxVar2.B).setValue(new lg3(z16));
                    e9j.z(xjeVar2, str2, cyxVar2, wceVar, 56);
                    wceVar.w(false);
                    z6 = z16;
                    z7 = z19;
                } else {
                    wceVar.w0();
                    z6 = z3;
                    z7 = z4;
                }
                lqqVar2 = lqqVar;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new mfp(list, list2, joqVar, z6, z7, lqqVar2, i, i2);
                }
            }
            i12 |= 24576;
            z4 = z2;
            i5 = i2 & 32;
            if (i5 != 0) {
                i7 = i12 | 196608;
            } else {
                if (lqqVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = lqqVar.ordinal();
                }
                if (wceVar.f(iOrdinal)) {
                    i6 = 131072;
                } else {
                    i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i7 = i12 | i6;
            }
            i8 = i7;
            if ((74899 & i8) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i8 & 1, z5)) {
                if (i13 != 0) {
                    z3 = false;
                }
                if (i3 != 0) {
                    z8 = true;
                } else {
                    z8 = z4;
                }
                if (i5 != 0) {
                    lqqVar3 = null;
                } else {
                    lqqVar3 = lqqVar;
                }
                if ((i8 & 14) != 4) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                i9 = 458752 & i8;
                if (i9 == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z9 | z10;
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (z11) {
                    objO0 = f0(list, true, lqqVar3);
                    wceVar.R0(objO0);
                } else {
                    objO0 = f0(list, true, lqqVar3);
                    wceVar.R0(objO0);
                }
                list3 = (List) objO0;
                if ((i8 & SyslogConstants.LOG_ALERT) != 32) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (i9 == 131072) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = z12 | z13;
                objO1 = wceVar.o0();
                if (z14) {
                    objO1 = f0(list2, false, lqqVar3);
                    wceVar.R0(objO1);
                } else {
                    objO1 = f0(list2, false, lqqVar3);
                    wceVar.R0(objO1);
                }
                list4 = (List) objO1;
                zH = wceVar.h(list3) | wceVar.h(list4);
                objO2 = wceVar.o0();
                if (zH) {
                    objO2 = CollectionsKt.s0(list3, list4);
                    wceVar.R0(objO2);
                } else {
                    objO2 = CollectionsKt.s0(list3, list4);
                    wceVar.R0(objO2);
                }
                list5 = (List) objO2;
                context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
                zH2 = wceVar.h(context);
                objO3 = wceVar.o0();
                if (zH2) {
                    u1s u1sVarD2 = ofj.D(context);
                    u1sVarD2.getClass();
                    dr5 dr5Var2 = new dr5(u1sVarD2);
                    dr5Var2.b(false);
                    objO3 = dr5Var2.a();
                    wceVar.R0(objO3);
                } else {
                    u1s u1sVarD3 = ofj.D(context);
                    u1sVarD3.getClass();
                    dr5 dr5Var3 = new dr5(u1sVarD3);
                    dr5Var3.b(false);
                    objO3 = dr5Var3.a();
                    wceVar.R0(objO3);
                }
                u1sVar = (u1s) objO3;
                ptvVar = new ptv();
                it = list.iterator();
                while (it.hasNext()) {
                    ptvVar.add(Long.valueOf(((joq) it.next()).i));
                }
                while (it2.hasNext()) {
                    ptvVar.add(Long.valueOf(((joq) it2.next()).i));
                }
                ptvVarA = luv.a(ptvVar);
                wceVar.F0(-968030630);
                if (z8) {
                    set = jaa.b;
                    z15 = false;
                } else {
                    zH3 = wceVar.h(ptvVarA);
                    objO4 = wceVar.o0();
                    if (zH3) {
                        objO4 = androidx.compose.runtime.b.d(jaa.b, vlfVar);
                        wceVar.R0(objO4);
                    } else {
                        objO4 = androidx.compose.runtime.b.d(jaa.b, vlfVar);
                        wceVar.R0(objO4);
                    }
                    uhlVar = (uhl) objO4;
                    objO5 = wceVar.o0();
                    if (objO5 == pk5Var) {
                        objO5 = isg.y(h.b, wceVar);
                        wceVar.R0(objO5);
                    }
                    to6Var = (to6) objO5;
                    zJ = wceVar.j(to6Var) | wceVar.h(uhlVar);
                    objO6 = wceVar.o0();
                    if (zJ) {
                        objO6 = new clo(to6Var, uhlVar, (byte) 18);
                        wceVar.R0(objO6);
                    } else {
                        objO6 = new clo(to6Var, uhlVar, (byte) 18);
                        wceVar.R0(objO6);
                    }
                    z15 = false;
                    wv7.h(ptvVarA, (Function2) objO6, wceVar, 0);
                    set = (Set) uhlVar.getValue();
                }
                wceVar.w(z15);
                if (joqVar != null) {
                    strValueOf = String.valueOf(joqVar.i);
                } else {
                    strValueOf = null;
                }
                wceVar.F0(132792022);
                list6 = list5;
                arrayList = new ArrayList(jz4.q(10, list6));
                while (r16.hasNext()) {
                    stringProperty2 = feature.getStringProperty(p9d.Id.getKey());
                    ArrayList arrayList6 = arrayList;
                    wceVar.A0(549341892, stringProperty2);
                    if (set.contains(stringProperty2)) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    uex uexVarH2 = h0(feature, false, u1sVar, z8, z18, wceVar, ((i8 >> 3) & 7168) | 48);
                    wceVar.w(false);
                    arrayList6.add(uexVarH2);
                    z3 = z3;
                    arrayList = arrayList6;
                    pk5Var = pk5Var;
                    list6 = list6;
                    lqqVar3 = lqqVar3;
                }
                z16 = z3;
                List<Feature> list8 = list6;
                lqqVar = lqqVar3;
                ArrayList arrayList7 = arrayList;
                pk5Var2 = pk5Var;
                wceVar.w(false);
                wceVar.F0(132810334);
                arrayList2 = new ArrayList();
                while (r16.hasNext()) {
                    stringProperty = feature2.getStringProperty(p9d.Id.getKey());
                    if (set.contains(stringProperty)) {
                        wceVar.F0(-488852351);
                        wceVar.A0(-292863671, stringProperty);
                        arrayList3 = arrayList2;
                        uexVarH0 = h0(feature2, true, u1sVar, z8, true, wceVar, ((i8 >> 3) & 7168) | 24624);
                        wceVar.w(false);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-488852351);
                        wceVar.A0(-292863671, stringProperty);
                        arrayList3 = arrayList2;
                        uexVarH0 = h0(feature2, true, u1sVar, z8, true, wceVar, ((i8 >> 3) & 7168) | 24624);
                        wceVar.w(false);
                        wceVar.w(false);
                    }
                    if (uexVarH0 != null) {
                        arrayList3.add(uexVarH0);
                    }
                    arrayList2 = arrayList3;
                    z8 = z8;
                    set = set;
                }
                boolean z110 = z8;
                wceVar.w(false);
                tfgVarC0 = isg.c0(CollectionsKt.s0(arrayList7, arrayList2));
                objO7 = wceVar.o0();
                if (objO7 == pk5Var2) {
                    objO7 = androidx.compose.runtime.b.d(tfgVarC0, vlfVar);
                    wceVar.R0(objO7);
                }
                uhlVar2 = (uhl) objO7;
                zH4 = wceVar.h(null);
                objO8 = wceVar.o0();
                if (zH4) {
                    objO8 = new xje("pois");
                    Unit unit15 = Unit.a;
                    wceVar.R0(objO8);
                } else {
                    objO8 = new xje("pois");
                    Unit unit16 = Unit.a;
                    wceVar.R0(objO8);
                }
                xjeVar = (xje) objO8;
                continuation = null;
                zH5 = wceVar.h(null);
                objO9 = wceVar.o0();
                if (zH5) {
                    objO9 = new xje("pois-selected");
                    Unit unit17 = Unit.a;
                    wceVar.R0(objO9);
                } else {
                    objO9 = new xje("pois-selected");
                    Unit unit18 = Unit.a;
                    wceVar.R0(objO9);
                }
                xjeVar2 = (xje) objO9;
                zH6 = wceVar.h(tfgVarC0) | wceVar.h(xjeVar) | wceVar.j(list5);
                objO10 = wceVar.o0();
                if (zH6) {
                    objO10 = new loq(tfgVarC0, xjeVar, list5, uhlVar2, null);
                    xjeVar3 = xjeVar;
                    wceVar.R0(objO10);
                } else {
                    objO10 = new loq(tfgVarC0, xjeVar, list5, uhlVar2, null);
                    xjeVar3 = xjeVar;
                    wceVar.R0(objO10);
                }
                f6j.b(tfgVarC0, (y3e) objO10, wceVar, 0);
                objO11 = wceVar.o0();
                obj = objO11;
                if (objO11 == pk5Var2) {
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.6792453f, 1.0f);
                    valueAnimatorOfFloat2.setDuration(300L);
                    wceVar.R0(valueAnimatorOfFloat2);
                    obj = valueAnimatorOfFloat2;
                }
                valueAnimator = (ValueAnimator) obj;
                objO12 = wceVar.o0();
                if (objO12 == pk5Var2) {
                    Object animatedValue2 = valueAnimator.getAnimatedValue();
                    animatedValue2.getClass();
                    objO12 = androidx.compose.runtime.b.d(Double.valueOf(((Float) animatedValue2).floatValue()), vlfVar);
                    wceVar.R0(objO12);
                }
                uhlVar3 = (uhl) objO12;
                zJ2 = wceVar.j(valueAnimator);
                objO13 = wceVar.o0();
                if (zJ2) {
                    objO13 = new agm((Object) valueAnimator, (Object) uhlVar3, (byte) 29);
                    wceVar.R0(objO13);
                } else {
                    objO13 = new agm((Object) valueAnimator, (Object) uhlVar3, (byte) 29);
                    wceVar.R0(objO13);
                }
                isg.f(valueAnimator, (Function1) objO13, wceVar);
                if (joqVar != null) {
                    lValueOf = Long.valueOf(joqVar.i);
                } else {
                    lValueOf = null;
                }
                if ((i8 & 896) == 256) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                zJ3 = z17 | wceVar.j(valueAnimator) | wceVar.h(xjeVar2);
                objO14 = wceVar.o0();
                if (zJ3) {
                    n4l n4lVar2 = new n4l(joqVar, valueAnimator, xjeVar2, continuation, HttpConstants.CR);
                    wceVar.R0(n4lVar2);
                    objO14 = n4lVar2;
                } else {
                    n4l n4lVar3 = new n4l(joqVar, valueAnimator, xjeVar2, continuation, HttpConstants.CR);
                    wceVar.R0(n4lVar3);
                    objO14 = n4lVar3;
                }
                isg.k(wceVar, lValueOf, (Function2) objO14);
                objO15 = wceVar.o0();
                if (objO15 == pk5Var2) {
                    objO15 = msh.OffTrail.getId();
                    wceVar.R0(objO15);
                }
                String str3 = (String) objO15;
                objD = d6e.d(830656548, -492369756, wceVar);
                if (objD == pk5Var2) {
                    objD = new cyx();
                    wceVar.R0(objD);
                }
                wceVar.w(false);
                cyx cyxVar3 = (cyx) objD;
                ((nqw) cyxVar3.e).setValue(new peg(e78.y(p9d.Id.getKey()), null));
                cyxVar3.b(t7g.h);
                y4c y4cVar11 = new y4c("step");
                y4cVar11.n();
                y4c y4cVar12 = new y4c("case");
                y4cVar12.d(new v3q((byte) 26));
                jg3.l(p9d.Name, y4cVar12, "");
                Unit unit19 = Unit.a;
                y4cVar11.b.add(y4cVar12.c());
                y4cVar11.g(8L);
                y4cVar11.e(p9d.Name.getKey());
                Unit unit20 = Unit.a;
                Unit unit21 = Unit.a;
                ((nqw) cyxVar3.z).setValue(new sud((Value) y4cVar11.c()));
                ((nqw) cyxVar3.b).setValue(new lg3(z16));
                ((nqw) cyxVar3.d).setValue(new lg3(z16));
                b5c[] b5cVarArr4 = {e78.y(p9d.Selected.getKey())};
                y4c y4cVar13 = new y4c("!");
                y4cVar13.a(b5cVarArr4[0]);
                b5c b5cVarC6 = y4cVar13.c();
                b5c b5cVarC7 = e78.C("key_prioritized");
                b5c b5cVarC8 = e78.C("key_on_trail");
                y4c y4cVar14 = new y4c("step");
                y4cVar14.n();
                y4cVar14.j(false);
                y4cVar14.g(4L);
                y4cVar14.k(new v3q((byte) 25));
                Unit unit22 = Unit.a;
                y4cVar14.g(8L);
                y4cVar14.k(new v3q((byte) 23));
                Unit unit23 = Unit.a;
                y4cVar14.g(15L);
                y4cVar14.j(true);
                Unit unit24 = Unit.a;
                Pair pair2 = new Pair(b5cVarC8, y4cVar14.c());
                b5c b5cVarC9 = e78.C("key_off_trail");
                if (z16) {
                    b5cVarC = new b5c(true);
                } else {
                    y4c y4cVar15 = new y4c("step");
                    y4cVar15.n();
                    y4c y4cVar16 = new y4c("<");
                    y4cVar16.e("key_index");
                    y4cVar16.g(10L);
                    Unit unit25 = Unit.a;
                    y4cVar15.b.add(y4cVar16.c());
                    y4cVar15.g(4L);
                    y4cVar15.k(new v3q((byte) 24));
                    Unit unit110 = Unit.a;
                    y4cVar15.g(15L);
                    y4cVar15.j(true);
                    b5cVarC = y4cVar15.c();
                }
                b5cVarArr = new b5c[]{b5cVarC7, e78.S(new Pair[]{pair2, new Pair(b5cVarC9, b5cVarC)}, new b5c(false))};
                y4cVar = new y4c("any");
                while (i10 < 2) {
                    y4cVar.a(b5cVarArr[i10]);
                }
                ((nqw) cyxVar3.U0).setValue(new lyc((Value) e78.g(b5cVarC6, y4cVar.c())));
                ((nqw) cyxVar3.t).setValue(new rl9((Value) e78.S(new Pair[]{new Pair(e78.y(p9d.Selected.getKey()), new b5c(Long.MIN_VALUE))}, e78.y(p9d.Priority.getKey()))));
                yhy yhyVar2 = yhy.g;
                cyxVar3.c(yhyVar2);
                qoq.a.getClass();
                long j3 = noq.c;
                ((nqw) cyxVar3.x0).setValue(new s05(j3));
                long j4 = noq.d;
                ((nqw) cyxVar3.E0).setValue(new s05(j4));
                ((nqw) cyxVar3.H0).setValue(new rl9(2.0d));
                ((nqw) cyxVar3.P).setValue(new rl9(13.0d));
                ((nqw) cyxVar3.A).setValue(new cdx(a.c("AllTrails Aeonik Medium")));
                ((nqw) cyxVar3.I).setValue(new ml9(noq.b));
                ((nqw) cyxVar3.J).setValue(new lg3(z16));
                Unit unit111 = Unit.a;
                e9j.z(xjeVar3, str3, cyxVar3, wceVar, 56);
                wceVar.w(false);
                objO16 = wceVar.o0();
                if (objO16 == pk5Var2) {
                    objO16 = msh.Selected.getId();
                    wceVar.R0(objO16);
                }
                String str4 = (String) objO16;
                objD2 = d6e.d(830656548, -492369756, wceVar);
                if (objD2 == pk5Var2) {
                    objD2 = new cyx();
                    wceVar.R0(objD2);
                }
                wceVar.w(false);
                cyx cyxVar4 = (cyx) objD2;
                b5cVarArr2 = new b5c[]{e78.y(p9d.Id.getKey()), new b5c("-selected")};
                y4cVar2 = new y4c("concat");
                while (i11 < 2) {
                    y4cVar2.a(b5cVarArr2[i11]);
                }
                ((nqw) cyxVar4.e).setValue(new peg(y4cVar2.c(), null));
                ((nqw) cyxVar4.m).setValue(new rl9(((Number) uhlVar3.getValue()).doubleValue()));
                cyxVar4.b(t7g.h);
                ((nqw) cyxVar4.d).setValue(new lg3(z16));
                y4c y4cVar17 = new y4c("step");
                y4cVar17.n();
                y4c y4cVar18 = new y4c("case");
                y4cVar18.d(new v3q((byte) 26));
                jg3.l(p9d.Name, y4cVar18, "");
                Unit unit112 = Unit.a;
                y4cVar17.b.add(y4cVar18.c());
                y4cVar17.g(8L);
                y4cVar17.e(p9d.Name.getKey());
                Unit unit113 = Unit.a;
                Unit unit114 = Unit.a;
                ((nqw) cyxVar4.z).setValue(new sud((Value) y4cVar17.c()));
                cyxVar4.c(yhyVar2);
                ((nqw) cyxVar4.x0).setValue(new s05(j3));
                ((nqw) cyxVar4.E0).setValue(new s05(j4));
                ((nqw) cyxVar4.H0).setValue(new rl9(2.0d));
                ((nqw) cyxVar4.P).setValue(new rl9(13.0d));
                ((nqw) cyxVar4.A).setValue(new cdx(a.c("AllTrails Aeonik Medium")));
                ((nqw) cyxVar4.B).setValue(new lg3(z16));
                e9j.z(xjeVar2, str4, cyxVar4, wceVar, 56);
                wceVar.w(false);
                z6 = z16;
                z7 = z110;
            } else {
                wceVar.w0();
                z6 = z3;
                z7 = z4;
            }
            lqqVar2 = lqqVar;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new mfp(list, list2, joqVar, z6, z7, lqqVar2, i, i2);
            }
        }
        i12 |= 3072;
        z3 = z;
        i3 = i2 & 16;
        if (i3 != 0) {
            if ((i & 24576) == 0) {
                z4 = z2;
                if (wceVar.i(z4)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                i12 |= i4;
            }
            i5 = i2 & 32;
            if (i5 != 0) {
                i7 = i12 | 196608;
            } else {
                if (lqqVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = lqqVar.ordinal();
                }
                if (wceVar.f(iOrdinal)) {
                    i6 = 131072;
                } else {
                    i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i7 = i12 | i6;
            }
            i8 = i7;
            if ((74899 & i8) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i8 & 1, z5)) {
                if (i13 != 0) {
                    z3 = false;
                }
                if (i3 != 0) {
                    z8 = true;
                } else {
                    z8 = z4;
                }
                if (i5 != 0) {
                    lqqVar3 = null;
                } else {
                    lqqVar3 = lqqVar;
                }
                if ((i8 & 14) != 4) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                i9 = 458752 & i8;
                if (i9 == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z9 | z10;
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (z11) {
                    objO0 = f0(list, true, lqqVar3);
                    wceVar.R0(objO0);
                } else {
                    objO0 = f0(list, true, lqqVar3);
                    wceVar.R0(objO0);
                }
                list3 = (List) objO0;
                if ((i8 & SyslogConstants.LOG_ALERT) != 32) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (i9 == 131072) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = z12 | z13;
                objO1 = wceVar.o0();
                if (z14) {
                    objO1 = f0(list2, false, lqqVar3);
                    wceVar.R0(objO1);
                } else {
                    objO1 = f0(list2, false, lqqVar3);
                    wceVar.R0(objO1);
                }
                list4 = (List) objO1;
                zH = wceVar.h(list3) | wceVar.h(list4);
                objO2 = wceVar.o0();
                if (zH) {
                    objO2 = CollectionsKt.s0(list3, list4);
                    wceVar.R0(objO2);
                } else {
                    objO2 = CollectionsKt.s0(list3, list4);
                    wceVar.R0(objO2);
                }
                list5 = (List) objO2;
                context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
                zH2 = wceVar.h(context);
                objO3 = wceVar.o0();
                if (zH2) {
                    u1s u1sVarD4 = ofj.D(context);
                    u1sVarD4.getClass();
                    dr5 dr5Var4 = new dr5(u1sVarD4);
                    dr5Var4.b(false);
                    objO3 = dr5Var4.a();
                    wceVar.R0(objO3);
                } else {
                    u1s u1sVarD5 = ofj.D(context);
                    u1sVarD5.getClass();
                    dr5 dr5Var5 = new dr5(u1sVarD5);
                    dr5Var5.b(false);
                    objO3 = dr5Var5.a();
                    wceVar.R0(objO3);
                }
                u1sVar = (u1s) objO3;
                ptvVar = new ptv();
                it = list.iterator();
                while (it.hasNext()) {
                    ptvVar.add(Long.valueOf(((joq) it.next()).i));
                }
                while (it2.hasNext()) {
                    ptvVar.add(Long.valueOf(((joq) it2.next()).i));
                }
                ptvVarA = luv.a(ptvVar);
                wceVar.F0(-968030630);
                if (z8) {
                    set = jaa.b;
                    z15 = false;
                } else {
                    zH3 = wceVar.h(ptvVarA);
                    objO4 = wceVar.o0();
                    if (zH3) {
                        objO4 = androidx.compose.runtime.b.d(jaa.b, vlfVar);
                        wceVar.R0(objO4);
                    } else {
                        objO4 = androidx.compose.runtime.b.d(jaa.b, vlfVar);
                        wceVar.R0(objO4);
                    }
                    uhlVar = (uhl) objO4;
                    objO5 = wceVar.o0();
                    if (objO5 == pk5Var) {
                        objO5 = isg.y(h.b, wceVar);
                        wceVar.R0(objO5);
                    }
                    to6Var = (to6) objO5;
                    zJ = wceVar.j(to6Var) | wceVar.h(uhlVar);
                    objO6 = wceVar.o0();
                    if (zJ) {
                        objO6 = new clo(to6Var, uhlVar, (byte) 18);
                        wceVar.R0(objO6);
                    } else {
                        objO6 = new clo(to6Var, uhlVar, (byte) 18);
                        wceVar.R0(objO6);
                    }
                    z15 = false;
                    wv7.h(ptvVarA, (Function2) objO6, wceVar, 0);
                    set = (Set) uhlVar.getValue();
                }
                wceVar.w(z15);
                if (joqVar != null) {
                    strValueOf = String.valueOf(joqVar.i);
                } else {
                    strValueOf = null;
                }
                wceVar.F0(132792022);
                list6 = list5;
                arrayList = new ArrayList(jz4.q(10, list6));
                while (r16.hasNext()) {
                    stringProperty2 = feature.getStringProperty(p9d.Id.getKey());
                    ArrayList arrayList8 = arrayList;
                    wceVar.A0(549341892, stringProperty2);
                    if (set.contains(stringProperty2)) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    uex uexVarH3 = h0(feature, false, u1sVar, z8, z18, wceVar, ((i8 >> 3) & 7168) | 48);
                    wceVar.w(false);
                    arrayList8.add(uexVarH3);
                    z3 = z3;
                    arrayList = arrayList8;
                    pk5Var = pk5Var;
                    list6 = list6;
                    lqqVar3 = lqqVar3;
                }
                z16 = z3;
                List<Feature> list9 = list6;
                lqqVar = lqqVar3;
                ArrayList arrayList9 = arrayList;
                pk5Var2 = pk5Var;
                wceVar.w(false);
                wceVar.F0(132810334);
                arrayList2 = new ArrayList();
                while (r16.hasNext()) {
                    stringProperty = feature2.getStringProperty(p9d.Id.getKey());
                    if (set.contains(stringProperty)) {
                        wceVar.F0(-488852351);
                        wceVar.A0(-292863671, stringProperty);
                        arrayList3 = arrayList2;
                        uexVarH0 = h0(feature2, true, u1sVar, z8, true, wceVar, ((i8 >> 3) & 7168) | 24624);
                        wceVar.w(false);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-488852351);
                        wceVar.A0(-292863671, stringProperty);
                        arrayList3 = arrayList2;
                        uexVarH0 = h0(feature2, true, u1sVar, z8, true, wceVar, ((i8 >> 3) & 7168) | 24624);
                        wceVar.w(false);
                        wceVar.w(false);
                    }
                    if (uexVarH0 != null) {
                        arrayList3.add(uexVarH0);
                    }
                    arrayList2 = arrayList3;
                    z8 = z8;
                    set = set;
                }
                boolean z111 = z8;
                wceVar.w(false);
                tfgVarC0 = isg.c0(CollectionsKt.s0(arrayList9, arrayList2));
                objO7 = wceVar.o0();
                if (objO7 == pk5Var2) {
                    objO7 = androidx.compose.runtime.b.d(tfgVarC0, vlfVar);
                    wceVar.R0(objO7);
                }
                uhlVar2 = (uhl) objO7;
                zH4 = wceVar.h(null);
                objO8 = wceVar.o0();
                if (zH4) {
                    objO8 = new xje("pois");
                    Unit unit115 = Unit.a;
                    wceVar.R0(objO8);
                } else {
                    objO8 = new xje("pois");
                    Unit unit116 = Unit.a;
                    wceVar.R0(objO8);
                }
                xjeVar = (xje) objO8;
                continuation = null;
                zH5 = wceVar.h(null);
                objO9 = wceVar.o0();
                if (zH5) {
                    objO9 = new xje("pois-selected");
                    Unit unit117 = Unit.a;
                    wceVar.R0(objO9);
                } else {
                    objO9 = new xje("pois-selected");
                    Unit unit118 = Unit.a;
                    wceVar.R0(objO9);
                }
                xjeVar2 = (xje) objO9;
                zH6 = wceVar.h(tfgVarC0) | wceVar.h(xjeVar) | wceVar.j(list5);
                objO10 = wceVar.o0();
                if (zH6) {
                    objO10 = new loq(tfgVarC0, xjeVar, list5, uhlVar2, null);
                    xjeVar3 = xjeVar;
                    wceVar.R0(objO10);
                } else {
                    objO10 = new loq(tfgVarC0, xjeVar, list5, uhlVar2, null);
                    xjeVar3 = xjeVar;
                    wceVar.R0(objO10);
                }
                f6j.b(tfgVarC0, (y3e) objO10, wceVar, 0);
                objO11 = wceVar.o0();
                obj = objO11;
                if (objO11 == pk5Var2) {
                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.6792453f, 1.0f);
                    valueAnimatorOfFloat3.setDuration(300L);
                    wceVar.R0(valueAnimatorOfFloat3);
                    obj = valueAnimatorOfFloat3;
                }
                valueAnimator = (ValueAnimator) obj;
                objO12 = wceVar.o0();
                if (objO12 == pk5Var2) {
                    Object animatedValue3 = valueAnimator.getAnimatedValue();
                    animatedValue3.getClass();
                    objO12 = androidx.compose.runtime.b.d(Double.valueOf(((Float) animatedValue3).floatValue()), vlfVar);
                    wceVar.R0(objO12);
                }
                uhlVar3 = (uhl) objO12;
                zJ2 = wceVar.j(valueAnimator);
                objO13 = wceVar.o0();
                if (zJ2) {
                    objO13 = new agm((Object) valueAnimator, (Object) uhlVar3, (byte) 29);
                    wceVar.R0(objO13);
                } else {
                    objO13 = new agm((Object) valueAnimator, (Object) uhlVar3, (byte) 29);
                    wceVar.R0(objO13);
                }
                isg.f(valueAnimator, (Function1) objO13, wceVar);
                if (joqVar != null) {
                    lValueOf = Long.valueOf(joqVar.i);
                } else {
                    lValueOf = null;
                }
                if ((i8 & 896) == 256) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                zJ3 = z17 | wceVar.j(valueAnimator) | wceVar.h(xjeVar2);
                objO14 = wceVar.o0();
                if (zJ3) {
                    n4l n4lVar4 = new n4l(joqVar, valueAnimator, xjeVar2, continuation, HttpConstants.CR);
                    wceVar.R0(n4lVar4);
                    objO14 = n4lVar4;
                } else {
                    n4l n4lVar5 = new n4l(joqVar, valueAnimator, xjeVar2, continuation, HttpConstants.CR);
                    wceVar.R0(n4lVar5);
                    objO14 = n4lVar5;
                }
                isg.k(wceVar, lValueOf, (Function2) objO14);
                objO15 = wceVar.o0();
                if (objO15 == pk5Var2) {
                    objO15 = msh.OffTrail.getId();
                    wceVar.R0(objO15);
                }
                String str5 = (String) objO15;
                objD = d6e.d(830656548, -492369756, wceVar);
                if (objD == pk5Var2) {
                    objD = new cyx();
                    wceVar.R0(objD);
                }
                wceVar.w(false);
                cyx cyxVar5 = (cyx) objD;
                ((nqw) cyxVar5.e).setValue(new peg(e78.y(p9d.Id.getKey()), null));
                cyxVar5.b(t7g.h);
                y4c y4cVar19 = new y4c("step");
                y4cVar19.n();
                y4c y4cVar110 = new y4c("case");
                y4cVar110.d(new v3q((byte) 26));
                jg3.l(p9d.Name, y4cVar110, "");
                Unit unit119 = Unit.a;
                y4cVar19.b.add(y4cVar110.c());
                y4cVar19.g(8L);
                y4cVar19.e(p9d.Name.getKey());
                Unit unit26 = Unit.a;
                Unit unit27 = Unit.a;
                ((nqw) cyxVar5.z).setValue(new sud((Value) y4cVar19.c()));
                ((nqw) cyxVar5.b).setValue(new lg3(z16));
                ((nqw) cyxVar5.d).setValue(new lg3(z16));
                b5c[] b5cVarArr5 = {e78.y(p9d.Selected.getKey())};
                y4c y4cVar111 = new y4c("!");
                y4cVar111.a(b5cVarArr5[0]);
                b5c b5cVarC10 = y4cVar111.c();
                b5c b5cVarC11 = e78.C("key_prioritized");
                b5c b5cVarC12 = e78.C("key_on_trail");
                y4c y4cVar112 = new y4c("step");
                y4cVar112.n();
                y4cVar112.j(false);
                y4cVar112.g(4L);
                y4cVar112.k(new v3q((byte) 25));
                Unit unit28 = Unit.a;
                y4cVar112.g(8L);
                y4cVar112.k(new v3q((byte) 23));
                Unit unit29 = Unit.a;
                y4cVar112.g(15L);
                y4cVar112.j(true);
                Unit unit210 = Unit.a;
                Pair pair3 = new Pair(b5cVarC12, y4cVar112.c());
                b5c b5cVarC13 = e78.C("key_off_trail");
                if (z16) {
                    b5cVarC = new b5c(true);
                } else {
                    y4c y4cVar113 = new y4c("step");
                    y4cVar113.n();
                    y4c y4cVar114 = new y4c("<");
                    y4cVar114.e("key_index");
                    y4cVar114.g(10L);
                    Unit unit211 = Unit.a;
                    y4cVar113.b.add(y4cVar114.c());
                    y4cVar113.g(4L);
                    y4cVar113.k(new v3q((byte) 24));
                    Unit unit1110 = Unit.a;
                    y4cVar113.g(15L);
                    y4cVar113.j(true);
                    b5cVarC = y4cVar113.c();
                }
                b5cVarArr = new b5c[]{b5cVarC11, e78.S(new Pair[]{pair3, new Pair(b5cVarC13, b5cVarC)}, new b5c(false))};
                y4cVar = new y4c("any");
                while (i10 < 2) {
                    y4cVar.a(b5cVarArr[i10]);
                }
                ((nqw) cyxVar5.U0).setValue(new lyc((Value) e78.g(b5cVarC10, y4cVar.c())));
                ((nqw) cyxVar5.t).setValue(new rl9((Value) e78.S(new Pair[]{new Pair(e78.y(p9d.Selected.getKey()), new b5c(Long.MIN_VALUE))}, e78.y(p9d.Priority.getKey()))));
                yhy yhyVar3 = yhy.g;
                cyxVar5.c(yhyVar3);
                qoq.a.getClass();
                long j5 = noq.c;
                ((nqw) cyxVar5.x0).setValue(new s05(j5));
                long j6 = noq.d;
                ((nqw) cyxVar5.E0).setValue(new s05(j6));
                ((nqw) cyxVar5.H0).setValue(new rl9(2.0d));
                ((nqw) cyxVar5.P).setValue(new rl9(13.0d));
                ((nqw) cyxVar5.A).setValue(new cdx(a.c("AllTrails Aeonik Medium")));
                ((nqw) cyxVar5.I).setValue(new ml9(noq.b));
                ((nqw) cyxVar5.J).setValue(new lg3(z16));
                Unit unit1111 = Unit.a;
                e9j.z(xjeVar3, str5, cyxVar5, wceVar, 56);
                wceVar.w(false);
                objO16 = wceVar.o0();
                if (objO16 == pk5Var2) {
                    objO16 = msh.Selected.getId();
                    wceVar.R0(objO16);
                }
                String str6 = (String) objO16;
                objD2 = d6e.d(830656548, -492369756, wceVar);
                if (objD2 == pk5Var2) {
                    objD2 = new cyx();
                    wceVar.R0(objD2);
                }
                wceVar.w(false);
                cyx cyxVar6 = (cyx) objD2;
                b5cVarArr2 = new b5c[]{e78.y(p9d.Id.getKey()), new b5c("-selected")};
                y4cVar2 = new y4c("concat");
                while (i11 < 2) {
                    y4cVar2.a(b5cVarArr2[i11]);
                }
                ((nqw) cyxVar6.e).setValue(new peg(y4cVar2.c(), null));
                ((nqw) cyxVar6.m).setValue(new rl9(((Number) uhlVar3.getValue()).doubleValue()));
                cyxVar6.b(t7g.h);
                ((nqw) cyxVar6.d).setValue(new lg3(z16));
                y4c y4cVar115 = new y4c("step");
                y4cVar115.n();
                y4c y4cVar116 = new y4c("case");
                y4cVar116.d(new v3q((byte) 26));
                jg3.l(p9d.Name, y4cVar116, "");
                Unit unit1112 = Unit.a;
                y4cVar115.b.add(y4cVar116.c());
                y4cVar115.g(8L);
                y4cVar115.e(p9d.Name.getKey());
                Unit unit1113 = Unit.a;
                Unit unit1114 = Unit.a;
                ((nqw) cyxVar6.z).setValue(new sud((Value) y4cVar115.c()));
                cyxVar6.c(yhyVar3);
                ((nqw) cyxVar6.x0).setValue(new s05(j5));
                ((nqw) cyxVar6.E0).setValue(new s05(j6));
                ((nqw) cyxVar6.H0).setValue(new rl9(2.0d));
                ((nqw) cyxVar6.P).setValue(new rl9(13.0d));
                ((nqw) cyxVar6.A).setValue(new cdx(a.c("AllTrails Aeonik Medium")));
                ((nqw) cyxVar6.B).setValue(new lg3(z16));
                e9j.z(xjeVar2, str6, cyxVar6, wceVar, 56);
                wceVar.w(false);
                z6 = z16;
                z7 = z111;
            } else {
                wceVar.w0();
                z6 = z3;
                z7 = z4;
            }
            lqqVar2 = lqqVar;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new mfp(list, list2, joqVar, z6, z7, lqqVar2, i, i2);
            }
        }
        i12 |= 24576;
        z4 = z2;
        i5 = i2 & 32;
        if (i5 != 0) {
            i7 = i12 | 196608;
        } else {
            if (lqqVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = lqqVar.ordinal();
            }
            if (wceVar.f(iOrdinal)) {
                i6 = 131072;
            } else {
                i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i7 = i12 | i6;
        }
        i8 = i7;
        if ((74899 & i8) != 74898) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (wceVar.t0(i8 & 1, z5)) {
            if (i13 != 0) {
                z3 = false;
            }
            if (i3 != 0) {
                z8 = true;
            } else {
                z8 = z4;
            }
            if (i5 != 0) {
                lqqVar3 = null;
            } else {
                lqqVar3 = lqqVar;
            }
            if ((i8 & 14) != 4) {
                z9 = false;
            } else {
                z9 = true;
            }
            i9 = 458752 & i8;
            if (i9 == 131072) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = z9 | z10;
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (z11) {
                objO0 = f0(list, true, lqqVar3);
                wceVar.R0(objO0);
            } else {
                objO0 = f0(list, true, lqqVar3);
                wceVar.R0(objO0);
            }
            list3 = (List) objO0;
            if ((i8 & SyslogConstants.LOG_ALERT) != 32) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (i9 == 131072) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = z12 | z13;
            objO1 = wceVar.o0();
            if (z14) {
                objO1 = f0(list2, false, lqqVar3);
                wceVar.R0(objO1);
            } else {
                objO1 = f0(list2, false, lqqVar3);
                wceVar.R0(objO1);
            }
            list4 = (List) objO1;
            zH = wceVar.h(list3) | wceVar.h(list4);
            objO2 = wceVar.o0();
            if (zH) {
                objO2 = CollectionsKt.s0(list3, list4);
                wceVar.R0(objO2);
            } else {
                objO2 = CollectionsKt.s0(list3, list4);
                wceVar.R0(objO2);
            }
            list5 = (List) objO2;
            context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            zH2 = wceVar.h(context);
            objO3 = wceVar.o0();
            if (zH2) {
                u1s u1sVarD6 = ofj.D(context);
                u1sVarD6.getClass();
                dr5 dr5Var6 = new dr5(u1sVarD6);
                dr5Var6.b(false);
                objO3 = dr5Var6.a();
                wceVar.R0(objO3);
            } else {
                u1s u1sVarD7 = ofj.D(context);
                u1sVarD7.getClass();
                dr5 dr5Var7 = new dr5(u1sVarD7);
                dr5Var7.b(false);
                objO3 = dr5Var7.a();
                wceVar.R0(objO3);
            }
            u1sVar = (u1s) objO3;
            ptvVar = new ptv();
            it = list.iterator();
            while (it.hasNext()) {
                ptvVar.add(Long.valueOf(((joq) it.next()).i));
            }
            while (it2.hasNext()) {
                ptvVar.add(Long.valueOf(((joq) it2.next()).i));
            }
            ptvVarA = luv.a(ptvVar);
            wceVar.F0(-968030630);
            if (z8) {
                set = jaa.b;
                z15 = false;
            } else {
                zH3 = wceVar.h(ptvVarA);
                objO4 = wceVar.o0();
                if (zH3) {
                    objO4 = androidx.compose.runtime.b.d(jaa.b, vlfVar);
                    wceVar.R0(objO4);
                } else {
                    objO4 = androidx.compose.runtime.b.d(jaa.b, vlfVar);
                    wceVar.R0(objO4);
                }
                uhlVar = (uhl) objO4;
                objO5 = wceVar.o0();
                if (objO5 == pk5Var) {
                    objO5 = isg.y(h.b, wceVar);
                    wceVar.R0(objO5);
                }
                to6Var = (to6) objO5;
                zJ = wceVar.j(to6Var) | wceVar.h(uhlVar);
                objO6 = wceVar.o0();
                if (zJ) {
                    objO6 = new clo(to6Var, uhlVar, (byte) 18);
                    wceVar.R0(objO6);
                } else {
                    objO6 = new clo(to6Var, uhlVar, (byte) 18);
                    wceVar.R0(objO6);
                }
                z15 = false;
                wv7.h(ptvVarA, (Function2) objO6, wceVar, 0);
                set = (Set) uhlVar.getValue();
            }
            wceVar.w(z15);
            if (joqVar != null) {
                strValueOf = String.valueOf(joqVar.i);
            } else {
                strValueOf = null;
            }
            wceVar.F0(132792022);
            list6 = list5;
            arrayList = new ArrayList(jz4.q(10, list6));
            while (r16.hasNext()) {
                stringProperty2 = feature.getStringProperty(p9d.Id.getKey());
                ArrayList arrayList10 = arrayList;
                wceVar.A0(549341892, stringProperty2);
                if (set.contains(stringProperty2)) {
                    z18 = true;
                } else {
                    z18 = true;
                }
                uex uexVarH4 = h0(feature, false, u1sVar, z8, z18, wceVar, ((i8 >> 3) & 7168) | 48);
                wceVar.w(false);
                arrayList10.add(uexVarH4);
                z3 = z3;
                arrayList = arrayList10;
                pk5Var = pk5Var;
                list6 = list6;
                lqqVar3 = lqqVar3;
            }
            z16 = z3;
            List<Feature> list10 = list6;
            lqqVar = lqqVar3;
            ArrayList arrayList11 = arrayList;
            pk5Var2 = pk5Var;
            wceVar.w(false);
            wceVar.F0(132810334);
            arrayList2 = new ArrayList();
            while (r16.hasNext()) {
                stringProperty = feature2.getStringProperty(p9d.Id.getKey());
                if (set.contains(stringProperty)) {
                    wceVar.F0(-488852351);
                    wceVar.A0(-292863671, stringProperty);
                    arrayList3 = arrayList2;
                    uexVarH0 = h0(feature2, true, u1sVar, z8, true, wceVar, ((i8 >> 3) & 7168) | 24624);
                    wceVar.w(false);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-488852351);
                    wceVar.A0(-292863671, stringProperty);
                    arrayList3 = arrayList2;
                    uexVarH0 = h0(feature2, true, u1sVar, z8, true, wceVar, ((i8 >> 3) & 7168) | 24624);
                    wceVar.w(false);
                    wceVar.w(false);
                }
                if (uexVarH0 != null) {
                    arrayList3.add(uexVarH0);
                }
                arrayList2 = arrayList3;
                z8 = z8;
                set = set;
            }
            boolean z112 = z8;
            wceVar.w(false);
            tfgVarC0 = isg.c0(CollectionsKt.s0(arrayList11, arrayList2));
            objO7 = wceVar.o0();
            if (objO7 == pk5Var2) {
                objO7 = androidx.compose.runtime.b.d(tfgVarC0, vlfVar);
                wceVar.R0(objO7);
            }
            uhlVar2 = (uhl) objO7;
            zH4 = wceVar.h(null);
            objO8 = wceVar.o0();
            if (zH4) {
                objO8 = new xje("pois");
                Unit unit1115 = Unit.a;
                wceVar.R0(objO8);
            } else {
                objO8 = new xje("pois");
                Unit unit1116 = Unit.a;
                wceVar.R0(objO8);
            }
            xjeVar = (xje) objO8;
            continuation = null;
            zH5 = wceVar.h(null);
            objO9 = wceVar.o0();
            if (zH5) {
                objO9 = new xje("pois-selected");
                Unit unit1117 = Unit.a;
                wceVar.R0(objO9);
            } else {
                objO9 = new xje("pois-selected");
                Unit unit1118 = Unit.a;
                wceVar.R0(objO9);
            }
            xjeVar2 = (xje) objO9;
            zH6 = wceVar.h(tfgVarC0) | wceVar.h(xjeVar) | wceVar.j(list5);
            objO10 = wceVar.o0();
            if (zH6) {
                objO10 = new loq(tfgVarC0, xjeVar, list5, uhlVar2, null);
                xjeVar3 = xjeVar;
                wceVar.R0(objO10);
            } else {
                objO10 = new loq(tfgVarC0, xjeVar, list5, uhlVar2, null);
                xjeVar3 = xjeVar;
                wceVar.R0(objO10);
            }
            f6j.b(tfgVarC0, (y3e) objO10, wceVar, 0);
            objO11 = wceVar.o0();
            obj = objO11;
            if (objO11 == pk5Var2) {
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.6792453f, 1.0f);
                valueAnimatorOfFloat4.setDuration(300L);
                wceVar.R0(valueAnimatorOfFloat4);
                obj = valueAnimatorOfFloat4;
            }
            valueAnimator = (ValueAnimator) obj;
            objO12 = wceVar.o0();
            if (objO12 == pk5Var2) {
                Object animatedValue4 = valueAnimator.getAnimatedValue();
                animatedValue4.getClass();
                objO12 = androidx.compose.runtime.b.d(Double.valueOf(((Float) animatedValue4).floatValue()), vlfVar);
                wceVar.R0(objO12);
            }
            uhlVar3 = (uhl) objO12;
            zJ2 = wceVar.j(valueAnimator);
            objO13 = wceVar.o0();
            if (zJ2) {
                objO13 = new agm((Object) valueAnimator, (Object) uhlVar3, (byte) 29);
                wceVar.R0(objO13);
            } else {
                objO13 = new agm((Object) valueAnimator, (Object) uhlVar3, (byte) 29);
                wceVar.R0(objO13);
            }
            isg.f(valueAnimator, (Function1) objO13, wceVar);
            if (joqVar != null) {
                lValueOf = Long.valueOf(joqVar.i);
            } else {
                lValueOf = null;
            }
            if ((i8 & 896) == 256) {
                z17 = true;
            } else {
                z17 = false;
            }
            zJ3 = z17 | wceVar.j(valueAnimator) | wceVar.h(xjeVar2);
            objO14 = wceVar.o0();
            if (zJ3) {
                n4l n4lVar6 = new n4l(joqVar, valueAnimator, xjeVar2, continuation, HttpConstants.CR);
                wceVar.R0(n4lVar6);
                objO14 = n4lVar6;
            } else {
                n4l n4lVar7 = new n4l(joqVar, valueAnimator, xjeVar2, continuation, HttpConstants.CR);
                wceVar.R0(n4lVar7);
                objO14 = n4lVar7;
            }
            isg.k(wceVar, lValueOf, (Function2) objO14);
            objO15 = wceVar.o0();
            if (objO15 == pk5Var2) {
                objO15 = msh.OffTrail.getId();
                wceVar.R0(objO15);
            }
            String str7 = (String) objO15;
            objD = d6e.d(830656548, -492369756, wceVar);
            if (objD == pk5Var2) {
                objD = new cyx();
                wceVar.R0(objD);
            }
            wceVar.w(false);
            cyx cyxVar7 = (cyx) objD;
            ((nqw) cyxVar7.e).setValue(new peg(e78.y(p9d.Id.getKey()), null));
            cyxVar7.b(t7g.h);
            y4c y4cVar117 = new y4c("step");
            y4cVar117.n();
            y4c y4cVar118 = new y4c("case");
            y4cVar118.d(new v3q((byte) 26));
            jg3.l(p9d.Name, y4cVar118, "");
            Unit unit1119 = Unit.a;
            y4cVar117.b.add(y4cVar118.c());
            y4cVar117.g(8L);
            y4cVar117.e(p9d.Name.getKey());
            Unit unit212 = Unit.a;
            Unit unit213 = Unit.a;
            ((nqw) cyxVar7.z).setValue(new sud((Value) y4cVar117.c()));
            ((nqw) cyxVar7.b).setValue(new lg3(z16));
            ((nqw) cyxVar7.d).setValue(new lg3(z16));
            b5c[] b5cVarArr6 = {e78.y(p9d.Selected.getKey())};
            y4c y4cVar119 = new y4c("!");
            y4cVar119.a(b5cVarArr6[0]);
            b5c b5cVarC14 = y4cVar119.c();
            b5c b5cVarC15 = e78.C("key_prioritized");
            b5c b5cVarC16 = e78.C("key_on_trail");
            y4c y4cVar1110 = new y4c("step");
            y4cVar1110.n();
            y4cVar1110.j(false);
            y4cVar1110.g(4L);
            y4cVar1110.k(new v3q((byte) 25));
            Unit unit214 = Unit.a;
            y4cVar1110.g(8L);
            y4cVar1110.k(new v3q((byte) 23));
            Unit unit215 = Unit.a;
            y4cVar1110.g(15L);
            y4cVar1110.j(true);
            Unit unit216 = Unit.a;
            Pair pair4 = new Pair(b5cVarC16, y4cVar1110.c());
            b5c b5cVarC17 = e78.C("key_off_trail");
            if (z16) {
                b5cVarC = new b5c(true);
            } else {
                y4c y4cVar1111 = new y4c("step");
                y4cVar1111.n();
                y4c y4cVar1112 = new y4c("<");
                y4cVar1112.e("key_index");
                y4cVar1112.g(10L);
                Unit unit217 = Unit.a;
                y4cVar1111.b.add(y4cVar1112.c());
                y4cVar1111.g(4L);
                y4cVar1111.k(new v3q((byte) 24));
                Unit unit11110 = Unit.a;
                y4cVar1111.g(15L);
                y4cVar1111.j(true);
                b5cVarC = y4cVar1111.c();
            }
            b5cVarArr = new b5c[]{b5cVarC15, e78.S(new Pair[]{pair4, new Pair(b5cVarC17, b5cVarC)}, new b5c(false))};
            y4cVar = new y4c("any");
            while (i10 < 2) {
                y4cVar.a(b5cVarArr[i10]);
            }
            ((nqw) cyxVar7.U0).setValue(new lyc((Value) e78.g(b5cVarC14, y4cVar.c())));
            ((nqw) cyxVar7.t).setValue(new rl9((Value) e78.S(new Pair[]{new Pair(e78.y(p9d.Selected.getKey()), new b5c(Long.MIN_VALUE))}, e78.y(p9d.Priority.getKey()))));
            yhy yhyVar4 = yhy.g;
            cyxVar7.c(yhyVar4);
            qoq.a.getClass();
            long j7 = noq.c;
            ((nqw) cyxVar7.x0).setValue(new s05(j7));
            long j8 = noq.d;
            ((nqw) cyxVar7.E0).setValue(new s05(j8));
            ((nqw) cyxVar7.H0).setValue(new rl9(2.0d));
            ((nqw) cyxVar7.P).setValue(new rl9(13.0d));
            ((nqw) cyxVar7.A).setValue(new cdx(a.c("AllTrails Aeonik Medium")));
            ((nqw) cyxVar7.I).setValue(new ml9(noq.b));
            ((nqw) cyxVar7.J).setValue(new lg3(z16));
            Unit unit11111 = Unit.a;
            e9j.z(xjeVar3, str7, cyxVar7, wceVar, 56);
            wceVar.w(false);
            objO16 = wceVar.o0();
            if (objO16 == pk5Var2) {
                objO16 = msh.Selected.getId();
                wceVar.R0(objO16);
            }
            String str8 = (String) objO16;
            objD2 = d6e.d(830656548, -492369756, wceVar);
            if (objD2 == pk5Var2) {
                objD2 = new cyx();
                wceVar.R0(objD2);
            }
            wceVar.w(false);
            cyx cyxVar8 = (cyx) objD2;
            b5cVarArr2 = new b5c[]{e78.y(p9d.Id.getKey()), new b5c("-selected")};
            y4cVar2 = new y4c("concat");
            while (i11 < 2) {
                y4cVar2.a(b5cVarArr2[i11]);
            }
            ((nqw) cyxVar8.e).setValue(new peg(y4cVar2.c(), null));
            ((nqw) cyxVar8.m).setValue(new rl9(((Number) uhlVar3.getValue()).doubleValue()));
            cyxVar8.b(t7g.h);
            ((nqw) cyxVar8.d).setValue(new lg3(z16));
            y4c y4cVar1113 = new y4c("step");
            y4cVar1113.n();
            y4c y4cVar1114 = new y4c("case");
            y4cVar1114.d(new v3q((byte) 26));
            jg3.l(p9d.Name, y4cVar1114, "");
            Unit unit11112 = Unit.a;
            y4cVar1113.b.add(y4cVar1114.c());
            y4cVar1113.g(8L);
            y4cVar1113.e(p9d.Name.getKey());
            Unit unit11113 = Unit.a;
            Unit unit11114 = Unit.a;
            ((nqw) cyxVar8.z).setValue(new sud((Value) y4cVar1113.c()));
            cyxVar8.c(yhyVar4);
            ((nqw) cyxVar8.x0).setValue(new s05(j7));
            ((nqw) cyxVar8.E0).setValue(new s05(j8));
            ((nqw) cyxVar8.H0).setValue(new rl9(2.0d));
            ((nqw) cyxVar8.P).setValue(new rl9(13.0d));
            ((nqw) cyxVar8.A).setValue(new cdx(a.c("AllTrails Aeonik Medium")));
            ((nqw) cyxVar8.B).setValue(new lg3(z16));
            e9j.z(xjeVar2, str8, cyxVar8, wceVar, 56);
            wceVar.w(false);
            z6 = z16;
            z7 = z112;
        } else {
            wceVar.w0();
            z6 = z3;
            z7 = z4;
        }
        lqqVar2 = lqqVar;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mfp(list, list2, joqVar, z6, z7, lqqVar2, i, i2);
        }
    }

    public static final void m(c4s c4sVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        c4s c4sVar2;
        cpy cpyVar = c4sVar.b;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2123768147);
        int i2 = i | (wceVar.h(c4sVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            zfx.b.getClass();
            float f = y29.C;
            o7l o7lVarI = hzg.i(phw.e(o7lVar, 1.0f), pwt.b(f));
            wceVar.F0(14266271);
            wceVar.w(false);
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(b.c(o7lVarI.d(l7lVar), false, null, null, function0, 15), 0.0f, f, 1);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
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
            ri1 ri1Var = ri1.a;
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            ri1Var.getClass();
            oeg oegVar = new oeg(ri1.a(context), d6e.j(c4sVar.a.b, "trails/", "/profile_photo"), feg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520);
            p45.c(oegVar.p, cpyVar.c(wceVar, 0), hzg.i(phw.n(l7lVar, 64.0f), pwt.b(f)), null, ofj.g, wceVar, 1572864, 4024);
            e78.d(wceVar, phw.r(l7lVar, f));
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVar);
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
            vlfVar.J(cpyVar, null, null, null, viy.Size150, 2, 1, null, null, null, wceVar, 1794048, 910);
            c4sVar2 = c4sVar;
            vlfVar.I(c4sVar2.c, null, null, o29.d, uiy.Size100, 2, 1, null, null, null, wceVar, 1794048, 0, 902);
            n(c4sVar2, wceVar, i2 & 14);
            wceVar.w(true);
            e78.d(wceVar, phw.r(l7lVar, 0.0f));
            vlf vlfVar2 = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar2.x(fx8.i, uq50.d0(wceVar, R.string.content_card_bookmark_content_description), uq50.d0(wceVar, R.string.content_card_bookmark_content_description), null, false, a8g.SMALL, c4sVar2.j ? b9g.b : d9g.b, null, function1, wceVar, ((i2 << 18) & 234881024) | 196608, SyslogConstants.LOG_LOCAL3);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            c4sVar2 = c4sVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr((Object) c4sVar2, function0, function1, o7lVar, i, (byte) 3);
        }
    }

    public static final void n(final c4s c4sVar, rk5 rk5Var, final int i) {
        int i2;
        f6s f6sVarE;
        Function2 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-80073262);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(c4sVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        final byte b = 1;
        final byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            cpy cpyVar = c4sVar.g;
            if (cpyVar == null) {
                wceVar.F0(-1755502668);
                o(c4sVar, null, wceVar, (i2 & 14) | 48);
                wceVar.w(false);
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: a4s
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b3 = b2;
                            int i3 = i;
                            c4s c4sVar2 = c4sVar;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    bti.n(c4sVar2, rk5Var2, p45.i0(i3 | 1));
                                    break;
                                default:
                                    bti.n(c4sVar2, rk5Var2, p45.i0(i3 | 1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                }
            } else {
                wceVar.F0(-1755414256);
                wceVar.w(false);
                boolean zH = ((i2 & 14) == 4) | wceVar.h(cpyVar);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new b4s(c4sVar, cpyVar, b2);
                    wceVar.R0(objO0);
                }
                jq6.k(null, (Function2) objO0, wceVar, 0, 1);
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            function2 = new Function2() { // from class: a4s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = b;
                    int i3 = i;
                    c4s c4sVar2 = c4sVar;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            bti.n(c4sVar2, rk5Var2, p45.i0(i3 | 1));
                            break;
                        default:
                            bti.n(c4sVar2, rk5Var2, p45.i0(i3 | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public static final void o(c4s c4sVar, cpy cpyVar, rk5 rk5Var, int i) {
        int i2;
        cpy cpyVar2 = cpyVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1046590829);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(c4sVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(cpyVar2) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ja3 ja3Var = jy9.m;
            zfx.b.getClass();
            float f = y29.A;
            j42 j42Var = new j42(f, true, new b31((byte) 25));
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 2.0f, 0.0f, 0.0f, 13);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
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
            idu iduVarA2 = hdu.a(al6.b, ja3Var, wceVar, 48);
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
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ex8 ex8Var = ex8.w;
            m8g m8gVar = m8g.ExtraSmall;
            o29 o29Var = o29.d;
            ofjVar.h(ex8Var, null, null, m8gVar, o29Var, wceVar, 3120, 4);
            vlf vlfVar = vlf.u;
            apy apyVar = c4sVar.d;
            sf9 sf9Var = c4sVar.h;
            uiy uiyVar = uiy.Size100;
            wceVar = wceVar;
            vlfVar.I(apyVar, ut3.J0(l7lVar, f, 0.0f, 0.0f, 0.0f, 14), null, o29Var, uiyVar, 0, 1, null, null, null, wceVar, 1597440, 0, 932);
            wceVar.w(true);
            d(wceVar, 0);
            idu iduVarA3 = hdu.a(new j42(f, true, new b31((byte) 25)), ja3Var, wceVar, 48);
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
            ofjVar.o(sf9Var.getIconSource(), null, null, m8g.Small, sf9Var.getIconTint(), wceVar, 3120, 4);
            vlfVar.I(c4sVar.e, null, null, o29Var, uiyVar, 0, 1, null, null, null, wceVar, 1597440, 0, 934);
            wceVar.w(true);
            d(wceVar, 0);
            vlfVar.I(c4sVar.f, null, null, o29Var, uiyVar, 0, 1, null, null, null, wceVar, 1597440, 0, 934);
            if (cpyVar == null) {
                wceVar.F0(1435220888);
                wceVar.w(false);
                cpyVar2 = cpyVar;
            } else {
                wceVar.F0(1435220889);
                d(wceVar, 0);
                cpyVar2 = cpyVar;
                vlfVar.I(cpyVar2, null, null, o29Var, uiyVar, 0, 1, null, null, null, wceVar, 1597440, 0, 934);
                wceVar = wceVar;
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(c4sVar, cpyVar2, i, (byte) 14);
        }
    }

    public static final void p(z4t z4tVar, rk5 rk5Var, int i) {
        z4tVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-91352767);
        int i2 = (wceVar.h(z4tVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vie vieVar = null;
            y4t y4tVar = z4tVar instanceof y4t ? (y4t) z4tVar : null;
            if (y4tVar != null) {
                if (y4tVar.d == null) {
                    y4tVar = null;
                }
                if (y4tVar != null) {
                    u3t u3tVar = y4tVar.a;
                    t3t t3tVar = u3tVar instanceof t3t ? (t3t) u3tVar : null;
                    if (t3tVar != null) {
                        vieVar = t3tVar.a;
                    }
                }
            }
            if (vieVar == null) {
                wceVar.F0(1519100187);
            } else {
                wceVar.F0(1519100188);
                shj.v(vieVar, "report-conditions-indicator-dot", wceVar, 48);
            }
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f8q(z4tVar, i, (byte) 25);
        }
    }

    public static final void q(o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(194759356);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ia3 ia3Var = jy9.p;
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.H, true, new b31((byte) 25)), ia3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7lVar2 = l7l.b;
            o7l o7lVarF = e78.F(wceVar, o7lVar2);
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
            jy9.G.F(phw.i(ut3.J0(phw.e(o7lVar2, 1.0f), 0.0f, y29.E, 0.0f, y29.A, 5), 18.0f, 0.0f, 2), 0.0f, false, wceVar, 0, 6);
            jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
            wceVar.F0(108440533);
            for (int i3 = 0; i3 < 5; i3++) {
                e(null, wceVar, 0);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar2, i, (byte) 28);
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
    public static final void r(final w5x w5xVar, final Function0 function0, final Function0 function1, final Function0 function2, final w5x w5xVar2, final String str, final uad uadVar, final Function0 function3, final Function0 function4, final Function1 function5, final Function1 function6, final Function1 function7, Function1 function8, final Function1 function9, final ejo ejoVar, final o7l o7lVar, final Function1 function10, Function1 function11, final h5k h5kVar, q9d q9dVar, Function1 function12, final Function0 function13, final gh5 gh5Var, final gh5 gh5Var2, final gh5 gh5Var3, rk5 rk5Var, final int i) {
        Function1 function14;
        Function1 function15;
        wce wceVar;
        final q9d q9dVar2;
        final Function1 function16;
        Function1 function17;
        elv elvVar = elv.k;
        w5xVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        w5xVar2.getClass();
        str.getClass();
        uadVar.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        function7.getClass();
        function8.getClass();
        function9.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1627733829);
        int i2 = i | (wceVar2.h(elvVar) ? 4 : 2) | (wceVar2.h(w5xVar) ? 32 : 16) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.j(function2) ? 16384 : 8192);
        boolean zH = wceVar2.h(w5xVar2);
        int i3 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        int i4 = i2 | (zH ? 131072 : 65536);
        boolean zH2 = wceVar2.h(str);
        int i5 = ByteChannelKt.CHANNEL_MAX_SIZE;
        int i6 = i4 | (zH2 ? 1048576 : 524288) | (wceVar2.j(uadVar) ? 8388608 : 4194304) | (wceVar2.j(function3) ? 67108864 : 33554432) | (wceVar2.j(function4) ? 536870912 : 268435456);
        int i7 = 262144 | (wceVar2.j(function5) ? 4 : 2) | (wceVar2.j(function6) ? 32 : 16) | (wceVar2.j(function7) ? 256 : 128) | (wceVar2.j(function8) ? 2048 : 1024) | (wceVar2.j(function9) ? 16384 : 8192);
        if (wceVar2.j(ejoVar)) {
            i3 = 131072;
        }
        int i8 = i7 | i3;
        if (!wceVar2.h(o7lVar)) {
            i5 = 524288;
        }
        int i9 = i8 | i5 | (wceVar2.j(function10) ? 8388608 : 4194304) | (wceVar2.j(function11) ? 67108864 : 33554432) | (wceVar2.h(h5kVar) ? 536870912 : 268435456);
        if (wceVar2.t0(i6 & 1, ((i6 & 306783379) == 306783378 && (i9 & 306783379) == 306783378 && ((27698 | (wceVar2.j(function13) ? (char) 256 : (char) 128)) & 74899) == 74898) ? false : true)) {
            wceVar2.y0();
            int i10 = i & 1;
            pk5 pk5Var = qk5.a;
            if (i10 == 0 || wceVar2.R()) {
                q9dVar = q9d.b;
                Object objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    objO0 = new bek((byte) 11);
                    wceVar2.R0(objO0);
                }
                function17 = (Function1) objO0;
            } else {
                wceVar2.w0();
                function17 = function12;
            }
            q9d q9dVar3 = q9dVar;
            wceVar2.x();
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = androidx.compose.runtime.b.b(0);
                wceVar2.R0(objO1);
            }
            hqw hqwVar = (hqw) objO1;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = androidx.compose.runtime.b.d(null, vlf.t);
                wceVar2.R0(objO2);
            }
            uhl uhlVar = (uhl) objO2;
            String strD0 = uq50.d0(wceVar2, R.string.localization_key_5char);
            int i11 = uad.t;
            int i12 = i9 >> 12;
            List listY = x9j.Y(uadVar, ejoVar, wceVar2, ((i6 >> 21) & 14) | 72 | (i12 & SyslogConstants.LOG_ALERT));
            List list = igk.a;
            mek mekVar = (mek) w5xVar.getValue();
            jhk jhkVar = uadVar.n;
            luq luqVar = new luq(new j3h((Object) szr.K(416671184, wceVar2, new ff(listY, ejoVar, function9, uadVar, function13, function1, function2, function0, (byte) 5)), (byte) 11), (byte) 0);
            byte b = 5;
            gh5 gh5VarK = szr.K(2116645350, wceVar2, new psi(gh5Var, gh5Var2, uhlVar, b));
            gh5 gh5VarK2 = szr.K(373587909, wceVar2, new psi((Object) w5xVar2, (Object) function7, (Object) gh5Var3, (byte) 6));
            gh5 gh5VarK3 = szr.K(-219462625, wceVar2, new jgk(function3, hqwVar, b));
            gh5 gh5VarK4 = szr.K(1131491334, wceVar2, new jgk(function3, hqwVar, (byte) 4));
            boolean z = (i9 & 14) == 4;
            Object objO3 = wceVar2.o0();
            if (z || objO3 == pk5Var) {
                objO3 = new de(function5, (byte) 21);
                wceVar2.R0(objO3);
            }
            Function2 function18 = (Function2) objO3;
            boolean z2 = (i9 & 234881024) == 67108864;
            Object objO4 = wceVar2.o0();
            if (z2 || objO4 == pk5Var) {
                function15 = function11;
                objO4 = new de(function15, (byte) 20);
                wceVar2.R0(objO4);
            } else {
                function15 = function11;
            }
            Function2 function19 = (Function2) objO4;
            Object objO5 = wceVar2.o0();
            if (objO5 == pk5Var) {
                objO5 = new edc(uhlVar, (byte) 17);
                wceVar2.R0(objO5);
            }
            Function1 function20 = (Function1) objO5;
            Object objO6 = wceVar2.o0();
            if (objO6 == pk5Var) {
                objO6 = new dmf(uhlVar, (byte) 16);
                wceVar2.R0(objO6);
            }
            Function0 function21 = (Function0) objO6;
            boolean zH3 = ((i9 & 7168) == 2048) | wceVar2.h(strD0);
            Object objO7 = wceVar2.o0();
            if (zH3 || objO7 == pk5Var) {
                function14 = function8;
                objO7 = new sgk((byte) 1, strD0, function14);
                wceVar2.R0(objO7);
            } else {
                function14 = function8;
            }
            wceVar = wceVar2;
            ftj.a.a(o7lVar, mekVar, jhkVar, str, function4, h5kVar, null, function6, null, null, gh5VarK, gh5VarK2, gh5VarK3, gh5VarK4, function10, function18, function19, function20, function21, (Function2) objO7, luqVar, q9dVar3, function17, wceVar, ((i9 >> 18) & 14) | 512 | ((i6 >> 9) & 7168) | ((i6 >> 15) & 57344) | (i12 & 458752) | ((i9 << 18) & 29360128), ((i9 >> 9) & 57344) | 113249718, 384, 832);
            q9dVar2 = q9dVar3;
            function16 = function17;
        } else {
            function14 = function8;
            function15 = function11;
            wceVar = wceVar2;
            wceVar.w0();
            q9dVar2 = q9dVar;
            function16 = function12;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final Function1 function22 = function14;
            final Function1 function23 = function15;
            f6sVarE.d = new Function2(function0, function1, function2, w5xVar2, str, uadVar, function3, function4, function5, function6, function7, function22, function9, ejoVar, o7lVar, function10, function23, h5kVar, q9dVar2, function16, function13, gh5Var, gh5Var2, gh5Var3, i) { // from class: ajk
                public final /* synthetic */ Function0 c;
                public final /* synthetic */ Function0 d;
                public final /* synthetic */ Function0 e;
                public final /* synthetic */ w5x f;
                public final /* synthetic */ String g;
                public final /* synthetic */ uad h;
                public final /* synthetic */ Function0 i;
                public final /* synthetic */ Function0 j;
                public final /* synthetic */ Function1 k;
                public final /* synthetic */ Function1 l;
                public final /* synthetic */ Function1 m;
                public final /* synthetic */ Function1 n;
                public final /* synthetic */ Function1 o;
                public final /* synthetic */ ejo p;
                public final /* synthetic */ o7l q;
                public final /* synthetic */ Function1 r;
                public final /* synthetic */ Function1 s;
                public final /* synthetic */ h5k t;
                public final /* synthetic */ q9d u;
                public final /* synthetic */ Function1 v;
                public final /* synthetic */ Function0 w;
                public final /* synthetic */ gh5 x;
                public final /* synthetic */ gh5 y;
                public final /* synthetic */ gh5 z;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(16777601);
                    bti.r(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void s(x2v x2vVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(950741839);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(x2vVar) ? 4 : 2) | i;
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
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVar, y29.G, 0.0f, 2);
            ia3 ia3Var = jy9.p;
            g42 g42Var = al6.d;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 48);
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
            float f = y29.J;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, f));
            o7l o7lVarN = phw.n(l7lVar, 150.0f);
            b2p b2pVarO0 = cn3.o0(R.drawable.illustration_denali_tent, wceVar, 0);
            l29 l29Var = l29.d;
            int i3 = i2;
            oo3.h(b2pVarO0, null, o7lVarN, null, null, 0.0f, new ee3(l29Var.d(wceVar), 5), wceVar, 440, 56);
            float f2 = y29.E;
            o7l o7lVarE = jwo.e(l7lVar, f2, wceVar, l7lVar, 1.0f);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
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
            vlf vlfVar = vlf.u;
            vlfVar.y(x2vVar.a, null, new uhy(3), l29Var, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 994);
            e78.d(wceVar, phw.g(l7lVar, y29.C));
            vlfVar.C(x2vVar.b, tiy.Size200, null, null, new uhy(3), o29.d, 0, 0, null, wceVar, 48, 0, 972);
            wceVar.w(true);
            e78.d(wceVar, phw.g(l7lVar, f2));
            jy9.r.E(x2vVar.c, null, function0, null, null, false, false, null, null, 0, 0, wceVar, ((i3 << 3) & 896) | 48, 4088);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let(HttpConstants.CR, i, o7lVar, x2vVar, function0);
        }
    }

    public static final void t(blv blvVar, Function0 function0, Function0 function1, Function1 function2, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1565552274);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(blvVar) : wceVar.j(blvVar) ? 4 : 2) | i;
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
        byte b = 1;
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            xj xjVar = new xj(b);
            int i3 = i2 & 14;
            boolean z = i3 == 4 || ((i2 & 8) != 0 && wceVar.j(blvVar));
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new okv(blvVar, b2);
                wceVar.R0(objO0);
            }
            foj fojVarT = nh60.t(xjVar, (Function1) objO0, wceVar, 0);
            xj xjVar2 = new xj(b);
            boolean z2 = i3 == 4 || ((i2 & 8) != 0 && wceVar.j(blvVar));
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new okv(blvVar, b);
                wceVar.R0(objO1);
            }
            foj fojVarT2 = nh60.t(xjVar2, (Function1) objO1, wceVar, 0);
            eh4 eh4Var = blvVar.l;
            boolean zJ = ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(fojVarT) | wceVar.j(context) | wceVar.j(fojVarT2) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048);
            Object objO2 = wceVar.o0();
            if (zJ || objO2 == pk5Var) {
                yc6 yc6Var = new yc6(fojVarT, context, fojVarT2, function0, function1, function2, (Continuation) null);
                wceVar.R0(yc6Var);
                objO2 = yc6Var;
            }
            v5g.j(eh4Var, (Function2) objO2, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) blvVar, function0, (b4e) function1, (Object) function2, i, (byte) 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0228  */
    /* JADX WARN: Code duplicated, block: B:102:0x022e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0238  */
    /* JADX WARN: Code duplicated, block: B:105:0x0240  */
    /* JADX WARN: Code duplicated, block: B:106:0x024a  */
    /* JADX WARN: Code duplicated, block: B:108:0x024e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0261  */
    /* JADX WARN: Code duplicated, block: B:112:0x0269  */
    /* JADX WARN: Code duplicated, block: B:115:0x0276  */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:22:0x0049  */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:45:0x008f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0092  */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:60:0x010b  */
    /* JADX WARN: Code duplicated, block: B:61:0x010f  */
    /* JADX WARN: Code duplicated, block: B:69:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x018c  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:82:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:86:0x01da  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:94:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:98:0x0203  */
    public static final void u(blv blvVar, Function0 function0, Function0 function1, Function1 function2, rk5 rk5Var, int i, int i2) {
        Function0 function3;
        int i3;
        Function0 function4;
        int i4;
        int i5;
        int i6;
        Function1 function5;
        int i7;
        int i8;
        boolean z;
        wce wceVar;
        Function0 function6;
        Function0 function7;
        Function1 function8;
        f6s f6sVarE;
        pk5 pk5Var;
        Function0 function9;
        Function0 function10;
        Function1 function11;
        int i9;
        l7l l7lVar;
        vuh vuhVar;
        boolean z2;
        rkv rkvVar;
        boolean z3;
        jk4 jk4Var;
        boolean zEquals;
        fk3 fk3Var;
        boolean z4;
        boolean z5;
        Object objO0;
        boolean z6;
        Object objO1;
        l7l l7lVar2;
        Object objO2;
        Object objO3;
        Object objO4;
        ka3 ka3Var = jy9.j;
        blvVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-11655748);
        byte b = 4;
        int i10 = i | (wceVar2.j(blvVar) ? 4 : 2);
        int i11 = i2 & 2;
        if (i11 == 0) {
            if ((i & 48) == 0) {
                function3 = function0;
                i10 |= wceVar2.j(function3) ? 32 : 16;
            }
            i3 = i2 & 4;
            if (i3 != 0) {
                i5 = i10 | 384;
                function4 = function1;
            } else {
                function4 = function1;
                if (wceVar2.j(function4)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                i5 = i10 | i4;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                i8 = i5 | 3072;
                function5 = function2;
            } else {
                function5 = function2;
                if (wceVar2.j(function5)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i8 = i5 | i7;
            }
            if ((i8 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i8 & 1, z)) {
                pk5Var = qk5.a;
                if (i11 != 0) {
                    objO4 = wceVar2.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new mcu((byte) 21);
                        wceVar2.R0(objO4);
                    }
                    function9 = (Function0) objO4;
                } else {
                    function9 = function3;
                }
                if (i3 != 0) {
                    objO3 = wceVar2.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new mcu((byte) 22);
                        wceVar2.R0(objO3);
                    }
                    function10 = (Function0) objO3;
                } else {
                    function10 = function4;
                }
                if (i6 != 0) {
                    objO2 = wceVar2.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new qhv(b);
                        wceVar2.R0(objO2);
                    }
                    function11 = (Function1) objO2;
                } else {
                    function11 = function5;
                }
                uhl uhlVarD0 = ut3.d0(blvVar.n, wceVar2, 0);
                i9 = i8 & 14;
                Function0 function12 = function10;
                t(blvVar, function9, function12, function11, wceVar2, 8 | i9 | (i8 & SyslogConstants.LOG_ALERT) | (i8 & 896) | (i8 & 7168));
                Function0 function13 = function9;
                Function1 function14 = function11;
                l7lVar = l7l.b;
                o7l o7lVarO = o41.O(phw.d(l7lVar, 1.0f));
                mok mokVarC = rj3.c(jy9.c, false);
                int iHashCode = Long.hashCode(wceVar2.T);
                q2q q2qVarP = wceVar2.p();
                o7l o7lVarF = e78.F(wceVar2, o7lVarO);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                z2 = ((clv) uhlVarD0.getValue()).a instanceof pkv;
                rkvVar = rkv.b;
                if (!z2 || ((clv) uhlVarD0.getValue()).a.equals(rkvVar)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c5q.e(z3, null, y29.G, false, null, null, szr.K(402384782, wceVar2, new y3s(uhlVarD0, blvVar, (byte) 26)), wceVar2, 1572864, 58);
                wceVar = wceVar2;
                jk4Var = ((clv) uhlVarD0.getValue()).a;
                zEquals = jk4Var.equals(qkv.b);
                fk3Var = fk3.a;
                if (zEquals) {
                    bpy bpyVarH = yjx.h(-201894676, R.string.send_to_garmin_error, wceVar);
                    if (i9 != 4 || wceVar.j(blvVar)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO1 = wceVar.o0();
                    if (!z6 || objO1 == pk5Var) {
                        l7lVar2 = l7lVar;
                        z4 = true;
                        djv djvVar = new djv(0, blvVar, blv.class, "onErrorToastDismiss", "onErrorToastDismiss()V", 0, (byte) 3);
                        wceVar.R0(djvVar);
                        objO1 = djvVar;
                    } else {
                        z4 = true;
                        l7lVar2 = l7lVar;
                    }
                    c(bpyVarH, (Function0) ((dfh) objO1), fk3Var.a(o41.Z(l7lVar2), ka3Var), wceVar, 0);
                    wceVar.w(false);
                } else {
                    z4 = true;
                    if (jk4Var.equals(tkv.b)) {
                        bpy bpyVarH2 = yjx.h(-201503518, R.string.send_to_garmin_too_large_error, wceVar);
                        if (i9 != 4 || wceVar.j(blvVar)) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objO0 = wceVar.o0();
                        if (z5 || objO0 == pk5Var) {
                            djv djvVar2 = new djv(0, blvVar, blv.class, "onErrorToastDismiss", "onErrorToastDismiss()V", 0, (byte) 4);
                            wceVar.R0(djvVar2);
                            objO0 = djvVar2;
                        }
                        c(bpyVarH2, (Function0) ((dfh) objO0), fk3Var.a(o41.Z(l7lVar), ka3Var), wceVar, 0);
                        wceVar.w(false);
                    } else if (jk4Var.equals(rkvVar)) {
                        wceVar.F0(1656080102);
                        wceVar.w(false);
                    } else if (jk4Var.equals(skv.b)) {
                        wceVar.F0(1656081510);
                        wceVar.w(false);
                    } else {
                        if (jk4Var instanceof pkv) {
                            throw yjx.p(wceVar, 1656053395, false);
                        }
                        wceVar.F0(1656083238);
                        wceVar.w(false);
                    }
                }
                wceVar.w(z4);
                function6 = function13;
                function7 = function12;
                function8 = function14;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                function6 = function3;
                function7 = function4;
                function8 = function5;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new mhr(blvVar, function6, function7, function8, i, i2);
            }
        }
        i10 |= 48;
        function3 = function0;
        i3 = i2 & 4;
        if (i3 != 0) {
            i5 = i10 | 384;
            function4 = function1;
        } else {
            function4 = function1;
            if (wceVar2.j(function4)) {
                i4 = 256;
            } else {
                i4 = 128;
            }
            i5 = i10 | i4;
        }
        i6 = i2 & 8;
        if (i6 != 0) {
            i8 = i5 | 3072;
            function5 = function2;
        } else {
            function5 = function2;
            if (wceVar2.j(function5)) {
                i7 = 2048;
            } else {
                i7 = 1024;
            }
            i8 = i5 | i7;
        }
        if ((i8 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i8 & 1, z)) {
            pk5Var = qk5.a;
            if (i11 != 0) {
                objO4 = wceVar2.o0();
                if (objO4 == pk5Var) {
                    objO4 = new mcu((byte) 21);
                    wceVar2.R0(objO4);
                }
                function9 = (Function0) objO4;
            } else {
                function9 = function3;
            }
            if (i3 != 0) {
                objO3 = wceVar2.o0();
                if (objO3 == pk5Var) {
                    objO3 = new mcu((byte) 22);
                    wceVar2.R0(objO3);
                }
                function10 = (Function0) objO3;
            } else {
                function10 = function4;
            }
            if (i6 != 0) {
                objO2 = wceVar2.o0();
                if (objO2 == pk5Var) {
                    objO2 = new qhv(b);
                    wceVar2.R0(objO2);
                }
                function11 = (Function1) objO2;
            } else {
                function11 = function5;
            }
            uhl uhlVarD1 = ut3.d0(blvVar.n, wceVar2, 0);
            i9 = i8 & 14;
            Function0 function15 = function10;
            t(blvVar, function9, function15, function11, wceVar2, 8 | i9 | (i8 & SyslogConstants.LOG_ALERT) | (i8 & 896) | (i8 & 7168));
            Function0 function16 = function9;
            Function1 function17 = function11;
            l7lVar = l7l.b;
            o7l o7lVarO2 = o41.O(phw.d(l7lVar, 1.0f));
            mok mokVarC2 = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarO2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC2, ik5.g);
            h7z.f(wceVar2, q2qVarP2, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF2, ik5.d);
            z2 = ((clv) uhlVarD1.getValue()).a instanceof pkv;
            rkvVar = rkv.b;
            if (z2) {
                z3 = true;
            } else {
                z3 = true;
            }
            c5q.e(z3, null, y29.G, false, null, null, szr.K(402384782, wceVar2, new y3s(uhlVarD1, blvVar, (byte) 26)), wceVar2, 1572864, 58);
            wceVar = wceVar2;
            jk4Var = ((clv) uhlVarD1.getValue()).a;
            zEquals = jk4Var.equals(qkv.b);
            fk3Var = fk3.a;
            if (zEquals) {
                bpy bpyVarH3 = yjx.h(-201894676, R.string.send_to_garmin_error, wceVar);
                if (i9 != 4) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                objO1 = wceVar.o0();
                if (z6) {
                    l7lVar2 = l7lVar;
                    z4 = true;
                    djv djvVar3 = new djv(0, blvVar, blv.class, "onErrorToastDismiss", "onErrorToastDismiss()V", 0, (byte) 3);
                    wceVar.R0(djvVar3);
                    objO1 = djvVar3;
                } else {
                    l7lVar2 = l7lVar;
                    z4 = true;
                    djv djvVar4 = new djv(0, blvVar, blv.class, "onErrorToastDismiss", "onErrorToastDismiss()V", 0, (byte) 3);
                    wceVar.R0(djvVar4);
                    objO1 = djvVar4;
                }
                c(bpyVarH3, (Function0) ((dfh) objO1), fk3Var.a(o41.Z(l7lVar2), ka3Var), wceVar, 0);
                wceVar.w(false);
            } else {
                z4 = true;
                if (jk4Var.equals(tkv.b)) {
                    bpy bpyVarH4 = yjx.h(-201503518, R.string.send_to_garmin_too_large_error, wceVar);
                    if (i9 != 4) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    objO0 = wceVar.o0();
                    if (z5) {
                        djv djvVar5 = new djv(0, blvVar, blv.class, "onErrorToastDismiss", "onErrorToastDismiss()V", 0, (byte) 4);
                        wceVar.R0(djvVar5);
                        objO0 = djvVar5;
                    } else {
                        djv djvVar6 = new djv(0, blvVar, blv.class, "onErrorToastDismiss", "onErrorToastDismiss()V", 0, (byte) 4);
                        wceVar.R0(djvVar6);
                        objO0 = djvVar6;
                    }
                    c(bpyVarH4, (Function0) ((dfh) objO0), fk3Var.a(o41.Z(l7lVar), ka3Var), wceVar, 0);
                    wceVar.w(false);
                } else if (jk4Var.equals(rkvVar)) {
                    wceVar.F0(1656080102);
                    wceVar.w(false);
                } else if (jk4Var.equals(skv.b)) {
                    wceVar.F0(1656081510);
                    wceVar.w(false);
                } else {
                    if (jk4Var instanceof pkv) {
                        throw yjx.p(wceVar, 1656053395, false);
                    }
                    wceVar.F0(1656083238);
                    wceVar.w(false);
                }
            }
            wceVar.w(z4);
            function6 = function16;
            function7 = function15;
            function8 = function17;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            function6 = function3;
            function7 = function4;
            function8 = function5;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mhr(blvVar, function6, function7, function8, i, i2);
        }
    }

    public static final void v(j1x j1xVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(222896040);
        int i2 = (wceVar.j(j1xVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            List list = j1xVar.a;
            d1x d1xVar = (d1x) CollectionsKt.W(0, list);
            n6p n6pVar = d1xVar != null ? d1xVar.c : null;
            d1x d1xVar2 = (d1x) CollectionsKt.W(1, list);
            n6p n6pVar2 = d1xVar2 != null ? d1xVar2.c : null;
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.g, false);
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
            if (n6pVar == null) {
                wceVar.F0(168756343);
                wceVar.w(false);
            } else {
                wceVar.F0(1113822410);
                p9q.n(n6pVar, fk3Var.a(ln1.p0(a930.P(phw.k(l7lVar, cn1.b0(wceVar, 385)), 15.0f), 8.0f, 24.0f), jy9.f), false, wceVar, 0, 6);
                wceVar.w(false);
            }
            if (n6pVar2 == null) {
                wceVar.F0(168913017);
                wceVar.w(false);
            } else {
                wceVar.F0(1113827464);
                p9q.n(n6pVar2, fk3Var.a(ln1.p0(a930.P(phw.k(l7lVar, cn1.b0(wceVar, 385)), -15.0f), 24.0f, -32.0f), jy9.h), false, wceVar, 0, 6);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(j1xVar, i, (byte) 3);
        }
    }

    public static final void w(vm10 vm10Var, o7l o7lVar, rk5 rk5Var, int i) {
        vm10Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(544154264);
        int i2 = (wceVar.h(vm10Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            x05 x05VarA = v05.a(al6.d, vm10Var.h().toAlignment(), wceVar, 0);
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
            pm10 pm10VarF = vm10Var.f();
            if (pm10VarF == null) {
                wceVar.F0(567625106);
                wceVar.w(false);
            } else if (pm10VarF instanceof nm10) {
                wceVar.F0(415977113);
                h1r h1rVar = i1r.Companion;
                i1r i1rVar = ((nm10) pm10VarF).a;
                h1rVar.getClass();
                h1r.a(i1rVar).e(k1r.Medium, wceVar, 6);
                wceVar.w(false);
            } else if (pm10VarF instanceof mm10) {
                wceVar.F0(416199600);
                h1r h1rVar2 = i1r.Companion;
                i1r i1rVar2 = ((mm10) pm10VarF).a;
                h1rVar2.getClass();
                h1r.a(i1rVar2).c(j1r.Medium, wceVar, 6);
                wceVar.w(false);
            } else {
                if (!(pm10VarF instanceof om10)) {
                    throw yjx.p(wceVar, 567605090, false);
                }
                wceVar.F0(416417964);
                r2j.u(((om10) pm10VarF).a, null, wceVar, 0, 2);
                wceVar.w(false);
            }
            pm10 pm10VarF2 = vm10Var.f();
            l7l l7lVar = l7l.b;
            if (pm10VarF2 == null) {
                wceVar.F0(416554146);
            } else {
                jwo.q(wceVar, 416554147, l7lVar, 12.0f, wceVar);
            }
            wceVar.w(false);
            vlf vlfVar = vlf.u;
            vlfVar.y(vm10Var.b(), null, new uhy(vm10Var.h().m638toTextAlignmente0LSkKk()), null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 6, 1002);
            tm10 tm10VarA = vm10Var.a();
            if (tm10VarA == null) {
                wceVar.F0(567661042);
                wceVar.w(false);
            } else if (tm10VarA instanceof sm10) {
                wceVar.F0(416947599);
                vlfVar.I(((sm10) tm10VarA).a, ut3.J0(l7lVar, 0.0f, 4.0f, 0.0f, 0.0f, 13), null, null, uiy.Size200, 0, 0, null, null, null, wceVar, 24624, 6, 1004);
                wceVar.w(false);
            } else {
                if (!(tm10VarA instanceof rm10)) {
                    throw yjx.p(wceVar, 567635694, false);
                }
                wceVar.F0(417252887);
                o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, y29.C, 0.0f, 0.0f, 13);
                cpy cpyVar = ((rm10) tm10VarA).a;
                uiy uiyVar = uiy.Size200;
                mx8 mx8Var = zfx.a;
                vlfVar.I(cpyVar, o7lVarJ0, new uhy(vm10Var.h().m638toTextAlignmente0LSkKk()), l29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 6, 992);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((Object) vm10Var, (Object) o7lVar, i, (byte) 26);
        }
    }

    public static final void x(int i, rk5 rk5Var, o7l o7lVar, String str, boolean z) {
        int i2;
        boolean z2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1448957424);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.A;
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
            vlf vlfVar = vlf.u;
            apy apyVarF = dpy.f(str);
            riy riyVar = riy.Size300;
            f29 f29Var = f29.d;
            vlfVar.y(apyVarF, null, null, f29Var, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 998);
            wceVar = wceVar;
            if (z) {
                wceVar.F0(1194639601);
                ja3 ja3Var = jy9.m;
                l7l l7lVar = l7l.b;
                o7l o7lVarT = e78.T(l7lVar, "TopSightsSection.SeePhotosCta");
                idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarT);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, wa1Var);
                h7z.f(wceVar, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                vlfVar.I(cy3.f(wceVar, o7lVarF2, wa1Var4, R.string.park_top_sights_card_subtitle), null, null, f29Var, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                wceVar = wceVar;
                ofj ofjVar = ofj.p;
                o7l o7lVarJ0 = ut3.J0(l7lVar, f, 0.0f, 0.0f, 0.0f, 14);
                mx8 mx8Var = mx8.a;
                ofjVar.o(bx8.j, "See more photos", o7lVarJ0, m8g.Small, f29Var, wceVar, 3120, 0);
                z2 = true;
                wceVar.w(true);
                wceVar.w(false);
            } else {
                z2 = true;
                wceVar.F0(1195440424);
                wceVar.w(false);
            }
            wceVar.w(z2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wf((Object) str, z, (Object) o7lVar, i, (byte) 5);
        }
    }

    public static final void y(int i, rk5 rk5Var, o7l o7lVar, String str, String str2, Function0 function0, boolean z) {
        int i2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-65707690);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (wceVar.h(str2) ? 32 : 16);
        if ((i & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.i(z) ? 2048 : 1024;
        }
        int i4 = i3 | 24576;
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            a0t a0tVar = a0t.i;
            owt owtVar = v6z.a;
            l7l l7lVar = l7l.b;
            o7l o7lVarI = hzg.i(l7lVar, owtVar);
            boolean z2 = (i4 & 896) == 256;
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new k6k(function0, (byte) 29);
                wceVar.R0(objO0);
            }
            a0tVar.M(null, szr.K(491691489, wceVar, new dy((Object) str, (Object) str2, z, (byte) 27)), o2o.m, b.c(o7lVarI, false, null, null, (Function0) objO0, 15), wceVar, 432);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mkb(str, str2, function0, z, o7lVar2, i);
        }
    }

    public static final void z(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1326369980);
        if (wceVar.t0(i & 1, i != 0)) {
            chg chgVar = chg.v;
            owt owtVar = v6z.a;
            chgVar.s(hzg.i(phw.o(l7l.b, 326.0f, 245.0f), v6z.a), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsn(i, (byte) 25);
        }
    }

    public abstract List Q();

    public abstract String R();

    public abstract String X();

    @Override // defpackage.liw
    public float a(View view, ViewGroup viewGroup) {
        return view.getTranslationX();
    }
}

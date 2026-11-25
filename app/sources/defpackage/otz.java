package defpackage;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class otz {
    public static final void a(r000 r000Var, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1542299647);
        int i2 = i | (wceVar.h(r000Var) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            float f = r000Var.b;
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(o7lVar, 0.0f, f, 0.0f, y29.D, 5);
            x05 x05VarA = v05.a(new j42(r000Var.c, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            wceVar.F0(-1245052915);
            for (q000 q000Var : r000Var.a.b) {
                boolean zF = Intrinsics.f(q000Var, l000.a);
                pk5 pk5Var = qk5.a;
                if (zF) {
                    wceVar.F0(25360648);
                    boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
                    Object objO0 = wceVar.o0();
                    if (z || objO0 == pk5Var) {
                        objO0 = new itz(function1, (byte) 1);
                        wceVar.R0(objO0);
                    }
                    q2j.G(q000Var, (Function0) objO0, null, wceVar, 0);
                    wceVar.w(false);
                } else if (Intrinsics.f(q000Var, n000.a) || Intrinsics.f(q000Var, m000.a) || Intrinsics.f(q000Var, o000.a)) {
                    wceVar.F0(25373956);
                    boolean z2 = (i2 & SyslogConstants.LOG_ALERT) == 32;
                    Object objO1 = wceVar.o0();
                    if (z2 || objO1 == pk5Var) {
                        objO1 = new itz(function1, (byte) 2);
                        wceVar.R0(objO1);
                    }
                    q2j.G(q000Var, (Function0) objO1, null, wceVar, 0);
                    wceVar.w(false);
                } else {
                    if (!Intrinsics.f(q000Var, p000.a)) {
                        throw yjx.p(wceVar, 25359001, false);
                    }
                    wceVar.F0(25383787);
                    boolean z3 = (i2 & SyslogConstants.LOG_ALERT) == 32;
                    Object objO2 = wceVar.o0();
                    if (z3 || objO2 == pk5Var) {
                        objO2 = new itz(function1, (byte) 3);
                        wceVar.R0(objO2);
                    }
                    q2j.G(q000Var, (Function0) objO2, null, wceVar, 0);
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
            f6sVarE.d = new zgy(r000Var, function1, o7lVar, i, (byte) 11);
        }
    }

    public static final void b(ptz ptzVar, z340 z340Var, e1i e1iVar, v100 v100Var, Function0 function0, Function1 function1, o7l o7lVar, boolean z, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        e1iVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2005669996);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(ptzVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(z340Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(e1iVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(v100Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar2.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= wceVar2.i(z) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if (wceVar2.t0(i3 & 1, (i3 & 4793491) != 4793490)) {
            o500 o500Var = ptzVar.a;
            WeakHashMap weakHashMap = p530.x;
            float fA = uq50.j(wsy.a(wceVar2).g, wceVar2).a();
            float fA2 = noz.a(wceVar2);
            wceVar2.G0(373827922);
            wceVar2.G0(-492369756);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new xxu();
                wceVar2.R0(objO0);
            }
            wceVar2.w(false);
            xxu xxuVar = (xxu) objO0;
            wceVar2.w(false);
            float f = ((Configuration) wceVar2.n(AndroidCompositionLocals_androidKt.a)).screenHeightDp + fA2 + fA + 48.0f;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = cn3.a(o500Var.e ? f : 348.0f);
                wceVar2.R0(objO1);
            }
            hb1 hb1Var = (hb1) objO1;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = cn3.a(1.0f);
                wceVar2.R0(objO2);
            }
            hb1 hb1Var2 = (hb1) objO2;
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = cn3.a(1.0f);
                wceVar2.R0(objO3);
            }
            hb1 hb1Var3 = (hb1) objO3;
            Object objO4 = wceVar2.o0();
            if (objO4 == pk5Var) {
                objO4 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO4);
            }
            uhl uhlVar = (uhl) objO4;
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
            bx9 bx9Var = t7j.a;
            Boolean bool = (Boolean) uhlVar.getValue();
            bool.getClass();
            isg.b(bx9Var.a(bool), szr.K(-1687723302, wceVar2, new ebm(o500Var, ptzVar, z340Var, e1iVar, function0, v100Var, function1, z, xxuVar, hb1Var3, hb1Var, uhlVar)), wceVar2, 56);
            if (o500Var.e) {
                wceVar2.F0(620559336);
                wceVar = wceVar2;
                e(xxuVar, hb1Var2, fA, hb1Var, f, hb1Var3, e1iVar, wceVar, 266312 | ((i3 << 12) & 3670016));
                wceVar.w(false);
            } else {
                wceVar = wceVar2;
                wceVar.F0(620836104);
                wceVar.w(false);
            }
            wceVar.w(true);
            Boolean boolValueOf = Boolean.valueOf(o500Var.e);
            boolean zH = wceVar.h(o500Var) | wceVar.j(hb1Var) | wceVar.e(348.0f) | wceVar.j(hb1Var3);
            Object objO5 = wceVar.o0();
            if (zH || objO5 == pk5Var) {
                ncz nczVar = new ncz((Object) o500Var, (Object) hb1Var, (Object) hb1Var3, (Continuation) null, (byte) 2);
                wceVar.R0(nczVar);
                objO5 = nczVar;
            }
            isg.k(wceVar, boolValueOf, (Function2) objO5);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new o14(ptzVar, z340Var, e1iVar, v100Var, function0, function1, o7lVar, z, i);
        }
    }

    public static final void c(jrq jrqVar, ypq ypqVar, oxz oxzVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(948927720);
        int i2 = (wceVar.h(jrqVar) ? 4 : 2) | i | (wceVar.e(24.0f) ? 256 : 128) | (wceVar.h(oxzVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(l7l.b, 0.0f, y29.G, 1);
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
            lwi.p(jrqVar, ypqVar, oxzVar, null, wceVar, i2 & 8190);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(jrqVar, ypqVar, oxzVar, i, (byte) 12);
        }
    }

    public static final void d(final ptz ptzVar, final z340 z340Var, final e1i e1iVar, final Function0 function0, v100 v100Var, final Function1 function1, Function1 function2, final boolean z, xxu xxuVar, final hb1 hb1Var, final hb1 hb1Var2, final cso csoVar, final boolean z2, final o7l o7lVar, rk5 rk5Var, final int i) {
        v100 v100Var2;
        wce wceVar;
        final xxu xxuVar2;
        Object u7mVar;
        final Function1 function3 = function2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1353462421);
        int i2 = i | (wceVar2.h(ptzVar) ? 4 : 2) | (wceVar2.h(z340Var) ? 32 : 16) | (wceVar2.h(e1iVar) ? 256 : 128) | (wceVar2.j(function0) ? 2048 : 1024) | (wceVar2.h(v100Var) ? 16384 : 8192) | (wceVar2.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.i(z) ? 8388608 : 4194304) | (wceVar2.j(xxuVar) ? 67108864 : 33554432) | (wceVar2.j(hb1Var) ? 536870912 : 268435456);
        if (wceVar2.t0(i2 & 1, ((i2 & 306783379) == 306783378 && (((3128 | (wceVar2.j(hb1Var2) ? (char) 4 : (char) 2)) | (wceVar2.i(z2) ? (char) 256 : (char) 128)) & 1171) == 1170) ? false : true)) {
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(l7l.b, py8.d.d(wceVar2), bb20.k);
            float f = a200.a;
            o7l o7lVarJ0 = ut3.J0(ut3.H0(o7lVarN, 24.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 24.0f, 7);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                function3.getClass();
                objO0 = new goz(function3);
                wceVar2.R0(objO0);
            }
            goz gozVar = (goz) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                function3.getClass();
                objO1 = new eoz(function3);
                wceVar2.R0(objO1);
            }
            ypq ypqVar = (ypq) objO1;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                function3.getClass();
                objO2 = new aoz(function3);
                wceVar2.R0(objO2);
            }
            aoz aozVar = (aoz) objO2;
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                function3.getClass();
                objO3 = new coz(function3);
                wceVar2.R0(objO3);
            }
            coz cozVar = (coz) objO3;
            Object objO4 = wceVar2.o0();
            if (objO4 == pk5Var) {
                function3.getClass();
                objO4 = new foz(function3);
                wceVar2.R0(objO4);
            }
            xyz xyzVar = (xyz) objO4;
            Object objO5 = wceVar2.o0();
            if (objO5 == pk5Var) {
                function3.getClass();
                objO5 = new hoz(function3);
                wceVar2.R0(objO5);
            }
            hoz hozVar = (hoz) objO5;
            Object objO6 = wceVar2.o0();
            if (objO6 == pk5Var) {
                function3.getClass();
                objO6 = new boz(function3);
                wceVar2.R0(objO6);
            }
            boz bozVar = (boz) objO6;
            Object objO7 = wceVar2.o0();
            if (objO7 == pk5Var) {
                function3.getClass();
                objO7 = new doz(function3);
                wceVar2.R0(objO7);
            }
            doz dozVar = (doz) objO7;
            Object objO8 = wceVar2.o0();
            if (objO8 == pk5Var) {
                objO8 = new sqw();
                wceVar2.R0(objO8);
            }
            sqw sqwVar = (sqw) objO8;
            float fQ = u84.Q(noz.a(wceVar2), wceVar2);
            Object objO9 = wceVar2.o0();
            if (objO9 == pk5Var) {
                objO9 = pqw.b(new hny((Object) sqwVar, (Object) function0, (byte) 12));
                wceVar2.R0(objO9);
            }
            w5x w5xVar = (w5x) objO9;
            Object objO10 = wceVar2.o0();
            if (objO10 == pk5Var) {
                objO10 = pqw.b(new sd1(e1iVar, (byte) 23));
                wceVar2.R0(objO10);
            }
            w5x w5xVar2 = (w5x) objO10;
            boolean z3 = (1879048192 & i2) == 536870912 || wceVar2.j(hb1Var);
            Object objO11 = wceVar2.o0();
            if (z3 || objO11 == pk5Var) {
                objO11 = new kw9(hb1Var, (byte) 8);
                wceVar2.R0(objO11);
            }
            xxuVar2 = xxuVar;
            wceVar = wceVar2;
            ghj.r(ln1.Z(o7lVar, (Function1) objO11), xxuVar2, szr.K(-51735421, wceVar, new m2k(e1iVar, csoVar, ptzVar, hb1Var2, xxuVar, function3, aozVar, o7lVarJ0, gozVar, z2, z340Var, z, cozVar, dozVar, bozVar, xyzVar, ypqVar, hozVar, w5xVar2, sqwVar)), wceVar, ((i2 >> 21) & SyslogConstants.LOG_ALERT) | 448);
            int i3 = i2 & 3670016;
            boolean zE = ((57344 & i2) == 16384) | ((i2 & 14) == 4) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | wceVar.e(fQ) | (i3 == 1048576);
            Object objO12 = wceVar.o0();
            if (zE || objO12 == pk5Var) {
                v100Var2 = v100Var;
                function3 = function2;
                u7mVar = new u7m(v100Var2, function1, ptzVar, e1iVar, function0, fQ, function3, (Continuation) null);
                wceVar.R0(u7mVar);
            } else {
                function3 = function2;
                u7mVar = objO12;
                v100Var2 = v100Var;
            }
            isg.k(wceVar, v100Var2, (Function2) u7mVar);
            Object value = w5xVar.getValue();
            boolean z4 = i3 == 1048576;
            Object objO13 = wceVar.o0();
            if (z4 || objO13 == pk5Var) {
                objO13 = new rbf(function3, w5xVar, null, (byte) 2);
                wceVar.R0(objO13);
            }
            isg.k(wceVar, value, (Function2) objO13);
        } else {
            v100Var2 = v100Var;
            wceVar = wceVar2;
            xxuVar2 = xxuVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final v100 v100Var3 = v100Var2;
            f6sVarE.d = new Function2(z340Var, e1iVar, function0, v100Var3, function1, function3, z, xxuVar2, hb1Var, hb1Var2, csoVar, z2, o7lVar, i) { // from class: ktz
                public final /* synthetic */ z340 c;
                public final /* synthetic */ e1i d;
                public final /* synthetic */ Function0 e;
                public final /* synthetic */ v100 f;
                public final /* synthetic */ Function1 g;
                public final /* synthetic */ Function1 h;
                public final /* synthetic */ boolean i;
                public final /* synthetic */ xxu j;
                public final /* synthetic */ hb1 k;
                public final /* synthetic */ hb1 l;
                public final /* synthetic */ cso m;
                public final /* synthetic */ boolean n;
                public final /* synthetic */ o7l o;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1208156161);
                    otz.d(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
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
    public static final void e(xxu xxuVar, hb1 hb1Var, float f, hb1 hb1Var2, float f2, hb1 hb1Var3, e1i e1iVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-959809713);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(xxuVar) : wceVar.j(xxuVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(hb1Var) : wceVar.j(hb1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.e(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? wceVar.h(hb1Var2) : wceVar.j(hb1Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.e(f2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (i & 262144) == 0 ? wceVar.h(hb1Var3) : wceVar.j(hb1Var3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.h(e1iVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar.t0(i2 & 1, (i2 & 599187) != 599186)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = cn3.a(0.0f);
                wceVar.R0(objO0);
            }
            hb1 hb1Var4 = (hb1) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = cn3.a(0.0f);
                wceVar.R0(objO1);
            }
            hb1 hb1Var5 = (hb1) objO1;
            Bitmap bitmap = (Bitmap) ((nqw) xxuVar.b).getValue();
            l61 l61Var = bitmap != null ? new l61(bitmap) : null;
            if (l61Var == null) {
                wceVar.F0(-2093296080);
                wceVar.w(false);
            } else {
                wceVar.F0(-2093296079);
                float fB0 = cn1.b0(wceVar, l61Var.a.getHeight());
                boolean zE = wceVar.e(fB0);
                Object objO2 = wceVar.o0();
                if (zE || objO2 == pk5Var) {
                    objO2 = cn3.a(fB0);
                    wceVar.R0(objO2);
                }
                hb1 hb1Var6 = (hb1) objO2;
                l7l l7lVar = l7l.b;
                o7l o7lVarO = a930.o(phw.d(l7lVar, 1.0f));
                l61 l61Var2 = l61Var;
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
                yh6 yh6Var = ofj.g;
                j210 j210Var = nmz.a;
                hb1Var4.getClass();
                o7l o7lVarH0 = ut3.H0(l7lVar, ((Number) hb1Var4.e()).floatValue(), 0.0f, 2);
                hb1Var5.getClass();
                o7l o7lVarA = fk3.a.a(ut3.J0(o7lVarH0, 0.0f, 0.0f, 0.0f, ((Number) hb1Var5.e()).floatValue(), 7), jy9.j);
                mx8 mx8Var = zfx.a;
                o7l o7lVarE = phw.e(yg8.n(o7lVarA, py8.d.d(wceVar), pwt.b(24.0f)), 1.0f);
                hb1Var6.getClass();
                o7l o7lVarI = hzg.i(phw.g(o7lVarE, ((Number) hb1Var6.e()).floatValue()), pwt.b(24.0f));
                int i3 = i2 & SyslogConstants.LOG_ALERT;
                boolean z = i3 == 32 || ((i2 & 64) != 0 && wceVar.j(hb1Var));
                Object objO3 = wceVar.o0();
                if (z || objO3 == pk5Var) {
                    objO3 = new kw9(hb1Var, (byte) 7);
                    wceVar.R0(objO3);
                }
                oo3.i(l61Var2, null, ln1.Z(o7lVarI, (Function1) objO3), yh6Var, wceVar, 24624);
                wceVar.w(true);
                Unit unit = Unit.a;
                boolean zJ = wceVar.j(hb1Var4) | wceVar.j(hb1Var5) | ((i2 & 896) == 256) | (i3 == 32 || ((i2 & 64) != 0 && wceVar.j(hb1Var))) | ((i2 & 7168) == 2048 || ((i2 & 4096) != 0 && wceVar.j(hb1Var2))) | ((57344 & i2) == 16384) | wceVar.j(hb1Var6) | ((458752 & i2) == 131072 || ((i2 & 262144) != 0 && wceVar.j(hb1Var3))) | ((i2 & 3670016) == 1048576);
                Object objO4 = wceVar.o0();
                if (zJ || objO4 == pk5Var) {
                    ltz ltzVar = new ltz(hb1Var4, hb1Var5, f, hb1Var, hb1Var2, f2, hb1Var6, hb1Var3, e1iVar, null);
                    wceVar.R0(ltzVar);
                    objO4 = ltzVar;
                }
                isg.k(wceVar, unit, (Function2) objO4);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bo3(xxuVar, hb1Var, f, hb1Var2, f2, hb1Var3, e1iVar, i);
        }
    }

    public static final void f(final jm00 jm00Var, final hoz hozVar, final oxz oxzVar, rk5 rk5Var, final int i) {
        wce wceVar;
        final oxz oxzVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1501774050);
        int i2 = (wceVar2.h(jm00Var) ? 4 : 2) | i | (wceVar2.h(oxzVar) ? 256 : 128);
        if (!wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar = wceVar2;
            oxzVar2 = oxzVar;
            wceVar.w0();
        } else {
            if (jm00Var instanceof fm00) {
                f6s f6sVarE = wceVar2.E();
                if (f6sVarE != null) {
                    final byte b = 0;
                    f6sVarE.d = new Function2(jm00Var, hozVar, oxzVar, i, b) { // from class: jtz
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ jm00 c;
                        public final /* synthetic */ hoz d;
                        public final /* synthetic */ oxz e;

                        {
                            this.b = b;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b2 = this.b;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b2) {
                                case 0:
                                    otz.f(this.c, this.d, this.e, rk5Var2, p45.i0(49));
                                    break;
                                default:
                                    otz.f(this.c, this.d, this.e, rk5Var2, p45.i0(49));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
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
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            if (oxzVar instanceof jxz) {
                wceVar2.F0(-1176831654);
                wceVar2.w(false);
            } else {
                wceVar2.F0(-1177006556);
                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                zfx.b.getClass();
                j62.i(ut3.H0(o7lVarE2, 0.0f, y29.G, 1), 0L, 0.0f, wceVar2, 0, 14);
                wceVar2.w(false);
            }
            float f = a200.a;
            wceVar = wceVar2;
            oxzVar2 = oxzVar;
            syi.v(jm00Var, hozVar, ut3.H0(l7lVar, 0.0f, 24.0f, 1), 24.0f, oxzVar2, wceVar, (i2 & 126) | ((i2 << 6) & 57344));
            wceVar.w(true);
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            final byte b2 = 1;
            f6sVarE2.d = new Function2(jm00Var, hozVar, oxzVar2, i, b2) { // from class: jtz
                public final /* synthetic */ byte b;
                public final /* synthetic */ jm00 c;
                public final /* synthetic */ hoz d;
                public final /* synthetic */ oxz e;

                {
                    this.b = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = this.b;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            otz.f(this.c, this.d, this.e, rk5Var2, p45.i0(49));
                            break;
                        default:
                            otz.f(this.c, this.d, this.e, rk5Var2, p45.i0(49));
                            break;
                    }
                    return Unit.a;
                }
            };
        }
    }

    public static final p900 g(ptz ptzVar, nyz nyzVar) {
        nyz nyzVar2;
        Object objFirstOrNull = CollectionsKt.firstOrNull(ptzVar.s.b);
        oxz oxzVar = ptzVar.a.c;
        oxzVar.getClass();
        if (oxzVar.equals(ixz.a)) {
            nyzVar2 = nyz.OverviewTag;
        } else {
            if (!oxzVar.equals(hxz.a) && !oxzVar.equals(gxz.a) && !(oxzVar instanceof nxz)) {
                k530.a();
                return null;
            }
            nyzVar2 = nyz.Row;
        }
        if (nyzVar2 != nyzVar) {
            objFirstOrNull = null;
        }
        return (p900) objFirstOrNull;
    }

    public static final n2r h(ptz ptzVar, s000 s000Var) {
        azz azzVar;
        List list;
        List list2;
        int i = mtz.a[s000Var.ordinal()];
        boolean z = false;
        if (i == 1) {
            azz azzVar2 = ptzVar.t;
            o500 o500Var = ptzVar.a;
            boolean z2 = o500Var.g;
            jrq jrqVar = ptzVar.n;
            sux suxVar = ptzVar.o;
            boolean z3 = o500Var.h;
            azzVar2.getClass();
            jrqVar.getClass();
            suxVar.getClass();
            if (z3) {
                azzVar2 = null;
            }
            if (azzVar2 != null) {
                mvz lvzVar = azzVar2.a;
                lvz lvzVar2 = lvzVar instanceof lvz ? (lvz) lvzVar : null;
                if (lvzVar2 != null) {
                    bpy bpyVar = new bpy(R.string.trail_details_premium_insights_trail_preview);
                    String str = lvzVar2.b;
                    str.getClass();
                    lvzVar = new lvz(bpyVar, str);
                }
                mvz mvzVar = azzVar2.b;
                String str2 = azzVar2.c;
                String str3 = azzVar2.d;
                lvzVar.getClass();
                str2.getClass();
                str3.getClass();
                azzVar = new azz(lvzVar, mvzVar, str2, str3);
            } else {
                azzVar = null;
            }
            irq irqVar = jrqVar instanceof irq ? (irq) jrqVar : null;
            if (irqVar != null && (list = irqVar.a) != null && (!list.isEmpty())) {
                z = true;
            }
            if (azzVar != null || z || (suxVar instanceof rux)) {
                return new k2r(azzVar, z2, jrqVar, suxVar);
            }
        } else if (i != 2) {
            if (i != 3) {
                k530.a();
                return null;
            }
            jm00 jm00Var = ptzVar.p;
            um umVar = ptzVar.e;
            jm00Var.getClass();
            umVar.getClass();
            boolean z4 = jm00Var instanceof fm00;
            boolean z5 = !z4;
            tm tmVar = umVar instanceof tm ? (tm) umVar : null;
            if (tmVar != null && (list2 = tmVar.a) != null && (!list2.isEmpty())) {
                z = true;
            }
            if (!z4 || z) {
                return new l2r(z5, umVar);
            }
        } else if (ptzVar.h.b instanceof zn5) {
            return m2r.a;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object i(v100 v100Var, tfg tfgVar, e1i e1iVar, int i, float f, Function1 function1, yk6 yk6Var) {
        ntz ntzVar;
        if (yk6Var instanceof ntz) {
            ntzVar = (ntz) yk6Var;
            int i2 = ntzVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                ntzVar.j = i2 - Level.ALL_INT;
            } else {
                ntzVar = new ntz(yk6Var);
            }
        } else {
            ntzVar = new ntz(yk6Var);
        }
        Object obj = ntzVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i3 = ntzVar.j;
        if (i3 == 0) {
            hzg.W(obj);
            Iterator it = tfgVar.b.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i4 = -1;
                    break;
                }
                if (Intrinsics.f((v100) it.next(), v100Var)) {
                    break;
                }
                i4++;
            }
            if (i4 >= 0) {
                ntzVar.h = function1;
                ntzVar.j = 1;
                if (e1iVar.f(i4, -((i * 2) + ((int) f)), ntzVar) == obj2) {
                    return obj2;
                }
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            function1 = ntzVar.h;
            hzg.W(obj);
        }
        function1.invoke(sqz.a);
        return Unit.a;
    }

    public static final boolean j(ptz ptzVar) {
        b300 b300Var = ptzVar.i;
        a300 a300Var = b300Var instanceof a300 ? (a300) b300Var : null;
        if (szi.X(ptzVar.a.c).a) {
            return a300Var == null || !a300Var.b;
        }
        return false;
    }
}

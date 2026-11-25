package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$AlphaAlltrails;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$AlphaMostpaths;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Invalid;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Other;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Production;
import com.alltrails.greylock.infra.environment.a;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class fzm {
    public static final List a = iz4.j(rzm.d, xzm.d, zzm.d, tzm.d, uzm.d, szm.d, qzm.d, vzm.d, wzm.d, yzm.d);

    public static final void a(c0n c0nVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-636251117);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(c0nVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(new j42(8.0f, true, new b31((byte) 25)), jy9.o, wceVar, 6);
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
            p2j.y(new apy(fbu.f((int) c0nVar.a, "Min bytes for sample: ")), rzm.d, new or4(100.0f, 3000.0f), null, 100.0f, 0.0f, wceVar, 24624, 40);
            p2j.y(new apy("New sample weight: " + c0nVar.b), xzm.d, new or4(0.1f, 0.5f), null, 0.1f, 0.0f, wceVar, 24624, 40);
            p2j.y(new apy(d6e.h((int) c0nVar.f, "Low bandwidth trigger threshold: ", " kbps")), qzm.d, new or4(200.0f, 1800.0f), null, 100.0f, 0.0f, wceVar, 24624, 40);
            p2j.y(new apy(d6e.h((int) c0nVar.g, "Moderate bandwidth recovery threshold: ", " kbps")), vzm.d, new or4(400.0f, 2000.0f), null, 100.0f, 0.0f, wceVar, 24624, 40);
            p2j.y(new apy(d6e.h((int) c0nVar.h, "Moderate bandwidth trigger threshold: ", " kbps")), wzm.d, new or4(400.0f, 2000.0f), null, 100.0f, 0.0f, wceVar, 24624, 40);
            p2j.y(new apy(d6e.h((int) c0nVar.i, "Normal bandwidth recovery threshold: ", " kbps")), yzm.d, new or4(400.0f, 2000.0f), null, 100.0f, 0.0f, wceVar, 24624, 40);
            p2j.y(new apy(fbu.f(c0nVar.c, "Ramp up sample count: ")), zzm.d, new or4(1.0f, 10.0f), null, 1.0f, 0.0f, wceVar, 24624, 40);
            p2j.y(new apy(fbu.f(c0nVar.d, "Minimum samples before change: ")), tzm.d, new or4(1.0f, 10.0f), null, 1.0f, 0.0f, wceVar, 24624, 40);
            p2j.d(new apy("Clear bandwidth preferences"), a, phw.e(l7lVar, 1.0f), wceVar, 384);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dr(c0nVar, i, (byte) 4);
        }
    }

    public static final void b(boolean z, e0n e0nVar, d0n d0nVar, c0n c0nVar, f0n f0nVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1465420696);
        if ((i & 6) == 0) {
            i2 = (wceVar2.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(e0nVar) ? 32 : 16;
        }
        int i3 = i2 | (wceVar2.h(d0nVar) ? 256 : 128);
        if ((i & 3072) == 0) {
            i3 |= wceVar2.h(c0nVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= wceVar2.h(f0nVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= wceVar2.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            wceVar = wceVar2;
            chg.y.C(new apy("Network Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(-148762629, wceVar2, new wjb(z, function1, e0nVar, f0nVar, c0nVar, d0nVar)), wceVar, 905969664, 254);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq(z, (Object) e0nVar, (Object) d0nVar, (Object) c0nVar, (Object) f0nVar, (b4e) function1, i, (byte) 12);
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
    public static final void c(d0n d0nVar, Function1 function1, rk5 rk5Var, int i) {
        pk5 pk5Var;
        fb20 fb20Var = fb20.n;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2036451389);
        int i2 = i | (wceVar.h(d0nVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            vlf.u.I(new apy("Changing API environment will automatically log you out and clear other user data. This may also break downloaded map tiles"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
            wce wceVar2 = wceVar;
            apy apyVar = new apy("Current Api Host:");
            a aVar = d0nVar.b;
            syi.m(apyVar, dpy.f(aVar.getApiHost()), null, null, wceVar2, 0, 12);
            syi.m(new apy("Current Api Url:"), dpy.f(aVar.getApiUrl()), null, null, wceVar2, 0, 12);
            syi.m(new apy("Current Short Name:"), dpy.f(aVar.getShortName()), null, null, wceVar2, 0, 12);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, l7l.b);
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
            wceVar2.F0(-821337451);
            char c = 4;
            boolean z = true;
            Iterator it = iz4.j(NetworkEnvironment$Production.INSTANCE, NetworkEnvironment$AlphaAlltrails.INSTANCE, NetworkEnvironment$AlphaMostpaths.INSTANCE, NetworkEnvironment$Invalid.INSTANCE).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                pk5Var = qk5.a;
                if (!zHasNext) {
                    break;
                }
                a aVar2 = (a) it.next();
                boolean zEquals = aVar.equals(aVar2);
                boolean zI = wceVar2.i(zEquals) | ((i2 & SyslogConstants.LOG_ALERT) == 32 ? z : false) | wceVar2.j(aVar2);
                Object objO0 = wceVar2.o0();
                if (zI || objO0 == pk5Var) {
                    objO0 = new rb2(zEquals, function1, aVar2, (byte) 5);
                    wceVar2.R0(objO0);
                }
                wce wceVar3 = wceVar2;
                fb20Var.u(zEquals, (Function0) objO0, null, false, null, null, false, szr.K(-1951762008, wceVar2, new w5l(aVar2, HttpConstants.CR)), wceVar3, 12582912, 124);
                wceVar2 = wceVar3;
                c = 4;
                z = true;
            }
            wceVar2.w(false);
            boolean z2 = aVar instanceof NetworkEnvironment$Other;
            boolean zI2 = wceVar2.i(z2) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 14) == 4);
            Object objO1 = wceVar2.o0();
            if (zI2 || objO1 == pk5Var) {
                objO1 = new rb2(z2, function1, d0nVar, (byte) 6);
                wceVar2.R0(objO1);
            }
            wce wceVar4 = wceVar2;
            fb20Var.u(z2, (Function0) objO1, null, false, null, null, false, szr.K(-1621631966, wceVar2, new dzm(d0nVar, function1, (byte) 1)), wceVar4, 12582912, 124);
            wceVar = wceVar4;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dzm(d0nVar, function1, i);
        }
    }

    public static final void d(e0n e0nVar, Function1 function1, rk5 rk5Var, int i) {
        Function1 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2139772227);
        int i2 = i | (wceVar.h(e0nVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            vlf.u.I(new apy("Slow down or error out on specific endpoints:"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
            jy9 jy9Var = jy9.r;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            apy apyVar = new apy("Open Network Overrides");
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z = i3 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new qhm(function1, (byte) 19);
                wceVar.R0(objO0);
            }
            jy9Var.y(apyVar, null, (Function0) objO0, o7lVarE, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            wceVar = wceVar;
            if (e0nVar.a) {
                wceVar.F0(-49209271);
                vd9 vd9Var = new vd9(3);
                boolean z2 = i3 == 32;
                Object objO1 = wceVar.o0();
                if (z2 || objO1 == pk5Var) {
                    function2 = function1;
                    objO1 = new qhm(function2, (byte) 20);
                    wceVar.R0(objO1);
                } else {
                    function2 = function1;
                }
                dl5.j((Function0) objO1, vd9Var, szr.K(-2018402961, wceVar, new ezm(e0nVar, function2)), wceVar, 432, 0);
                wceVar.w(false);
            } else {
                function2 = function1;
                wceVar.F0(-48192347);
                wceVar.w(false);
            }
        } else {
            function2 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ezm(e0nVar, function2, i);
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
    public static final void e(f0n f0nVar, Function1 function1, rk5 rk5Var, int i) {
        Function1 function2 = function1;
        fb20 fb20Var = fb20.n;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1930113731);
        int i2 = i | (wceVar.h(f0nVar) ? 4 : 2) | (wceVar.j(function2) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            vlf.u.I(new apy("Force the reported NetworkConstraintTier. Affects isConnected(), connection updates, and getNetworkTierAsFlow consumers."), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
            wceVar = wceVar;
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            boolean z = f0nVar.a == null;
            boolean zI = wceVar.i(z);
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z2 = zI | (i3 == 32);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new kk4(function2, z);
                wceVar.R0(objO0);
            }
            pk5 pk5Var2 = pk5Var;
            int i4 = 32;
            fb20Var.u(z, (Function0) objO0, null, false, null, null, false, si3.e, wceVar, 12582912, 124);
            wceVar.F0(1240555187);
            boolean z3 = true;
            List<lxm> listJ = iz4.j(hxm.c, ixm.c, kxm.c, gxm.c, jxm.c);
            ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
            for (lxm lxmVar : listJ) {
                boolean zF = Intrinsics.f(f0nVar.a, lxmVar);
                boolean zI2 = wceVar.i(zF) | (i3 == i4 ? z3 : false) | wceVar.j(lxmVar);
                Object objO1 = wceVar.o0();
                if (zI2 || objO1 == pk5Var2) {
                    objO1 = new rb2(zF, function1, lxmVar, (byte) 7);
                    wceVar.R0(objO1);
                }
                ArrayList arrayList2 = arrayList;
                fb20Var.u(zF, (Function0) objO1, null, false, null, null, false, szr.K(786128874, wceVar, new w5l(lxmVar, (byte) 14)), wceVar, 12582912, 124);
                arrayList2.add(Unit.a);
                arrayList = arrayList2;
                pk5Var2 = pk5Var2;
                i4 = 32;
                z3 = z3;
                i3 = i3;
            }
            function2 = function1;
            wceVar.w(false);
            wceVar.w(z3);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new czm(f0nVar, function2, i);
        }
    }

    public static final void f(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1682742245);
        if (wceVar.t0(i & 1, i != 0)) {
            p2j.A(new apy("Force T-Mobile Carrier Name"), c0r.b, null, wceVar, 48);
            p2j.b(new apy("Reset Constrained IAM"), b0n.d, null, wceVar, 48, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsj(i, (byte) 24);
        }
    }

    public static final void g(k0n k0nVar, rk5 rk5Var, int i) {
        wce wceVar;
        k0n k0nVar2 = k0nVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1072203236);
        int i2 = (wceVar2.j(k0nVar2) ? 4 : 2) | i;
        if (wceVar2.t0(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
            Unit unit = Unit.a;
            int i3 = i2 & 14;
            boolean zJ = (i3 == 4 || wceVar2.j(k0nVar2)) | wceVar2.j(context);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new tim((Object) k0nVar2, (Object) context, (Continuation) null, (byte) 8);
                wceVar2.R0(objO0);
            }
            isg.k(wceVar2, unit, (Function2) objO0);
            uhl uhlVarD0 = ut3.d0(k0nVar2.j, wceVar2, 0);
            uhl uhlVarD1 = ut3.d0(k0nVar2.k, wceVar2, 0);
            uhl uhlVarD2 = ut3.d0(k0nVar2.l, wceVar2, 0);
            uhl uhlVarD3 = ut3.d0(k0nVar2.n, wceVar2, 0);
            boolean zBooleanValue = ((Boolean) ut3.d0(k0nVar2.m, wceVar2, 0).getValue()).booleanValue();
            e0n e0nVar = (e0n) uhlVarD0.getValue();
            d0n d0nVar = (d0n) uhlVarD1.getValue();
            c0n c0nVar = (c0n) uhlVarD2.getValue();
            f0n f0nVar = (f0n) uhlVarD3.getValue();
            boolean z = i3 == 4 || wceVar2.j(k0nVar2);
            Object objO1 = wceVar2.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new ijm(1, k0nVar2, k0n.class, "onAction", "onAction(Lcom/alltrails/debug/drawer/toolboxes/network/NetworkToolboxViewModel$Action;)V", 0, (byte) 18);
                wceVar2.R0(objO1);
            }
            wceVar = wceVar2;
            b(zBooleanValue, e0nVar, d0nVar, c0nVar, f0nVar, (Function1) ((dfh) objO1), wceVar, 0);
        } else {
            k0nVar2 = k0nVar2;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new w5l(k0nVar2, i, (byte) 15);
        }
    }
}

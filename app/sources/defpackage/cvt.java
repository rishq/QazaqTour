package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import io.ktor.http.ContentType;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.e;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.jvm.internal.impl.descriptors.InvalidModuleException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class cvt {
    public static final gh5 a = new gh5(false, -1571120048, new ph5());
    public static final gh5 b = new gh5(false, -1455401925, new w720(1));
    public static final gh5 c = new gh5(false, 1421459717, new kh5(16));
    public static final gh5 d = new gh5(false, -2147107426, new gi5(11));
    public static final gh5 e = new gh5(false, 1459577463, new qi5((byte) 4));
    public static final pq8 f = new pq8("InvalidModuleNotifier", (byte) 2);
    public static final Object g = new Object();
    public static final i650 h = new i650(17);

    public static final void A(aal aalVar) {
        if (aalVar.q(f) != null) {
            throw new ClassCastException();
        }
        throw new InvalidModuleException("Accessing invalid module descriptor " + aalVar);
    }

    public static final void B(fc9 fc9Var, ArrayList arrayList, int i, String str) {
        fc9Var.getClass();
        str.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        if (200 <= i && i < 300) {
            fc9Var.r.mo44trySendJP2dKIU(new xb9("analytics.events.sent", arrayList.size()));
            return;
        }
        long size = arrayList.size();
        sm3 sm3Var = fc9Var.r;
        sm3Var.mo44trySendJP2dKIU(new xb9("analytics.events.dropped", size));
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((d33) it.next()).a());
        }
        sm3Var.mo44trySendJP2dKIU(new wb9(new hc9("analytics.events.dropped", System.currentTimeMillis() / 1000.0d, sjk.e(new Pair("events", arrayList2), new Pair("count", Integer.valueOf(arrayList.size())), new Pair("code", Integer.valueOf(i)), new Pair(ContentType.Message.TYPE, str)))));
    }

    public static final boolean C(Parcel parcel) {
        parcel.getClass();
        return parcel.readByte() == 1;
    }

    public static final void D(Parcel parcel, boolean z) {
        parcel.writeByte(z ? (byte) 1 : (byte) 0);
    }

    public static final void E(String str, char[] cArr, int i, int i2, int i3) {
        str.getClass();
        str.getChars(i2, i3, cArr, i);
    }

    public static final fgl F(hw6 hw6Var, Function1 function1) {
        hw6Var.getClass();
        function1.getClass();
        fgl fglVar = new fgl(hw6Var);
        fglVar.a.put(juf.d, new ht3(function1, (byte) 3));
        return fglVar;
    }

    public static final Object G(bvt bvtVar, Function1 function1, Continuation continuation) {
        yw7 yw7Var = new yw7(function1, null);
        sn00 sn00Var = (sn00) continuation.getContext().get(sn00.c);
        e eVar = sn00Var != null ? sn00Var.b : null;
        if (eVar != null) {
            return ln1.K0(eVar, yw7Var, continuation);
        }
        d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        try {
            imv imvVar = bvtVar.d;
            if (imvVar == null) {
                Intrinsics.l("internalTransactionExecutor");
                throw null;
            }
            imvVar.execute(new c86((Object) d74Var, (Object) bvtVar, (Object) yw7Var, (byte) 5));
            Object objO = d74Var.o();
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            return objO;
        } catch (RejectedExecutionException e2) {
            d74Var.cancel(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e2));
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
    public static final void a(final wvs wvsVar, final Function1 function1, rk5 rk5Var, int i) {
        final Function1 function2;
        byte b2;
        boolean z;
        boolean z2;
        Object obj;
        jy9 jy9Var = jy9.r;
        wvsVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(23920597);
        int i2 = i | (wceVar.h(wvsVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            vfx vfxVar = wvsVar.a;
            yvs yvsVar = wvsVar.e;
            o7l o7lVarN = yg8.n(o7lVarE, vfxVar.a(wceVar, 0).a, pwt.b(8.0f));
            zfx.b.getClass();
            float f2 = y29.D;
            o7l o7lVarG0 = ut3.G0(o7lVarN, f2, y29.E);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            idu iduVarA = hdu.a(al6.h, jy9.l, wceVar, 6);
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
            idu iduVarA2 = hdu.a(al6.b, jy9.m, wceVar, 48);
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
            h1r h1rVar = i1r.Companion;
            i1r i1rVar = wvsVar.b;
            h1rVar.getClass();
            h1r.a(i1rVar).c(j1r.Small, wceVar, 6);
            e78.d(wceVar, phw.r(l7lVar, y29.C));
            vlf vlfVar = vlf.u;
            final byte b3 = 1;
            vlfVar.J(chg.t, null, null, wvsVar.c, viy.Size100, 0, 0, null, null, null, wceVar, 24576, 998);
            wceVar.w(true);
            vlfVar.I(chg.r, null, null, r29.d, uiy.Size50, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            e78.d(wceVar, phw.g(l7lVar, y29.A));
            vlfVar.z(wvsVar.d, uiy.Size100, null, null, new uhy(1), 0, 0, null, null, null, wceVar, 48, 2028);
            if (yvsVar != null) {
                jwo.q(wceVar, -2144961645, l7lVar, f2, wceVar);
                int i3 = wc.a[yvsVar.c.ordinal()];
                pk5 pk5Var = qk5.a;
                if (i3 == 1) {
                    boolean z3 = false;
                    wceVar.F0(-2144793687);
                    o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                    cpy cpyVar = yvsVar.a;
                    boolean z4 = ((i2 & 14) == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
                    Object objO0 = wceVar.o0();
                    Object obj2 = objO0;
                    if (z4 || objO0 == pk5Var) {
                        final byte b4 = z3 ? (byte) 1 : (byte) 0;
                        Function0 function0 = new Function0() { // from class: uc
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (b4) {
                                    case 0:
                                        function1.invoke(wvsVar.e.b);
                                        break;
                                    default:
                                        function1.invoke(wvsVar.e.b);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(function0);
                        obj2 = function0;
                    }
                    function2 = function1;
                    jy9Var.E(cpyVar, null, (Function0) obj2, o7lVarE3, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    wceVar.w(false);
                    Unit unit = Unit.a;
                    z2 = z3;
                } else {
                    if (i3 != 2) {
                        throw yjx.p(wceVar, -2008852708, false);
                    }
                    wceVar.F0(-2144472279);
                    o7l o7lVarE4 = phw.e(l7lVar, 1.0f);
                    cpy cpyVar2 = yvsVar.a;
                    boolean z5 = ((i2 & 14) == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
                    Object objO1 = wceVar.o0();
                    if (z5 || objO1 == pk5Var) {
                        function2 = function1;
                        Function0 function3 = new Function0() { // from class: uc
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (b3) {
                                    case 0:
                                        function2.invoke(wvsVar.e.b);
                                        break;
                                    default:
                                        function2.invoke(wvsVar.e.b);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(function3);
                        obj = function3;
                    } else {
                        function2 = function1;
                        obj = objO1;
                    }
                    z2 = false;
                    jy9Var.y(cpyVar2, null, (Function0) obj, o7lVarE4, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    wceVar.w(false);
                    Unit unit2 = Unit.a;
                }
                wceVar.w(z2);
                z = z2;
            } else {
                function2 = function1;
                z = false;
                wceVar.F0(-2144219753);
                wceVar.w(false);
            }
            wceVar.w(true);
            b2 = z;
        } else {
            function2 = function1;
            b2 = 0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vc(wvsVar, function2, i, b2);
        }
    }

    public static final void b(gy gyVar, boolean z, Function1 function1, rk5 rk5Var, int i) {
        ex exVar;
        gyVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1048528550);
        boolean z2 = z;
        Function1 function2 = function1;
        int i2 = i | (wceVar.h(gyVar) ? 4 : 2) | (wceVar.i(z2) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            j42 j42Var = new j42(yg8.w(wceVar, R.dimen.space_300), true, new b31((byte) 25));
            o7l o7lVarF0 = ut3.F0(l7l.b, yg8.w(wceVar, R.dimen.space_300));
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            cpy cpyVar = gyVar.a;
            int i3 = ey.a[gyVar.b.ordinal()];
            if (i3 == 1) {
                exVar = ex.Caution;
            } else if (i3 == 2) {
                exVar = ex.Info;
            } else if (i3 == 3) {
                exVar = ex.Closure;
            } else {
                if (i3 != 4) {
                    k530.a();
                    return;
                }
                exVar = ex.Danger;
            }
            fos.b(exVar, cpyVar, null, wceVar, 0);
            wceVar.F0(404147989);
            for (jy jyVar : gyVar.c) {
                z0v.b(jyVar.b, jyVar.c, jyVar.e, jyVar.d, function2, z2, wceVar, (57344 & (i2 << 6)) | ((i2 << 12) & 458752));
                z2 = z;
                function2 = function1;
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy((Object) gyVar, z, (Object) function1, i, (byte) 0);
        }
    }

    public static final void c(final Function1 function1, final xsk xskVar, final dk2 dk2Var, final boolean z, final i4w i4wVar, final Function2 function2, final Function1 function3, final Function1 function4, final Function1 function5, final Function0 function0, final Function1 function6, rk5 rk5Var, final int i) {
        byte b2;
        dol dolVar;
        uhl uhlVar;
        dol dolVar2;
        function1.getClass();
        xskVar.getClass();
        dk2Var.getClass();
        i4wVar.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(330703819);
        int i2 = i | (wceVar.j(function1) ? 4 : 2) | (wceVar.h(xskVar) ? 32 : 16) | (wceVar.h(dk2Var) ? 256 : 128) | (wceVar.i(z) ? 2048 : 1024) | (wceVar.h(i4wVar) ? 16384 : 8192) | (wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(function4) ? 8388608 : 4194304) | (wceVar.j(function5) ? 67108864 : 33554432) | (wceVar.j(function0) ? 536870912 : 268435456);
        int i3 = wceVar.j(function6) ? 4 : 2;
        if (wceVar.t0(i2 & 1, ((306783379 & i2) == 306783378 && (i3 & 3) == 2) ? false : true)) {
            dol dolVarP = ghj.P(new vwl[0], wceVar);
            trw trwVar = (trw) wceVar.n(lm5.q);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.TRUE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar2 = (uhl) objO0;
            boolean zJ = wceVar.j(dolVarP) | ((i2 & 14) == 4);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                b2 = 1;
                dolVar = dolVarP;
                objO1 = new p1((Object) dolVar, (Object) function1, (Object) uhlVar2, (Continuation) null, (byte) 10);
                uhlVar = uhlVar2;
                wceVar.R0(objO1);
            } else {
                uhlVar = uhlVar2;
                dolVar = dolVarP;
                b2 = 1;
            }
            isg.k(wceVar, dolVar, (Function2) objO1);
            boolean zH = wceVar.h(dolVar) | wceVar.h(trwVar);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                dol dolVar3 = dolVar;
                f32 f32Var = new f32(trwVar, dolVar3, function1, function0, (byte) 1);
                dolVar2 = dolVar3;
                wceVar.R0(f32Var);
                objO2 = f32Var;
            } else {
                dolVar2 = dolVar;
            }
            Function0 function7 = (Function0) objO2;
            boolean z2 = !dk2Var.b;
            boolean zH2 = wceVar.h(function7);
            Object objO3 = wceVar.o0();
            if (zH2 || objO3 == pk5Var) {
                objO3 = new aj(function7, b2);
                wceVar.R0(objO3);
            }
            byte b3 = 0;
            yg8.b(0, 0, wceVar, (Function0) objO3, z2);
            boolean zJ2 = wceVar.j(dolVar2);
            Object objO4 = wceVar.o0();
            if (zJ2 || objO4 == pk5Var) {
                objO4 = new rj2(dolVar2, b3);
                wceVar.R0(objO4);
            }
            Function2 function8 = (Function2) objO4;
            boolean zJ3 = wceVar.j(dolVar2);
            Object objO5 = wceVar.o0();
            if (zJ3 || objO5 == pk5Var) {
                objO5 = new sj2(dolVar2, b3);
                wceVar.R0(objO5);
            }
            si3.o(i4wVar, function2, function3, function4, function8, (Function1) objO5, wceVar, (i2 >> 12) & 8190);
            boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
            boolean zJ4 = wceVar.j(dolVar2);
            Object objO6 = wceVar.o0();
            if (zJ4 || objO6 == pk5Var) {
                objO6 = new tj2(dolVar2, b3);
                wceVar.R0(objO6);
            }
            z0v.c((Function0) objO6, xskVar, dk2Var, z, function1, function5, function7, zBooleanValue, function6, 0, wceVar, ((i2 >> 9) & 458752) | (i2 & 8176) | (57344 & (i2 << 12)) | ((i3 << 24) & 234881024));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(xskVar, dk2Var, z, i4wVar, function2, function3, function4, function5, function0, function6, i) { // from class: uj2
                public final /* synthetic */ xsk c;
                public final /* synthetic */ dk2 d;
                public final /* synthetic */ boolean e;
                public final /* synthetic */ i4w f;
                public final /* synthetic */ Function2 g;
                public final /* synthetic */ Function1 h;
                public final /* synthetic */ Function1 i;
                public final /* synthetic */ Function1 j;
                public final /* synthetic */ Function0 k;
                public final /* synthetic */ Function1 l;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    cvt.c(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, (rk5) obj, iI0);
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
    public static final void d(List list, v6f v6fVar, rk5 rk5Var, int i) {
        Continuation continuation;
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(85419915);
        int i2 = (wceVar.h(list) ? 4 : 2) | i | (wceVar.h(v6fVar) ? 32 : 16);
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            boolean z = ((i2 & 14) == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    v6f v6fVar2 = (v6f) obj;
                    if (v6fVar != null) {
                        if (v6fVar2.i == v6fVar.i) {
                        }
                    }
                    arrayList.add(obj);
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(kf60.S((v6f) it.next()));
                }
                wceVar.R0(arrayList2);
                objO0 = arrayList2;
            }
            List list2 = (List) objO0;
            wceVar.F0(484169387);
            wra entries = to5.getEntries();
            ArrayList arrayList3 = new ArrayList(jz4.q(10, entries));
            Iterator<E> it2 = entries.iterator();
            while (true) {
                continuation = null;
                if (!it2.hasNext()) {
                    break;
                }
                to5 to5Var = (to5) it2.next();
                String strM = d6e.m(to5Var.getAttributeUid(), "-collapsed");
                w6f w6fVarZ = sao.Z(to5Var);
                b2p b2pVarO0 = cn3.o0(R.drawable.condition_pin_collapsed, wceVar, 0);
                long j = w6fVarZ.b.a(wceVar, 0).a;
                boolean zH = wceVar.h(strM) | wceVar.h(b2pVarO0) | wceVar.g(j);
                Object objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var) {
                    objO1 = hvo.v(b2pVarO0, j, 0.125f, null, 0.0f, 0L, SyslogConstants.LOG_ALERT);
                    wceVar.R0(objO1);
                }
                arrayList3.add(wgj.S(strM, (l61) objO1, null, wceVar, 124));
            }
            wceVar.w(false);
            boolean zH2 = wceVar.h(null);
            Object objO2 = wceVar.o0();
            if (zH2 || objO2 == pk5Var) {
                objO2 = new xje("condition-reports-collapsed");
                Unit unit = Unit.a;
                wceVar.R0(objO2);
            }
            xje xjeVar = (xje) objO2;
            boolean zJ = wceVar.j(arrayList3);
            Object objO3 = wceVar.o0();
            if (zJ || objO3 == pk5Var) {
                objO3 = new oy4(arrayList3, null);
                wceVar.R0(objO3);
            }
            f6j.b(arrayList3, (y3e) objO3, wceVar, 0);
            boolean zH3 = wceVar.h(xjeVar) | wceVar.j(list2);
            Object objO4 = wceVar.o0();
            if (zH3 || objO4 == pk5Var) {
                objO4 = new py4(xjeVar, list2, continuation, b2);
                wceVar.R0(objO4);
            }
            isg.k(wceVar, list2, (Function2) objO4);
            s2l s2lVar = s2l.t;
            Object objO5 = wceVar.o0();
            if (objO5 == pk5Var) {
                objO5 = hsh.Collapsed.getId();
                wceVar.R0(objO5);
            }
            String str = (String) objO5;
            String key = p9d.ConditionType.getKey();
            key.getClass();
            b5c[] b5cVarArr = {new b5c(key)};
            y4c y4cVar = new y4c("get");
            y4cVar.a(b5cVarArr[0]);
            b5c[] b5cVarArr2 = {y4cVar.c(), new b5c("-collapsed")};
            y4c y4cVar2 = new y4c("concat");
            for (int i3 = 0; i3 < 2; i3++) {
                y4cVar2.a(b5cVarArr2[i3]);
            }
            b5c b5cVarC = y4cVar2.c();
            s7g s7gVar = s7g.CENTER;
            b5c b5cVar = new b5c(-1.0d);
            String key2 = p9d.GroundReportSortOrder.getKey();
            key2.getClass();
            b5c[] b5cVarArr3 = {new b5c(key2)};
            y4c y4cVar3 = new y4c("get");
            y4cVar3.a(b5cVarArr3[0]);
            b5c[] b5cVarArr4 = {b5cVar, y4cVar3.c()};
            y4c y4cVar4 = new y4c("*");
            for (int i4 = 0; i4 < 2; i4++) {
                y4cVar4.a(b5cVarArr4[i4]);
            }
            b5c b5cVarC2 = y4cVar4.c();
            Object objO6 = wceVar.o0();
            if (objO6 == pk5Var) {
                objO6 = new xi4((byte) 7);
                wceVar.R0(objO6);
            }
            s2lVar.s(xjeVar, str, b5cVarC, s7gVar, true, true, b5cVarC2, (Function1) objO6, wceVar, 12807216, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new my4(list, v6fVar, i, b2);
        }
    }

    public static final void e(r87 r87Var, h99 h99Var, t77 t77Var, o7l o7lVar, rk5 rk5Var, int i) {
        h99Var.getClass();
        t77Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1234637776);
        int i2 = (wceVar.h(r87Var) ? 4 : 2) | i | (wceVar.h(h99Var) ? 32 : 16) | (wceVar.h(t77Var) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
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
            e78.d(wceVar, phw.g(l7l.b, y29.H));
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(-2081907845, wceVar, new x87(t77Var, h99Var, r87Var, b2)), wceVar, 48, 1);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) r87Var, (Object) h99Var, (Object) t77Var, (Object) o7lVar, i, (byte) 22);
        }
    }

    public static final void f(tfg tfgVar, Function1 function1, Function0 function0, Function1 function2, Function1 function3, Function2 function4, Function1 function5, Function1 function6, o7l o7lVar, rk5 rk5Var, int i) {
        function1.getClass();
        function0.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1637732473);
        int i2 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.j(function3) ? 16384 : 8192) | (wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(function6) ? 8388608 : 4194304) | (wceVar.h(o7lVar) ? 67108864 : 33554432);
        if (wceVar.t0(i2 & 1, (38347923 & i2) != 38347922)) {
            mbj.E(tfgVar, function1, o7lVar, new lcv(function0, function2, function3, function4, function5, function6), wceVar, (i2 & 126) | ((i2 >> 18) & 896), 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rq(tfgVar, function1, function0, function2, function3, function4, function5, function6, o7lVar, i);
        }
    }

    public static final void g(tfg tfgVar, a4e a4eVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        List list = tfgVar.b;
        a4eVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-533231434);
        int i2 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.j(a4eVar) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((yff) it.next()).a));
                }
                objO0 = arrayList.toString();
                wceVar.R0(objO0);
            }
            String str = (String) objO0;
            int iO = u84.O(302.0f, wceVar);
            int iO2 = u84.O(184.0f, wceVar);
            boolean z2 = i3 == 4;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                ArrayList arrayList2 = new ArrayList(jz4.q(10, tfgVar));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(nw4.q(iO, iO2, ((yff) it2.next()).b));
                }
                objO1 = isg.c0(arrayList2);
                wceVar.R0(objO1);
            }
            baj.k(str, (tfg) objO1, szr.K(507028477, wceVar, new wu1(tfgVar)), szr.K(-1578814338, wceVar, new lk7(tfgVar, a4eVar)), wceVar, 3456);
            o7lVar2 = l7l.b;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x87(tfgVar, a4eVar, o7lVar2, i, (byte) 16);
        }
    }

    public static final void h(String str, xac xacVar, qac qacVar, Function2 function2, rk5 rk5Var, int i) {
        xacVar.getClass();
        qacVar.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1932066466);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.h(xacVar) ? 32 : 16) | (wceVar.h(qacVar) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z = (i2 & 896) == 256;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new jn5((Object) qacVar, (Continuation) null, (byte) 19);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, qacVar, (Function2) objO0);
            uhl uhlVarU = hvo.u(xacVar.b, wceVar, 0);
            uhl uhlVarU2 = hvo.u(qacVar.c, wceVar, 0);
            uhl uhlVarU3 = hvo.u(qacVar.g, wceVar, 0);
            uhl uhlVarU4 = hvo.u(qacVar.e, wceVar, 0);
            uac uacVar = (uac) uhlVarU.getValue();
            zvz.j(str, uacVar != null ? uacVar.a : 1, (List) uhlVarU2.getValue(), (t9c) uhlVarU3.getValue(), (Long) uhlVarU4.getValue(), function2, wceVar, (i2 & 14) | ((i2 << 6) & 458752));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((Object) str, (Object) xacVar, (Object) qacVar, (Object) function2, i, (byte) 16);
        }
    }

    public static final void i(final g9f g9fVar, final b9f b9fVar, final int i, final int i2, o7l o7lVar, rk5 rk5Var, int i3) {
        int i4;
        o7l o7lVar2;
        g9fVar.getClass();
        b9fVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(754454821);
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? wceVar.h(g9fVar) : wceVar.j(g9fVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= (i3 & 64) == 0 ? wceVar.h(b9fVar) : wceVar.j(b9fVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar.f(i) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= wceVar.f(i2) ? 2048 : 1024;
        }
        int i5 = i4 | 24576;
        final byte b2 = 0;
        final byte b3 = 1;
        if (wceVar.t0(i5 & 1, (i5 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarT = e78.T(l7lVar, "GuideCardListItem.Root");
            boolean z = ((i5 & 7168) == 2048) | ((i5 & 14) == 4 || ((i5 & 8) != 0 && wceVar.j(g9fVar))) | ((i5 & SyslogConstants.LOG_ALERT) == 32 || ((i5 & 64) != 0 && wceVar.j(b9fVar))) | ((i5 & 896) == 256);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new Function0() { // from class: c9f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        b9fVar.invoke(g9fVar, Integer.valueOf(i), Integer.valueOf(i2));
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            }
            nat.m(o7lVarT, null, (Function0) objO0, szr.K(508537365, wceVar, new Function2() { // from class: d9f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = b2;
                    l7l l7lVar2 = l7l.b;
                    g9f g9fVar2 = g9fVar;
                    switch (b4) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                                pcg pcgVar = new pcg((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b));
                                String str = g9fVar2.c;
                                owt owtVar = f9f.a;
                                pcgVar.c = nw4.q(u84.O(155.0f, wceVar2), u84.O(191.0f, wceVar2) / 2, str);
                                p45.c(pcgVar.a(), null, phw.e(phw.c(l7lVar2, 0.5f), 1.0f), null, ofj.g, wceVar2, 1573296, 4024);
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var3 = (rk5) obj;
                            int iIntValue2 = ((Integer) obj2).intValue();
                            wce wceVar3 = (wce) rk5Var3;
                            if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                o7l o7lVarD = phw.d(ut3.I0(l7lVar2, yg8.w(wceVar3, R.dimen.space_12), yg8.w(wceVar3, R.dimen.space_12), yg8.w(wceVar3, R.dimen.space_12), yg8.w(wceVar3, R.dimen.space_16)), 1.0f);
                                String str2 = g9fVar2.b;
                                mcf mcfVar = mcf.Tiny;
                                mx8 mx8Var = zfx.a;
                                eg4.l(str2, o7lVarD, mcfVar, l29.d.d(wceVar3), o29.d.d(wceVar3), null, 0, wceVar3, 384, 96);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), szr.K(1672118550, wceVar, new Function2() { // from class: d9f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = b3;
                    l7l l7lVar2 = l7l.b;
                    g9f g9fVar2 = g9fVar;
                    switch (b4) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                                pcg pcgVar = new pcg((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b));
                                String str = g9fVar2.c;
                                owt owtVar = f9f.a;
                                pcgVar.c = nw4.q(u84.O(155.0f, wceVar2), u84.O(191.0f, wceVar2) / 2, str);
                                p45.c(pcgVar.a(), null, phw.e(phw.c(l7lVar2, 0.5f), 1.0f), null, ofj.g, wceVar2, 1573296, 4024);
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var3 = (rk5) obj;
                            int iIntValue2 = ((Integer) obj2).intValue();
                            wce wceVar3 = (wce) rk5Var3;
                            if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                o7l o7lVarD = phw.d(ut3.I0(l7lVar2, yg8.w(wceVar3, R.dimen.space_12), yg8.w(wceVar3, R.dimen.space_12), yg8.w(wceVar3, R.dimen.space_12), yg8.w(wceVar3, R.dimen.space_16)), 1.0f);
                                String str2 = g9fVar2.b;
                                mcf mcfVar = mcf.Tiny;
                                mx8 mx8Var = zfx.a;
                                eg4.l(str2, o7lVarD, mcfVar, l29.d.d(wceVar3), o29.d.d(wceVar3), null, 0, wceVar3, 384, 96);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), wceVar, 27648);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e9f(g9fVar, b9fVar, i, i2, o7lVar2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0197  */
    public static final void j(ky1 ky1Var, cph cphVar, dbg dbgVar, Function1 function1, Function1 function2, int i, rk5 rk5Var, int i2) {
        wce wceVar;
        ky1 ky1Var2 = ky1Var;
        ky1Var2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1743538382);
        int i3 = i2 | (wceVar2.j(ky1Var2) ? 4 : 2) | (wceVar2.h(cphVar) ? 32 : 16) | (wceVar2.j(dbgVar) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.j(function2) ? 16384 : 8192) | (wceVar2.f(i) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            uhl uhlVarD0 = ut3.d0(ky1Var2.K, wceVar2, 0);
            uhl uhlVarD1 = ut3.d0(ky1Var2.B, wceVar2, 0);
            az1 az1Var = (az1) uhlVarD0.getValue();
            yy1 yy1Var = az1Var instanceof yy1 ? (yy1) az1Var : null;
            ycd ycdVar = yy1Var != null ? yy1Var.m : null;
            int i4 = i3 & 14;
            boolean zH = wceVar2.h(uhlVarD0) | ((i3 & 57344) == 16384) | (i4 == 4 || wceVar2.j(ky1Var2)) | wceVar2.j(dbgVar);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                a01 a01Var = new a01((Object) uhlVarD0, (Object) function2, (Object) ky1Var2, (Object) dbgVar, (Continuation) null, (byte) 19);
                ky1Var2 = ky1Var2;
                wceVar2.R0(a01Var);
                objO0 = a01Var;
            }
            isg.k(wceVar2, ycdVar, (Function2) objO0);
            az1 az1Var2 = (az1) uhlVarD0.getValue();
            os1 os1Var = (os1) uhlVarD1.getValue();
            boolean z = i4 == 4 || wceVar2.j(ky1Var2);
            Object objO1 = wceVar2.o0();
            if (z || objO1 == pk5Var) {
                xef xefVar = new xef(1, ky1Var2, ky1.class, "onEvent", "onEvent(Lcom/qazaqtour/ar/finder/ui/model/ArFinderEvent;)V", 0, (byte) 17);
                wceVar2.R0(xefVar);
                objO1 = xefVar;
            }
            int i5 = i3 >> 3;
            k(az1Var2, os1Var, (Function1) ((dfh) objO1), function1, i, wceVar2, (i3 & 7168) | (i5 & 57344));
            if (((os1) uhlVarD1.getValue()).g()) {
                os1 os1Var2 = (os1) uhlVarD1.getValue();
                os1Var2.getClass();
                if (os1Var2 instanceof ns1) {
                    wceVar2.F0(1584295132);
                    az1 az1Var3 = (az1) uhlVarD0.getValue();
                    os1 os1Var3 = (os1) uhlVarD1.getValue();
                    boolean z2 = i4 == 4 || wceVar2.j(ky1Var2);
                    Object objO2 = wceVar2.o0();
                    if (z2 || objO2 == pk5Var) {
                        xef xefVar2 = new xef(1, ky1Var, ky1.class, "onEvent", "onEvent(Lcom/qazaqtour/ar/finder/ui/model/ArFinderEvent;)V", 0, (byte) 18);
                        ky1Var2 = ky1Var;
                        wceVar2.R0(xefVar2);
                        objO2 = xefVar2;
                    }
                    sao.q(az1Var3, os1Var3, (Function1) ((dfh) objO2), wceVar2, 0);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(1584468112);
                    wceVar2.w(false);
                }
            } else {
                wceVar2.F0(1584468112);
                wceVar2.w(false);
            }
            if (((os1) uhlVarD1.getValue()).f()) {
                wceVar2.F0(1584533770);
                boolean z3 = i4 == 4 || wceVar2.j(ky1Var2);
                Object objO3 = wceVar2.o0();
                if (z3 || objO3 == pk5Var) {
                    objO3 = new bx1(ky1Var2, (byte) 1);
                    wceVar2.R0(objO3);
                }
                Function0 function0 = (Function0) objO3;
                Object objO4 = wceVar2.o0();
                if (objO4 == pk5Var) {
                    objO4 = new alg((byte) 18);
                    wceVar2.R0(objO4);
                }
                wceVar = wceVar2;
                k4q.m(cphVar, function0, (Function0) objO4, cphVar, phw.d(l7l.b, 1.0f), wceVar, (i5 & 14) | 24960 | ((i3 << 6) & 7168));
                wceVar.w(false);
            } else {
                wceVar = wceVar2;
                wceVar.F0(1584908560);
                wceVar.w(false);
            }
        } else {
            ky1Var2 = ky1Var2;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob(ky1Var2, cphVar, dbgVar, function1, function2, i, i2);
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
    public static final void k(az1 az1Var, os1 os1Var, Function1 function1, Function1 function2, int i, rk5 rk5Var, int i2) {
        int i3;
        Function1 function3 = function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(349828285);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(az1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(os1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.f(i) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            Unit unit = Unit.a;
            int i4 = i3 & 896;
            boolean z = i4 == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            Continuation continuation = null;
            if (z || objO0 == pk5Var) {
                objO0 = new hv1((byte) 7, continuation, function3);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.a(0.0f);
                wceVar.R0(objO1);
            }
            fqw fqwVar = (fqw) objO1;
            boolean z2 = az1Var instanceof yy1;
            yy1 yy1Var = z2 ? (yy1) az1Var : null;
            ycd ycdVar = yy1Var != null ? yy1Var.m : null;
            int i5 = i3 & 14;
            boolean z3 = i5 == 4;
            Object objO2 = wceVar.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new c2f((Object) az1Var, (Object) fqwVar, (Continuation) null, (byte) 24);
                wceVar.R0(objO2);
            }
            isg.k(wceVar, ycdVar, (Function2) objO2);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            ka3 ka3Var = jy9.c;
            int i6 = i3;
            mok mokVarC = rj3.c(ka3Var, false);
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
            js1 js1Var = (js1) wceVar.n(u3j.a);
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = isg.y(h.b, wceVar);
                wceVar.R0(objO3);
            }
            to6 to6Var = (to6) objO3;
            boolean zH = wceVar.h(js1Var) | wceVar.h(to6Var);
            Object objO4 = wceVar.o0();
            if (zH || objO4 == pk5Var) {
                objO4 = new g6d();
                ln1.f0(to6Var, null, null, new lfc(objO4, (Object) js1Var, (Continuation) null, (byte) 5), 3);
                wceVar.R0(objO4);
            }
            g6d g6dVar = (g6d) objO4;
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            mok mokVarC2 = rj3.c(ka3Var, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarD2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            if (Intrinsics.f(az1Var, xy1.a)) {
                wceVar.F0(230782272);
                nn1.b(null, wceVar, 0);
                wceVar.w(false);
                function3 = function1;
            } else if (z2) {
                wceVar.F0(230908380);
                u84.b((yy1) az1Var, os1Var, function1, g6dVar, function2, phw.d(l7lVar, 1.0f), i, wceVar, i5 | 196608 | (i6 & SyslogConstants.LOG_ALERT) | i4 | ((i6 << 3) & 57344) | (3670016 & (i6 << 6)));
                function3 = function1;
                o7l o7lVarK = a930.k(l7lVar, fqwVar.g());
                mx8 mx8Var = zfx.a;
                rj3.a(phw.d(yg8.n(o7lVarK, e19.d.d(wceVar), bb20.k), 1.0f), wceVar, 0);
                wceVar.w(false);
            } else {
                function3 = function1;
                if (!(az1Var instanceof zy1)) {
                    throw yjx.p(wceVar, 700180383, false);
                }
                wceVar.F0(231702507);
                pph pphVar = ((zy1) az1Var).a;
                boolean z4 = i4 == 256;
                Object objO5 = wceVar.o0();
                if (z4 || objO5 == pk5Var) {
                    objO5 = new fsf(function3, (byte) 9);
                    wceVar.R0(objO5);
                }
                mwr.r(pphVar, (Function0) objO5, wceVar, 0);
                wceVar.w(false);
            }
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tbe(az1Var, os1Var, function3, function2, i, i2);
        }
    }

    public static final void l(guj gujVar, o7l o7lVar, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function2 function6, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        int i4;
        boolean z2;
        int i5;
        Function0 function7;
        int i6;
        Function0 function8;
        int i7;
        Function0 function9;
        int i8;
        int i9;
        int i10;
        int i11;
        Function2 function10;
        wce wceVar;
        Function0 function11;
        Function0 function12;
        o7l o7lVar3;
        boolean z3;
        Function0 function13;
        Function0 function14;
        Function0 function15;
        Function0 function16;
        Function0 function17;
        Function0 function18;
        Function0 function19;
        Function0 function20;
        Function0 function21;
        Function0 function22;
        Function0 function23;
        guj gujVar2;
        int i12;
        Function0 function24;
        gujVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1434953781);
        if ((i & 6) == 0) {
            i3 = i | (wceVar2.h(gujVar) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i13 = i2 & 2;
        if (i13 != 0) {
            i4 = i3 | 48;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i3 | (wceVar2.h(o7lVar2) ? 32 : 16);
        }
        int i14 = i2 & 4;
        if (i14 != 0) {
            i5 = i4 | 384;
            z2 = z;
        } else {
            z2 = z;
            i5 = i4 | (wceVar2.i(z2) ? 256 : 128);
        }
        int i15 = i2 & 8;
        if (i15 != 0) {
            i6 = i5 | 3072;
            function7 = function0;
        } else {
            function7 = function0;
            i6 = i5 | (wceVar2.j(function7) ? 2048 : 1024);
        }
        int i16 = i2 & 16;
        if (i16 != 0) {
            i7 = i6 | 24576;
            function8 = function1;
        } else {
            function8 = function1;
            i7 = i6 | (wceVar2.j(function8) ? 16384 : 8192);
        }
        int i17 = i2 & 32;
        if (i17 != 0) {
            i8 = i7 | 196608;
            function9 = function2;
        } else {
            function9 = function2;
            i8 = i7 | (wceVar2.j(function9) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        }
        int i18 = i2 & 64;
        if (i18 != 0) {
            i9 = i8 | 1572864;
        } else {
            i9 = i8 | (wceVar2.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        }
        int i19 = i9;
        int i20 = i2 & 128;
        if (i20 != 0) {
            i10 = i19 | 12582912;
        } else {
            i10 = i19 | (wceVar2.j(function4) ? 8388608 : 4194304);
        }
        int i21 = i2 & 256;
        if (i21 != 0) {
            i11 = i10 | 100663296;
        } else {
            i11 = i10 | (wceVar2.j(function5) ? 67108864 : 33554432);
        }
        int i22 = i11;
        if (wceVar2.t0(i22 & 1, (i22 & 306783379) != 306783378)) {
            l7l l7lVar = l7l.b;
            o7l o7lVar4 = i13 != 0 ? l7lVar : o7lVar2;
            boolean z4 = i14 != 0 ? false : z2;
            pk5 pk5Var = qk5.a;
            if (i15 != 0) {
                Object objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    objO0 = new nei((byte) 4);
                    wceVar2.R0(objO0);
                }
                function17 = (Function0) objO0;
            } else {
                function17 = function7;
            }
            if (i16 != 0) {
                Object objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = new nei((byte) 5);
                    wceVar2.R0(objO1);
                }
                function18 = (Function0) objO1;
            } else {
                function18 = function8;
            }
            byte b2 = 6;
            if (i17 != 0) {
                Object objO2 = wceVar2.o0();
                if (objO2 == pk5Var) {
                    objO2 = new nei(b2);
                    wceVar2.R0(objO2);
                }
                function19 = (Function0) objO2;
            } else {
                function19 = function9;
            }
            if (i18 != 0) {
                Object objO3 = wceVar2.o0();
                if (objO3 == pk5Var) {
                    objO3 = new nei((byte) 7);
                    wceVar2.R0(objO3);
                }
                function20 = (Function0) objO3;
            } else {
                function20 = function3;
            }
            if (i20 != 0) {
                Object objO4 = wceVar2.o0();
                if (objO4 == pk5Var) {
                    objO4 = new nei((byte) 8);
                    wceVar2.R0(objO4);
                }
                function21 = (Function0) objO4;
            } else {
                function21 = function4;
            }
            if (i21 != 0) {
                Object objO5 = wceVar2.o0();
                if (objO5 == pk5Var) {
                    objO5 = new nei((byte) 9);
                    wceVar2.R0(objO5);
                }
                function22 = (Function0) objO5;
            } else {
                function22 = function5;
            }
            o7l o7lVarD = phw.d(o7lVar4, 1.0f);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            vlf vlfVar = vlf.j;
            fk3 fk3Var = fk3.a;
            o7l o7lVarJ0 = ut3.J0(fk3Var.a(l7lVar, ka3Var), 16.0f, 16.0f, 0.0f, 0.0f, 12);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            o7l o7lVar5 = o7lVar4;
            vlfVar.x(bx8.D, "Close Map Controls", null, o7lVarJ0, false, a8g.SMALL, null, y7g.b, function21, wceVar2, ((i22 << 3) & 234881024) | 12779952, 80);
            Function0 function25 = function21;
            wce wceVar3 = wceVar2;
            o7l o7lVarJ1 = ut3.J0(fk3Var.a(l7lVar, jy9.e), 0.0f, 16.0f, 16.0f, 0.0f, 9);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            Function0 function26 = function17;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar3, 0);
            int iHashCode2 = Long.hashCode(wceVar3.T);
            q2q q2qVarP2 = wceVar3.p();
            o7l o7lVarF2 = e78.F(wceVar3, o7lVarJ1);
            wceVar3.J0();
            Function0 function27 = function18;
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, x05VarA, wa1Var);
            h7z.f(wceVar3, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar3, wa1Var3, wceVar3, qa0Var);
            h7z.f(wceVar3, o7lVarF2, wa1Var4);
            if (z4) {
                wceVar3.F0(1701621780);
                float f2 = xbg.a;
                Function0 function28 = function19;
                gsv.k.u(function28, null, 0, null, wceVar3, (i22 >> 15) & 14, 14);
                function23 = function28;
                wceVar3.w(false);
                gujVar2 = gujVar;
                i12 = i22;
            } else {
                function23 = function19;
                wceVar3.F0(1701763729);
                gujVar2 = gujVar;
                i12 = i22;
                ofj.q.F(gujVar2.b, true, function23, function26, function27, null, 0, null, wceVar3, ((i22 >> 9) & 896) | 48 | (i12 & 7168) | (57344 & i12), 224);
                wceVar3 = wceVar3;
                wceVar3.w(false);
            }
            o7l o7lVarJ2 = ut3.J0(l7lVar, 0.0f, 16.0f, 0.0f, 0.0f, 13);
            boolean z5 = gujVar2.d;
            int i23 = i12;
            ipa ipaVarF = bpa.f(null, 3);
            w1b w1bVarG = bpa.g(null, 3);
            gh5 gh5VarK = szr.K(-1241161975, wceVar3, new wji(function22, gujVar2, (byte) 0));
            Function0 function29 = function22;
            wce wceVar4 = wceVar3;
            j740.b(y05.a, z5, o7lVarJ2, ipaVarF, w1bVarG, null, gh5VarK, wceVar4, 1600902, 16);
            wceVar4.w(true);
            o7l o7lVarA = fk3Var.a(l7lVar, jy9.i);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar4, 0);
            int iHashCode3 = Long.hashCode(wceVar4.T);
            q2q q2qVarP3 = wceVar4.p();
            o7l o7lVarF3 = e78.F(wceVar4, o7lVarA);
            wceVar4.J0();
            if (wceVar4.S) {
                wceVar4.o(vuhVar);
            } else {
                wceVar4.U0();
            }
            h7z.f(wceVar4, x05VarA2, wa1Var);
            h7z.f(wceVar4, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar4, wa1Var3, wceVar4, qa0Var);
            h7z.f(wceVar4, o7lVarF3, wa1Var4);
            if (gujVar.a) {
                wceVar4.F0(327334400);
                vlf vlfVar2 = vlf.r;
                float f3 = y29.E;
                Function0 function30 = function20;
                vlfVar2.P((i23 >> 18) & 14, 0, wceVar4, ut3.J0(l7lVar, f3, 0.0f, 0.0f, f3, 6), function30);
                wceVar = wceVar4;
                function24 = function30;
                wceVar.w(false);
            } else {
                wceVar = wceVar4;
                function24 = function20;
                wceVar.F0(327619290);
                wceVar.w(false);
            }
            function10 = function6;
            function10.invoke(wceVar, 6);
            wceVar.w(true);
            wceVar.w(true);
            function11 = function24;
            function15 = function23;
            function13 = function26;
            function14 = function27;
            function12 = function29;
            function16 = function25;
            z3 = z4;
            o7lVar3 = o7lVar5;
        } else {
            function10 = function6;
            wceVar = wceVar2;
            wceVar.w0();
            function11 = function3;
            function12 = function5;
            o7lVar3 = o7lVar2;
            z3 = z2;
            function13 = function7;
            function14 = function8;
            function15 = function9;
            function16 = function4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tq(gujVar, o7lVar3, z3, function13, function14, function15, function11, function16, function12, function10, i, i2);
        }
    }

    public static final void m(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1459258574);
        if (wceVar.t0(i & 1, i != 0)) {
            zfx.b.getClass();
            j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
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
            x94.a(sao.a, wceVar, 6, 0);
            x05 x05VarA2 = v05.a(al6.d, ia3Var, wceVar, 0);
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
            vlf.u.J(new apy("City, Lake, and Valley View Loop"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 1022);
            n("Ernest E Debs Regional Park", wceVar, 6);
            n("★ 4.6 · Moderate · 2.9 mi · Est. 1.5–2 hr", wceVar, 6);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kb(i, (byte) 21);
        }
    }

    public static final void n(String str, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2105229101);
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            vlf vlfVar = vlf.u;
            apy apyVar = new apy(str);
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.I(apyVar, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v94(str, i, (byte) 1);
        }
    }

    public static final void o(Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(543002448);
        int i2 = (wceVar.j(function1) ? 4 : 2) | i;
        l7l l7lVar = l7l.b;
        int i3 = i2 | (wceVar.h(l7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            j42 j42Var = new j42(16.0f, true, new b31((byte) 25));
            cso csoVarN = ut3.N(24.0f, 0.0f, 24.0f, 40.0f, 2);
            boolean z = (i3 & 14) == 4;
            Object objO0 = wceVar.o0();
            byte b2 = 3;
            if (z || objO0 == qk5.a) {
                objO0 = new k5a(function1, b2);
                wceVar.R0(objO0);
            }
            p45.f(l7lVar, null, csoVarN, j42Var, null, null, false, null, (Function1) objO0, wceVar, ((i3 >> 3) & 14) | 24960, 490);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new de(function1, i, (byte) 9);
        }
    }

    public static final void p(r5x r5xVar, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            znk znkVar = (znk) list.get(i);
            Object objX = hzg.x(znkVar);
            if (objX == null) {
                znkVar.r();
                objX = new pv5();
            }
            e86 e86VarB = r5xVar.b(objX.toString());
            if (e86VarB != null) {
                e86VarB.g0 = znkVar;
                w86 w86Var = e86VarB.h0;
                if (w86Var != null) {
                    w86Var.h0 = znkVar;
                }
            }
            znkVar.r();
        }
    }

    public static final boolean q(int i, gnd gndVar) {
        if (i == 1) {
            return true;
        }
        if (i == 0) {
            return !(((ong) ((nqw) ((qng) ((png) yg8.u(gndVar, lm5.m))).a).getValue()).a == 1);
        }
        if (i == 2) {
            return false;
        }
        k530.f("Unknown Focusability");
        return false;
    }

    public static final Object r(bvt bvtVar, Function1 function1, Continuation continuation) {
        if (bvtVar.r() && bvtVar.v() && bvtVar.s()) {
            return function1.invoke(continuation);
        }
        return continuation.getContext().get(dvt.b) == null ? function1.invoke(continuation) : G(bvtVar, function1, continuation);
    }

    public static final zg1 s(zg1 zg1Var, zg1 zg1Var2) {
        zg1Var.getClass();
        zg1Var2.getClass();
        if (zg1Var.isEmpty()) {
            return zg1Var2;
        }
        return zg1Var2.isEmpty() ? zg1Var : new bh1(w52.X(new zg1[]{zg1Var, zg1Var2}), (byte) 1);
    }

    public static final p3 t(ceh cehVar) {
        cehVar.getClass();
        List<igh> listS = u84.s(cehVar);
        ArrayList arrayList = new ArrayList(jz4.q(10, listS));
        for (igh ighVar : listS) {
            arrayList.add(new KTypeProjection(e78.t(ighVar, null, 7), rgh.INVARIANT));
        }
        return e78.v(cehVar, arrayList, false, null, 14);
    }

    public static xmg u(nl1 nl1Var, InputConnection inputConnection, EditorInfo editorInfo) {
        return new xmg(inputConnection, new mqe(nl1Var, (byte) 24));
    }

    public static final ArrayList v(ceh cehVar) {
        cehVar.getClass();
        Collection collectionR = cehVar.r();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionR) {
            if (obj instanceof dfh) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static String w() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + ServerSentEventKt.COLON + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "()";
    }

    public static String x() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + ServerSentEventKt.COLON + stackTraceElement.getLineNumber() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    public static String y(int i, Context context) {
        if (i == -1) {
            return "UNKNOWN";
        }
        try {
            i = context.getResources().getResourceEntryName(i);
            return i;
        } catch (Exception unused) {
            return fbu.f(i, CallerData.NA);
        }
    }

    public static String z(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }
}

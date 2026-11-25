package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class bkb {
    public static final j210 a = uq50.o0(800, 0, null, 6);
    public static final j210 b = uq50.o0(800, 0, null, 6);

    public static final void a(final tmw tmwVar, final ikb ikbVar, final ahz ahzVar, final r6p r6pVar, final pz1 pz1Var, final lse lseVar, final z7b z7bVar, final ekb ekbVar, final gdb gdbVar, final boolean z, final Function0 function0, final Function0 function1, final acb acbVar, rk5 rk5Var, final int i) {
        wce wceVar;
        ikbVar.getClass();
        ahzVar.getClass();
        r6pVar.getClass();
        pz1Var.getClass();
        lseVar.getClass();
        gdbVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1227096464);
        int i2 = i | (wceVar2.j(tmwVar) ? 4 : 2) | (wceVar2.h(ikbVar) ? 32 : 16) | (wceVar2.h(ahzVar) ? 256 : 128) | (wceVar2.h(r6pVar) ? 2048 : 1024) | (wceVar2.h(pz1Var) ? 16384 : 8192) | (wceVar2.h(lseVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(z7bVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.h(ekbVar) ? 8388608 : 4194304) | (wceVar2.h(gdbVar) ? 67108864 : 33554432) | (wceVar2.i(z) ? 536870912 : 268435456);
        int i3 = (wceVar2.j(function0) ? (char) 4 : (char) 2) | (wceVar2.j(function1) ? ' ' : (char) 16) | (wceVar2.j(acbVar) ? 256 : 128);
        if (wceVar2.t0(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 147) == 146) ? false : true)) {
            Unit unit = Unit.a;
            boolean z2 = ((i3 & 896) == 256) | ((i2 & 14) == 4 || wceVar2.j(tmwVar));
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new b6a((Object) tmwVar, (Object) acbVar, (byte) 14);
                wceVar2.R0(objO0);
            }
            d0f.i(unit, null, (Function1) objO0, wceVar2, 6);
            if (ikbVar instanceof gkb) {
                wceVar2.F0(1965036304);
                wceVar2.w(false);
            } else if (ikbVar instanceof fkb) {
                wceVar2.F0(1965102954);
                boolean z3 = ((fkb) ikbVar).b;
                boolean z4 = (i2 & 29360128) == 8388608;
                Object objO1 = wceVar2.o0();
                if (z4 || objO1 == pk5Var) {
                    objO1 = new ijb(0, ekbVar, pjb.class, "onGetReminderClicked", "onGetReminderClicked()V", 0, (byte) 1);
                    wceVar2.R0(objO1);
                }
                b0f.b(z3, (Function0) ((dfh) objO1), wceVar2, 0);
                wceVar2.w(false);
            } else {
                if (!(ikbVar instanceof hkb)) {
                    throw yjx.p(wceVar2, -1876270628, false);
                }
                wceVar2.F0(1965560917);
                o7l o7lVarD = phw.d(l7l.b, 1.0f);
                zfx.b.getClass();
                cso csoVarM = ut3.M(2, y29.G, 0.0f);
                boolean z5 = ((29360128 & i2) == 8388608) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((234881024 & i2) == 67108864) | ((1879048192 & i2) == 536870912) | ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256) | ((458752 & i2) == 131072) | ((i2 & 7168) == 2048) | ((57344 & i2) == 16384) | ((i2 & 3670016) == 1048576);
                Object objO2 = wceVar2.o0();
                if (z5 || objO2 == pk5Var) {
                    Function1 function2 = new Function1() { // from class: ujb
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            m0i m0iVar = (m0i) obj;
                            m0iVar.getClass();
                            m0i.e(m0iVar, null, null, u84.c, 3);
                            hkb hkbVar = (hkb) ikbVar;
                            List list = hkbVar.b;
                            ArrayList arrayList = hkbVar.c;
                            if (list == null && arrayList.isEmpty()) {
                                m0i.e(m0iVar, null, null, u84.d, 3);
                            } else {
                                List list2 = hkbVar.b;
                                if (list2 != null) {
                                    m0i.e(m0iVar, null, null, new gh5(true, -948034582, new wjb(list2, gdbVar, z, function0, function1, ekbVar)), 3);
                                    m0i.e(m0iVar, null, null, u84.e, 3);
                                }
                                m0iVar.f(arrayList.size(), null, new akb(arrayList, (byte) 0), new gh5(true, 802480018, new z6b(arrayList, ahzVar, lseVar, r6pVar, pz1Var, (byte) 1)));
                                if (arrayList.size() >= 5) {
                                    m0i.e(m0iVar, null, null, new gh5(true, -981109380, new uu1(z7bVar, (byte) 21)), 3);
                                }
                            }
                            return Unit.a;
                        }
                    };
                    wceVar2.R0(function2);
                    objO2 = function2;
                }
                wceVar = wceVar2;
                p45.d(o7lVarD, null, csoVarM, null, null, null, false, null, (Function1) objO2, wceVar, 6, 506);
                wceVar.w(false);
            }
            wceVar = wceVar2;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(ikbVar, ahzVar, r6pVar, pz1Var, lseVar, z7bVar, ekbVar, gdbVar, z, function0, function1, acbVar, i) { // from class: vjb
                public final /* synthetic */ ikb c;
                public final /* synthetic */ ahz d;
                public final /* synthetic */ r6p e;
                public final /* synthetic */ pz1 f;
                public final /* synthetic */ lse g;
                public final /* synthetic */ z7b h;
                public final /* synthetic */ ekb i;
                public final /* synthetic */ gdb j;
                public final /* synthetic */ boolean k;
                public final /* synthetic */ Function0 l;
                public final /* synthetic */ Function0 m;
                public final /* synthetic */ acb n;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(9);
                    bkb.a(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0186  */
    public static final void b(final boolean z, final u1o u1oVar, final ikb ikbVar, final ekb ekbVar, final gdb gdbVar, final tmw tmwVar, final ahz ahzVar, final r6p r6pVar, final pz1 pz1Var, final lse lseVar, final z7b z7bVar, final acb acbVar, final Function1 function1, rk5 rk5Var, final int i, final int i2) {
        int i3;
        wce wceVar;
        Object obj;
        u1oVar.getClass();
        ikbVar.getClass();
        gdbVar.getClass();
        ahzVar.getClass();
        r6pVar.getClass();
        pz1Var.getClass();
        lseVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1315509806);
        int i4 = (wceVar2.i(z) ? 4 : 2) | i | (wceVar2.j(u1oVar) ? 32 : 16) | (wceVar2.h(ikbVar) ? 256 : 128);
        if ((i & 3072) == 0) {
            i4 |= wceVar2.j(ekbVar) ? 2048 : 1024;
        }
        int i5 = i4 | (wceVar2.h(gdbVar) ? 16384 : 8192);
        if ((i & 196608) == 0) {
            i5 |= wceVar2.j(tmwVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i6 = i5 | (wceVar2.h(ahzVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.h(r6pVar) ? 8388608 : 4194304) | (wceVar2.h(pz1Var) ? 67108864 : 33554432) | (wceVar2.h(lseVar) ? 536870912 : 268435456);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar2.j(z7bVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(acbVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(function1) ? 256 : 128;
        }
        int i7 = i3;
        if (wceVar2.t0(i6 & 1, ((i6 & 306783379) == 306783378 && (i7 & 147) == 146) ? false : true)) {
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z2 = ((i7 & SyslogConstants.LOG_ALERT) == 32) | ((i6 & 7168) == 2048 || wceVar2.j(ekbVar)) | ((i6 & 14) == 4);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new v6b(z, ekbVar, acbVar, (Continuation) null);
                wceVar2.R0(objO0);
            }
            isg.k(wceVar2, boolValueOf, (Function2) objO0);
            boolean z3 = z && !(ikbVar instanceof gkb);
            boolean zI = wceVar2.i(z3);
            Object objO1 = wceVar2.o0();
            if (zI || objO1 == pk5Var) {
                if (ikbVar instanceof hkb) {
                    hkb hkbVar = (hkb) ikbVar;
                    if (hkbVar.b == null || !hkbVar.c.isEmpty()) {
                        obj = cjb.INSTANCE;
                    } else {
                        obj = fjb.INSTANCE;
                    }
                } else {
                    obj = cjb.INSTANCE;
                }
                objO1 = obj;
                wceVar2.R0(objO1);
            }
            final gjb gjbVar = (gjb) objO1;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = new rjb((byte) 0);
                wceVar2.R0(objO2);
            }
            j210 j210Var = a;
            ipa ipaVarO = bpa.o(j210Var, (Function1) objO2);
            boolean z4 = z3;
            j210 j210Var2 = b;
            ipa ipaVarA = ipaVarO.a(bpa.f(j210Var2, 2));
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = new rjb((byte) 1);
                wceVar2.R0(objO3);
            }
            wceVar = wceVar2;
            j740.g(z4, null, ipaVarA, bpa.s(j210Var, (Function1) objO3).a(bpa.g(j210Var2, 2)), null, szr.K(589477546, wceVar, new y3e() { // from class: sjb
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
                @Override // defpackage.y3e
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    float fD;
                    i1r i1rVar;
                    rk5 rk5Var2 = (rk5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((od1) obj2).getClass();
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                        Object objO4 = wceVar3.o0();
                        pk5 pk5Var2 = qk5.a;
                        if (objO4 == pk5Var2) {
                            objO4 = b.d(Boolean.TRUE, vlf.t);
                            wceVar3.R0(objO4);
                        }
                        uhl uhlVar = (uhl) objO4;
                        ikb ikbVar2 = ikbVar;
                        if (ikbVar2 instanceof fkb) {
                            wceVar3.F0(-995534916);
                            wceVar3.w(false);
                            fD = 0.0f;
                        } else {
                            wceVar3.F0(-995499359);
                            WeakHashMap weakHashMap = p530.x;
                            fD = uq50.j(wsy.a(wceVar3).g, wceVar3).d();
                            wceVar3.w(false);
                        }
                        float f = fD;
                        l7l l7lVar = l7l.b;
                        o7l o7lVarD = phw.d(l7lVar, 1.0f);
                        mx8 mx8Var = zfx.a;
                        o7l o7lVarJ0 = ut3.J0(yg8.n(o7lVarD, py8.d.d(wceVar3), bb20.k), 0.0f, f, 0.0f, 0.0f, 13);
                        mok mokVarC = rj3.c(jy9.c, false);
                        int iHashCode = Long.hashCode(wceVar3.T);
                        q2q q2qVarP = wceVar3.p();
                        o7l o7lVarF = e78.F(wceVar3, o7lVarJ0);
                        jk5.j0.getClass();
                        vuh vuhVar = ik5.b;
                        wceVar3.J0();
                        if (wceVar3.S) {
                            wceVar3.o(vuhVar);
                        } else {
                            wceVar3.U0();
                        }
                        h7z.f(wceVar3, mokVarC, ik5.g);
                        h7z.f(wceVar3, q2qVarP, ik5.f);
                        h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                        h7z.e(wceVar3, ik5.k);
                        h7z.f(wceVar3, o7lVarF, ik5.d);
                        gjb gjbVar2 = gjbVar;
                        ekb ekbVar2 = ekbVar;
                        si3.h(gjbVar2, ikbVar2, ekbVar2, gdbVar, tmwVar, ahzVar, r6pVar, pz1Var, lseVar, z7bVar, acbVar, wceVar3, 32768);
                        if (ikbVar2 instanceof hkb) {
                            i1rVar = ((hkb) ikbVar2).d;
                        } else {
                            if (!(ikbVar2 instanceof fkb) && !(ikbVar2 instanceof gkb)) {
                                k530.a();
                                return null;
                            }
                            i1rVar = null;
                        }
                        boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                        u1o u1oVar2 = u1oVar;
                        boolean z5 = (zBooleanValue || u1oVar2.c) && !ikbVar2.equals(gkb.b);
                        Object objO5 = wceVar3.o0();
                        if (objO5 == pk5Var2) {
                            objO5 = new ki7(uhlVar, (byte) 14);
                            wceVar3.R0(objO5);
                        }
                        Function0 function0 = (Function0) objO5;
                        o7l o7lVarA = fk3.a.a(l7lVar, jy9.j);
                        boolean zJ = wceVar3.j(ekbVar2);
                        Object objO6 = wceVar3.o0();
                        if (zJ || objO6 == pk5Var2) {
                            objO6 = new ijb(0, ekbVar2, pjb.class, "onRetryConnectionClicked", "onRetryConnectionClicked()V", 0, (byte) 2);
                            wceVar3.R0(objO6);
                        }
                        tsi.h(z5, function0, o7lVarA, false, i1rVar, (Function0) (u1oVar2.b ? (dfh) objO6 : null), null, function1, wceVar3, 48, 72);
                        wceVar3.w(true);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, 196608, 18);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: tjb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iI0 = p45.i0(i | 1);
                    int iI1 = p45.i0(i2);
                    bkb.b(z, u1oVar, ikbVar, ekbVar, gdbVar, tmwVar, ahzVar, r6pVar, pz1Var, lseVar, z7bVar, acbVar, function1, (rk5) obj2, iI0, iI1);
                    return Unit.a;
                }
            };
        }
    }
}

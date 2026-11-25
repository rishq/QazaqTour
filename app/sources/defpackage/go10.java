package defpackage;

import android.content.Context;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class go10 {
    public static final void a(Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1617844805);
        int i2 = (wceVar.j(function1) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            syi.l(new apy("Clear / Reset Caches"), null, false, false, szr.K(-777643930, wceVar, new s5p(function1, (byte) 20)), wceVar, 24576, 14);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s5p(function1, i, (byte) 21);
        }
    }

    public static final void b(List list, vhi vhiVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(849662181);
        int i2 = (wceVar.h(list) ? 4 : 2) | i | (wceVar.h(vhiVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            syi.l(new apy("Upsell Experiments"), null, false, false, szr.K(-1559827292, wceVar, new co10(list, vhiVar)), wceVar, 24960, 10);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new co10(list, vhiVar, i);
        }
    }

    public static final void c(Function1 function1, rk5 rk5Var, int i) {
        Function1 function2 = function1;
        vlf vlfVar = vlf.t;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-532509378);
        int i2 = i | (wceVar.j(function2) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(ccc.FeatureInfoForAutorenewingSub, vlfVar);
                wceVar.R0(objO1);
            }
            uhl uhlVar2 = (uhl) objO1;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new b000(uhlVar, (byte) 11);
                wceVar.R0(objO2);
            }
            o7l o7lVarC = androidx.compose.foundation.b.c(o7lVarE, false, null, null, (Function0) objO2, 15);
            mx8 mx8Var = zfx.a;
            o7l o7lVarG0 = ut3.G0(yg8.n(o7lVarC, ry8.d.d(wceVar), bb20.k), 12.0f, 12.0f);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.I(new apy(rr4.l("Feature Benefits: ", ((ccc) uhlVar2.getValue()).getDisplayName())), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
            wceVar.w(true);
            b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1066346803, wceVar, new kjy(uhlVar, uhlVar2, (byte) 21)), wceVar, 3072, 6);
            jy9 jy9Var = jy9.r;
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            apy apyVar = new apy("Open Feature Benefits Screen");
            boolean z = (i2 & 14) == 4;
            Object objO3 = wceVar.o0();
            if (z || objO3 == pk5Var) {
                objO3 = new bq5(function1, uhlVar2, (byte) 16);
                wceVar.R0(objO3);
            }
            Function0 function0 = (Function0) objO3;
            function2 = function1;
            jy9Var.E(apyVar, null, function0, o7lVarE2, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s5p(function2, i, (byte) 22);
        }
    }

    public static final void d(List list, Set set, Set set2, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1328010731);
        int i2 = (wceVar.h(list) ? 4 : 2) | i | (wceVar.h(set) ? 32 : 16) | (wceVar.h(set2) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            syi.l(new apy("Launch Upsell"), null, true, false, szr.K(1824962380, wceVar, new fo10(set, function1, set2, list)), wceVar, 24960, 10);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fo10(list, set, set2, function1, i);
        }
    }

    public static final void e(boolean z, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-337302215);
        int i2 = (wceVar.i(z) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            syi.l(new apy("Other Screens"), null, false, false, szr.K(955318392, wceVar, new zbv(z, (Context) wceVar.n(AndroidCompositionLocals_androidKt.b), function1, function2)), wceVar, 24576, 14);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new q1r(z, function1, function2, i, (byte) 11);
        }
    }

    public static final void f(el20 el20Var, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        kp10 kp10Var;
        dol dolVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-212111899);
        int i2 = i | (wceVar.j(el20Var) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ol20 ol20VarA = r7j.a(wceVar);
            if (ol20VarA == null) {
                k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            hw6 defaultViewModelCreationExtras = ol20VarA instanceof ijf ? ((ijf) ol20VarA).getDefaultViewModelCreationExtras() : fw6.b;
            uos uosVar = tos.a;
            Continuation continuation = null;
            kp10 kp10Var2 = (kp10) s9j.A(ol20VarA, uosVar.b(kp10.class), null, el20Var, defaultViewModelCreationExtras);
            ol20 ol20VarA2 = r7j.a(wceVar);
            if (ol20VarA2 == null) {
                k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            b7b b7bVar = (b7b) s9j.A(ol20VarA2, uosVar.b(b7b.class), null, el20Var, ol20VarA2 instanceof ijf ? ((ijf) ol20VarA2).getDefaultViewModelCreationExtras() : fw6.b);
            dol dolVarP = ghj.P(new vwl[0], wceVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = isg.y(h.b, wceVar);
                wceVar.R0(objO0);
            }
            to6 to6Var = (to6) objO0;
            Unit unit = Unit.a;
            boolean zJ = wceVar.j(kp10Var2) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                kp10Var = kp10Var2;
                lhy lhyVar = new lhy(kp10Var, function1, function2, continuation, (byte) 22);
                wceVar.R0(lhyVar);
                objO1 = lhyVar;
            } else {
                kp10Var = kp10Var2;
            }
            isg.k(wceVar, unit, (Function2) objO1);
            lvm lvmVar = lvm.INSTANCE;
            boolean zJ2 = wceVar.j(kp10Var) | wceVar.j(b7bVar) | wceVar.j(to6Var) | wceVar.j(dolVarP) | wceVar.j(el20Var);
            Object objO2 = wceVar.o0();
            if (zJ2 || objO2 == pk5Var) {
                dolVar = dolVarP;
                gk gkVar = new gk(kp10Var, b7bVar, to6Var, dolVar, el20Var, (byte) 22);
                wceVar.R0(gkVar);
                objO2 = gkVar;
            } else {
                dolVar = dolVarP;
            }
            p45.h(dolVar, lvmVar, null, null, null, null, null, null, null, (Function1) objO2, wceVar, 48, 2044);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(el20Var, function1, function2, i, (byte) 27);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r13v3, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r6v20, types: [fb20] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [rk5] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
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
    public static final void g(i1r i1rVar, ujx ujxVar, Function1 function1, Function0 function0, rk5 rk5Var, int i) {
        ?? r13;
        char c;
        ?? r1;
        l7l l7lVar;
        ?? r14;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(655754690);
        int i2 = i | (wceVar.f(i1rVar == null ? -1 : i1rVar.ordinal()) ? 4 : 2) | (wceVar.j(ujxVar) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            syi.x(i1rVar, wceVar, i2 & 14);
            nn3.Companion.getClass();
            boolean zHasNetworkAlpha = mn3.a().hasNetworkAlpha();
            l7l l7lVar2 = l7l.b;
            if (zHasNetworkAlpha) {
                wceVar.F0(2077038540);
                c = 1;
                l7lVar = l7lVar2;
                r1 = 0;
                jy9.r.E(new apy("Downgrade to Free - Internal Endpoint"), null, function0, phw.e(l7lVar2, 1.0f), null, false, false, null, null, 0, 0, wceVar, ((i2 >> 3) & 896) | 3120, 4080);
                wce wceVar2 = wceVar;
                wceVar2.w(false);
                r14 = wceVar2;
            } else {
                c = 1;
                r1 = 0;
                l7lVar = l7lVar2;
                wceVar.F0(2077248224);
                wceVar.w(false);
                r14 = wceVar;
            }
            apy apyVar = new apy("Mock State For Upsells & Enable Alpha Internal Upgrades");
            ujxVar.getClass();
            boolean z = ujxVar instanceof sjx;
            int i3 = i2 & 896;
            ?? r8 = i3 == 256 ? c : r1;
            Object objO0 = r14.o0();
            pk5 pk5Var = qk5.a;
            Object obj = objO0;
            if (r8 != 0 || objO0 == pk5Var) {
                chy chyVar = new chy(function1, (byte) 19);
                r14.R0(chyVar);
                obj = chyVar;
            }
            syi.p(apyVar, z, (Function1) obj, null, r14, 0, 8);
            if (z) {
                r14.F0(2077733622);
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                x05 x05VarA = v05.a(al6.d, jy9.o, r14, r1);
                int iHashCode = Long.hashCode(r14.T);
                q2q q2qVarP = r14.p();
                o7l o7lVarF = e78.F(r14, o7lVarE);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                r14.J0();
                if (r14.S) {
                    r14.o(vuhVar);
                } else {
                    r14.U0();
                }
                h7z.f(r14, x05VarA, ik5.g);
                h7z.f(r14, q2qVarP, ik5.f);
                h7z.b(r14, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(r14, ik5.k);
                h7z.f(r14, o7lVarF, ik5.d);
                r14.F0(-616965371);
                sjx[] sjxVarArr = new sjx[3];
                sjxVarArr[r1] = rjx.b;
                sjxVarArr[c] = pjx.b;
                sjxVarArr[2] = qjx.b;
                for (sjx sjxVar : iz4.j(sjxVarArr)) {
                    boolean zEquals = ujxVar.equals(sjxVar);
                    ?? r6 = fb20.n;
                    int i4 = (r14.i(zEquals) ? 1 : 0) | (i3 == 256 ? c : r1) | (r14.j(sjxVar) ? 1 : 0);
                    Object objO1 = r14.o0();
                    if (i4 != 0 || objO1 == pk5Var) {
                        objO1 = new rb2(zEquals, function1, sjxVar, HttpConstants.CR);
                        r14.R0(objO1);
                    }
                    r6.u(zEquals, (Function0) objO1, null, false, null, null, false, szr.K(1188527011, r14, new xj00(sjxVar, (byte) 8)), r14, 12582912, 124);
                    pk5Var = pk5Var;
                }
                jwo.r(r14, r1, c, r1);
                r13 = r14;
            } else {
                r14.F0(2078389024);
                r14.w(r1);
                r13 = r14;
            }
        } else {
            wceVar.w0();
            r13 = wceVar;
        }
        f6s f6sVarE = r13.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cmz(i1rVar, ujxVar, function1, function0, i);
        }
    }

    public static final void h(List list, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-43925510);
        int i2 = (wceVar.h(list) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            syi.l(new apy("Upsell Cooloff Statuses"), null, false, false, szr.K(-1818293575, wceVar, new bo10(list, function1)), wceVar, 24576, 14);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bo10(list, function1, i);
        }
    }

    public static final void i(i1r i1rVar, ujx ujxVar, List list, List list2, vhi vhiVar, List list3, Set set, Set set2, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1686131996);
        if ((i & 6) == 0) {
            i2 = (wceVar2.f(i1rVar == null ? -1 : i1rVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(ujxVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(list2) ? 2048 : 1024;
        }
        int i3 = i2 | ((32768 & i) == 0 ? wceVar2.h(vhiVar) : wceVar2.j(vhiVar) ? 16384 : 8192);
        if ((196608 & i) == 0) {
            i3 |= wceVar2.h(list3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i4 = i3 | (wceVar2.h(set) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.h(set2) ? 8388608 : 4194304);
        if ((100663296 & i) == 0) {
            i4 |= wceVar2.j(function1) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i4 |= wceVar2.j(function2) ? 536870912 : 268435456;
        }
        if (wceVar2.t0(i4 & 1, (306783379 & i4) != 306783378)) {
            wceVar = wceVar2;
            chg.y.C(new apy("Upsell Debug toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(-1546053407, wceVar2, new rsb(i1rVar, ujxVar, function1, list2, vhiVar, list3, set, set2, list, function2, (byte) 3)), wceVar, 905969664, 254);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ssb(i1rVar, ujxVar, list, list2, vhiVar, list3, set, set2, function1, function2, i, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x009e  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:53:0x0104  */
    /* JADX WARN: Code duplicated, block: B:54:0x0108  */
    /* JADX WARN: Code duplicated, block: B:58:0x0130  */
    /* JADX WARN: Code duplicated, block: B:63:0x0139  */
    /* JADX WARN: Code duplicated, block: B:69:0x0145  */
    /* JADX WARN: Code duplicated, block: B:75:0x0151  */
    /* JADX WARN: Code duplicated, block: B:78:0x0158  */
    /* JADX WARN: Code duplicated, block: B:81:0x0193  */
    /* JADX WARN: Code duplicated, block: B:82:0x01be  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01db  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public static final void j(i1r i1rVar, UpsellTrigger upsellTrigger, o7l o7lVar, boolean z, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        boolean z2;
        boolean z3;
        o7l o7lVar3;
        boolean z4;
        f6s f6sVarE;
        l7l l7lVar;
        vuh vuhVar;
        wa1 wa1Var;
        wa1 wa1Var2;
        wa1 wa1Var3;
        qa0 qa0Var;
        wa1 wa1Var4;
        boolean z5;
        vlf vlfVar;
        String str;
        boolean z6;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-30780585);
        int i4 = (wceVar.f(i1rVar == null ? -1 : i1rVar.ordinal()) ? 4 : 2) | i | (wceVar.h(upsellTrigger) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = i4 | (wceVar.h(o7lVar2) ? 256 : 128);
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i3 |= wceVar.i(z2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i3 & 1, z3)) {
                l7lVar = l7l.b;
                if (i5 != 0) {
                    o7lVar2 = l7lVar;
                }
                if (i6 != 0) {
                    z2 = false;
                }
                idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVar2);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1Var = ik5.g;
                h7z.f(wceVar, iduVarA, wa1Var);
                wa1Var2 = ik5.f;
                h7z.f(wceVar, q2qVarP, wa1Var2);
                Integer numValueOf = Integer.valueOf(iHashCode);
                wa1Var3 = ik5.j;
                h7z.b(wceVar, numValueOf, wa1Var3);
                qa0Var = ik5.k;
                h7z.e(wceVar, qa0Var);
                wa1Var4 = ik5.d;
                h7z.f(wceVar, o7lVarF, wa1Var4);
                if (i1rVar == null) {
                    wceVar.F0(-488425209);
                    wceVar.w(false);
                    z5 = false;
                } else {
                    wceVar.F0(-488425208);
                    o7l o7lVarJ0 = ut3.J0(phw.r(l7lVar, 30.0f), 0.0f, 0.0f, 8.0f, 0.0f, 11);
                    mok mokVarC = rj3.c(jy9.g, false);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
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
                    i1r.Companion.getClass();
                    h1r.a(i1rVar).a(l7lVar, wceVar, 6);
                    wceVar.w(true);
                    z5 = false;
                    wceVar.w(false);
                }
                vlfVar = vlf.u;
                if (upsellTrigger != null) {
                    if (!(upsellTrigger instanceof UpsellTrigger.Behavioral) || (upsellTrigger instanceof UpsellTrigger.BehavioralWithParams)) {
                        str = "Behavioral";
                    } else if (!(upsellTrigger instanceof UpsellTrigger.Feature.Paywall) || (upsellTrigger instanceof UpsellTrigger.Feature.PaywallWithParams)) {
                        str = "Paywall";
                    } else if (!(upsellTrigger instanceof UpsellTrigger.Generic) || (upsellTrigger instanceof UpsellTrigger.GenericWithParams)) {
                        str = "Generic";
                    } else if (upsellTrigger instanceof UpsellTrigger.Unknown) {
                        str = "Unknown";
                    }
                    z6 = z5;
                    vlfVar.I(new apy(str + ": " + upsellTrigger), new uvh(1.0f, true), null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1020);
                    wceVar = wceVar;
                    if (z2) {
                        wceVar.F0(-487936276);
                        e78.d(wceVar, phw.r(l7lVar, 8.0f));
                        ofj ofjVar = ofj.p;
                        zfx.a.getClass();
                        mx8 mx8Var = mx8.a;
                        ofjVar.o(bx8.u, "Expand dropdown", null, m8g.Small, null, wceVar, 3120, 20);
                        wceVar.w(z6);
                    } else {
                        wceVar.F0(-487664313);
                        wceVar.w(z6);
                    }
                    wceVar.w(true);
                }
                k530.a();
                return;
            }
            wceVar.w0();
            o7lVar3 = o7lVar2;
            z4 = z2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bbb((byte) 3, i, i2, o7lVar3, i1rVar, upsellTrigger, z4);
            }
        }
        i3 |= 3072;
        z2 = z;
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i3 & 1, z3)) {
            l7lVar = l7l.b;
            if (i5 != 0) {
                o7lVar2 = l7lVar;
            }
            if (i6 != 0) {
                z2 = false;
            }
            idu iduVarA2 = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVar2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA2, wa1Var);
            wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf2, wa1Var3);
            qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            if (i1rVar == null) {
                wceVar.F0(-488425209);
                wceVar.w(false);
                z5 = false;
            } else {
                wceVar.F0(-488425208);
                o7l o7lVarJ1 = ut3.J0(phw.r(l7lVar, 30.0f), 0.0f, 0.0f, 8.0f, 0.0f, 11);
                mok mokVarC2 = rj3.c(jy9.g, false);
                int iHashCode4 = Long.hashCode(wceVar.T);
                q2q q2qVarP4 = wceVar.p();
                o7l o7lVarF4 = e78.F(wceVar, o7lVarJ1);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC2, wa1Var);
                h7z.f(wceVar, q2qVarP4, wa1Var2);
                u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF4, wa1Var4);
                i1r.Companion.getClass();
                h1r.a(i1rVar).a(l7lVar, wceVar, 6);
                wceVar.w(true);
                z5 = false;
                wceVar.w(false);
            }
            vlfVar = vlf.u;
            if (upsellTrigger != null) {
                if (!(upsellTrigger instanceof UpsellTrigger.Behavioral)) {
                    str = "Behavioral";
                } else if (!(upsellTrigger instanceof UpsellTrigger.Feature.Paywall)) {
                    str = "Paywall";
                } else if (!(upsellTrigger instanceof UpsellTrigger.Generic)) {
                    str = "Generic";
                } else if (upsellTrigger instanceof UpsellTrigger.Unknown) {
                    str = "Unknown";
                }
                z6 = z5;
                vlfVar.I(new apy(str + ": " + upsellTrigger), new uvh(1.0f, true), null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1020);
                wceVar = wceVar;
                if (z2) {
                    wceVar.F0(-487936276);
                    e78.d(wceVar, phw.r(l7lVar, 8.0f));
                    ofj ofjVar2 = ofj.p;
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    ofjVar2.o(bx8.u, "Expand dropdown", null, m8g.Small, null, wceVar, 3120, 20);
                    wceVar.w(z6);
                } else {
                    wceVar.F0(-487664313);
                    wceVar.w(z6);
                }
                wceVar.w(true);
            }
            k530.a();
            return;
        }
        wceVar.w0();
        o7lVar3 = o7lVar2;
        z4 = z2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bbb((byte) 3, i, i2, o7lVar3, i1rVar, upsellTrigger, z4);
        }
    }

    public static final String k(nnx nnxVar) {
        String serializedName = nnxVar.getSerializedName();
        if (serializedName.length() <= 0) {
            return serializedName;
        }
        return Character.toTitleCase(serializedName.charAt(0)) + serializedName.substring(1);
    }
}

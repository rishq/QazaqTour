package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g000 {
    public static final void a(dol dolVar, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2114718423);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(dolVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            boolean zH = wceVar.h((nml) chj.C(dolVar, wceVar).getValue());
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = Boolean.valueOf(dolVar.b.o() != null);
                wceVar.R0(objO0);
            }
            boolean zBooleanValue = ((Boolean) objO0).booleanValue();
            kmd kmdVar = (kmd) wceVar.n(lm5.i);
            boolean zJ = wceVar.j(kmdVar) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(dolVar);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new wrr(function0, kmdVar, dolVar, (byte) 25);
                wceVar.R0(objO1);
            }
            yg8.b(0, 0, wceVar, (Function0) objO1, zBooleanValue);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lux(dolVar, function0, i, (byte) 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:224:0x0569  */
    /* JADX WARN: Code duplicated, block: B:228:0x0572  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r15v7, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r9v24, types: [j6a] */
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
    public static final void b(final h000 h000Var, final z340 z340Var, dol dolVar, Function1 function1, Function0 function0, final baw bawVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        ?? r15;
        Object qd1Var;
        int i2;
        boolean z;
        Function1 function2;
        boolean z2;
        fqw fqwVar;
        uhl uhlVar;
        h000 h000Var2;
        Continuation continuation;
        float fD;
        long jD;
        char c;
        Object obj;
        wce wceVar;
        Object obj2;
        int i3;
        int i4;
        ?? r11;
        ?? r16;
        o7l o7lVar3;
        boolean z3;
        Object objO0;
        zof zofVar;
        enl enlVar;
        enl enlVar2;
        h000 h000Var3 = h000Var;
        final dol dolVar2 = dolVar;
        vlf vlfVar = vlf.t;
        h000Var3.getClass();
        n500 n500Var = h000Var3.a;
        dolVar2.getClass();
        vml vmlVar = dolVar2.b;
        function1.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1635655351);
        int i5 = i | ((i & 8) == 0 ? wceVar2.h(h000Var3) : wceVar2.j(h000Var3) ? 4 : 2) | (wceVar2.h(z340Var) ? 32 : 16) | (wceVar2.j(dolVar2) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.j(function0) ? 16384 : 8192) | (wceVar2.h(bawVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | 1572864;
        if (wceVar2.t0(i5 & 1, (599187 & i5) != 599186)) {
            ukf ukfVar = h000Var3.b;
            final uhl uhlVarU = hvo.u(n500Var.K, wceVar2, 0);
            uhl uhlVarU2 = hvo.u(h000Var3.c.l, wceVar2, 0);
            uhl uhlVarU3 = hvo.u(h000Var3.x.d.d, wceVar2, 0);
            uhl uhlVarU4 = hvo.u(h000Var3.y.c.d, wceVar2, 0);
            final uhl uhlVarU5 = hvo.u(ukfVar.n, wceVar2, 0);
            final uhl uhlVarU6 = hvo.u(ukfVar.r, wceVar2, 0);
            final uhl uhlVarU7 = hvo.u(h000Var3.w.u, wceVar2, 0);
            uhl uhlVarU8 = hvo.u(h000Var3.u.n, wceVar2, 0);
            uhl uhlVarU9 = hvo.u(h000Var3.v.m, wceVar2, 0);
            uhl uhlVarT = hvo.t(oo3.r(vmlVar.r()), vmlVar.j(), null, null, null, wceVar2, 0, 14);
            Object objO1 = wceVar2.o0();
            Object obj3 = qk5.a;
            if (objO1 == obj3) {
                objO1 = b.a(0.0f);
                wceVar2.R0(objO1);
            }
            fqw fqwVar2 = (fqw) objO1;
            Object objO2 = wceVar2.o0();
            if (objO2 == obj3) {
                objO2 = b.b(8);
                wceVar2.R0(objO2);
            }
            hqw hqwVar = (hqw) objO2;
            Object objO3 = wceVar2.o0();
            if (objO3 == obj3) {
                objO3 = b.b(0);
                wceVar2.R0(objO3);
            }
            final hqw hqwVar2 = (hqw) objO3;
            Object objO4 = wceVar2.o0();
            if (objO4 == obj3) {
                objO4 = b.d(Boolean.valueOf(((o500) uhlVarU.getValue()).n), vlfVar);
                wceVar2.R0(objO4);
            }
            uhl uhlVar2 = (uhl) objO4;
            nml nmlVar = (nml) uhlVarT.getValue();
            boolean zH = wceVar2.h((nmlVar == null || (enlVar2 = nmlVar.c) == null) ? null : (String) enlVar2.c.e);
            Object objO5 = wceVar2.o0();
            if (zH || objO5 == obj3) {
                objO5 = pqw.b(new b000(uhlVarT, (byte) 1));
                wceVar2.R0(objO5);
            }
            final w5x w5xVar = (w5x) objO5;
            Object objO6 = wceVar2.o0();
            if (objO6 == obj3) {
                objO6 = b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO6);
            }
            final uhl uhlVar3 = (uhl) objO6;
            Object objO7 = wceVar2.o0();
            if (objO7 == obj3) {
                objO7 = pqw.b(new sxs(uhlVarU8, uhlVarU9, fqwVar2, uhlVarU, (byte) 10));
                wceVar2.R0(objO7);
            }
            final w5x w5xVar2 = (w5x) objO7;
            int i6 = (i5 >> 6) & 14;
            boolean zH2 = wceVar2.h((nml) chj.C(dolVar2, wceVar2).getValue());
            Object objO8 = wceVar2.o0();
            if (zH2 || objO8 == obj3) {
                objO8 = Boolean.valueOf(vmlVar.o() != null);
                wceVar2.R0(objO8);
            }
            boolean zBooleanValue = ((Boolean) objO8).booleanValue();
            kmd kmdVar = (kmd) wceVar2.n(lm5.i);
            int i7 = i5 & 14;
            int i8 = i5 & 7168;
            boolean zJ = (i7 == 4 || ((i5 & 8) != 0 && wceVar2.j(h000Var3))) | wceVar2.j(kmdVar) | wceVar2.i(zBooleanValue) | wceVar2.j(dolVar2) | (i8 == 2048);
            Object objO9 = wceVar2.o0();
            if (zJ || objO9 == obj3) {
                i2 = i7;
                z = true;
                qd1Var = new qd1((Object) h000Var3, (Object) kmdVar, zBooleanValue, (Object) dolVar2, (Object) function1, (byte) 4);
                wceVar2.R0(qd1Var);
            } else {
                qd1Var = objO9;
                i2 = i7;
                z = true;
            }
            final Function0 function3 = (Function0) qd1Var;
            Object objO10 = wceVar2.o0();
            if (objO10 == obj3) {
                function2 = function1;
                z2 = false;
                fqwVar = fqwVar2;
                uhlVar = uhlVar2;
                h000Var2 = h000Var;
                qlz qlzVar = new qlz(new d000(dolVar, function2, fqwVar, hqwVar, function0, uhlVarU, uhlVar), new e000(function2, uhlVar, h000Var2), new f000(uhlVar, function2, (byte) 0));
                wceVar2.R0(qlzVar);
                objO10 = qlzVar;
            } else {
                function2 = function1;
                z2 = false;
                fqwVar = fqwVar2;
                uhlVar = uhlVar2;
                h000Var2 = h000Var;
            }
            final qlz qlzVar2 = (qlz) objO10;
            e1s e1sVar = n500Var.e.b;
            boolean z4 = (i2 == 4 || ((i5 & 8) != 0 && wceVar2.j(h000Var2))) ? z : z2;
            Object objO11 = wceVar2.o0();
            if (z4 || objO11 == obj3) {
                objO11 = new sey(h000Var2, uhlVar3, (Continuation) null, (byte) 23);
                wceVar2.R0(objO11);
            }
            isg.k(wceVar2, e1sVar, (Function2) objO11);
            nml nmlVar2 = (nml) uhlVarT.getValue();
            enl enlVar3 = nmlVar2 != null ? nmlVar2.c : null;
            boolean zH3 = wceVar2.h(uhlVarT) | ((i2 == 4 || ((i5 & 8) != 0 && wceVar2.j(h000Var2))) ? z : z2);
            Object objO12 = wceVar2.o0();
            if (zH3 || objO12 == obj3) {
                continuation = null;
                objO12 = new h7x(uhlVarT, h000Var2, continuation, (byte) 16);
                wceVar2.R0(objO12);
            } else {
                continuation = null;
            }
            isg.k(wceVar2, enlVar3, (Function2) objO12);
            nml nmlVar3 = (nml) uhlVarT.getValue();
            Object obj4 = (nmlVar3 == null || (enlVar = nmlVar3.c) == null) ? continuation : (String) enlVar.c.e;
            boolean z5 = (obj4 == null || obj4.equals("trail_details")) ? z : z2;
            Object obj5 = ((o500) uhlVarU.getValue()).o;
            if (obj5 == null || !z5) {
                obj5 = continuation;
            }
            boolean z6 = obj5 != null ? z : z2;
            if (z6) {
                wceVar2.F0(1411957719);
                wceVar2.w(z2);
                fD = 0.0f;
            } else {
                wceVar2.F0(1411985340);
                WeakHashMap weakHashMap = p530.x;
                fD = uq50.j(wsy.a(wceVar2).g, wceVar2).d();
                wceVar2.w(z2);
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            if (z6) {
                wceVar2.F0(-92992313);
                mx8 mx8Var = zfx.a;
                jD = kz8.d.d(wceVar2);
                wceVar2.w(z2);
            } else {
                wceVar2.F0(-92991422);
                wceVar2.w(z2);
                jD = vz4.i;
            }
            o7l o7lVarN = yg8.n(o7lVarD, jD, bb20.k);
            Object objO13 = wceVar2.o0();
            if (objO13 == obj3) {
                objO13 = new ttz((byte) 10);
                wceVar2.R0(objO13);
            }
            o7l o7lVarC = yhv.c(o7lVarN, false, (Function1) objO13);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            final boolean z7 = z6;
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
            if (obj5 == null) {
                wceVar2.F0(-1682673246);
                wceVar2.w(false);
                obj = obj3;
                wceVar = wceVar2;
                o7lVar2 = l7lVar;
            } else {
                wceVar2.F0(-1682673245);
                Object objO14 = wceVar2.o0();
                if (objO14 == obj3) {
                    objO14 = new e3z((byte) 21);
                    wceVar2.R0(objO14);
                }
                Function0 function4 = (Function0) objO14;
                boolean z8 = i8 == 2048 ? z : false;
                Object objO15 = wceVar2.o0();
                if (z8 || objO15 == obj3) {
                    c = '\b';
                    objO15 = new itz(function2, (byte) 8);
                    wceVar2.R0(objO15);
                } else {
                    c = '\b';
                }
                obj = obj3;
                o7lVar2 = l7lVar;
                si3.m(obj5, function4, (Function0) objO15, null, null, null, wceVar2, 48);
                wce wceVar3 = wceVar2;
                Unit unit = Unit.a;
                wceVar3.w(false);
                wceVar = wceVar3;
            }
            final fqw fqwVar3 = fqwVar;
            final float f = fD;
            int i9 = i2;
            final Function1 function5 = function2;
            final uhl uhlVar4 = uhlVar;
            dolVar2 = dolVar;
            h000Var3 = h000Var;
            wce wceVar4 = wceVar;
            isg.b(noz.a.a(new fp9(fD)), szr.K(-748207679, wceVar4, new Function2() { // from class: a000
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj6, Object obj7) {
                    ejs ejsVar = bb20.k;
                    rk5 rk5Var2 = (rk5) obj6;
                    int iIntValue = ((Integer) obj7).intValue();
                    wce wceVar5 = (wce) rk5Var2;
                    if (wceVar5.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                        mx8 mx8Var2 = zfx.a;
                        long jD2 = py8.d.d(wceVar5);
                        o7l o7lVarE = phw.e(new uvh(1.0f, true), 1.0f);
                        boolean z9 = z7;
                        o7l o7lVarN2 = yg8.n(hzg.i(o7lVarE, z9 ? noz.b : ejsVar), z9 ? jD2 : vz4.i, ejsVar);
                        mok mokVarC = rj3.c(jy9.c, false);
                        int iHashCode2 = Long.hashCode(wceVar5.T);
                        q2q q2qVarP2 = wceVar5.p();
                        o7l o7lVarF2 = e78.F(wceVar5, o7lVarN2);
                        jk5.j0.getClass();
                        vuh vuhVar2 = ik5.b;
                        wceVar5.J0();
                        if (wceVar5.S) {
                            wceVar5.o(vuhVar2);
                        } else {
                            wceVar5.U0();
                        }
                        h7z.f(wceVar5, mokVarC, ik5.g);
                        h7z.f(wceVar5, q2qVarP2, ik5.f);
                        h7z.b(wceVar5, Integer.valueOf(iHashCode2), ik5.j);
                        h7z.e(wceVar5, ik5.k);
                        h7z.f(wceVar5, o7lVarF2, ik5.d);
                        w5x w5xVar3 = w5xVar;
                        boolean zBooleanValue2 = ((Boolean) w5xVar3.getValue()).booleanValue();
                        uhl uhlVar5 = uhlVarU;
                        float f2 = f;
                        fqw fqwVar4 = fqwVar3;
                        pk5 pk5Var = qk5.a;
                        l7l l7lVar2 = l7l.b;
                        if (zBooleanValue2) {
                            wceVar5.F0(1023838945);
                            boolean zG = wceVar5.g(jD2) | wceVar5.h(uhlVar5);
                            Object objO16 = wceVar5.o0();
                            if (zG || objO16 == pk5Var) {
                                objO16 = new x32(jD2, uhlVar5, fqwVar4, (byte) 20);
                                wceVar5.R0(objO16);
                            }
                            e78.d(wceVar5, ga20.m(phw.e(phw.g(yg8.x(l7lVar2, (Function1) objO16), f2), 1.0f), 1.0f));
                            wceVar5.w(false);
                        } else {
                            uhlVar5 = uhlVar5;
                            wceVar5.F0(1024428999);
                            wceVar5.w(false);
                        }
                        Object objO17 = wceVar5.o0();
                        hqw hqwVar3 = hqwVar2;
                        if (objO17 == pk5Var) {
                            objO17 = new qk6(hqwVar3, (byte) 4);
                            wceVar5.R0(objO17);
                        }
                        Function0 function6 = (Function0) objO17;
                        int i10 = h000.D | 384;
                        h000 h000Var4 = h000Var;
                        fti.C(h000Var4, z340Var, function6, qlzVar2, dolVar2, bawVar, null, wceVar5, i10);
                        if (!((Boolean) w5xVar3.getValue()).booleanValue() || ((Boolean) uhlVar3.getValue()).booleanValue() || ((oz5) uhlVarU7.getValue()).c == r3r.SHEET) {
                            wceVar5.F0(1026550887);
                            wceVar5.w(false);
                        } else {
                            wceVar5.F0(1025124205);
                            fxz fxzVar = (fxz) uhlVarU5.getValue();
                            t2v t2vVar = (t2v) uhlVarU6.getValue();
                            o7l o7lVarJ0 = ut3.J0(l7lVar2, 0.0f, f2, 0.0f, 0.0f, 13);
                            Object objO18 = wceVar5.o0();
                            if (objO18 == pk5Var) {
                                objO18 = new kht(hqwVar3, (byte) 8);
                                wceVar5.R0(objO18);
                            }
                            o7l o7lVarF3 = eo1.F(o7lVarJ0, (Function1) objO18);
                            Object objO19 = wceVar5.o0();
                            if (objO19 == pk5Var) {
                                objO19 = new b000(uhlVar4, (byte) 0);
                                wceVar5.R0(objO19);
                            }
                            Function0 function7 = (Function0) objO19;
                            boolean zJ2 = wceVar5.j(h000Var4);
                            Object objO20 = wceVar5.o0();
                            if (zJ2 || objO20 == pk5Var) {
                                objO20 = new zzz(h000Var4, (byte) 3);
                                wceVar5.R0(objO20);
                            }
                            Function0 function8 = (Function0) objO20;
                            Object objO21 = wceVar5.o0();
                            if (objO21 == pk5Var) {
                                objO21 = new c000(w5xVar2, (byte) 0);
                                wceVar5.R0(objO21);
                            }
                            Function0 function9 = (Function0) objO21;
                            boolean zH4 = wceVar5.h(uhlVar5);
                            Object objO22 = wceVar5.o0();
                            if (zH4 || objO22 == pk5Var) {
                                objO22 = new hny(uhlVar5, fqwVar4, (byte) 17);
                                wceVar5.R0(objO22);
                            }
                            aij.o(fxzVar, t2vVar, function7, function8, function3, function5, function9, (Function0) objO22, o7lVarF3, wceVar5, 1573248);
                            wceVar5 = wceVar5;
                            wceVar5.w(false);
                        }
                        wceVar5.w(true);
                    } else {
                        wceVar5.w0();
                    }
                    return Unit.a;
                }
            }), wceVar4, 56);
            wceVar4.w(true);
            if (((dnj) uhlVarU3.getValue()).d && (((dnj) uhlVarU3.getValue()).e instanceof cnj)) {
                wceVar4.F0(1416039365);
                hpf hpfVar = (hpf) uhlVarU2.getValue();
                gpf gpfVar = hpfVar instanceof gpf ? (gpf) hpfVar : null;
                String str = (gpfVar == null || (zofVar = (zof) CollectionsKt.firstOrNull(gpfVar.c)) == null) ? null : zofVar.b;
                hpf hpfVar2 = (hpf) uhlVarU2.getValue();
                gpf gpfVar2 = hpfVar2 instanceof gpf ? (gpf) hpfVar2 : null;
                String str2 = gpfVar2 != null ? gpfVar2.a : null;
                p2j p2jVar = ((dnj) uhlVarU3.getValue()).e;
                p2jVar.getClass();
                cnj cnjVar = (cnj) p2jVar;
                float f2 = cnjVar.d;
                i3 = i9;
                i4 = 4;
                boolean zJ2 = wceVar4.j(cnjVar) | (i3 == 4 || ((i5 & 8) != 0 && wceVar4.j(h000Var3)));
                Object objO16 = wceVar4.o0();
                if (zJ2) {
                    obj2 = obj;
                } else {
                    obj2 = obj;
                    if (objO16 == obj2) {
                    }
                    Function0 function6 = (Function0) objO16;
                    if (i3 != 4 || ((i5 & 8) != 0 && wceVar4.j(h000Var3))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objO0 = wceVar4.o0();
                    if (z3 || objO0 == obj2) {
                        objO0 = new zzz(h000Var3, (byte) 1);
                        wceVar4.R0(objO0);
                    }
                    sm30.b(cnjVar, str, str2, f2, function6, (Function0) objO0, null, wceVar4, 0);
                    wce wceVar5 = wceVar4;
                    r11 = 0;
                    wceVar5.w(false);
                    r16 = wceVar5;
                }
                objO16 = new hny((Object) cnjVar, (Object) h000Var3, (byte) 16);
                wceVar4.R0(objO16);
                Function0 function7 = (Function0) objO16;
                if (i3 != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                objO0 = wceVar4.o0();
                if (z3) {
                    objO0 = new zzz(h000Var3, (byte) 1);
                    wceVar4.R0(objO0);
                } else {
                    objO0 = new zzz(h000Var3, (byte) 1);
                    wceVar4.R0(objO0);
                }
                sm30.b(cnjVar, str, str2, f2, function7, (Function0) objO0, null, wceVar4, 0);
                wce wceVar6 = wceVar4;
                r11 = 0;
                wceVar6.w(false);
                r16 = wceVar6;
            } else {
                obj2 = obj;
                i3 = i9;
                i4 = 4;
                r11 = 0;
                wceVar4.F0(1416936939);
                wceVar4.w(false);
                r16 = wceVar4;
            }
            if (((jlz) uhlVarU4.getValue()).c && (((jlz) uhlVarU4.getValue()).d instanceof vy)) {
                r16.F0(1417047113);
                wy wyVar = ((jlz) uhlVarU4.getValue()).d;
                wyVar.getClass();
                vy vyVar = (vy) wyVar;
                ?? r6 = (i3 == i4 || ((i5 & 8) != 0 && r16.j(h000Var3))) ? 1 : r11;
                Object objO17 = r16.o0();
                if (r6 != 0 || objO17 == obj2) {
                    objO17 = new zzz(h000Var3, (byte) 2);
                    r16.R0(objO17);
                }
                o7lVar3 = null;
                wgj.z(vyVar, (Function0) objO17, null, r16, r11);
                r16.w(r11);
            } else {
                o7lVar3 = null;
                r16.F0(1417295051);
                r16.w(r11);
            }
            ml6.k(h000Var3.C, o7lVar3, r16, 8);
            ?? r7 = (i3 == i4 || ((i5 & 8) != 0 && r16.j(h000Var3))) ? 1 : r11;
            Object objO18 = r16.o0();
            if (r7 != 0 || objO18 == obj2) {
                objO18 = new zzz(h000Var3, r11);
                r16.R0(objO18);
            }
            a(dolVar2, (Function0) objO18, r16, i6);
            r15 = r16;
        } else {
            wceVar2.w0();
            o7lVar2 = o7lVar;
            r15 = wceVar2;
        }
        f6s f6sVarE = r15.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ptu(h000Var3, z340Var, dolVar2, function1, function0, bawVar, o7lVar2, i);
        }
    }
}

package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class tmu {
    static {
        tn9 tn9Var = tn9.a;
        zcp zcpVar = new zcp(new pm9(tn9Var, tn9Var));
        ntk ntkVar = new ntk(100.0d);
        t6p t6pVar = t6p.c;
        isg.H(new v6p(1L, "", "Yosemite National Park", SyslogConstants.LOG_CLOCK, null, null, "California, United States", false, t6pVar, zcpVar, ntkVar, true), new v6p(2L, "", "Silver Falls State Park", SyslogConstants.LOG_CLOCK, null, null, "Oregon, United States", false, t6pVar, new zcp(new pm9(tn9Var, tn9Var)), new ntk(100.0d), true), new v6p(3L, "", "Crater Lake National Park", SyslogConstants.LOG_CLOCK, null, null, "Oregon, United States", false, t6pVar, new zcp(new pm9(tn9Var, tn9Var)), new ntk(100.0d), true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [elv] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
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
    public static final void a(final iap iapVar, mmu mmuVar, rk5 rk5Var, int i) {
        int i2;
        final mmu mmuVar2;
        wce wceVar;
        int i3;
        final byte b;
        int i4;
        int i5;
        pk5 pk5Var;
        double d;
        final mmu mmuVar3;
        boolean z;
        ?? r10 = elv.n;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1994040875);
        final byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(iapVar) : wceVar2.j(iapVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(mmuVar) ? 32 : 16;
        }
        int i6 = i2;
        if (wceVar2.t0(i6 & 1, (i6 & 19) != 18)) {
            boolean z2 = iapVar instanceof gap;
            pk5 pk5Var2 = qk5.a;
            if (z2) {
                wceVar2.F0(-778820573);
                int i7 = i6 & SyslogConstants.LOG_ALERT;
                ?? r2 = i7 == 32;
                Object objO0 = wceVar2.o0();
                if (r2 == true || objO0 == pk5Var2) {
                    i5 = i7;
                    pk5Var = pk5Var2;
                    vau vauVar = new vau(0, mmuVar, mmu.class, "onRemoveParkDismissClick", "onRemoveParkDismissClick()V", 0, (byte) 15);
                    wceVar2.R0(vauVar);
                    objO0 = vauVar;
                } else {
                    i5 = i7;
                    pk5Var = pk5Var2;
                }
                dfh dfhVar = (dfh) objO0;
                double d2 = ((gap) iapVar).b;
                boolean z3 = i5 == 32;
                Object objO1 = wceVar2.o0();
                if (z3 || objO1 == pk5Var) {
                    d = d2;
                    vau vauVar2 = new vau(0, mmuVar, mmu.class, "onRemoveParkDismissClick", "onRemoveParkDismissClick()V", 0, (byte) 16);
                    mmuVar3 = mmuVar;
                    wceVar2.R0(vauVar2);
                    objO1 = vauVar2;
                } else {
                    d = d2;
                    mmuVar3 = mmuVar;
                }
                dfh dfhVar2 = (dfh) objO1;
                boolean z4 = (i5 == 32) | ((i6 & 14) == 4 || ((i6 & 8) != 0 && wceVar2.j(iapVar)));
                Object objO2 = wceVar2.o0();
                if (z4 || objO2 == pk5Var) {
                    z = false;
                    final ?? r15 = 0 == true ? 1 : 0;
                    objO2 = new Function0() { // from class: smu
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b3 = r15;
                            iap iapVar2 = iapVar;
                            mmu mmuVar4 = mmuVar3;
                            switch (b3) {
                                case 0:
                                    mmuVar4.P2(((gap) iapVar2).a);
                                    break;
                                case 1:
                                    mmuVar4.i6(((eap) iapVar2).a);
                                    break;
                                default:
                                    mmuVar4.w0(((hap) iapVar2).a);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar2.R0(objO2);
                } else {
                    z = false;
                }
                mmuVar2 = mmuVar3;
                r10.F((Function0) objO2, (Function0) dfhVar, (Function0) dfhVar2, d, wceVar2, 24576);
                wceVar2.w(z);
                wceVar = wceVar2;
            } else {
                mmuVar2 = mmuVar;
                if (iapVar instanceof eap) {
                    wceVar2.F0(-778389456);
                    int i8 = i6 & SyslogConstants.LOG_ALERT;
                    boolean z5 = ((i6 & 14) == 4 || ((i6 & 8) != 0 && wceVar2.j(iapVar))) | (i8 == 32);
                    Object objO3 = wceVar2.o0();
                    if (z5 || objO3 == pk5Var2) {
                        b = 1;
                        objO3 = new Function0() { // from class: smu
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b3 = b;
                                iap iapVar2 = iapVar;
                                mmu mmuVar4 = mmuVar2;
                                switch (b3) {
                                    case 0:
                                        mmuVar4.P2(((gap) iapVar2).a);
                                        break;
                                    case 1:
                                        mmuVar4.i6(((eap) iapVar2).a);
                                        break;
                                    default:
                                        mmuVar4.w0(((hap) iapVar2).a);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(objO3);
                    } else {
                        b = 1;
                    }
                    Function0 function0 = (Function0) objO3;
                    byte b3 = i8 == 32 ? b : (byte) 0;
                    Object objO4 = wceVar2.o0();
                    if (b3 != 0 || objO4 == pk5Var2) {
                        i4 = i8;
                        vau vauVar3 = new vau(0, mmuVar2, mmu.class, "onRemoveParkDismissClick", "onRemoveParkDismissClick()V", 0, (byte) 17);
                        wceVar2.R0(vauVar3);
                        objO4 = vauVar3;
                    } else {
                        i4 = i8;
                    }
                    Function0 function1 = (Function0) ((dfh) objO4);
                    byte b4 = i4 == 32 ? b : (byte) 0;
                    Object objO5 = wceVar2.o0();
                    if (b4 != 0 || objO5 == pk5Var2) {
                        objO5 = new vau(0, mmuVar, mmu.class, "onRemoveParkDismissClick", "onRemoveParkDismissClick()V", 0, (byte) 18);
                        mmuVar2 = mmuVar;
                        wceVar2.R0(objO5);
                    } else {
                        mmuVar2 = mmuVar;
                    }
                    wceVar = wceVar2;
                    r10.w(function0, function1, (Function0) ((dfh) objO5), wceVar, 3072);
                    wceVar2.w(false);
                } else if (iapVar instanceof hap) {
                    wceVar2.F0(-777982023);
                    int i9 = i6 & SyslogConstants.LOG_ALERT;
                    ?? r3 = ((i6 & 14) == 4 || ((i6 & 8) != 0 && wceVar2.j(iapVar))) | (i9 == 32);
                    Object objO6 = wceVar2.o0();
                    if (r3 != false || objO6 == pk5Var2) {
                        objO6 = new Function0() { // from class: smu
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b5 = b2;
                                iap iapVar2 = iapVar;
                                mmu mmuVar4 = mmuVar2;
                                switch (b5) {
                                    case 0:
                                        mmuVar4.P2(((gap) iapVar2).a);
                                        break;
                                    case 1:
                                        mmuVar4.i6(((eap) iapVar2).a);
                                        break;
                                    default:
                                        mmuVar4.w0(((hap) iapVar2).a);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(objO6);
                    }
                    Function0 function2 = (Function0) objO6;
                    ?? r4 = i9 == 32;
                    Object objO7 = wceVar2.o0();
                    if (r4 == true || objO7 == pk5Var2) {
                        i3 = i9;
                        vau vauVar4 = new vau(0, mmuVar2, mmu.class, "onRemoveParkDismissClick", "onRemoveParkDismissClick()V", 0, (byte) 19);
                        wceVar2.R0(vauVar4);
                        objO7 = vauVar4;
                    } else {
                        i3 = i9;
                    }
                    Function0 function3 = (Function0) ((dfh) objO7);
                    ?? r5 = i3 == 32;
                    Object objO8 = wceVar2.o0();
                    if (r5 == true || objO8 == pk5Var2) {
                        objO8 = new vau(0, mmuVar, mmu.class, "onRemoveParkDismissClick", "onRemoveParkDismissClick()V", 0, (byte) 20);
                        mmuVar2 = mmuVar;
                        wceVar2.R0(objO8);
                    } else {
                        mmuVar2 = mmuVar;
                    }
                    wceVar = wceVar2;
                    r10.G(function2, function3, (Function0) ((dfh) objO8), wceVar, 3072);
                    wceVar.w(false);
                } else {
                    wceVar = wceVar2;
                    if (!iapVar.equals(fap.a)) {
                        throw yjx.p(wceVar, -717862435, false);
                    }
                    wceVar.F0(-717820839);
                    wceVar.w(false);
                }
            }
        } else {
            mmuVar2 = mmuVar;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(iapVar, mmuVar2, i, (byte) 18);
        }
    }

    public static final void b(nnu nnuVar, mmu mmuVar, lse lseVar, o7l o7lVar, e1i e1iVar, rk5 rk5Var, int i) {
        mmu mmuVar2 = mmuVar;
        nnuVar.getClass();
        umu umuVar = nnuVar.b;
        mmuVar2.getClass();
        lseVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1663318869);
        int i2 = i | (wceVar.h(nnuVar) ? 4 : 2) | (wceVar.h(mmuVar2) ? 32 : 16) | (wceVar.h(lseVar) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024) | (wceVar.h(e1iVar) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            o7l o7lVarO = o41.O(o7lVar);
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
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(l7l.b, py8.d.d(wceVar), bb20.k);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarN);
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
            if (umuVar.f) {
                wceVar.F0(-1263854406);
                s7j.s(nnuVar, mmuVar2, e1iVar, wceVar, (i2 & 126) | ((i2 >> 6) & 896));
                wceVar.w(false);
            } else {
                wceVar.F0(-1263655479);
                wceVar.w(false);
            }
            f6j.j(nnuVar.c, lseVar, e1iVar, umuVar, nnuVar.d, mmuVar, wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | ((i2 >> 6) & 896) | ((i2 << 12) & 458752));
            mmuVar2 = mmuVar;
            wceVar.w(true);
            a(nnuVar.f, mmuVar2, wceVar, i2 & SyslogConstants.LOG_ALERT);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bli(nnuVar, mmuVar2, lseVar, o7lVar, e1iVar, i, (byte) 23);
        }
    }
}

package defpackage;

import android.view.MotionEvent;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.settings.advanced.opensource.OpenSourceAttributionFragment;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class vr implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vr(Object obj, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v1, types: [rk5] */
    /* JADX WARN: Type inference failed for: r3v3, types: [wce] */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r5v0, types: [jy9] */
    /* JADX WARN: Type inference failed for: r7v3, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r7v5, types: [wce] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v9, types: [wce] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r8v7 */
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
    private final Object a(Object obj, Object obj2, Object obj3) {
        final byte b;
        ?? r3;
        ?? r7;
        e1d e1dVar = (e1d) this.d;
        final vhi vhiVar = (vhi) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ?? r5 = jy9.r;
        ((agd) obj).getClass();
        byte b2 = 1;
        final ?? r8 = 0;
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            ?? r4 = wceVar;
            for (final d1d d1dVar : e1dVar.a) {
                boolean zB = d1dVar.b();
                l7l l7lVar = l7l.b;
                Object obj4 = qk5.a;
                if (zB) {
                    r4.F0(296002690);
                    apy apyVar = new apy(d1dVar.getName());
                    byte b3 = b2;
                    apy apyVar2 = new apy("toggle ".concat(d1dVar.getName()));
                    boolean zJ = r4.j(vhiVar) | r4.j(d1dVar);
                    Object objO0 = r4.o0();
                    if (zJ || objO0 == obj4) {
                        objO0 = new Function0() { // from class: u6b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = r8;
                                d1d d1dVar2 = d1dVar;
                                vhi vhiVar2 = vhiVar;
                                switch (b4) {
                                    case 0:
                                        vhiVar2.k(d1dVar2);
                                        break;
                                    default:
                                        vhiVar2.k(d1dVar2);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        r4.R0(objO0);
                    }
                    zfx.b.getClass();
                    float f = y29.A;
                    b = b3;
                    ?? r17 = r4;
                    r3 = r8;
                    r5.t(apyVar, apyVar2, (Function0) objO0, ut3.J0(l7lVar, 0.0f, 0.0f, f, f, 3), null, false, false, null, null, 0, 0, r17, 0, 0, 4080);
                    r7 = r17;
                    r7.w(r3);
                } else {
                    b = b2;
                    ?? r9 = r4;
                    r3 = r8;
                    r9.F0(296530465);
                    apy apyVar3 = new apy(d1dVar.getName());
                    apy apyVar4 = new apy("toggle ".concat(d1dVar.getName()));
                    boolean zJ2 = r9.j(vhiVar) | r9.j(d1dVar);
                    Object objO1 = r9.o0();
                    if (zJ2 || objO1 == obj4) {
                        objO1 = new Function0() { // from class: u6b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b;
                                d1d d1dVar2 = d1dVar;
                                vhi vhiVar2 = vhiVar;
                                switch (b4) {
                                    case 0:
                                        vhiVar2.k(d1dVar2);
                                        break;
                                    default:
                                        vhiVar2.k(d1dVar2);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        r9.R0(objO1);
                    }
                    zfx.b.getClass();
                    float f2 = y29.A;
                    r5.y(apyVar3, apyVar4, (Function0) objO1, ut3.J0(l7lVar, 0.0f, 0.0f, f2, f2, 3), null, false, false, null, null, 0, 0, r9, 0, 4080);
                    r7 = r9;
                    r7.w(r3);
                }
                r8 = r3;
                r4 = r7;
                b2 = b;
            }
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object b(Object obj, Object obj2, Object obj3) {
        gfc gfcVar = (gfc) this.d;
        Function1 function1 = (Function1) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((y05) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            bcc bccVar = gfcVar.a;
            boolean zH = wceVar.h(function1) | wceVar.h(gfcVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new p2a(function1, gfcVar, (byte) 17);
                wceVar.R0(objO0);
            }
            hj30.z(bccVar, (Function0) objO0, wceVar, 0);
            bcc bccVar2 = gfcVar.b;
            if (bccVar2 == null) {
                wceVar.F0(-634933371);
                wceVar.w(false);
            } else {
                wceVar.F0(-634933370);
                boolean zH2 = wceVar.h(function1) | wceVar.h(bccVar2);
                Object objO1 = wceVar.o0();
                if (zH2 || objO1 == pk5Var) {
                    objO1 = new p2a(function1, bccVar2, (byte) 18);
                    wceVar.R0(objO1);
                }
                hj30.B(bccVar2, (Function0) objO1, wceVar, 0);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        syc sycVar = (syc) this.d;
        adb adbVar = (adb) this.c;
        exh exhVar = (exh) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        exhVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(exhVar) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            o7l o7lVarA = exh.a(exhVar, l7l.b, null, 7);
            boolean zH = wceVar.h(adbVar) | wceVar.h(sycVar);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new p2a(adbVar, sycVar, (byte) 22);
                wceVar.R0(objO0);
            }
            psg.b(sycVar, (Function0) objO0, o7lVarA, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        q0d q0dVar = (q0d) this.d;
        adb adbVar = (adb) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((exh) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            ghj.n(q0dVar.b, adbVar, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        syc sycVar = (syc) this.d;
        adb adbVar = (adb) this.c;
        exh exhVar = (exh) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        exhVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(exhVar) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            o7l o7lVarA = exh.a(exhVar, l7l.b, null, 7);
            boolean zH = wceVar.h(adbVar) | wceVar.h(sycVar);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new p2a(adbVar, sycVar, (byte) 24);
                wceVar.R0(objO0);
            }
            psg.q(sycVar, (Function0) objO0, o7lVarA, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object g(Object obj, Object obj2, Object obj3) {
        std stdVar = (std) this.d;
        Function1 function1 = (Function1) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((y05) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            vlf vlfVar = vlf.u;
            apy apyVar = new apy("Clears every For You section this account has dismissed.");
            mx8 mx8Var = zfx.a;
            vlfVar.I(apyVar, null, null, o29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
            jy9 jy9Var = jy9.r;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            apy apyVar2 = new apy("Reset Dismissed Sections");
            boolean z = !stdVar.a;
            boolean zH = wceVar.h(function1);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new kp5(function1, (byte) 17);
                wceVar.R0(objO0);
            }
            jy9Var.y(apyVar2, null, (Function0) objO0, o7lVarE, null, z, false, null, null, 0, 0, wceVar, 3120, 4048);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        Function1 function1 = (Function1) this.d;
        final o7l o7lVar = (o7l) this.c;
        w9v w9vVar = (w9v) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        w9vVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(w9vVar) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            c8j.p(w9vVar, function1, szr.K(-854608421, wceVar, new c4e() { // from class: lae
                @Override // defpackage.c4e
                public final Object invoke(Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
                    int i;
                    ek3 ek3Var = (ek3) obj4;
                    w9v w9vVar2 = (w9v) obj5;
                    boolean zBooleanValue = ((Boolean) obj6).booleanValue();
                    rk5 rk5Var2 = (rk5) obj7;
                    int iIntValue2 = ((Integer) obj8).intValue();
                    ek3Var.getClass();
                    w9vVar2.getClass();
                    if ((iIntValue2 & 6) == 0) {
                        i = (((wce) rk5Var2).h(ek3Var) ? 4 : 2) | iIntValue2;
                    } else {
                        i = iIntValue2;
                    }
                    if ((iIntValue2 & 48) == 0) {
                        i |= ((wce) rk5Var2).h(w9vVar2) ? 32 : 16;
                    }
                    if ((iIntValue2 & 384) == 0) {
                        i |= ((wce) rk5Var2).i(zBooleanValue) ? 256 : 128;
                    }
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(i & 1, (i & 1171) != 1170)) {
                        o7l o7lVarF0 = ut3.F0(ek3Var.a(l7l.b, jy9.i), 24.0f);
                        idu iduVarA = hdu.a(new j42(8.0f, true, new b31((byte) 25)), jy9.m, wceVar2, 54);
                        int iHashCode = Long.hashCode(wceVar2.T);
                        q2q q2qVarP = wceVar2.p();
                        o7l o7lVarF = e78.F(wceVar2, o7lVarF0);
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
                        String str = w9vVar2.b().d;
                        if (str == null) {
                            wceVar2.F0(566713868);
                            wceVar2.w(false);
                        } else {
                            wceVar2.F0(566713869);
                            c8j.g(str, wceVar2, 0);
                            wceVar2.w(false);
                        }
                        vlf.u.y(dpy.f(w9vVar2.b().e), o7lVar, null, zBooleanValue ? f29.d : l29.d, riy.Size200, null, null, 0, 0, null, wceVar2, 24576, 0, 996);
                        wceVar2.w(true);
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            }), null, wceVar, (iIntValue & 14) | 384);
        } else {
            wceVar.w0();
        }
        return Unit.a;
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
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        byte b2 = 8;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        boolean z = false;
        Object obj4 = this.c;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                t6w t6wVar = (t6w) obj5;
                ks ksVar = (ks) obj4;
                ook ookVar = (ook) obj;
                znk znkVar = (znk) obj2;
                b96 b96Var = (b96) obj3;
                ookVar.getClass();
                znkVar.getClass();
                jdq jdqVarS = znkVar.S(b96.a(b96Var.a, 0, 0, 0, 0, 11));
                long j = b96Var.a;
                int iG = b96.g(j);
                Integer numValueOf = iG != Integer.MAX_VALUE ? Integer.valueOf(iG) : null;
                int iIntValue = numValueOf != null ? numValueOf.intValue() : jdqVarS.c;
                return ook.w0(ookVar, b96.h(j), iIntValue, new wr(t6wVar, jdqVarS, ookVar, ksVar, iIntValue, (byte) 0));
            case 1:
                ycq ycqVar = (ycq) obj5;
                ks ksVar2 = (ks) obj4;
                ook ookVar2 = (ook) obj;
                znk znkVar2 = (znk) obj2;
                b96 b96Var2 = (b96) obj3;
                ookVar2.getClass();
                znkVar2.getClass();
                jdq jdqVarS2 = znkVar2.S(b96.a(b96Var2.a, 0, 0, 0, 0, 11));
                long j2 = b96Var2.a;
                int iG2 = b96.g(j2);
                Integer numValueOf2 = iG2 != Integer.MAX_VALUE ? Integer.valueOf(iG2) : null;
                int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : jdqVarS2.c;
                return ook.w0(ookVar2, b96.h(j2), iIntValue2, new ur((Object) ycqVar, iIntValue2, (Object) ksVar2, (Object) jdqVarS2, (byte) 0));
            case 2:
                p01 p01Var = (p01) obj5;
                Function1 function1 = (Function1) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    apy apyVar = new apy("Show Analytics Overlay");
                    boolean z2 = p01Var.b;
                    tfg tfgVar = p01Var.a;
                    boolean zH = wceVar.h(function1);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new qq(function1, (byte) 3);
                        wceVar.R0(objO0);
                    }
                    syi.p(apyVar, z2, (Function1) objO0, null, wceVar, 0, 8);
                    if (tfgVar.b.isEmpty()) {
                        wceVar.F0(1490631137);
                        vlf.u.I(new apy("No analytics events logged yet"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(1490753742);
                        u84.k(tfgVar, wceVar, 0);
                        wceVar.w(false);
                    }
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 3:
                g6d g6dVar = (g6d) obj5;
                cfz cfzVar = (cfz) obj4;
                MotionEvent motionEvent = (MotionEvent) obj2;
                ((gcl) obj).getClass();
                motionEvent.getClass();
                g6dVar.getClass();
                cfzVar.getClass();
                ((nqw) g6dVar.e).setValue(g6d.a(motionEvent, cfzVar));
                return Unit.a;
            case 4:
                zk2 zk2Var = (zk2) obj5;
                Function1 function2 = (Function1) obj4;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    p510.F(zk2Var, function2, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 5:
                rzi.B((Function1) obj5, obj4, (CoroutineContext) obj3);
                return Unit.a;
            case 6:
                OpenSourceAttributionFragment openSourceAttributionFragment = (OpenSourceAttributionFragment) obj5;
                dol dolVar = (dol) obj4;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    ss4 ss4Var = ss4.q;
                    apy apyVarF = dpy.f(uq50.d0(wceVar3, R.string.attribution_for_other_libraries));
                    boolean zJ = wceVar3.j(openSourceAttributionFragment) | wceVar3.j(dolVar);
                    Object objO1 = wceVar3.o0();
                    if (zJ || objO1 == pk5Var) {
                        objO1 = new tj2(openSourceAttributionFragment, dolVar);
                        wceVar3.R0(objO1);
                    }
                    ss4Var.p(apyVarF, (Function0) objO1, null, wceVar3, 3072);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 7:
                iom iomVar = (iom) obj5;
                Function1 function3 = (Function1) obj4;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                z = (iIntValue6 & 17) != 16;
                int i = iIntValue6 & 1;
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(i, z)) {
                    float f = y29.E;
                    qej.h(iomVar, function3, ut3.J0(l7l.b, f, y29.H, f, 0.0f, 8), wceVar4, 0, 0);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 8:
                wg4 wg4Var = (wg4) obj5;
                Function1 function4 = (Function1) obj4;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    bpy bpyVar = wg4Var.b;
                    boolean z3 = wg4Var.d;
                    boolean zH2 = wceVar5.h(function4) | wceVar5.h(wg4Var);
                    Object objO2 = wceVar5.o0();
                    if (zH2 || objO2 == pk5Var) {
                        objO2 = new pb(function4, wg4Var, (byte) 27);
                        wceVar5.R0(objO2);
                    }
                    cd2.i(bpyVar, z3, (Function0) objO2, null, wceVar5, 0);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 9:
                i5t i5tVar = (i5t) obj5;
                Function1 function5 = (Function1) obj4;
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    egc.j.r(i5tVar.g, null, function5, i5tVar.e, c9g.b, wceVar6, 1769472, 6);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 10:
                Function1 function6 = (Function1) obj5;
                ij6 ij6Var = (ij6) obj4;
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    Object objO3 = wceVar7.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new jj6();
                        wceVar7.R0(objO3);
                    }
                    jj6 jj6Var = (jj6) objO3;
                    jj6Var.a.clear();
                    function6.invoke(jj6Var);
                    jj6Var.a(ij6Var, wceVar7, 0);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 11:
                vt20 vt20Var = (vt20) obj5;
                o7l o7lVar = (o7l) obj4;
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    nie.f(vt20Var, o7lVar, wceVar8, 0, 0);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 12:
                qx6 qx6Var = (qx6) obj5;
                Function1 function7 = (Function1) obj4;
                ik3 ik3Var = (ik3) obj;
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ik3Var.getClass();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= ((wce) rk5Var9).h(ik3Var) ? 4 : 2;
                }
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    float fB0 = cn1.b0(wceVar9, b96.h(ik3Var.b));
                    pr4 pr4Var = qx6Var.d;
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    int i2 = qx6Var.e;
                    or4 or4Var = qx6Var.c;
                    mx8 mx8Var = zfx.a;
                    long jD = e19.d.d(wceVar9);
                    long jD2 = c09.d.d(wceVar9);
                    long jD3 = hz8.d.d(wceVar9);
                    d19 d19Var = d19.d;
                    rjw.b(pr4Var, function7, o7lVarE, or4Var, i2, null, lwi.O(jD, jD2, jD3, d19Var.d(wceVar9), d19Var.d(wceVar9), wceVar9, 818), wceVar9, 3456, 64);
                    float f2 = ky6.a;
                    float f3 = 10.0f - (f2 / 2.0f);
                    float f4 = fB0 - 20.0f;
                    oo3.h(cn3.o0(R.drawable.route_handle_start, wceVar9, 0), null, ln1.q0(ik3Var.a(phw.n(l7lVar, f2), jy9.f), (qx6Var.g * f4) + f3, 0.0f, 2), null, null, 0.0f, null, wceVar9, 56, SyslogConstants.LOG_CLOCK);
                    oo3.h(cn3.o0(R.drawable.route_handle_end, wceVar9, 0), null, ln1.q0(ik3Var.a(phw.n(l7lVar, f2), jy9.h), (-f3) - ((1.0f - qx6Var.h) * f4), 0.0f, 2), null, null, 0.0f, null, wceVar9, 56, SyslogConstants.LOG_CLOCK);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 13:
                t77 t77Var = (t77) obj5;
                r87 r87Var = (r87) obj4;
                ek3 ek3Var = (ek3) obj;
                rk5 rk5Var10 = (rk5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ek3Var.getClass();
                if ((iIntValue12 & 6) == 0) {
                    iIntValue12 |= ((wce) rk5Var10).h(ek3Var) ? 4 : 2;
                }
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue12 & 1, (iIntValue12 & 19) != 18)) {
                    vlf vlfVar = vlf.j;
                    mx8 mx8Var2 = mx8.a;
                    dx8 dx8Var = dx8.z;
                    y7g y7gVar = y7g.b;
                    String strD0 = uq50.d0(wceVar10, R.string.trail_details_expand_static_map_label);
                    String strD1 = uq50.d0(wceVar10, R.string.trail_details_expand_static_map_label);
                    o7l o7lVarA = ek3Var.a(l7lVar, jy9.k);
                    zfx.b.getClass();
                    o7l o7lVarF0 = ut3.F0(o7lVarA, y29.E);
                    boolean zJ2 = wceVar10.j(t77Var) | wceVar10.h(r87Var);
                    Object objO4 = wceVar10.o0();
                    if (zJ2 || objO4 == pk5Var) {
                        objO4 = new y87(t77Var, r87Var, (byte) 1);
                        wceVar10.R0(objO4);
                    }
                    vlfVar.x(dx8Var, strD0, strD1, o7lVarF0, false, null, null, y7gVar, (Function0) objO4, wceVar10, 12582912, SyslogConstants.LOG_ALERT);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case 14:
                lf7 lf7Var = (lf7) obj5;
                w5x w5xVar = (w5x) obj4;
                rk5 rk5Var11 = (rk5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar11, 0);
                    int iHashCode = Long.hashCode(wceVar11.T);
                    q2q q2qVarP = wceVar11.p();
                    o7l o7lVarF = e78.F(wceVar11, o7lVarE2);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar11.J0();
                    if (wceVar11.S) {
                        wceVar11.o(vuhVar);
                    } else {
                        wceVar11.U0();
                    }
                    h7z.f(wceVar11, x05VarA, ik5.g);
                    h7z.f(wceVar11, q2qVarP, ik5.f);
                    h7z.b(wceVar11, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar11, ik5.k);
                    h7z.f(wceVar11, o7lVarF, ik5.d);
                    wceVar11.A0(-2145118810, ((kl7) w5xVar.getValue()).c.a);
                    boolean z4 = ((kl7) w5xVar.getValue()).d;
                    gl7 gl7Var = ((kl7) w5xVar.getValue()).c;
                    i1r i1rVar = ((kl7) w5xVar.getValue()).e;
                    mwy mwyVar = mwy.b;
                    boolean zH3 = wceVar11.h(lf7Var);
                    Object objO5 = wceVar11.o0();
                    if (zH3 || objO5 == pk5Var) {
                        objO5 = new vi7(1, lf7Var, lf7.class, "onOfflineToastShown", "onOfflineToastShown(Z)V", 0, (byte) 9);
                        wceVar11.R0(objO5);
                    }
                    j62.h(z4, gl7Var, mwyVar, i1rVar, ga20.m(l7lVar, ((kl7) w5xVar.getValue()).f), 0, null, (Function1) ((dfh) objO5), wceVar11, 384, 96);
                    wceVar11.w(false);
                    wceVar11.F0(-2145099930);
                    int i3 = 0;
                    for (Object obj6 : ((kl7) w5xVar.getValue()).g) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            iz4.p();
                            throw null;
                        }
                        gl7 gl7Var2 = (gl7) obj6;
                        owy owyVar = (((kl7) w5xVar.getValue()).d || i3 != 0) ? nwy.b : mwy.b;
                        wceVar11.A0(-1486574975, gl7Var2.a);
                        Boolean bool = (Boolean) ((kl7) w5xVar.getValue()).b.get(gl7Var2.a);
                        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                        i1r i1rVar2 = ((kl7) w5xVar.getValue()).e;
                        int i5 = ((kl7) w5xVar.getValue()).f;
                        boolean zH4 = wceVar11.h(lf7Var);
                        Object objO6 = wceVar11.o0();
                        if (zH4 || objO6 == pk5Var) {
                            objO6 = new vi7(1, lf7Var, lf7.class, "onOfflineToastShown", "onOfflineToastShown(Z)V", 0, (byte) 10);
                            wceVar11.R0(objO6);
                        }
                        dfh dfhVar = (dfh) objO6;
                        o7l o7lVarM = ga20.m(l7lVar, ((kl7) w5xVar.getValue()).a.b.size() - i3);
                        boolean zH5 = wceVar11.h(lf7Var) | wceVar11.h(gl7Var2);
                        Object objO7 = wceVar11.o0();
                        if (zH5 || objO7 == pk5Var) {
                            objO7 = new bp5((Object) lf7Var, (Object) gl7Var2, (byte) 20);
                            wceVar11.R0(objO7);
                        }
                        j62.h(zBooleanValue, gl7Var2, owyVar, i1rVar2, o7lVarM, i5, (Function0) objO7, (Function1) dfhVar, wceVar11, 512, 0);
                        wceVar11.w(false);
                        i3 = i4;
                    }
                    wceVar11.w(false);
                    wceVar11.w(true);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            case 15:
                nh7 nh7Var = (nh7) obj5;
                lf7 lf7Var2 = (lf7) obj4;
                s6w s6wVar = (s6w) obj;
                rk5 rk5Var12 = (rk5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                s6wVar.getClass();
                if ((iIntValue14 & 6) == 0) {
                    iIntValue14 |= (iIntValue14 & 8) == 0 ? ((wce) rk5Var12).h(s6wVar) : ((wce) rk5Var12).j(s6wVar) ? 4 : 2;
                }
                wce wceVar12 = (wce) rk5Var12;
                if (wceVar12.t0(iIntValue14 & 1, (iIntValue14 & 19) != 18)) {
                    j42 j42Var = new j42(y29.C, true, new b31((byte) 25));
                    ia3 ia3Var = jy9.p;
                    float f5 = y29.J;
                    float f6 = y29.G;
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarJ0 = ut3.J0(l7lVar2, f6, f5, f6, 0.0f, 8);
                    x05 x05VarA2 = v05.a(j42Var, ia3Var, wceVar12, 48);
                    int iHashCode2 = Long.hashCode(wceVar12.T);
                    q2q q2qVarP2 = wceVar12.p();
                    o7l o7lVarF2 = e78.F(wceVar12, o7lVarJ0);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar12.J0();
                    if (wceVar12.S) {
                        wceVar12.o(vuhVar2);
                    } else {
                        wceVar12.U0();
                    }
                    h7z.f(wceVar12, x05VarA2, ik5.g);
                    h7z.f(wceVar12, q2qVarP2, ik5.f);
                    h7z.b(wceVar12, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar12, ik5.k);
                    h7z.f(wceVar12, o7lVarF2, ik5.d);
                    h1r h1rVar = i1r.Companion;
                    b4i b4iVar = nh7Var.b;
                    i1r i1rVar3 = b4iVar.a;
                    h1rVar.getClass();
                    h1r.a(i1rVar3).e(k1r.Medium, wceVar12, 6);
                    e78.d(wceVar12, l7lVar2);
                    vlf vlfVar2 = vlf.u;
                    vlfVar2.y(b4iVar.b, null, null, null, riy.Size400, null, null, 0, 0, null, wceVar12, 24576, 0, 1006);
                    vlfVar2.I(b4iVar.c, null, new uhy(3), null, uiy.Size200, 0, 0, null, null, null, wceVar12, 24576, 0, 1002);
                    e78.d(wceVar12, phw.g(l7lVar2, y29.H));
                    jy9 jy9Var = jy9.r;
                    bpy bpyVar2 = b4iVar.d;
                    dx8 dx8Var2 = dx8.s;
                    o7l o7lVarE3 = phw.e(l7lVar2, 1.0f);
                    int i6 = iIntValue14 & 14;
                    boolean zH6 = (i6 == 4 || ((iIntValue14 & 8) != 0 && wceVar12.j(s6wVar))) | wceVar12.h(lf7Var2) | wceVar12.h(nh7Var);
                    Object objO8 = wceVar12.o0();
                    byte b3 = 22;
                    if (zH6 || objO8 == pk5Var) {
                        objO8 = new ga(s6wVar, lf7Var2, nh7Var, b3);
                        wceVar12.R0(objO8);
                    }
                    jy9Var.t(bpyVar2, null, (Function0) objO8, o7lVarE3, null, false, false, null, dx8Var2, 0, 0, wceVar12, 3120, 0, 3824);
                    bpy bpyVar3 = b4iVar.e;
                    o7l o7lVarE4 = phw.e(l7lVar2, 1.0f);
                    if (i6 == 4 || ((iIntValue14 & 8) != 0 && wceVar12.j(s6wVar))) {
                        z = true;
                    }
                    boolean zH7 = wceVar12.h(lf7Var2) | z;
                    Object objO9 = wceVar12.o0();
                    if (zH7 || objO9 == pk5Var) {
                        objO9 = new bp5(s6wVar, lf7Var2, b3);
                        wceVar12.R0(objO9);
                    }
                    jy9Var.B(bpyVar3, null, (Function0) objO9, o7lVarE4, null, false, false, null, 0, 0, wceVar12, 3120, 4080);
                    wceVar12.w(true);
                } else {
                    wceVar12.w0();
                }
                return Unit.a;
            case 16:
                onl onlVar = (onl) obj5;
                nnl nnlVar = (nnl) obj4;
                rk5 rk5Var13 = (rk5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                wce wceVar13 = (wce) rk5Var13;
                if (wceVar13.t0(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    onlVar.b.invoke(nnlVar, wceVar13, 0);
                } else {
                    wceVar13.w0();
                }
                return Unit.a;
            case 17:
                o7l o7lVar2 = (o7l) obj5;
                jtn jtnVar = (jtn) obj4;
                rk5 rk5Var14 = (rk5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar14 = (wce) rk5Var14;
                if (wceVar14.t0(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    o7l o7lVarE5 = phw.e(o7lVar2, 1.0f);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode3 = Long.hashCode(wceVar14.T);
                    q2q q2qVarP3 = wceVar14.p();
                    o7l o7lVarF3 = e78.F(wceVar14, o7lVarE5);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar14.J0();
                    if (wceVar14.S) {
                        wceVar14.o(vuhVar3);
                    } else {
                        wceVar14.U0();
                    }
                    h7z.f(wceVar14, mokVarC, ik5.g);
                    h7z.f(wceVar14, q2qVarP3, ik5.f);
                    h7z.b(wceVar14, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar14, ik5.k);
                    h7z.f(wceVar14, o7lVarF3, ik5.d);
                    jy9 jy9Var2 = jy9.r;
                    bpy bpyVar4 = new bpy(R.string.observation_delete_scan_button);
                    o7l o7lVarA2 = fk3.a.a(l7lVar, jy9.g);
                    mx8 mx8Var3 = zfx.a;
                    d29 d29Var = d29.d;
                    c29 c29Var = c29.d;
                    zp3 zp3Var = new zp3(d29Var, c29Var);
                    float f7 = bq3.a;
                    pl8 pl8VarA = bq3.a(d19.d.d(wceVar14), l29.d.d(wceVar14), ey8.d.d(wceVar14), c29Var.d(wceVar14), wceVar14, 0);
                    xp3 xp3Var = xp3.MEDIUM;
                    boolean zJ3 = wceVar14.j(jtnVar);
                    Object objO10 = wceVar14.o0();
                    if (zJ3 || objO10 == pk5Var) {
                        objO10 = new p37(jtnVar, (byte) 14);
                        wceVar14.R0(objO10);
                    }
                    jy9Var2.v(bpyVar4, null, (Function0) objO10, zp3Var, pl8VarA, xp3Var, true, o7lVarA2, null, false, null, null, 0, 0, wceVar14, 1769520, 0, 32512);
                    wceVar14.w(true);
                } else {
                    wceVar14.w0();
                }
                return Unit.a;
            case 18:
                Integer num = (Integer) obj5;
                String str = (String) obj4;
                rk5 rk5Var15 = (rk5) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar15 = (wce) rk5Var15;
                if (wceVar15.t0(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    o7l o7lVarE6 = phw.e(l7lVar, 1.0f);
                    idu iduVarA = hdu.a(al6.b, jy9.m, wceVar15, 48);
                    int iHashCode4 = Long.hashCode(wceVar15.T);
                    q2q q2qVarP4 = wceVar15.p();
                    o7l o7lVarF4 = e78.F(wceVar15, o7lVarE6);
                    jk5.j0.getClass();
                    vuh vuhVar4 = ik5.b;
                    wceVar15.J0();
                    if (wceVar15.S) {
                        wceVar15.o(vuhVar4);
                    } else {
                        wceVar15.U0();
                    }
                    h7z.f(wceVar15, iduVarA, ik5.g);
                    h7z.f(wceVar15, q2qVarP4, ik5.f);
                    h7z.b(wceVar15, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar15, ik5.k);
                    h7z.f(wceVar15, o7lVarF4, ik5.d);
                    if (num == null) {
                        wceVar15.F0(1353435713);
                        wceVar15.w(false);
                    } else {
                        wceVar15.F0(1353435714);
                        oo3.h(cn3.o0(num.intValue(), wceVar15, 0), null, phw.o(l7lVar, 24.0f, 24.0f), null, null, 0.0f, null, wceVar15, 440, SyslogConstants.LOG_CLOCK);
                        e78.d(wceVar15, phw.r(l7lVar, 8.0f));
                        wceVar15.w(false);
                    }
                    vlf.u.I(dpy.f(str), null, null, null, null, 0, 0, null, null, null, wceVar15, 0, 0, 1022);
                    e78.d(wceVar15, new uvh(1.0f, true));
                    wceVar15.w(true);
                } else {
                    wceVar15.w0();
                }
                return Unit.a;
            case 19:
                t5b t5bVar = (t5b) obj5;
                Function1 function8 = (Function1) obj4;
                rk5 rk5Var16 = (rk5) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar16 = (wce) rk5Var16;
                if (wceVar16.t0(iIntValue18 & 1, (iIntValue18 & 17) != 16)) {
                    o7l o7lVarG0 = ut3.G0(phw.e(l7lVar, 1.0f), 24.0f, 8.0f);
                    x05 x05VarA3 = v05.a(al6.d, jy9.o, wceVar16, 0);
                    int iHashCode5 = Long.hashCode(wceVar16.T);
                    q2q q2qVarP5 = wceVar16.p();
                    o7l o7lVarF5 = e78.F(wceVar16, o7lVarG0);
                    jk5.j0.getClass();
                    vuh vuhVar5 = ik5.b;
                    wceVar16.J0();
                    if (wceVar16.S) {
                        wceVar16.o(vuhVar5);
                    } else {
                        wceVar16.U0();
                    }
                    h7z.f(wceVar16, x05VarA3, ik5.g);
                    h7z.f(wceVar16, q2qVarP5, ik5.f);
                    h7z.b(wceVar16, Integer.valueOf(iHashCode5), ik5.j);
                    h7z.e(wceVar16, ik5.k);
                    h7z.f(wceVar16, o7lVarF5, ik5.d);
                    wceVar16.F0(-1054931008);
                    for (p5b p5bVar : t5bVar.d) {
                        fb20 fb20Var = fb20.n;
                        boolean z5 = p5bVar.b;
                        boolean zH8 = wceVar16.h(function8) | wceVar16.j(p5bVar);
                        Object objO11 = wceVar16.o0();
                        if (zH8 || objO11 == pk5Var) {
                            objO11 = new h4b(function8, p5bVar, (byte) 4);
                            wceVar16.R0(objO11);
                        }
                        fb20Var.u(z5, (Function0) objO11, null, false, null, null, false, szr.K(-1509905503, wceVar16, new r07((Object) p5bVar, (byte) 12)), wceVar16, 12582912, 124);
                    }
                    wceVar16.w(false);
                    wceVar16.w(true);
                } else {
                    wceVar16.w0();
                }
                return Unit.a;
            case 20:
                c7b c7bVar = (c7b) obj5;
                vhi vhiVar = (vhi) obj4;
                rk5 rk5Var17 = (rk5) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar17 = (wce) rk5Var17;
                if (wceVar17.t0(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    e1d e1dVar = c7bVar.d;
                    e1d e1dVar2 = e1d.b;
                    uf30.j(e1dVar, vhiVar, wceVar17, 8);
                } else {
                    wceVar17.w0();
                }
                return Unit.a;
            case 21:
                return a(obj, obj2, obj3);
            case 22:
                bpy bpyVar5 = (bpy) obj5;
                uhl uhlVar = (uhl) obj4;
                rk5 rk5Var18 = (rk5) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar18 = (wce) rk5Var18;
                if (wceVar18.t0(iIntValue20 & 1, (iIntValue20 & 17) != 16)) {
                    e3o e3oVar = e3o.u;
                    zfx.a.getClass();
                    mx8 mx8Var4 = mx8.a;
                    bx8 bx8Var = bx8.I;
                    c39 c39Var = c39.SHORT;
                    Object objO12 = wceVar18.o0();
                    if (objO12 == pk5Var) {
                        objO12 = new ki7(uhlVar, b2);
                        wceVar18.R0(objO12);
                    }
                    e3oVar.g(bpyVar5, (Function0) objO12, null, c39Var, bx8Var, null, null, null, null, null, null, true, wceVar18, 3120, 48, 2020);
                } else {
                    wceVar18.w0();
                }
                return Unit.a;
            case 23:
                return b(obj, obj2, obj3);
            case 24:
                return c(obj, obj2, obj3);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return e(obj, obj2, obj3);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return f(obj, obj2, obj3);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return g(obj, obj2, obj3);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return h(obj, obj2, obj3);
            default:
                x8g x8gVar = (x8g) obj5;
                Function0 function0 = (Function0) obj4;
                rk5 rk5Var19 = (rk5) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar19 = (wce) rk5Var19;
                if (wceVar19.t0(iIntValue21 & 1, (iIntValue21 & 17) != 16)) {
                    vlf.j.x(x8gVar, uq50.d0(wceVar19, R.string.gallery_toolbar_toggle_gallery_icon_description), null, e78.T(l7lVar, "Toggle_gallery_layout__icon_button_component"), false, a8g.SMALL, null, y7g.b, function0, wceVar19, 12782976, 80);
                } else {
                    wceVar19.w0();
                }
                return Unit.a;
        }
    }
}

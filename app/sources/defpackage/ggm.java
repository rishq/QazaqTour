package defpackage;

import android.app.Activity;
import android.content.Context;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ggm implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ggm(o5u o5uVar, lf7 lf7Var, zyu zyuVar) {
        this.b = (byte) 19;
        this.d = o5uVar;
        this.e = lf7Var;
        this.c = zyuVar;
    }

    private final Object a(Object obj, Object obj2, Object obj3) {
        w7r w7rVar = (w7r) this.d;
        Function1 function1 = (Function1) this.e;
        uhl uhlVar = (uhl) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((exh) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            jy9 jy9Var = jy9.r;
            int i = w7rVar.c.c;
            bpy bpyVar = new bpy(i);
            bpy bpyVar2 = new bpy(i);
            boolean zH = wceVar.h(function1);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new bq5(function1, uhlVar, (byte) 7);
                wceVar.R0(objO0);
            }
            jy9Var.E(bpyVar, bpyVar2, (Function0) objO0, phw.e(l7l.b, 1.0f), null, false, false, null, null, 0, 0, wceVar, 3072, 4080);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object b(Object obj, Object obj2, Object obj3) {
        nyr nyrVar = (nyr) this.d;
        git gitVar = (git) this.e;
        git gitVar2 = (git) this.c;
        exh exhVar = (exh) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        exhVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(exhVar) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            j740.g(nyrVar.h, null, bpa.f(null, 1), null, null, szr.K(303980700, wceVar, new kzh((Object) nyrVar, (Object) exhVar, (Object) gitVar, (Object) gitVar2, (byte) 26)), wceVar, 196992, 26);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        Activity activity = (Activity) this.d;
        final yss yssVar = (yss) this.e;
        w5x w5xVar = (w5x) this.c;
        y05 y05Var = (y05) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        y05Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(y05Var) ? 4 : 2;
        }
        final byte b = 0;
        final byte b2 = 1;
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            jy9 jy9Var = jy9.r;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            apy apyVar = new apy("Open Membership Status");
            boolean zJ = wceVar.j(activity);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new uss(activity, (byte) 0);
                wceVar.R0(objO0);
            }
            jy9Var.y(apyVar, null, (Function0) objO0, o7lVarE, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            vlf vlfVar = vlf.u;
            vlfVar.J(new apy("Current State"), null, null, null, viy.Size300, 0, 0, null, null, null, wceVar, 24576, 1006);
            String str = ((zss) w5xVar.getValue()).a;
            if (str == null) {
                str = "Error loading state";
            }
            vlfVar.C(new apy(str), tiy.Size200, null, null, null, null, 0, 0, null, wceVar, 48, 0, 1020);
            apy apyVar2 = new apy("Enable REI membership state mocking");
            boolean z = ((zss) w5xVar.getValue()).b;
            boolean zJ2 = wceVar.j(yssVar);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new Function1() { // from class: wss
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        byte b3 = b;
                        yss yssVar2 = yssVar;
                        switch (b3) {
                            case 0:
                                yssVar2.B6(new sss(((Boolean) obj4).booleanValue()));
                                break;
                            default:
                                dus dusVar = (dus) obj4;
                                dusVar.getClass();
                                yssVar2.B6(new rss(dusVar));
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO1);
            }
            syi.p(apyVar2, z, (Function1) objO1, null, wceVar, 0, 8);
            if (((zss) w5xVar.getValue()).b) {
                wceVar.F0(-817548584);
                Object objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = b.d(ovs.NotConnected, vlf.t);
                    wceVar.R0(objO2);
                }
                uhl uhlVar = (uhl) objO2;
                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                apy apyVar3 = new apy("Selected mock state");
                wra entries = ovs.getEntries();
                ovs ovsVar = (ovs) uhlVar.getValue();
                Object objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = new hip(uhlVar, (byte) 16);
                    wceVar.R0(objO3);
                }
                syi.k(entries, ovsVar, (Function1) objO3, o7lVarE2, apyVar3, cm60.d, wceVar, 200064, 0);
                ovs ovsVar2 = (ovs) uhlVar.getValue();
                boolean zJ3 = wceVar.j(yssVar);
                Object objO4 = wceVar.o0();
                if (zJ3 || objO4 == pk5Var) {
                    objO4 = new Function1() { // from class: wss
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            byte b3 = b2;
                            yss yssVar2 = yssVar;
                            switch (b3) {
                                case 0:
                                    yssVar2.B6(new sss(((Boolean) obj4).booleanValue()));
                                    break;
                                default:
                                    dus dusVar = (dus) obj4;
                                    dusVar.getClass();
                                    yssVar2.B6(new rss(dusVar));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(objO4);
                }
                iaj.q(y05Var, ovsVar2, (Function1) objO4, wceVar, iIntValue & 14);
                wceVar.w(false);
            } else {
                wceVar.F0(-816902792);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        vws vwsVar = (vws) this.d;
        Function0 function0 = (Function0) this.e;
        Function0 function1 = (Function0) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((exh) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            gfj.y(vwsVar, function0, function1, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        zkt zktVar = (zkt) this.d;
        Function1 function1 = (Function1) this.e;
        Function0 function0 = (Function0) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((y05) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            for (pnt pntVar : zktVar.a.b) {
                boolean zH = wceVar.h(function1) | wceVar.h(pntVar) | wceVar.h(function0);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new wrr(function1, pntVar, function0, (byte) 11);
                    wceVar.R0(objO0);
                }
                k71.b((Function0) objO0, null, false, null, null, szr.K(-1672339156, wceVar, new pqg((Object) pntVar, (byte) 26)), wceVar, 196608, 30);
            }
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object g(Object obj, Object obj2, Object obj3) {
        uws uwsVar = (uws) this.d;
        Function0 function0 = (Function0) this.e;
        Function0 function1 = (Function0) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((exh) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            zfx.b.getClass();
            float f = y29.E;
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new ais((byte) 26);
                wceVar.R0(objO0);
            }
            scj.h(uwsVar, true, (Function1) objO0, function0, function1, o7lVarJ0, Integer.MAX_VALUE, wceVar, 1573296, 0);
            e78.d(wceVar, phw.g(l7lVar, y29.G));
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        ib30 ib30Var = (ib30) this.d;
        o7l o7lVar = (o7l) this.e;
        i4g i4gVar = (i4g) this.c;
        exh exhVar = (exh) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        exhVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(exhVar) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            vlf vlfVar = vlf.v;
            String str = ib30Var.b;
            bpy bpyVar = new bpy(R.string.review_tips_and_insights_placeholder);
            fih fihVar = new fih(3, 0, 7, 118);
            o7l o7lVarC = u2j.C(exh.a(exhVar, o7lVar, null, 7), "review_write_text_area", wceVar);
            boolean zH = wceVar.h(i4gVar);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new ucr(i4gVar, (byte) 25);
                wceVar.R0(objO0);
            }
            vlfVar.L(o7lVarC, null, str, bpyVar, fihVar, null, 7, null, false, (Function1) objO0, null, null, wceVar, 12779520, 0, 6986);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object i(Object obj, Object obj2, Object obj3) {
        o5u o5uVar = (o5u) this.d;
        lf7 lf7Var = (lf7) this.e;
        zyu zyuVar = (zyu) this.c;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).i(zBooleanValue) ? 4 : 2;
        }
        byte b = 0;
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            egj.B(o5uVar, lf7Var, ut3.G0(yg8.Q(l7l.b, !zBooleanValue, new x5u(zyuVar, b), wceVar, 0), y29.G, y29.H), wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x021d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0224  */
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
    private final Object j(Object obj, Object obj2, Object obj3) {
        final s6w s6wVar;
        boolean z;
        boolean z2;
        Object objO0;
        boolean z3;
        final vi7 vi7Var = (vi7) this.d;
        cpy cpyVar = (cpy) this.e;
        gh5 gh5Var = (gh5) this.c;
        final s6w s6wVar2 = (s6w) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        s6wVar2.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? ((wce) rk5Var).h(s6wVar2) : ((wce) rk5Var).j(s6wVar2) ? 4 : 2;
        }
        int i = iIntValue;
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(i & 1, (i & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), 24.0f, 0.0f, 2);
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
            e0g e0gVar = new e0g(jy9.q);
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.D;
            a8g a8gVar = a8g.SMALL;
            int i2 = i & 14;
            boolean zH = wceVar.h(vi7Var) | (i2 == 4 || ((i & 8) != 0 && wceVar.j(s6wVar2)));
            Object objO1 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO1 == pk5Var) {
                final byte b = 0;
                objO1 = new Function0() { // from class: ahu
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b2 = b;
                        s6w s6wVar3 = s6wVar2;
                        vi7 vi7Var2 = vi7Var;
                        switch (b2) {
                            case 0:
                                vi7Var2.invoke(oj0.XdOut);
                                s6wVar3.b.invoke();
                                break;
                            default:
                                vi7Var2.invoke(oj0.StartExploringButtonTapped);
                                s6wVar3.b.invoke();
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO1);
            }
            vlfVar.r(bx8Var, "Close", "Close", e0gVar, false, a8gVar, null, null, (Function0) objO1, wceVar, 197040, 208);
            o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7);
            idu iduVarA = hdu.a(new j42(-16.0f, true, new e42(jy9.p, (byte) 0)), jy9.l, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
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
            gh5Var.invoke(kdu.a, wceVar, 6);
            wceVar.w(true);
            vlf vlfVar2 = vlf.u;
            vlfVar2.y(new bpy(R.string.satellite_iam_heading), ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 0.0f, 0.0f, 8.0f, 7), new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, 24624, 0, 1000);
            o7l o7lVarJ1 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 0.0f, 0.0f, 40.0f, 7);
            tiy tiyVar = tiy.Size200;
            mx8 mx8Var2 = zfx.a;
            vlfVar2.C(cpyVar, tiyVar, o7lVarJ1, null, new uhy(3), o29.d, 0, 0, null, wceVar, 432, 0, 968);
            jy9 jy9Var = jy9.r;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            apy apyVar = new apy("Start Exploring");
            boolean zH2 = wceVar.h(vi7Var);
            if (i2 != 4) {
                if ((i & 8) != 0) {
                    s6wVar = s6wVar2;
                    if (wceVar.j(s6wVar)) {
                    }
                    z2 = zH2 | z;
                    objO0 = wceVar.o0();
                    if (!z2 || objO0 == pk5Var) {
                        z3 = true;
                        final char c = 1 == true ? 1 : 0;
                        objO0 = new Function0() { // from class: ahu
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b2 = c;
                                s6w s6wVar3 = s6wVar;
                                vi7 vi7Var2 = vi7Var;
                                switch (b2) {
                                    case 0:
                                        vi7Var2.invoke(oj0.XdOut);
                                        s6wVar3.b.invoke();
                                        break;
                                    default:
                                        vi7Var2.invoke(oj0.StartExploringButtonTapped);
                                        s6wVar3.b.invoke();
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO0);
                    } else {
                        z3 = true;
                    }
                    jy9Var.E(apyVar, null, (Function0) objO0, o7lVarE, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    wceVar.w(z3);
                } else {
                    s6wVar = s6wVar2;
                }
                z = false;
                z2 = zH2 | z;
                objO0 = wceVar.o0();
                if (z2) {
                    z3 = true;
                    final byte c2 = 1 == true ? 1 : 0;
                    objO0 = new Function0() { // from class: ahu
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b2 = c2;
                            s6w s6wVar3 = s6wVar;
                            vi7 vi7Var2 = vi7Var;
                            switch (b2) {
                                case 0:
                                    vi7Var2.invoke(oj0.XdOut);
                                    s6wVar3.b.invoke();
                                    break;
                                default:
                                    vi7Var2.invoke(oj0.StartExploringButtonTapped);
                                    s6wVar3.b.invoke();
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(objO0);
                } else {
                    z3 = true;
                    final byte c3 = 1 == true ? 1 : 0;
                    objO0 = new Function0() { // from class: ahu
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b2 = c3;
                            s6w s6wVar3 = s6wVar;
                            vi7 vi7Var2 = vi7Var;
                            switch (b2) {
                                case 0:
                                    vi7Var2.invoke(oj0.XdOut);
                                    s6wVar3.b.invoke();
                                    break;
                                default:
                                    vi7Var2.invoke(oj0.StartExploringButtonTapped);
                                    s6wVar3.b.invoke();
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(objO0);
                }
                jy9Var.E(apyVar, null, (Function0) objO0, o7lVarE, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                wceVar.w(z3);
            } else {
                s6wVar = s6wVar2;
            }
            z = true;
            z2 = zH2 | z;
            objO0 = wceVar.o0();
            if (z2) {
                z3 = true;
                final byte c4 = 1 == true ? 1 : 0;
                objO0 = new Function0() { // from class: ahu
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b2 = c4;
                        s6w s6wVar3 = s6wVar;
                        vi7 vi7Var2 = vi7Var;
                        switch (b2) {
                            case 0:
                                vi7Var2.invoke(oj0.XdOut);
                                s6wVar3.b.invoke();
                                break;
                            default:
                                vi7Var2.invoke(oj0.StartExploringButtonTapped);
                                s6wVar3.b.invoke();
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            } else {
                z3 = true;
                final byte c5 = 1 == true ? 1 : 0;
                objO0 = new Function0() { // from class: ahu
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b2 = c5;
                        s6w s6wVar3 = s6wVar;
                        vi7 vi7Var2 = vi7Var;
                        switch (b2) {
                            case 0:
                                vi7Var2.invoke(oj0.XdOut);
                                s6wVar3.b.invoke();
                                break;
                            default:
                                vi7Var2.invoke(oj0.StartExploringButtonTapped);
                                s6wVar3.b.invoke();
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            }
            jy9Var.E(apyVar, null, (Function0) objO0, o7lVarE, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            wceVar.w(z3);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        final v6p v6pVar = (v6p) this.d;
        lse lseVar = (lse) this.e;
        final mmu mmuVar = (mmu) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((od1) obj).getClass();
        final byte b = 0;
        final byte b2 = 1;
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            boolean zH = wceVar.h(mmuVar) | wceVar.j(v6pVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new Function0() { // from class: pmu
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (b) {
                            case 0:
                                mmuVar.L0(v6pVar.a);
                                break;
                            default:
                                mmuVar.w0(v6pVar.a);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            boolean zH2 = wceVar.h(mmuVar) | wceVar.j(v6pVar);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new Function0() { // from class: pmu
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (b2) {
                            case 0:
                                mmuVar.L0(v6pVar.a);
                                break;
                            default:
                                mmuVar.w0(v6pVar.a);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO1);
            }
            s2j.m(v6pVar, lseVar, function0, (Function0) objO1, null, wceVar, 8, 16);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        ccv ccvVar = (ccv) this.d;
        lf7 lf7Var = (lf7) this.e;
        zyu zyuVar = (zyu) this.c;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).i(zBooleanValue) ? 4 : 2;
        }
        byte b = 1;
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            acv acvVar = (acv) ccvVar;
            boolean zH = wceVar.h(lf7Var);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                esu esuVar = new esu(1, lf7Var, lf7.class, "onSegmentNameChange", "onSegmentNameChange(Ljava/lang/String;)V", 0, (byte) 6);
                wceVar.R0(esuVar);
                objO0 = esuVar;
            }
            Function1 function1 = (Function1) ((dfh) objO0);
            boolean zH2 = wceVar.h(lf7Var);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                esu esuVar2 = new esu(1, lf7Var, lf7.class, "onSegmentDescriptionChange", "onSegmentDescriptionChange(Ljava/lang/String;)V", 0, (byte) 7);
                wceVar.R0(esuVar2);
                objO1 = esuVar2;
            }
            Function1 function2 = (Function1) ((dfh) objO1);
            boolean zH3 = wceVar.h(lf7Var);
            Object objO2 = wceVar.o0();
            if (zH3 || objO2 == pk5Var) {
                esu esuVar3 = new esu(1, lf7Var, lf7.class, "onSegmentColorSelect", "onSegmentColorSelect(Lcom/qazaqtour/shared/custom/route/details/domain/model/SegmentColorDomain;)V", 0, (byte) 8);
                wceVar.R0(esuVar3);
                objO2 = esuVar3;
            }
            Function1 function3 = (Function1) ((dfh) objO2);
            boolean zH4 = wceVar.h(lf7Var);
            Object objO3 = wceVar.o0();
            if (zH4 || objO3 == pk5Var) {
                fru fruVar = new fru(0, lf7Var, lf7.class, "onSaveSegmentInfoClick", "onSaveSegmentInfoClick()V", 0, (byte) 26);
                wceVar.R0(fruVar);
                objO3 = fruVar;
            }
            Function0 function0 = (Function0) ((dfh) objO3);
            boolean zH5 = wceVar.h(lf7Var);
            Object objO4 = wceVar.o0();
            if (zH5 || objO4 == pk5Var) {
                fru fruVar2 = new fru(0, lf7Var, lf7.class, "onCloseSegmentEditorClick", "onCloseSegmentEditorClick()V", 0, (byte) 27);
                wceVar.R0(fruVar2);
                objO4 = fruVar2;
            }
            iaj.h(acvVar, function1, function2, function3, function0, (Function0) ((dfh) objO4), yg8.Q(l7l.b, !zBooleanValue, new x5u(zyuVar, b), wceVar, 0), wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        x8g x8gVar = (x8g) this.d;
        String str = (String) this.e;
        bpy bpyVar = (bpy) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((jdu) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            idu iduVarA = hdu.a(new j42(y29.D, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj.p.o(x8gVar, str, null, m8g.Small, null, wceVar, 3072, 20);
            vlf.u.I(bpyVar, null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        return Unit.a;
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
    private final Object o(Object obj, Object obj2, Object obj3) {
        tcv tcvVar = (tcv) this.d;
        Function0 function0 = (Function0) this.e;
        Function1 function1 = (Function1) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((y05) obj).getClass();
        byte b = 0;
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.custom_route_segments_header);
            mx8 mx8Var = zfx.a;
            vlfVar.J(bpyVar, ut3.G0(l7lVar, y29.E, y29.D), null, l29.d, viy.Size150, 0, 0, null, null, null, wceVar, 24576, 996);
            wceVar.F0(-2125111180);
            for (ecv ecvVar : tcvVar.a.b) {
                boolean zH = wceVar.h(function1) | wceVar.h(ecvVar);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new ycv(function1, ecvVar, b);
                    wceVar.R0(objO0);
                }
                qej.y(ecvVar, (Function0) objO0, wceVar, 0);
            }
            wceVar.w(false);
            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
            qej.a(function0, wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object p(Object obj, Object obj2, Object obj3) {
        b5w b5wVar = (b5w) this.d;
        Function1 function1 = (Function1) this.e;
        uhl uhlVar = (uhl) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((y05) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            tsi.s(b5wVar.b, function1, null, wceVar, 0, 4);
            boolean zIsEmpty = b5wVar.a.isEmpty();
            l7l l7lVar = l7l.b;
            if (zIsEmpty) {
                wceVar.F0(2133194825);
                vlf.u.I(new apy("No keys match"), ut3.H0(l7lVar, 0.0f, 16.0f, 1), null, null, null, 0, 0, null, null, null, wceVar, 48, 0, 1020);
                wceVar.w(false);
            } else {
                wceVar.F0(2133391241);
                o7l o7lVarO = o41.O(phw.d(l7lVar, 1.0f));
                boolean zH = wceVar.h(b5wVar);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new suu((Object) b5wVar, (Object) uhlVar, (byte) 26);
                    wceVar.R0(objO0);
                }
                p45.d(o7lVarO, null, null, null, null, null, false, null, (Function1) objO0, wceVar, 0, 510);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object q(Object obj, Object obj2, Object obj3) {
        ufx ufxVar = (ufx) this.d;
        Function1 function1 = (Function1) this.e;
        Function1 function2 = (Function1) this.c;
        s6w s6wVar = (s6w) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        s6wVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? ((wce) rk5Var).h(s6wVar) : ((wce) rk5Var).j(s6wVar) ? 4 : 2;
        }
        boolean z = true;
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            egc egcVar = egc.w;
            float fFloatValue = ((Number) function1.invoke(s6wVar)).floatValue();
            boolean zH = wceVar.h(function2);
            if ((iIntValue & 14) != 4 && ((iIntValue & 8) == 0 || !wceVar.j(s6wVar))) {
                z = false;
            }
            boolean z2 = zH | z;
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new y5w(function2, s6wVar, (byte) 0);
                wceVar.R0(objO0);
            }
            egcVar.v(null, ufxVar, fFloatValue, (Function0) objO0, wceVar, 24576);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object r(Object obj, Object obj2, Object obj3) {
        fqw fqwVar = (fqw) this.d;
        fqw fqwVar2 = (fqw) this.e;
        fqw fqwVar3 = (fqw) this.c;
        ook ookVar = (ook) obj;
        znk znkVar = (znk) obj2;
        ookVar.getClass();
        znkVar.getClass();
        jdq jdqVarS = znkVar.S(((b96) obj3).a);
        fqwVar.h(jdqVarS.c);
        return ook.w0(ookVar, jdqVarS.b, gmk.b(fqwVar2.g()), new suu((Object) jdqVarS, (Object) fqwVar3, (byte) 27));
    }

    private final Object s(Object obj, Object obj2, Object obj3) {
        br20 br20Var = (br20) this.d;
        emt emtVar = (emt) this.e;
        uhl uhlVar = (uhl) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((ek3) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            p3s p3sVar = (p3s) br20Var.d;
            cot cotVar = emtVar.a;
            boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
            cr0 cr0Var = cr0.TrailDetails;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new kmt(uhlVar, (byte) 16);
                wceVar.R0(objO0);
            }
            mcj.A(p3sVar, cotVar, cr0Var, zBooleanValue, (Function0) objO0, wceVar, 24960);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:149:0x053f  */
    /* JADX WARN: Code duplicated, block: B:152:0x058a  */
    /* JADX WARN: Code duplicated, block: B:154:0x0590  */
    /* JADX WARN: Code duplicated, block: B:157:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:159:0x05a6  */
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
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        boolean z3;
        uhl uhlVar;
        pk5 pk5Var;
        uhl uhlVar2;
        uhl uhlVar3;
        boolean zJ;
        Object objO0;
        Double d;
        double dDoubleValue;
        Double d2;
        double dDoubleValue2;
        String strValueOf;
        String strValueOf2;
        ufx ufxVar;
        byte b = this.b;
        byte b2 = 5;
        Unit unit = null;
        l7l l7lVar = l7l.b;
        pk5 pk5Var2 = qk5.a;
        byte b3 = 14;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                qq4 qq4Var = (qq4) obj6;
                aum aumVar = (aum) obj5;
                dpm dpmVar = (dpm) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    boolean zJ2 = wceVar.j(aumVar);
                    Object objO1 = wceVar.o0();
                    if (zJ2 || objO1 == pk5Var2) {
                        objO1 = new hsk(1, aumVar, aum.class, "receiveMessage", "receiveMessage(Lcom/qazaqtour/navigator/statecontainer/NavigatorMessageHandler$Message;)V", 0, (byte) 22);
                        wceVar.R0(objO1);
                    }
                    Function1 function1 = (Function1) ((dfh) objO1);
                    boolean zH = wceVar.h(dpmVar);
                    Object objO2 = wceVar.o0();
                    if (zH || objO2 == pk5Var2) {
                        objO2 = new hgm(dpmVar, (byte) 0);
                        wceVar.R0(objO2);
                    }
                    zfx.b.getClass();
                    hj30.l(qq4Var, function1, (Function0) objO2, ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.E, 7), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                npm npmVar = (npm) obj6;
                dpm dpmVar2 = (dpm) obj4;
                t6m t6mVar = (t6m) obj5;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    boolean z4 = npmVar.c != null;
                    a8g a8gVar = a8g.MEDIUM;
                    boolean zH2 = wceVar2.h(dpmVar2) | wceVar2.j(t6mVar);
                    Object objO3 = wceVar2.o0();
                    if (zH2 || objO3 == pk5Var2) {
                        objO3 = new nam(dpmVar2, t6mVar, b3);
                        wceVar2.R0(objO3);
                    }
                    l3j.b(z4, a8gVar, (Function0) objO3, wceVar2, 48);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                o7l o7lVar = (o7l) obj6;
                itn itnVar = (itn) obj5;
                lsn lsnVar = (lsn) obj4;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    g42 g42Var = al6.d;
                    ia3 ia3Var = jy9.o;
                    x05 x05VarA = v05.a(g42Var, ia3Var, wceVar3, 0);
                    lsn lsnVar2 = lsnVar;
                    int iHashCode = Long.hashCode(wceVar3.T);
                    q2q q2qVarP = wceVar3.p();
                    o7l o7lVarF = e78.F(wceVar3, o7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar3, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar3, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar3, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar3, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar3, o7lVarF, wa1Var4);
                    jy9.t.D(null, null, 0.0f, wceVar3, 0, 7);
                    zfx.b.getClass();
                    float f = y29.I;
                    l7l l7lVar2 = l7l.b;
                    e78.d(wceVar3, phw.g(l7lVar2, f));
                    float f2 = y29.G;
                    o7l o7lVarH0 = ut3.H0(l7lVar2, f2, 0.0f, 2);
                    boolean zJ3 = wceVar3.j(itnVar);
                    Object objO4 = wceVar3.o0();
                    if (zJ3 || objO4 == pk5Var2) {
                        objO4 = new egn((Object) itnVar, (byte) 3);
                        wceVar3.R0(objO4);
                    }
                    o7l o7lVarC = yhv.c(o7lVarH0, false, (Function1) objO4);
                    x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar3, 48);
                    int iHashCode2 = Long.hashCode(wceVar3.T);
                    q2q q2qVarP2 = wceVar3.p();
                    o7l o7lVarF2 = e78.F(wceVar3, o7lVarC);
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, x05VarA2, wa1Var);
                    h7z.f(wceVar3, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar3, wa1Var3, wceVar3, qa0Var);
                    h7z.f(wceVar3, o7lVarF2, wa1Var4);
                    Object objO5 = wceVar3.o0();
                    if (objO5 == pk5Var2) {
                        objO5 = new s2n((byte) 5);
                        wceVar3.R0(objO5);
                    }
                    o7l o7lVarC2 = yhv.c(l7lVar2, true, (Function1) objO5);
                    x05 x05VarA3 = v05.a(g42Var, ia3Var, wceVar3, 0);
                    int iHashCode3 = Long.hashCode(wceVar3.T);
                    q2q q2qVarP3 = wceVar3.p();
                    o7l o7lVarF3 = e78.F(wceVar3, o7lVarC2);
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, x05VarA3, wa1Var);
                    h7z.f(wceVar3, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar3, wa1Var3, wceVar3, qa0Var);
                    h7z.f(wceVar3, o7lVarF3, wa1Var4);
                    vlf vlfVar = vlf.u;
                    vlfVar.y(new bpy(R.string.observation_alternates_label), ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, y29.C, 7), null, null, riy.Size300, null, null, 0, 0, null, wceVar3, 24576, 0, 1004);
                    double d3 = itnVar.b;
                    List<qtn> list = itnVar.a;
                    if (d3 < 0.800000011920929d) {
                        vlfVar.I(yjx.h(155797413, R.string.observation_alternates_detail, wceVar3), ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, f2, 7), null, o29.d, uiy.Size200, 0, 0, null, null, null, wceVar3, 24576, 0, 996);
                        wceVar3.w(false);
                    } else {
                        wceVar3.F0(156161353);
                        wceVar3.w(false);
                    }
                    wceVar3.w(true);
                    wceVar3.F0(1390074262);
                    for (qtn qtnVar : list) {
                        boolean zF = Intrinsics.f(CollectionsKt.d0(list), qtnVar);
                        lsn lsnVar3 = lsnVar2;
                        boolean zH3 = wceVar3.h(lsnVar3) | wceVar3.j(qtnVar);
                        Object objO6 = wceVar3.o0();
                        if (zH3 || objO6 == pk5Var2) {
                            objO6 = new nam(lsnVar3, qtnVar, (byte) 19);
                            wceVar3.R0(objO6);
                        }
                        Function0 function0 = (Function0) objO6;
                        boolean zJ4 = wceVar3.j(itnVar) | wceVar3.j(qtnVar);
                        Object objO7 = wceVar3.o0();
                        if (zJ4 || objO7 == pk5Var2) {
                            objO7 = new agm((Object) itnVar, (Object) qtnVar, (byte) 7);
                            wceVar3.R0(objO7);
                        }
                        c8j.s(qtnVar, zF, function0, yhv.c(l7lVar2, false, (Function1) objO7), wceVar3, 8);
                        lsnVar2 = lsnVar3;
                    }
                    jwo.r(wceVar3, false, true, true);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                j8 j8Var = (j8) obj6;
                e1i e1iVar = (e1i) obj5;
                Function0 function2 = (Function0) obj4;
                aso asoVar = (aso) obj;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                asoVar.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((wce) rk5Var4).h(asoVar) ? 4 : 2;
                }
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    if (j8Var == null) {
                        z = false;
                    } else if (j8Var instanceof h8) {
                        wceVar4.F0(338919303);
                        rzi.c(ut3.E0(l7lVar, asoVar), wceVar4, 0);
                        wceVar4.w(false);
                    } else {
                        z = false;
                        if (j8Var instanceof i8) {
                            wceVar4.F0(339137636);
                            rzi.a(0, wceVar4, ((i8) j8Var).b, e1iVar, ut3.E0(l7lVar, asoVar));
                            wceVar4.w(false);
                        } else if (j8Var instanceof g8) {
                            wceVar4.F0(339450984);
                            rzi.b((g8) j8Var, function2, ut3.E0(l7lVar, asoVar), wceVar4, 0);
                            wceVar4.w(false);
                        } else if (j8Var instanceof d8) {
                            wceVar4.F0(-1790155487);
                            wceVar4.w(false);
                        }
                    }
                    throw yjx.p(wceVar4, -1790184024, z);
                }
                wceVar4.w0();
                return Unit.a;
            case 4:
                qy qyVar = (qy) obj6;
                Function0 function3 = (Function0) obj5;
                e1i e1iVar2 = (e1i) obj4;
                aso asoVar2 = (aso) obj;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                asoVar2.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ((wce) rk5Var5).h(asoVar2) ? 4 : 2;
                }
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    if (qyVar == null) {
                        z2 = false;
                    } else if (qyVar instanceof ky) {
                        wceVar5.F0(113245032);
                        wceVar5.w(false);
                    } else {
                        z2 = false;
                        if (qyVar instanceof oy) {
                            wceVar5.F0(113247077);
                            p2j.g(ut3.E0(l7lVar, asoVar2), wceVar5, 0);
                            wceVar5.w(false);
                        } else if (qyVar instanceof ny) {
                            wceVar5.F0(113252055);
                            p2j.f((ny) qyVar, function3, ut3.E0(l7lVar, asoVar2), wceVar5, 0);
                            wceVar5.w(false);
                        } else if (qyVar instanceof py) {
                            wceVar5.F0(-783918144);
                            p2j.p(0, wceVar5, ((py) qyVar).b, e1iVar2, ut3.E0(l7lVar, asoVar2));
                            wceVar5.w(false);
                        }
                    }
                    throw yjx.p(wceVar5, 113243544, z2);
                }
                wceVar5.w0();
                return Unit.a;
            case 5:
                Function1 function4 = (Function1) obj6;
                y8p y8pVar = (y8p) obj5;
                p7p p7pVar = (p7p) obj4;
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    x05 x05VarA4 = v05.a(al6.d, jy9.o, wceVar6, 0);
                    int iHashCode4 = Long.hashCode(wceVar6.T);
                    q2q q2qVarP4 = wceVar6.p();
                    o7l o7lVarF4 = e78.F(wceVar6, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar6.J0();
                    if (wceVar6.S) {
                        wceVar6.o(vuhVar2);
                    } else {
                        wceVar6.U0();
                    }
                    h7z.f(wceVar6, x05VarA4, ik5.g);
                    h7z.f(wceVar6, q2qVarP4, ik5.f);
                    h7z.b(wceVar6, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar6, ik5.k);
                    h7z.f(wceVar6, o7lVarF4, ik5.d);
                    boolean zH4 = wceVar6.h(function4);
                    Object objO8 = wceVar6.o0();
                    if (zH4 || objO8 == pk5Var2) {
                        objO8 = new g5m(function4, (byte) 29);
                        wceVar6.R0(objO8);
                    }
                    o7l o7lVarF5 = eo1.F(l7lVar, (Function1) objO8);
                    zfx.b.getClass();
                    float f3 = y29.G;
                    o7l o7lVarF0 = ut3.F0(o7lVarF5, f3);
                    y7p y7pVar = y8pVar.d;
                    boolean zH5 = wceVar6.h(p7pVar);
                    Object objO9 = wceVar6.o0();
                    if (zH5 || objO9 == pk5Var2) {
                        objO9 = new f5p(0, p7pVar, p7p.class, "onParkDownloadClick", "onParkDownloadClick()V", 0, (byte) 1);
                        wceVar6.R0(objO9);
                    }
                    dfh dfhVar = (dfh) objO9;
                    boolean zH6 = wceVar6.h(p7pVar) | wceVar6.h(y8pVar);
                    Object objO10 = wceVar6.o0();
                    if (zH6 || objO10 == pk5Var2) {
                        objO10 = new o0o(p7pVar, y8pVar, (byte) 10);
                        wceVar6.R0(objO10);
                    }
                    a3j.j(y7pVar, (Function0) objO10, (Function0) dfhVar, o7lVarF0, wceVar6, 0);
                    j62.i(phw.e(l7lVar, 1.0f), gz8.d.d(wceVar6), 0.0f, wceVar6, 6, 12);
                    jwo.t(l7lVar, f3, wceVar6, true);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 6:
                Function1 function5 = (Function1) obj6;
                Function1 function6 = (Function1) obj5;
                Function1 function7 = (Function1) obj4;
                w9v w9vVar = (w9v) obj;
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                w9vVar.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= ((wce) rk5Var7).h(w9vVar) ? 4 : 2;
                }
                wce wceVar7 = (wce) rk5Var7;
                if (!wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    wceVar7.w0();
                } else if (w9vVar instanceof u9v) {
                    wceVar7.F0(-758388559);
                    int i = iIntValue7 & 14;
                    boolean zH7 = wceVar7.h(function5) | (i == 4);
                    Object objO11 = wceVar7.o0();
                    if (zH7 || objO11 == pk5Var2) {
                        objO11 = new agm((byte) 19, (Object) w9vVar, function5);
                        wceVar7.R0(objO11);
                    }
                    c8j.p(w9vVar, (Function1) objO11, szr.K(-363261501, wceVar7, new kq(w9vVar, function6, function7, (byte) 1)), null, wceVar7, i | 384);
                    wceVar7.w(false);
                } else {
                    if (!(w9vVar instanceof v9v)) {
                        throw yjx.p(wceVar7, 114080761, false);
                    }
                    wceVar7.F0(114131552);
                    wceVar7.w(false);
                }
                return Unit.a;
            case 7:
                Function0 function8 = (Function0) obj6;
                String str = (String) obj5;
                Function1 function9 = (Function1) obj4;
                s6w s6wVar = (s6w) obj;
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                s6wVar.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= (iIntValue8 & 8) == 0 ? ((wce) rk5Var8).h(s6wVar) : ((wce) rk5Var8).j(s6wVar) ? 4 : 2;
                }
                int i2 = iIntValue8;
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(i2 & 1, (i2 & 19) != 18)) {
                    boolean zH8 = wceVar8.h(function9) | wceVar8.h(str);
                    Object objO12 = wceVar8.o0();
                    if (zH8 || objO12 == pk5Var2) {
                        objO12 = new o49((byte) 2, str, function9);
                        wceVar8.R0(objO12);
                    }
                    chj.k(0, wceVar8, null, str, function8, (Function0) objO12);
                    boolean z5 = (i2 & 14) == 4 || ((i2 & 8) != 0 && wceVar8.j(s6wVar));
                    Object objO13 = wceVar8.o0();
                    if (z5 || objO13 == pk5Var2) {
                        objO13 = new fc4(s6wVar, (byte) 9);
                        wceVar8.R0(objO13);
                    }
                    yg8.b(0, 1, wceVar8, (Function0) objO13, false);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 8:
                ypp yppVar = (ypp) obj6;
                Function0 function10 = (Function0) obj5;
                e1i e1iVar3 = (e1i) obj4;
                aso asoVar3 = (aso) obj;
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                asoVar3.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= ((wce) rk5Var9).h(asoVar3) ? 4 : 2;
                }
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    if (yppVar == null) {
                        z3 = false;
                    } else if (yppVar instanceof vpp) {
                        wceVar9.F0(-1324547033);
                        thj.a((vpp) yppVar, function10, ut3.E0(l7lVar, asoVar3), wceVar9, 0);
                        wceVar9.w(false);
                    } else {
                        z3 = false;
                        if (yppVar instanceof wpp) {
                            wceVar9.F0(-1324539435);
                            thj.b(ut3.E0(l7lVar, asoVar3), wceVar9, 0);
                            wceVar9.w(false);
                        } else if (yppVar instanceof xpp) {
                            wceVar9.F0(-1324534347);
                            thj.m(0, wceVar9, ((xpp) yppVar).b, e1iVar3, ut3.E0(l7lVar, asoVar3));
                            wceVar9.w(false);
                        } else if (yppVar instanceof spp) {
                            wceVar9.F0(-1324526408);
                            wceVar9.w(false);
                        }
                    }
                    throw yjx.p(wceVar9, -1324548776, z3);
                }
                wceVar9.w0();
                return Unit.a;
            case 9:
                vlf vlfVar2 = vlf.t;
                nip nipVar = (nip) obj6;
                w5x w5xVar = (w5x) obj5;
                ozq ozqVar = (ozq) obj4;
                rk5 rk5Var10 = (rk5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    zfx.b.getClass();
                    e78.d(wceVar10, phw.n(l7lVar, y29.E));
                    Object objO14 = wceVar10.o0();
                    String str2 = "";
                    if (objO14 == pk5Var2) {
                        Double d4 = ((kip) w5xVar.getValue()).a;
                        if (d4 == null || (strValueOf2 = String.valueOf(d4.doubleValue())) == null) {
                            strValueOf2 = "";
                        }
                        objO14 = b.d(strValueOf2, vlfVar2);
                        wceVar10.R0(objO14);
                    }
                    uhl uhlVar4 = (uhl) objO14;
                    Object objO15 = wceVar10.o0();
                    if (objO15 == pk5Var2) {
                        Double d5 = ((kip) w5xVar.getValue()).b;
                        if (d5 != null && (strValueOf = String.valueOf(d5.doubleValue())) != null) {
                            str2 = strValueOf;
                        }
                        objO15 = b.d(str2, vlfVar2);
                        wceVar10.R0(objO15);
                    }
                    uhl uhlVar5 = (uhl) objO15;
                    p2j.A(new apy("Mock stampbook share assets"), iip.ParkPassportMockStampBookAssets, null, wceVar10, 48);
                    jy9 jy9Var = jy9.r;
                    apy apyVar = new apy("Clear welcome to park views");
                    boolean zJ5 = wceVar10.j(nipVar);
                    Object objO16 = wceVar10.o0();
                    if (zJ5 || objO16 == pk5Var2) {
                        objO16 = new jsn(0, nipVar, nip.class, "clearWelcomeToParksViews", "clearWelcomeToParksViews()Lkotlinx/coroutines/Job;", 8, (byte) 6);
                        wceVar10.R0(objO16);
                    }
                    jy9Var.y(apyVar, null, (Function0) objO16, phw.e(l7lVar, 1.0f), null, false, false, null, null, 0, 0, wceVar10, 3120, 4080);
                    jy9.t.D(null, null, 0.0f, wceVar10, 0, 7);
                    Object objO17 = wceVar10.o0();
                    if (objO17 == pk5Var2) {
                        objO17 = b.d(null, vlfVar2);
                        wceVar10.R0(objO17);
                    }
                    uhl uhlVar6 = (uhl) objO17;
                    jip jipVar = jip.a;
                    tfg tfgVar = ((kip) w5xVar.getValue()).c;
                    boolean zJ6 = wceVar10.j(nipVar);
                    Object objO18 = wceVar10.o0();
                    if (zJ6 || objO18 == pk5Var2) {
                        objO18 = new d5p((Object) nipVar, (Object) uhlVar4, (Object) uhlVar5, (Object) uhlVar6, (byte) 9);
                        wceVar10.R0(objO18);
                    }
                    jipVar.f(tfgVar, (Function2) objO18, (Integer) uhlVar6.getValue(), wceVar10, 3072);
                    vlf.u.I(new apy("Set location for the welcome to park sheet"), null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar10, 24576, 0, 1006);
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    j42 j42Var = new j42(16.0f, true, new b31((byte) 25));
                    ja3 ja3Var = jy9.l;
                    idu iduVarA = hdu.a(j42Var, ja3Var, wceVar10, 6);
                    int iHashCode5 = Long.hashCode(wceVar10.T);
                    q2q q2qVarP5 = wceVar10.p();
                    o7l o7lVarF6 = e78.F(wceVar10, o7lVarE);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar10.J0();
                    if (wceVar10.S) {
                        wceVar10.o(vuhVar3);
                    } else {
                        wceVar10.U0();
                    }
                    wa1 wa1Var5 = ik5.g;
                    h7z.f(wceVar10, iduVarA, wa1Var5);
                    wa1 wa1Var6 = ik5.f;
                    h7z.f(wceVar10, q2qVarP5, wa1Var6);
                    Integer numValueOf2 = Integer.valueOf(iHashCode5);
                    wa1 wa1Var7 = ik5.j;
                    h7z.b(wceVar10, numValueOf2, wa1Var7);
                    qa0 qa0Var2 = ik5.k;
                    h7z.e(wceVar10, qa0Var2);
                    wa1 wa1Var8 = ik5.d;
                    h7z.f(wceVar10, o7lVarF6, wa1Var8);
                    apy apyVar2 = new apy("Latitude");
                    iip iipVar = iip.ParkPassportLatitude;
                    fih fihVar = new fih(0, 3, 0, 123);
                    kdu kduVar = kdu.a;
                    o7l o7lVarA = kduVar.a(1.0f, l7lVar, true);
                    Object objO19 = wceVar10.o0();
                    if (objO19 == pk5Var2) {
                        objO19 = new edc(uhlVar4, (byte) 29);
                        wceVar10.R0(objO19);
                    }
                    p2j.z(apyVar2, iipVar, fihVar, (Function1) objO19, o7lVarA, wceVar10, 3504);
                    apy apyVar3 = new apy("Longitude");
                    iip iipVar2 = iip.ParkPassportLongitude;
                    fih fihVar2 = new fih(0, 3, 0, 123);
                    o7l o7lVarA2 = kduVar.a(1.0f, l7lVar, true);
                    Object objO20 = wceVar10.o0();
                    if (objO20 == pk5Var2) {
                        uhlVar = uhlVar5;
                        objO20 = new hip(uhlVar, (byte) 0);
                        wceVar10.R0(objO20);
                    } else {
                        uhlVar = uhlVar5;
                    }
                    p2j.z(apyVar3, iipVar2, fihVar2, (Function1) objO20, o7lVarA2, wceVar10, 3504);
                    wceVar10.w(true);
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    uhl uhlVar7 = uhlVar;
                    idu iduVarA2 = hdu.a(new j42(16.0f, true, new b31((byte) 25)), ja3Var, wceVar10, 6);
                    int iHashCode6 = Long.hashCode(wceVar10.T);
                    q2q q2qVarP6 = wceVar10.p();
                    o7l o7lVarF7 = e78.F(wceVar10, o7lVarE2);
                    wceVar10.J0();
                    if (wceVar10.S) {
                        wceVar10.o(vuhVar3);
                    } else {
                        wceVar10.U0();
                    }
                    h7z.f(wceVar10, iduVarA2, wa1Var5);
                    h7z.f(wceVar10, q2qVarP6, wa1Var6);
                    u.A(iHashCode6, wceVar10, wa1Var7, wceVar10, qa0Var2);
                    h7z.f(wceVar10, o7lVarF7, wa1Var8);
                    apy apyVar4 = new apy("Set");
                    o7l o7lVarA3 = kduVar.a(1.0f, l7lVar, true);
                    boolean zJ7 = wceVar10.j(nipVar);
                    Object objO21 = wceVar10.o0();
                    if (zJ7) {
                        pk5Var = pk5Var2;
                    } else {
                        pk5Var = pk5Var2;
                        if (objO21 != pk5Var) {
                            uhlVar2 = uhlVar7;
                            uhlVar3 = uhlVar4;
                        }
                        jy9Var.y(apyVar4, null, (Function0) objO21, o7lVarA3, null, false, false, null, null, 0, 0, wceVar10, 48, 4080);
                        apy apyVar5 = new apy("Clear");
                        o7l o7lVarA4 = kduVar.a(1.0f, l7lVar, true);
                        zJ = wceVar10.j(ozqVar) | wceVar10.j(nipVar);
                        objO0 = wceVar10.o0();
                        if (zJ || objO0 == pk5Var) {
                            objO0 = new n9e(ozqVar, nipVar, uhlVar3, uhlVar2, uhlVar6, (byte) 6);
                            wceVar10.R0(objO0);
                        }
                        jy9Var.y(apyVar5, null, (Function0) objO0, o7lVarA4, null, false, false, null, null, 0, 0, wceVar10, 48, 4080);
                        wceVar10.w(true);
                        List list2 = igk.a;
                        d = ((kip) w5xVar.getValue()).a;
                        if (d != null) {
                            dDoubleValue = d.doubleValue();
                        } else {
                            dDoubleValue = 37.79098344477067d;
                        }
                        double d6 = dDoubleValue;
                        d2 = ((kip) w5xVar.getValue()).b;
                        if (d2 != null) {
                            dDoubleValue2 = d2.doubleValue();
                        } else {
                            dDoubleValue2 = -122.40605602885663d;
                        }
                        ftj.a.b(new vie(d6, dDoubleValue2, (n3l) null), hzg.i(ut3.J0(phw.g(phw.e(l7lVar, 1.0f), 400.0f), 0.0f, 0.0f, 0.0f, y29.I, 7), pwt.b(y29.m)), wceVar10, 0);
                    }
                    uhlVar2 = uhlVar7;
                    uhlVar3 = uhlVar4;
                    objO21 = new ijd(nipVar, uhlVar3, uhlVar2, (byte) 20);
                    wceVar10.R0(objO21);
                    jy9Var.y(apyVar4, null, (Function0) objO21, o7lVarA3, null, false, false, null, null, 0, 0, wceVar10, 48, 4080);
                    apy apyVar6 = new apy("Clear");
                    o7l o7lVarA5 = kduVar.a(1.0f, l7lVar, true);
                    zJ = wceVar10.j(ozqVar) | wceVar10.j(nipVar);
                    objO0 = wceVar10.o0();
                    if (zJ) {
                        objO0 = new n9e(ozqVar, nipVar, uhlVar3, uhlVar2, uhlVar6, (byte) 6);
                        wceVar10.R0(objO0);
                    } else {
                        objO0 = new n9e(ozqVar, nipVar, uhlVar3, uhlVar2, uhlVar6, (byte) 6);
                        wceVar10.R0(objO0);
                    }
                    jy9Var.y(apyVar6, null, (Function0) objO0, o7lVarA5, null, false, false, null, null, 0, 0, wceVar10, 48, 4080);
                    wceVar10.w(true);
                    List list3 = igk.a;
                    d = ((kip) w5xVar.getValue()).a;
                    if (d != null) {
                        dDoubleValue = d.doubleValue();
                    } else {
                        dDoubleValue = 37.79098344477067d;
                    }
                    double d7 = dDoubleValue;
                    d2 = ((kip) w5xVar.getValue()).b;
                    if (d2 != null) {
                        dDoubleValue2 = d2.doubleValue();
                    } else {
                        dDoubleValue2 = -122.40605602885663d;
                    }
                    ftj.a.b(new vie(d7, dDoubleValue2, (n3l) null), hzg.i(ut3.J0(phw.g(phw.e(l7lVar, 1.0f), 400.0f), 0.0f, 0.0f, 0.0f, y29.I, 7), pwt.b(y29.m)), wceVar10, 0);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case 10:
                v1o v1oVar = (v1o) obj6;
                Function0 function11 = (Function0) obj5;
                c39 c39Var = (c39) obj4;
                rk5 rk5Var11 = (rk5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    i1r i1rVar = v1oVar.b;
                    if (i1rVar == null) {
                        wceVar11.F0(-1414505747);
                        wceVar11.w(false);
                    } else {
                        wceVar11.F0(-1414505746);
                        e3o e3oVar = e3o.u;
                        boolean zD = szr.D(wceVar11);
                        int i3 = p1r.a[i1rVar.ordinal()];
                        if (i3 != 1) {
                            if (i3 != 2) {
                                k530.a();
                                return null;
                            }
                            if (zD) {
                                mx8 mx8Var = zfx.a;
                                ufxVar = h19.d;
                            } else {
                                mx8 mx8Var2 = zfx.a;
                                ufxVar = k19.d;
                            }
                        } else if (zD) {
                            mx8 mx8Var3 = zfx.a;
                            ufxVar = m19.d;
                        } else {
                            mx8 mx8Var4 = zfx.a;
                            ufxVar = p19.d;
                        }
                        e3oVar.e(iwy.a, function11, null, c39Var, v1oVar.c, null, null, null, false, ufxVar, szr.K(1120338137, wceVar11, new ggm(i1rVar, v1oVar, function11, (byte) 11)), wceVar11, 6, 484);
                        wceVar11.w(false);
                        unit = Unit.a;
                    }
                    if (unit == null) {
                        wceVar11.F0(1755510519);
                        b39.a(sao.z((Context) wceVar11.n(AndroidCompositionLocals_androidKt.b)), !szr.D(wceVar11), null, szr.K(-25836304, wceVar11, new n8q(v1oVar, function11, c39Var, b2)), wceVar11, 3072, 4);
                        wceVar11.w(false);
                    } else {
                        wceVar11.F0(1755486463);
                        wceVar11.w(false);
                    }
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            case 11:
                i1r i1rVar2 = (i1r) obj6;
                v1o v1oVar2 = (v1o) obj5;
                Function0 function12 = (Function0) obj4;
                rk5 rk5Var12 = (rk5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                boolean z6 = (iIntValue12 & 17) != 16;
                int i4 = iIntValue12 & 1;
                wce wceVar12 = (wce) rk5Var12;
                if (wceVar12.t0(i4, z6)) {
                    ghj.m(i1rVar2, v1oVar2.a, v1oVar2.c, function12, wceVar12, 0);
                } else {
                    wceVar12.w0();
                }
                return Unit.a;
            case 12:
                return a(obj, obj2, obj3);
            case 13:
                return b(obj, obj2, obj3);
            case 14:
                return c(obj, obj2, obj3);
            case 15:
                return e(obj, obj2, obj3);
            case 16:
                return f(obj, obj2, obj3);
            case 17:
                return g(obj, obj2, obj3);
            case 18:
                return h(obj, obj2, obj3);
            case 19:
                return i(obj, obj2, obj3);
            case 20:
                return j(obj, obj2, obj3);
            case 21:
                return k(obj, obj2, obj3);
            case 22:
                return l(obj, obj2, obj3);
            case 23:
                return m(obj, obj2, obj3);
            case 24:
                return o(obj, obj2, obj3);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return p(obj, obj2, obj3);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return q(obj, obj2, obj3);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return r(obj, obj2, obj3);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return s(obj, obj2, obj3);
            default:
                apy apyVar7 = (apy) obj6;
                cpy cpyVar = (cpy) obj5;
                Function0 function13 = (Function0) obj4;
                rk5 rk5Var13 = (rk5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((agd) obj).getClass();
                wce wceVar13 = (wce) rk5Var13;
                if (wceVar13.t0(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    vlf vlfVar3 = vlf.u;
                    uiy uiyVar = uiy.Size200;
                    mx8 mx8Var5 = zfx.a;
                    o29 o29Var = o29.d;
                    vlfVar3.I(apyVar7, null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar13, 24576, 0, 998);
                    if (cpyVar == null) {
                        wceVar13.F0(-518008470);
                        wceVar13.w(false);
                    } else {
                        vlfVar3.I(jg3.d(wceVar13, -518008469, " • "), null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar13, 24576, 0, 998);
                        egc.p.w(cpyVar, null, null, function13, 0, 0, wceVar13, 48);
                        wceVar13.w(false);
                    }
                } else {
                    wceVar13.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ ggm(npm npmVar, dpm dpmVar, t6m t6mVar) {
        this.b = (byte) 1;
        this.d = npmVar;
        this.c = dpmVar;
        this.e = t6mVar;
    }

    public /* synthetic */ ggm(ccv ccvVar, lf7 lf7Var, zyu zyuVar) {
        this.b = (byte) 22;
        this.d = ccvVar;
        this.e = lf7Var;
        this.c = zyuVar;
    }

    public /* synthetic */ ggm(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
    }
}

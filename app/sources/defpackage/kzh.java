package defpackage;

import android.view.View;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.R;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kzh implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ kzh(mnq mnqVar, Function0 function0, o7l o7lVar, Function0 function1) {
        this.b = (byte) 14;
        this.d = mnqVar;
        this.f = function0;
        this.e = o7lVar;
        this.c = function1;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0280 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:56:0x0282  */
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
        pk5 pk5Var;
        s6w s6wVar;
        boolean z;
        Object objO0;
        ArrayList arrayList = (ArrayList) this.d;
        final Function1 function1 = (Function1) this.e;
        tfg tfgVar = (tfg) this.f;
        Function1 function2 = (Function1) this.c;
        s6w s6wVar2 = (s6w) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        s6wVar2.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? ((wce) rk5Var).h(s6wVar2) : ((wce) rk5Var).j(s6wVar2) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarD, py8.d.d(wceVar), bb20.k);
            ia3 ia3Var = jy9.p;
            g42 g42Var = al6.d;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 48);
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
            int i = iIntValue;
            wa1 wa1Var4 = ik5.d;
            o7l o7lVarV = szr.V(sh5.c(wceVar, o7lVarF, wa1Var4, 1.0f, true), szr.L(wceVar), 14);
            zfx.b.getClass();
            float f = y29.G;
            Function1 function3 = function2;
            o7l o7lVarH0 = ut3.H0(o7lVarV, f, 0.0f, 2);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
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
            h1r h1rVar = i1r.Companion;
            afe afeVar = afe.b;
            i1r i1rVarZ = chj.Z(afe.c);
            h1rVar.getClass();
            h1r.a(i1rVarZ).e(k1r.Medium, wceVar, 6);
            float f2 = y29.C;
            e78.d(wceVar, phw.g(l7lVar, f2));
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.trail_details_cell_service_drawer_headline);
            riy riyVar = riy.Size400;
            l29 l29Var = l29.d;
            vlfVar.y(bpyVar, null, new uhy(3), l29Var, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 994);
            vlfVar.C(jwo.g(l7lVar, f2, wceVar, R.string.list_highlights_cell_service_drawer_body), tiy.Size200, null, null, new uhy(3), l29Var, 0, 0, null, wceVar, 48, 0, 972);
            e78.d(wceVar, phw.g(l7lVar, f));
            wceVar.F0(122734108);
            Iterator it = tfgVar.b.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                pk5Var = qk5.a;
                if (!zHasNext) {
                    break;
                }
                final b220 b220Var = (b220) it.next();
                boolean zH = wceVar.h(function1) | wceVar.j(b220Var);
                Object objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var) {
                    final byte b = 0;
                    objO1 = new Function0() { // from class: fnj
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (b) {
                                case 0:
                                    function1.invoke(b220Var);
                                    break;
                                default:
                                    function1.invoke(b220Var);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(objO1);
                }
                Function0 function0 = (Function0) objO1;
                final Function1 function4 = function3;
                boolean zH2 = wceVar.h(function4) | wceVar.j(b220Var);
                Object objO2 = wceVar.o0();
                if (zH2 || objO2 == pk5Var) {
                    final byte b2 = 1;
                    objO2 = new Function0() { // from class: fnj
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (b2) {
                                case 0:
                                    function4.invoke(b220Var);
                                    break;
                                default:
                                    function4.invoke(b220Var);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(objO2);
                }
                q2j.h(b220Var, function0, (Function0) objO2, phw.e(l7lVar, 1.0f), wceVar, 3072);
                zfx.b.getClass();
                e78.d(wceVar, phw.g(l7lVar, y29.D));
                function3 = function4;
            }
            wceVar.w(false);
            wceVar.w(true);
            jy9 jy9Var = jy9.r;
            bpy bpyVar2 = new bpy(R.string.trail_details_button_text_download);
            bpy bpyVar3 = new bpy(R.string.trail_details_button_text_download);
            boolean z2 = !arrayList.isEmpty();
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarO = o41.O(ut3.G0(o7lVarE, y29.G, y29.D));
            boolean zJ = wceVar.j(arrayList) | wceVar.h(function1);
            Object objO3 = wceVar.o0();
            if (zJ || objO3 == pk5Var) {
                objO3 = new gnj(arrayList, function1);
                wceVar.R0(objO3);
            }
            jy9Var.E(bpyVar2, bpyVar3, (Function0) objO3, o7lVarO, null, z2, false, null, null, 0, 0, wceVar, 0, 4048);
            jwo.t(l7lVar, y29.E, wceVar, true);
            if ((i & 14) != 4) {
                if ((i & 8) != 0) {
                    s6wVar = s6wVar2;
                    if (wceVar.j(s6wVar)) {
                    }
                    objO0 = wceVar.o0();
                    if (z || objO0 == pk5Var) {
                        objO0 = new fc4(s6wVar, (byte) 6);
                        wceVar.R0(objO0);
                    }
                    yg8.b(0, 1, wceVar, (Function0) objO0, false);
                } else {
                    s6wVar = s6wVar2;
                }
                z = false;
                objO0 = wceVar.o0();
                if (z) {
                    objO0 = new fc4(s6wVar, (byte) 6);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new fc4(s6wVar, (byte) 6);
                    wceVar.R0(objO0);
                }
                yg8.b(0, 1, wceVar, (Function0) objO0, false);
            } else {
                s6wVar = s6wVar2;
            }
            z = true;
            objO0 = wceVar.o0();
            if (z) {
                objO0 = new fc4(s6wVar, (byte) 6);
                wceVar.R0(objO0);
            } else {
                objO0 = new fc4(s6wVar, (byte) 6);
                wceVar.R0(objO0);
            }
            yg8.b(0, 1, wceVar, (Function0) objO0, false);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object b(Object obj, Object obj2, Object obj3) {
        s1w s1wVar = (s1w) this.d;
        ejd ejdVar = (ejd) this.e;
        uhl uhlVar = (uhl) this.c;
        hqw hqwVar = (hqw) this.f;
        h3e h3eVar = (h3e) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        h3eVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).f(h3eVar.ordinal()) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            int i = fxk.a[h3eVar.ordinal()];
            if (i == 1) {
                wceVar.F0(1141096430);
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new dmf(uhlVar, (byte) 19);
                    wceVar.R0(objO0);
                }
                Function0 function0 = (Function0) objO0;
                boolean zH = wceVar.h(ejdVar);
                Object objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var) {
                    objO1 = new tck(ejdVar, (byte) 3);
                    wceVar.R0(objO1);
                }
                ghj.a(s1wVar, function0, (Function0) objO1, ln1.s0(wceVar, hqwVar.g()), wceVar, 384);
                wceVar.w(false);
            } else {
                if (i != 2) {
                    throw yjx.p(wceVar, 1141094212, false);
                }
                wceVar.F0(1141107962);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        return Unit.a;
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
    private final Object c(Object obj, Object obj2, Object obj3) {
        boolean z;
        wce wceVar;
        ja3 ja3Var;
        h42 h42Var;
        qa0 qa0Var;
        Object obj4;
        final byte b;
        final byte b2;
        wce wceVar2;
        wa1 wa1Var;
        vlf vlfVar;
        boolean z2;
        o7l o7lVar = (o7l) this.e;
        ktn ktnVar = (ktn) this.d;
        knn knnVar = ktnVar.a;
        final g5m g5mVar = (g5m) this.f;
        Function1 function1 = (Function1) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        vlf vlfVar2 = vlf.u;
        ja3 ja3Var2 = jy9.l;
        h42 h42Var2 = al6.b;
        ((exh) obj).getClass();
        wce wceVar3 = (wce) rk5Var;
        if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            ia3 ia3Var = jy9.o;
            zfx.b.getClass();
            float f = y29.G;
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), ia3Var, wceVar3, 48);
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            o7l o7lVarF = e78.F(wceVar3, o7lVar);
            jk5.j0.getClass();
            Function0 function0 = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(function0);
            } else {
                wceVar3.U0();
            }
            wa1 wa1Var2 = ik5.g;
            h7z.f(wceVar3, x05VarA, wa1Var2);
            wa1 wa1Var3 = ik5.f;
            h7z.f(wceVar3, q2qVarP, wa1Var3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var4 = ik5.j;
            h7z.b(wceVar3, numValueOf, wa1Var4);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar3, qa0Var2);
            wa1 wa1Var5 = ik5.d;
            h7z.f(wceVar3, o7lVarF, wa1Var5);
            gjk gjkVar = gjk.g;
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar, f, 0.0f, 2);
            apy apyVarF = dpy.f(knnVar.a);
            bpy bpyVar = new bpy(R.string.expandable_text_more_2);
            boolean z3 = ktnVar.b;
            tiy tiyVar = tiy.Size200;
            viy viyVar = viy.Size200;
            boolean zH = wceVar3.h(g5mVar);
            Object objO0 = wceVar3.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                final byte b3 = 0;
                objO0 = new Function0() { // from class: lnn
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b4 = b3;
                        g5m g5mVar2 = g5mVar;
                        switch (b4) {
                            case 0:
                                g5mVar2.invoke(Boolean.TRUE);
                                break;
                            case 1:
                                g5mVar2.invoke(Boolean.FALSE);
                                break;
                            default:
                                g5mVar2.invoke(Boolean.FALSE);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar3.R0(objO0);
            }
            gjkVar.T0(apyVarF, bpyVar, z3, (Function0) objO0, tiyVar, viyVar, o7lVarH0, null, null, null, 4, null, wceVar3, 221184, 2944);
            if (ktnVar.b) {
                wceVar3.F0(-1324138306);
                wceVar3.F0(-1151092998);
                String str = knnVar.c;
                String str2 = knnVar.b;
                if (str == null || str2 == null) {
                    ja3Var = ja3Var2;
                    h42Var = h42Var2;
                    qa0Var = qa0Var2;
                    obj4 = pk5Var;
                    b = 2;
                    b2 = 1;
                    wceVar2 = wceVar3;
                    wa1Var = wa1Var2;
                    vlfVar = vlfVar2;
                } else {
                    o7l o7lVarH1 = ut3.H0(l7lVar, f, 0.0f, 2);
                    idu iduVarA = hdu.a(h42Var2, ja3Var2, wceVar3, 0);
                    int iHashCode2 = Long.hashCode(wceVar3.T);
                    q2q q2qVarP2 = wceVar3.p();
                    o7l o7lVarF2 = e78.F(wceVar3, o7lVarH1);
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(function0);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, iduVarA, wa1Var2);
                    h7z.f(wceVar3, q2qVarP2, wa1Var3);
                    u.A(iHashCode2, wceVar3, wa1Var4, wceVar3, qa0Var2);
                    bpy bpyVarF = cy3.f(wceVar3, o7lVarF2, wa1Var5, R.string.poi_page_description_attribution);
                    riy riyVar = riy.Size200;
                    o29 o29Var = o29.d;
                    ja3Var = ja3Var2;
                    obj4 = pk5Var;
                    wa1Var = wa1Var2;
                    qa0Var = qa0Var2;
                    h42Var = h42Var2;
                    b = 2;
                    vlf vlfVar3 = vlfVar2;
                    vlfVar3.y(bpyVarF, null, null, o29Var, riyVar, null, null, 0, 0, null, wceVar3, 24576, 0, 998);
                    wce wceVar4 = wceVar3;
                    egc egcVar = egc.p;
                    apy apyVar = new apy(str);
                    siy siyVar = siy.Size200;
                    o7l o7lVarH2 = ut3.H0(l7lVar, 4.0f, 0.0f, 2);
                    boolean zH2 = wceVar4.h(function1) | wceVar4.h(str2);
                    Object objO1 = wceVar4.o0();
                    if (zH2 || objO1 == obj4) {
                        z2 = true;
                        objO1 = new o49((byte) 1, str2, function1);
                        wceVar4.R0(objO1);
                    } else {
                        z2 = true;
                    }
                    egcVar.k(apyVar, siyVar, o7lVarH2, null, o29Var, null, null, null, false, (Function0) objO1, 0, 0, wceVar4, 432, 0, 3560);
                    wceVar4.w(z2);
                    Unit unit = Unit.a;
                    vlfVar = vlfVar3;
                    wceVar2 = wceVar4;
                    b2 = z2;
                }
                wceVar2.w(false);
                boolean zH3 = wceVar2.h(g5mVar);
                Object objO2 = wceVar2.o0();
                if (zH3 || objO2 == obj4) {
                    objO2 = new Function0() { // from class: lnn
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b4 = b2;
                            g5m g5mVar2 = g5mVar;
                            switch (b4) {
                                case 0:
                                    g5mVar2.invoke(Boolean.TRUE);
                                    break;
                                case 1:
                                    g5mVar2.invoke(Boolean.FALSE);
                                    break;
                                default:
                                    g5mVar2.invoke(Boolean.FALSE);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar2.R0(objO2);
                }
                o7l o7lVarC = b.c(l7lVar, false, null, null, (Function0) objO2, 15);
                idu iduVarA2 = hdu.a(h42Var, ja3Var, wceVar2, 0);
                int iHashCode3 = Long.hashCode(wceVar2.T);
                q2q q2qVarP3 = wceVar2.p();
                o7l o7lVarF3 = e78.F(wceVar2, o7lVarC);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(function0);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA2, wa1Var);
                h7z.f(wceVar2, q2qVarP3, wa1Var3);
                u.A(iHashCode3, wceVar2, wa1Var4, wceVar2, qa0Var);
                bpy bpyVarF2 = cy3.f(wceVar2, o7lVarF3, wa1Var5, R.string.expandable_text_less);
                o7l o7lVarH3 = ut3.H0(l7lVar, f, 0.0f, b);
                boolean zH4 = wceVar2.h(g5mVar);
                Object objO3 = wceVar2.o0();
                if (zH4 || objO3 == obj4) {
                    objO3 = new Function0() { // from class: lnn
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b4 = b;
                            g5m g5mVar2 = g5mVar;
                            switch (b4) {
                                case 0:
                                    g5mVar2.invoke(Boolean.TRUE);
                                    break;
                                case 1:
                                    g5mVar2.invoke(Boolean.FALSE);
                                    break;
                                default:
                                    g5mVar2.invoke(Boolean.FALSE);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar2.R0(objO3);
                }
                wce wceVar5 = wceVar2;
                boolean z4 = b2;
                vlfVar.t(bpyVarF2, viyVar, b.c(o7lVarH3, false, null, null, (Function0) objO3, 15), false, null, null, null, l29.d, null, null, 0, 1, ujy.c, 0, wceVar5, 48, 3456, 20216);
                wce wceVar6 = wceVar5;
                wceVar6.w(z4);
                wceVar6.w(false);
                z = z4;
                wceVar = wceVar6;
            } else {
                wce wceVar7 = wceVar3;
                z = true;
                wceVar7.F0(-1322371027);
                wceVar7.w(false);
                wceVar = wceVar7;
            }
            wceVar.w(z);
        } else {
            wceVar3.w0();
        }
        return Unit.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        o7l o7lVar = (o7l) this.e;
        rtn rtnVar = (rtn) this.d;
        Function1 function1 = (Function1) this.f;
        Function1 function2 = (Function1) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((exh) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 48);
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
            boolean zIsEmpty = rtnVar.a.isEmpty();
            l7l l7lVar = l7l.b;
            if (zIsEmpty) {
                wceVar.F0(-1868407222);
                wceVar.w(false);
            } else {
                wceVar.F0(-1868956914);
                vlf vlfVar = vlf.u;
                bpy bpyVar = new bpy(R.string.observation_reference_label);
                riy riyVar = riy.Size300;
                float f = y29.G;
                vlfVar.y(bpyVar, ut3.H0(l7lVar, f, 0.0f, 2), null, null, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
                zfx.b.getClass();
                e78.d(wceVar, phw.g(l7lVar, f));
                gfj.f(rtnVar.a, function1, function2, wceVar, 0);
                wceVar.w(false);
            }
            if (rtnVar.b) {
                wceVar.F0(-1868351980);
                zfx.b.getClass();
                e78.d(wceVar, phw.g(l7lVar, y29.H));
                s9j.c(wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(-1868238582);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        wce wceVar;
        wpn wpnVar = (wpn) this.d;
        y3e y3eVar = (y3e) this.e;
        w5x w5xVar = (w5x) this.f;
        w5x w5xVar2 = (w5x) this.c;
        aso asoVar = (aso) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        asoVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(asoVar) ? 4 : 2;
        }
        wce wceVar2 = (wce) rk5Var;
        if (wceVar2.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            zfx.b.getClass();
            o7l o7lVarE0 = ut3.E0(ut3.H0(l7l.b, y29.G, 0.0f, 2), asoVar);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE0);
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
            m1i m1iVarA = p1i.a(wpnVar.w, wceVar2);
            aqn aqnVar = (aqn) w5xVar.getValue();
            if (aqnVar == null) {
                wceVar = wceVar2;
            } else {
                if ((aqnVar instanceof xpn) || (aqnVar instanceof ypn)) {
                    wceVar2.F0(1275665965);
                    uhj.i(m1iVarA, aqnVar.a(), ((Boolean) w5xVar2.getValue()).booleanValue(), y3eVar, wceVar2, 8);
                    wceVar = wceVar2;
                    wceVar.w(false);
                } else {
                    wceVar = wceVar2;
                    if (aqnVar instanceof zpn) {
                        wceVar.F0(1276045002);
                        o7 o7Var = ((zpn) aqnVar).a;
                        boolean zJ = wceVar.j(wpnVar);
                        Object objO0 = wceVar.o0();
                        pk5 pk5Var = qk5.a;
                        if (zJ || objO0 == pk5Var) {
                            hrm hrmVar = new hrm(0, wpnVar, wpn.class, "onWelcomePrimaryButtonClick", "onWelcomePrimaryButtonClick()V", 0, (byte) 19);
                            wceVar.R0(hrmVar);
                            objO0 = hrmVar;
                        }
                        Function0 function0 = (Function0) ((dfh) objO0);
                        boolean zJ2 = wceVar.j(wpnVar);
                        Object objO1 = wceVar.o0();
                        if (zJ2 || objO1 == pk5Var) {
                            objO1 = new hrm(0, wpnVar, wpn.class, "onWelcomeSecondaryButtonClick", "onWelcomeSecondaryButtonClick()V", 0, (byte) 20);
                            wceVar.R0(objO1);
                        }
                        aij.b(o7Var, function0, (Function0) ((dfh) objO1), wceVar, 8);
                        wceVar.w(false);
                    }
                }
                wceVar.w(true);
            }
            wceVar.F0(1276377384);
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar2.w0();
        }
        return Unit.a;
    }

    private final Object g(Object obj, Object obj2, Object obj3) {
        j1g j1gVar = (j1g) this.d;
        Function0 function0 = (Function0) this.e;
        e1i e1iVar = (e1i) this.f;
        Function1 function1 = (Function1) this.c;
        aso asoVar = (aso) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        asoVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(asoVar) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            if (j1gVar != null) {
                boolean z = j1gVar instanceof g1g;
                l7l l7lVar = l7l.b;
                if (z) {
                    wceVar.F0(600203367);
                    baj.f((g1g) j1gVar, function0, ut3.E0(l7lVar, asoVar), wceVar, 0);
                    wceVar.w(false);
                } else if (j1gVar instanceof h1g) {
                    wceVar.F0(600211029);
                    baj.h(ut3.E0(l7lVar, asoVar), wceVar, 0);
                    wceVar.w(false);
                } else if (j1gVar instanceof i1g) {
                    wceVar.F0(1426834320);
                    baj.t(e1iVar, ((i1g) j1gVar).b, function1, ut3.E0(l7lVar, asoVar), wceVar, 0);
                    wceVar.w(false);
                } else if (j1gVar instanceof d1g) {
                    wceVar.F0(600226136);
                    wceVar.w(false);
                }
            }
            throw yjx.p(wceVar, 600201629, false);
        }
        wceVar.w0();
        return Unit.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        Function0 function0 = (Function0) this.d;
        Object obj4 = (LocalDate) this.e;
        ozq ozqVar = (ozq) this.f;
        w5x w5xVar = (w5x) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((y05) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            vlf vlfVar = vlf.u;
            apy apyVar = new apy("Swaps a canned permit in for trails geo-service says need a permit. Trails without one still show none. Trip dates are generated relative to today, so the mock calendar never expires.");
            uiy uiyVar = uiy.Size100;
            vlfVar.I(apyVar, null, null, null, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            jy9.r.E(new apy("Open permit information sheet"), null, function0, phw.e(l7l.b, 1.0f), null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            if (obj4 == null) {
                obj4 = "none";
            }
            vlfVar.I(new apy(rr4.j(obj4, "Selected trip date: ")), null, null, null, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
            wce wceVar2 = wceVar;
            for (m1q m1qVar : m1q.getEntries()) {
                boolean zF = Intrinsics.f(m1qVar.name(), (String) w5xVar.getValue());
                fb20 fb20Var = fb20.n;
                boolean zI = wceVar2.i(zF) | wceVar2.j(ozqVar) | wceVar2.f(m1qVar.ordinal());
                Object objO0 = wceVar2.o0();
                if (zI || objO0 == qk5.a) {
                    objO0 = new rb2(zF, (Object) ozqVar, (Object) m1qVar, (byte) 8);
                    wceVar2.R0(objO0);
                }
                wce wceVar3 = wceVar2;
                fb20Var.u(zF, (Function0) objO0, null, false, null, null, false, szr.K(-1020250475, wceVar2, new w5l(m1qVar, (byte) 29)), wceVar3, 12582912, 124);
                wceVar2 = wceVar3;
            }
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object i(Object obj, Object obj2, Object obj3) {
        xvq xvqVar = (xvq) this.d;
        Function2 function2 = (Function2) this.e;
        Function0 function0 = (Function0) this.f;
        Function0 function1 = (Function0) this.c;
        vvq vvqVar = (vvq) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        vvqVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(vvqVar) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            boolean zH = wceVar.h(function0);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new zyp(function0, (byte) 5);
                wceVar.R0(objO0);
            }
            Function0 function3 = (Function0) objO0;
            boolean zH2 = wceVar.h(function1);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new zyp(function1, (byte) 6);
                wceVar.R0(objO1);
            }
            r9j.p(vvqVar, xvqVar, null, function2, function3, (Function0) objO1, wceVar, iIntValue & 14);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object j(Object obj, Object obj2, Object obj3) {
        nyr nyrVar = (nyr) this.d;
        exh exhVar = (exh) this.e;
        git gitVar = (git) this.f;
        git gitVar2 = (git) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((od1) obj).getClass();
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
            a0t a0tVar = a0t.o;
            Integer num = nyrVar.b;
            List list = nyrVar.d;
            a0tVar.D(num != null ? num.intValue() : 0, exh.a(exhVar, l7lVar, null, 7), gitVar, wceVar, 0);
            List list2 = list;
            if (list2.isEmpty()) {
                wceVar.F0(-1261586596);
                wceVar.w(false);
            } else {
                wceVar.F0(-1262014241);
                zfx.b.getClass();
                e78.d(wceVar, phw.n(l7lVar, y29.E));
                chj.b(new bpy(nyrVar.g), isg.c0(list2), isg.d0(nyrVar.e), gitVar2, wceVar, 0);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        Function0 function0 = (Function0) this.d;
        uws uwsVar = (uws) this.e;
        Function0 function1 = (Function0) this.f;
        Function0 function2 = (Function0) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((s6w) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarE, y29.G, 0.0f, 2);
            boolean zH = wceVar.h(function0) | wceVar.h(uwsVar) | wceVar.h(function1) | wceVar.h(function2);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                wbl wblVar = new wbl(function0, uwsVar, function1, function2, (byte) 14);
                wceVar.R0(wblVar);
                objO0 = wblVar;
            }
            p45.d(o7lVarH0, null, null, null, null, null, false, null, (Function1) objO0, wceVar, 0, 510);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        String str = (String) this.d;
        Function0 function0 = (Function0) this.e;
        Function0 function1 = (Function0) this.f;
        uhl uhlVar = (uhl) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((y05) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            bpy bpyVar = new bpy(R.string.list_action_edit);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            dx8 dx8Var = dx8.t;
            String strC0 = uq50.c0(R.string.accessibility_custom_route_segment_edit, new Object[]{str}, wceVar);
            boolean zH = wceVar.h(function0);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new kw1(function0, uhlVar, (byte) 15);
                wceVar.R0(objO0);
            }
            mbj.C(bpyVar, dx8Var, strC0, (Function0) objO0, wceVar, 0);
            bpy bpyVar2 = new bpy(R.string.delete);
            ax8 ax8Var = ax8.D;
            String strC1 = uq50.c0(R.string.accessibility_custom_route_segment_delete, new Object[]{str}, wceVar);
            boolean zH2 = wceVar.h(function1);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new kw1(function1, uhlVar, (byte) 16);
                wceVar.R0(objO1);
            }
            mbj.C(bpyVar2, ax8Var, strC1, (Function0) objO1, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v2 */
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
        o7l o7lVarD;
        ufx ufxVar;
        Function0 function0;
        lf7 lf7Var;
        byte b = this.b;
        byte b2 = 10;
        byte b3 = 8;
        l7l l7lVar = l7l.b;
        byte b4 = 4;
        byte b5 = 2;
        pk5 pk5Var = qk5.a;
        byte b6 = 16;
        Object obj4 = this.c;
        Object obj5 = this.f;
        Object obj6 = this.e;
        Object obj7 = this.d;
        ?? r6 = 0;
        switch (b) {
            case 0:
                zzh zzhVar = (zzh) obj7;
                o7l o7lVar = (o7l) obj6;
                lzh lzhVar = (lzh) obj5;
                uhl uhlVar = (uhl) obj4;
                eju ejuVar = (eju) obj;
                ((Integer) obj3).getClass();
                wce wceVar = (wce) ((rk5) obj2);
                Object objO0 = wceVar.o0();
                Object obj8 = objO0;
                if (objO0 == pk5Var) {
                    izh izhVar = new izh(ejuVar, new dmf(uhlVar, (byte) 10));
                    wceVar.R0(izhVar);
                    obj8 = izhVar;
                }
                izh izhVar2 = (izh) obj8;
                Object objO1 = wceVar.o0();
                Object obj9 = objO1;
                if (objO1 == pk5Var) {
                    ehx ehxVar = new ehx(new z930(izhVar2));
                    wceVar.R0(ehxVar);
                    obj9 = ehxVar;
                }
                ehx ehxVar2 = (ehx) obj9;
                if (zzhVar != null) {
                    wceVar.F0(1743490539);
                    wceVar.F0(887527095);
                    Object obj10 = z0r.a;
                    if (obj10 != null) {
                        wceVar.F0(1345554384);
                    } else {
                        wceVar.F0(1345603457);
                        View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
                        boolean zH = wceVar.h(view);
                        Object objO2 = wceVar.o0();
                        if (zH || objO2 == pk5Var) {
                            Object tag = view.getTag(R.id.compose_prefetch_scheduler);
                            objO2 = tag instanceof x0r ? (x0r) tag : null;
                            if (objO2 == null) {
                                p81 p81Var = new p81(view);
                                view.setTag(R.id.compose_prefetch_scheduler, p81Var);
                                objO2 = p81Var;
                            }
                            wceVar.R0(objO2);
                        }
                        obj10 = (x0r) objO2;
                    }
                    wceVar.w(false);
                    wceVar.w(false);
                    Object[] objArr = {zzhVar, izhVar2, ehxVar2, obj10};
                    boolean zH2 = wceVar.h(zzhVar) | wceVar.j(izhVar2) | wceVar.j(ehxVar2) | wceVar.j(obj10);
                    Object objO3 = wceVar.o0();
                    if (zH2 || objO3 == pk5Var) {
                        objO3 = new ai((Object) zzhVar, (Object) izhVar2, (Object) ehxVar2, obj10, (byte) 22);
                        wceVar.R0(objO3);
                    }
                    isg.g(objArr, (Function1) objO3, wceVar);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1744076749);
                    wceVar.w(false);
                }
                int i = a0i.a;
                if (zzhVar != null && (o7lVarD = o7lVar.d(new hr00(zzhVar))) != null) {
                    o7lVar = o7lVarD;
                }
                boolean zH3 = wceVar.h(izhVar2) | wceVar.h(lzhVar);
                Object objO4 = wceVar.o0();
                Object obj11 = objO4;
                if (zH3 || objO4 == pk5Var) {
                    voh vohVar = new voh(izhVar2, lzhVar, (byte) 6);
                    wceVar.R0(vohVar);
                    obj11 = vohVar;
                }
                jq6.l(ehxVar2, o7lVar, (Function2) obj11, wceVar, 8);
                return Unit.a;
            case 1:
                Function1 function1 = (Function1) obj7;
                ea10 ea10Var = (ea10) obj6;
                Function2 function2 = (Function2) obj5;
                uhl uhlVar2 = (uhl) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    zfx.b.getClass();
                    float f = y29.E;
                    e78.d(wceVar2, phw.n(l7lVar, f));
                    jy9 jy9Var = jy9.r;
                    apy apyVar = new apy("Enable all non-destructive FF");
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    boolean zH4 = wceVar2.h(function1);
                    Object objO5 = wceVar2.o0();
                    if (zH4 || objO5 == pk5Var) {
                        objO5 = new q0(function1, (byte) 24);
                        wceVar2.R0(objO5);
                    }
                    jy9Var.y(apyVar, null, (Function0) objO5, o7lVarE, null, false, false, null, null, 0, 0, wceVar2, 3120, 4080);
                    e78.d(wceVar2, phw.n(l7lVar, y29.C));
                    apy apyVar2 = new apy("Disable all feature flags");
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    boolean zH5 = wceVar2.h(function1);
                    Object objO6 = wceVar2.o0();
                    if (zH5 || objO6 == pk5Var) {
                        objO6 = new q0(function1, (byte) 25);
                        wceVar2.R0(objO6);
                    }
                    jy9Var.y(apyVar2, null, (Function0) objO6, o7lVarE2, null, false, false, null, null, 0, 0, wceVar2, 3120, 4080);
                    e78.d(wceVar2, phw.n(l7lVar, f));
                    wceVar2.F0(-1479721598);
                    for (ca10 ca10Var : ea10Var.a.b) {
                        int i2 = m93.a[ca10Var.c.ordinal()];
                        if (i2 == 1) {
                            mx8 mx8Var = zfx.a;
                            ufxVar = l29.d;
                        } else if (i2 == 2) {
                            mx8 mx8Var2 = zfx.a;
                            ufxVar = z19.d;
                        } else {
                            if (i2 != 3) {
                                k530.a();
                                return null;
                            }
                            mx8 mx8Var3 = zfx.a;
                            ufxVar = d29.d;
                        }
                        apy apyVar3 = new apy("Disable third party analytics");
                        boolean z = ca10Var.b;
                        boolean zH6 = wceVar2.h(ca10Var) | wceVar2.h(function2);
                        Object objO7 = wceVar2.o0();
                        if (zH6 || objO7 == pk5Var) {
                            objO7 = new lr((Object) ca10Var, (Object) function2, (Object) uhlVar2, (byte) 11);
                            wceVar2.R0(objO7);
                        }
                        wce wceVar3 = wceVar2;
                        syi.p(apyVar3, z, (Function1) objO7, null, wceVar3, 0, 8);
                        vlf vlfVar = vlf.u;
                        vlfVar.J(new apy("Pauses third party telemetry during a navigator session. Telemetry resumes after the navigator session is completed."), null, null, ufxVar, null, 0, 0, null, null, null, wceVar3, 0, 1014);
                        vlfVar.I(dpy.f(ca10Var.a.getProviderKey()), null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar3, 24576, 0, 1006);
                        jy9.t.D(null, null, 0.0f, wceVar3, 0, 7);
                        wceVar2 = wceVar3;
                    }
                    wceVar2.w(false);
                    ca10 ca10Var2 = (ca10) uhlVar2.getValue();
                    if (ca10Var2 == null) {
                        wceVar2.F0(1374507185);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(1374507186);
                        ss4.i.e(new apy("Warning!"), null, new apy("Enabling: Disable third party analytics may have negative effects and degrade your experience."), null, szr.K(2143325606, wceVar2, new me((Object) function2, (Object) ca10Var2, (Object) uhlVar2, (byte) 15)), szr.K(-1009294105, wceVar2, new g71(uhlVar2, true ? 1 : 0, r6)), null, null, null, null, wceVar2, 221184, 0, 970);
                        wceVar2.w(false);
                    }
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                tg4 tg4Var = (tg4) obj7;
                Function2 function3 = (Function2) obj6;
                wg4 wg4Var = (wg4) obj5;
                Function1 function4 = (Function1) obj4;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar4 = (wce) rk5Var2;
                if (wceVar4.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    if (tg4Var instanceof sg4) {
                        wceVar4.F0(1200992866);
                        boolean zH7 = wceVar4.h(function3) | wceVar4.h(tg4Var) | wceVar4.h(wg4Var);
                        Object objO8 = wceVar4.o0();
                        if (zH7 || objO8 == pk5Var) {
                            objO8 = new ga(function3, tg4Var, wg4Var, (byte) 14);
                            wceVar4.R0(objO8);
                        }
                        function0 = (Function0) objO8;
                        wceVar4.w(false);
                    } else if (tg4Var instanceof qg4) {
                        wceVar4.F0(1201102420);
                        boolean zH8 = wceVar4.h(function4) | wceVar4.h(tg4Var);
                        Object objO9 = wceVar4.o0();
                        if (zH8 || objO9 == pk5Var) {
                            objO9 = new pb(function4, tg4Var, (byte) 26);
                            wceVar4.R0(objO9);
                        }
                        function0 = (Function0) objO9;
                        wceVar4.w(false);
                    } else {
                        if (!tg4Var.equals(rg4.a)) {
                            throw yjx.p(wceVar4, -1346733673, false);
                        }
                        wceVar4.F0(1201195698);
                        wceVar4.w(false);
                        function0 = null;
                    }
                    cd2.h(tg4Var, function0, null, wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 3:
                tfg tfgVar = (tfg) obj7;
                jl4 jl4Var = (jl4) obj6;
                e9g e9gVar = (e9g) obj5;
                Function1 function5 = (Function1) obj4;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((agd) obj).getClass();
                wce wceVar5 = (wce) rk5Var3;
                if (wceVar5.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    int i3 = 0;
                    for (Object obj12 : tfgVar.b) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            iz4.p();
                            throw null;
                        }
                        jl4 jl4Var2 = (jl4) obj12;
                        boolean zH9 = wceVar5.h(jl4Var);
                        Object objO10 = wceVar5.o0();
                        if (zH9 || objO10 == pk5Var) {
                            objO10 = androidx.compose.runtime.b.d(jl4Var2, vlf.t);
                            wceVar5.R0(objO10);
                        }
                        jl4 jl4Var3 = (jl4) ((uhl) objO10).getValue();
                        a0t a0tVar = a0t.q;
                        apy apyVarF = dpy.f(jl4Var3.a);
                        kl4 kl4Var = kl4.SingleSelect;
                        boolean zF = Intrinsics.f(jl4Var, jl4Var3);
                        x8g x8gVar = jl4Var3.b;
                        x8g x8gVar2 = x8gVar == null ? null : x8gVar;
                        boolean zF2 = wceVar5.f(i3);
                        Object objO11 = wceVar5.o0();
                        if (zF2 || objO11 == pk5Var) {
                            objO11 = new ng2(i3, b4);
                            wceVar5.R0(objO11);
                        }
                        o7l o7lVarB = u2j.B(yhv.c(l7lVar, false, (Function1) objO11), new hdw(jl4Var3.a, i3, "single_select_chip"), wceVar5, 0);
                        boolean zH10 = wceVar5.h(jl4Var) | wceVar5.h(jl4Var2) | wceVar5.h(function5);
                        Object objO12 = wceVar5.o0();
                        if (zH10 || objO12 == pk5Var) {
                            objO12 = new lr((Object) jl4Var, (Object) jl4Var2, (Object) function5, (byte) 15);
                            wceVar5.R0(objO12);
                        }
                        a0tVar.g(apyVarF, kl4Var, o7lVarB, zF, x8gVar2, e9gVar, null, (Function1) objO12, wceVar5, 100663344);
                        i3 = i4;
                    }
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 4:
                tfg tfgVar2 = (tfg) obj7;
                bgg bggVar = (bgg) obj6;
                e9g e9gVar2 = (e9g) obj5;
                Function1 function6 = (Function1) obj4;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((agd) obj).getClass();
                wce wceVar6 = (wce) rk5Var4;
                if (wceVar6.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    for (Object obj13 : tfgVar2.b) {
                        int i5 = r6 + 1;
                        if (r6 < 0) {
                            iz4.p();
                            throw null;
                        }
                        jl4 jl4Var4 = (jl4) obj13;
                        a0t a0tVar2 = a0t.q;
                        apy apyVarF2 = dpy.f(jl4Var4.a);
                        kl4 kl4Var2 = kl4.MultiSelect;
                        boolean zContains = bggVar.b.contains(jl4Var4);
                        x8g x8gVar3 = jl4Var4.b;
                        x8g x8gVar4 = x8gVar3 == null ? null : x8gVar3;
                        o7l o7lVarB2 = u2j.B(l7lVar, new hdw(jl4Var4.a, r6, "multi_select_chip"), wceVar6, 6);
                        boolean zH11 = wceVar6.h(bggVar) | wceVar6.h(jl4Var4) | wceVar6.h(function6);
                        Object objO13 = wceVar6.o0();
                        if (zH11 || objO13 == pk5Var) {
                            objO13 = new lr(bggVar, function6, jl4Var4, b6);
                            wceVar6.R0(objO13);
                        }
                        a0tVar2.g(apyVarF2, kl4Var2, o7lVarB2, zContains, x8gVar4, e9gVar2, null, (Function1) objO13, wceVar6, 100663344);
                        r6 = i5;
                    }
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 5:
                Function2 function7 = (Function2) obj7;
                jj6 jj6Var = (jj6) obj6;
                y3e y3eVar = (y3e) obj5;
                Function0 function8 = (Function0) obj4;
                ij6 ij6Var = (ij6) obj;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ((wce) rk5Var5).h(ij6Var) ? (byte) 4 : (byte) 2;
                }
                wce wceVar7 = (wce) rk5Var5;
                if (wceVar7.t0(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    String str = (String) function7.invoke(wceVar7, 0);
                    if (StringsKt.T(str)) {
                        jmg.c("Label must not be blank");
                    }
                    jj6Var.getClass();
                    cvt.a.d(l7l.b, str, Boolean.TRUE, ij6Var, y3eVar, function8, wceVar7, Integer.valueOf((iIntValue5 << 9) & 7168));
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 6:
                n37 n37Var = (n37) obj7;
                Function1 function9 = (Function1) obj6;
                o37 o37Var = (o37) obj5;
                m37 m37Var = (m37) obj4;
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar8 = (wce) rk5Var6;
                if (wceVar8.t0(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    sao.t(n37Var.a, function9, wceVar8, 0);
                    jy9.t.C(phw.e(l7lVar, 1.0f), null, 0.0f, wceVar8, 6, 6);
                    sao.s(function9, wceVar8, 0);
                    if (o37Var == null) {
                        wceVar8.F0(-1736788361);
                        wceVar8.w(false);
                    } else {
                        syi.l(jg3.d(wceVar8, -1736788360, "Developer User Switcher"), null, true, false, szr.K(655699416, wceVar8, new i37(o37Var, function9)), wceVar8, 24960, 10);
                        wceVar8.w(false);
                    }
                    syi.l(new apy("Stored User Info"), null, false, false, szr.K(-1826727484, wceVar8, new k37(n37Var, b5)), wceVar8, 24576, 14);
                    syi.l(new apy("Entitlements"), null, false, false, szr.K(-923323269, wceVar8, new h37(m37Var, function9)), wceVar8, 24576, 14);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 7:
                ag7 ag7Var = (ag7) obj7;
                w5x w5xVar = (w5x) obj6;
                lf7 lf7Var2 = (lf7) obj5;
                rj7 rj7Var = (rj7) obj4;
                ek3 ek3Var = (ek3) obj;
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ek3Var.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= ((wce) rk5Var7).h(ek3Var) ? (byte) 4 : (byte) 2;
                }
                wce wceVar9 = (wce) rk5Var7;
                if (wceVar9.t0(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    boolean zH12 = wceVar9.h(lf7Var2);
                    Object objO14 = wceVar9.o0();
                    if (zH12 || objO14 == pk5Var) {
                        objO14 = new ui7(0, lf7Var2, lf7.class, "onActivityClick", "onActivityClick()V", 0, (byte) 14);
                        lf7Var = lf7Var2;
                        wceVar9.R0(objO14);
                    } else {
                        lf7Var = lf7Var2;
                    }
                    gn1.f(ag7Var, w5xVar, (Function0) ((dfh) objO14), ek3Var.a(l7lVar, jy9.g), wceVar9, 0);
                    boolean zH13 = wceVar9.h(lf7Var);
                    Object objO15 = wceVar9.o0();
                    if (zH13 || objO15 == pk5Var) {
                        objO15 = new ui7(0, lf7Var, lf7.class, "onSaveClick", "onSaveClick()V", 0, (byte) 15);
                        wceVar9.R0(objO15);
                    }
                    gn1.x(rj7Var.e, w5xVar, (Function0) ((dfh) objO15), phw.t(ek3Var.a(l7lVar, jy9.h), 0.0f, 132.0f, 1), wceVar9, 0);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 8:
                Function1 function10 = (Function1) obj7;
                Function1 function11 = (Function1) obj6;
                Function0 function12 = (Function0) obj5;
                w5x w5xVar2 = (w5x) obj4;
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar10 = (wce) rk5Var8;
                if (wceVar10.t0(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    nn1.q(((nk7) w5xVar2.getValue()).d, function10, function11, function12, wceVar10, 0);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case 9:
                wt20 wt20Var = (wt20) obj7;
                o7l o7lVar2 = (o7l) obj6;
                Function0 function13 = (Function0) obj5;
                Function0 function14 = (Function0) obj4;
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                boolean z2 = (iIntValue9 & 17) != 16;
                int i6 = iIntValue9 & 1;
                wce wceVar11 = (wce) rk5Var9;
                if (wceVar11.t0(i6, z2)) {
                    nie.m(wt20Var, o7lVar2, function13, function14, wceVar11, 0, 0);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            case 10:
                List list = (List) obj7;
                xe9 xe9Var = (xe9) obj5;
                qks qksVar = (qks) obj4;
                o7l o7lVar3 = (o7l) obj6;
                exh exhVar = (exh) obj;
                rk5 rk5Var10 = (rk5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                exhVar.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= ((wce) rk5Var10).h(exhVar) ? (byte) 4 : (byte) 2;
                }
                wce wceVar12 = (wce) rk5Var10;
                if (wceVar12.t0(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    tb20.g(list, xe9Var, qksVar, exh.a(exhVar, o7lVar3, null, 7), wceVar12, 0);
                } else {
                    wceVar12.w0();
                }
                return Unit.a;
            case 11:
                List<hl4> list2 = (List) obj7;
                fab fabVar = (fab) obj6;
                Function1 function15 = (Function1) obj5;
                uhl uhlVar3 = (uhl) obj4;
                rk5 rk5Var11 = (rk5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((agd) obj).getClass();
                wce wceVar13 = (wce) rk5Var11;
                if (wceVar13.t0(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    wceVar13.F0(1091265773);
                    for (hl4 hl4Var : list2) {
                        boolean zH14 = wceVar13.h(function15) | wceVar13.h(hl4Var);
                        Object objO16 = wceVar13.o0();
                        if (zH14 || objO16 == pk5Var) {
                            objO16 = new p2a(function15, hl4Var, b3);
                            wceVar13.R0(objO16);
                        }
                        hbb.c(hl4Var, (Function0) objO16, wceVar13, 0);
                    }
                    wceVar13.w(false);
                    if (fabVar.d != null) {
                        wceVar13.F0(-530313124);
                        mx8 mx8Var4 = zfx.a;
                        gz8 gz8Var = gz8.d;
                        Object objO17 = wceVar13.o0();
                        Object obj14 = objO17;
                        if (objO17 == pk5Var) {
                            ki7 ki7Var = new ki7(uhlVar3, b2);
                            wceVar13.R0(ki7Var);
                            obj14 = ki7Var;
                        }
                        c0f.d(null, gz8Var, true, (Function0) obj14, szr.K(74374485, wceVar13, new g71(uhlVar3, b5, r6)), wceVar13, 28032, 1);
                        wceVar13.w(false);
                    } else {
                        wceVar13.F0(-529503001);
                        wceVar13.w(false);
                    }
                } else {
                    wceVar13.w0();
                }
                return Unit.a;
            case 12:
                o7l o7lVar4 = (o7l) obj6;
                ptn ptnVar = (ptn) obj7;
                Function0 function16 = (Function0) obj5;
                Function0 function17 = (Function0) obj4;
                rk5 rk5Var12 = (rk5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar14 = (wce) rk5Var12;
                if (wceVar14.t0(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    zfx.b.getClass();
                    float f2 = y29.G;
                    o7l o7lVarG = phw.g(ut3.H0(ut3.H0(o7lVar4, f2, 0.0f, 2), 0.0f, y29.E, 1), f2);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar14.T);
                    q2q q2qVarP = wceVar14.p();
                    o7l o7lVarF = e78.F(wceVar14, o7lVarG);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar14.J0();
                    if (wceVar14.S) {
                        wceVar14.o(vuhVar);
                    } else {
                        wceVar14.U0();
                    }
                    h7z.f(wceVar14, mokVarC, ik5.g);
                    h7z.f(wceVar14, q2qVarP, ik5.f);
                    h7z.b(wceVar14, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar14, ik5.k);
                    h7z.f(wceVar14, o7lVarF, ik5.d);
                    if (ptnVar instanceof otn) {
                        wceVar14.F0(1749238676);
                        u84.n(function16, function17, wceVar14, 0);
                        wceVar14.w(false);
                    } else if (ptnVar instanceof mtn) {
                        wceVar14.F0(1749423188);
                        u84.g(wceVar14, 0);
                        wceVar14.w(false);
                    } else {
                        if (!(ptnVar instanceof ntn)) {
                            throw yjx.p(wceVar14, 56424500, false);
                        }
                        wceVar14.F0(1749564610);
                        u84.m(wceVar14, 0);
                        wceVar14.w(false);
                    }
                    wceVar14.w(true);
                } else {
                    wceVar14.w0();
                }
                return Unit.a;
            case 13:
                lnq lnqVar = (lnq) obj7;
                Function0 function18 = (Function0) obj6;
                Function0 function19 = (Function0) obj5;
                Function0 function20 = (Function0) obj4;
                rk5 rk5Var13 = (rk5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar15 = (wce) rk5Var13;
                if (wceVar15.t0(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    ml6.h((knq) lnqVar, function18, function19, function20, wceVar15, 0);
                } else {
                    wceVar15.w0();
                }
                return Unit.a;
            case 14:
                mnq mnqVar = (mnq) obj7;
                Function0 function21 = (Function0) obj5;
                o7l o7lVar5 = (o7l) obj6;
                Function0 function22 = (Function0) obj4;
                rk5 rk5Var14 = (rk5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar16 = (wce) rk5Var14;
                if (wceVar16.t0(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    nat.u(mnqVar, function21, o7lVar5, function22, wceVar16, 0);
                } else {
                    wceVar16.w0();
                }
                return Unit.a;
            case 15:
                os1 os1Var = (os1) obj7;
                Function1 function23 = (Function1) obj6;
                fqw fqwVar = (fqw) obj5;
                fqw fqwVar2 = (fqw) obj4;
                rk5 rk5Var15 = (rk5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar17 = (wce) rk5Var15;
                if (wceVar17.t0(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    vlf.u.J(new apy(d6e.B("Elevation: ", String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fqwVar.g())}, 1)), "m ")), ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, 8.0f, 7), null, null, null, 0, 0, null, null, null, wceVar17, 48, 1020);
                    elv elvVar = elv.r;
                    Double d = os1Var.d();
                    float fDoubleValue = d != null ? (float) d.doubleValue() : 0.0f;
                    or4 or4Var = new or4(0.0f, 3000.0f);
                    boolean zH15 = wceVar17.h(function23);
                    Object objO18 = wceVar17.o0();
                    if (zH15 || objO18 == pk5Var) {
                        objO18 = new gd8((Object) function23, (Object) fqwVar, (Object) fqwVar2, (byte) 23);
                        wceVar17.R0(objO18);
                    }
                    elvVar.K(fDoubleValue, or4Var, 10, (Function1) objO18, null, null, wceVar17, 3456, 96);
                } else {
                    wceVar17.w0();
                }
                return Unit.a;
            case 16:
                String str2 = (String) obj7;
                String str3 = (String) obj6;
                x8g x8gVar5 = (x8g) obj5;
                cpy cpyVar = (cpy) obj4;
                rk5 rk5Var16 = (rk5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar18 = (wce) rk5Var16;
                if (wceVar18.t0(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    evg.m.v(str2, str3, x8gVar5, cpyVar, false, wceVar18, 196608, 16);
                } else {
                    wceVar18.w0();
                }
                return Unit.a;
            case 17:
                return a(obj, obj2, obj3);
            case 18:
                adv advVar = (adv) obj7;
                tcv tcvVar = (tcv) obj6;
                Function1 function24 = (Function1) obj5;
                Function0 function25 = (Function0) obj4;
                rk5 rk5Var17 = (rk5) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar19 = (wce) rk5Var17;
                if (wceVar19.t0(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    qej.B(advVar, tcvVar, function24, function25, null, wceVar19, 0);
                } else {
                    wceVar19.w0();
                }
                return Unit.a;
            case 19:
                return b(obj, obj2, obj3);
            case 20:
                return c(obj, obj2, obj3);
            case 21:
                return e(obj, obj2, obj3);
            case 22:
                return f(obj, obj2, obj3);
            case 23:
                return g(obj, obj2, obj3);
            case 24:
                return h(obj, obj2, obj3);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return i(obj, obj2, obj3);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return j(obj, obj2, obj3);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return k(obj, obj2, obj3);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return l(obj, obj2, obj3);
            default:
                bpy bpyVar = (bpy) obj7;
                zhl zhlVar = (zhl) obj6;
                bpy bpyVar2 = (bpy) obj5;
                Function0 function26 = (Function0) obj4;
                rk5 rk5Var18 = (rk5) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar20 = (wce) rk5Var18;
                if (wceVar20.t0(iIntValue18 & 1, (iIntValue18 & 17) != 16)) {
                    e3o e3oVar = e3o.u;
                    boolean zJ = wceVar20.j(zhlVar);
                    Object objO19 = wceVar20.o0();
                    if (zJ || objO19 == pk5Var) {
                        objO19 = new yv9(zhlVar, (byte) 1);
                        wceVar20.R0(objO19);
                    }
                    Function0 function27 = (Function0) objO19;
                    boolean zH16 = wceVar20.h(function26) | wceVar20.j(zhlVar);
                    Object objO20 = wceVar20.o0();
                    if (zH16 || objO20 == pk5Var) {
                        objO20 = new ycv(function26, zhlVar, b4);
                        wceVar20.R0(objO20);
                    }
                    e3oVar.g(bpyVar, function27, null, null, null, null, bpyVar2, null, null, (Function0) objO20, null, false, wceVar20, 0, 384, 3516);
                } else {
                    wceVar20.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ kzh(o7l o7lVar, utn utnVar, b4e b4eVar, b4e b4eVar2, byte b) {
        this.b = b;
        this.e = o7lVar;
        this.d = utnVar;
        this.f = b4eVar;
        this.c = b4eVar2;
    }

    public /* synthetic */ kzh(s1w s1wVar, ejd ejdVar, uhl uhlVar, hqw hqwVar) {
        this.b = (byte) 19;
        this.d = s1wVar;
        this.e = ejdVar;
        this.c = uhlVar;
        this.f = hqwVar;
    }

    public /* synthetic */ kzh(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = obj4;
    }

    public /* synthetic */ kzh(List list, xe9 xe9Var, qks qksVar, o7l o7lVar) {
        this.b = (byte) 10;
        this.d = list;
        this.f = xe9Var;
        this.c = qksVar;
        this.e = o7lVar;
    }

    public /* synthetic */ kzh(Function2 function2, jj6 jj6Var, y3e y3eVar, Function0 function0) {
        this.b = (byte) 5;
        this.d = function2;
        this.e = jj6Var;
        this.f = y3eVar;
        this.c = function0;
    }
}

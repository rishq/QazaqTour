package defpackage;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.foundation.b;
import androidx.viewpager2.widget.ViewPager2;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliTabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class lb implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ lb(tfg tfgVar, kvb kvbVar, vi7 vi7Var, j39 j39Var, uhl uhlVar) {
        this.b = (byte) 7;
        this.e = tfgVar;
        this.d = kvbVar;
        this.f = vi7Var;
        this.g = j39Var;
        this.c = uhlVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v12 */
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
        boolean z;
        Unit unit;
        wce wceVar;
        ?? r3;
        o7l o7lVar = (o7l) this.d;
        ltn ltnVar = (ltn) this.e;
        Function1 function1 = (Function1) this.c;
        Function2 function2 = (Function2) this.f;
        Function1 function3 = (Function1) this.g;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((exh) obj).getClass();
        wce wceVar2 = (wce) rk5Var;
        if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar2, 0);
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            jy9.t.D(null, null, 0.0f, wceVar2, 0, 7);
            zfx.b.getClass();
            float f = y29.I;
            l7l l7lVar = l7l.b;
            e78.d(wceVar2, phw.g(l7lVar, f));
            o7l o7lVarH0 = ut3.H0(l7lVar, y29.G, 0.0f, 2);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar2, 48);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarH0);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA2, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            vlf.u.y(new bpy(R.string.observation_detail_label), ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 4.0f, 7), null, null, riy.Size300, null, null, 0, 0, null, wceVar2, 24624, 0, 1004);
            wce wceVar3 = wceVar2;
            yhz yhzVar = ltnVar.a;
            pk5 pk5Var = qk5.a;
            String strC = null;
            if (yhzVar == null) {
                wceVar3.F0(2107886066);
                wceVar3.w(false);
                z = false;
                unit = null;
                wceVar = wceVar3;
            } else {
                wceVar3.F0(2107886067);
                o7l o7lVarH1 = ut3.H0(l7lVar, 0.0f, 20.0f, 1);
                boolean zH = wceVar3.h(function1) | wceVar3.h(yhzVar);
                Object objO0 = wceVar3.o0();
                if (zH || objO0 == pk5Var) {
                    objO0 = new n3b(function1, yhzVar, (byte) 4);
                    wceVar3.R0(objO0);
                }
                Function0 function0 = (Function0) objO0;
                boolean zH2 = wceVar3.h(function2) | wceVar3.h(yhzVar);
                Object objO1 = wceVar3.o0();
                if (zH2 || objO1 == pk5Var) {
                    objO1 = new o3b(function2, yhzVar, (byte) 1);
                    wceVar3.R0(objO1);
                }
                Function0 function4 = (Function0) objO1;
                boolean zH3 = wceVar3.h(function3) | wceVar3.h(yhzVar);
                Object objO2 = wceVar3.o0();
                if (zH3 || objO2 == pk5Var) {
                    objO2 = new n3b(function3, yhzVar, (byte) 5);
                    wceVar3.R0(objO2);
                }
                waj.C(yhzVar, o7lVarH1, function0, function4, (Function0) objO2, wceVar3, 48, 0);
                wce wceVar4 = wceVar3;
                e78.d(wceVar4, phw.g(l7lVar, y29.C));
                Unit unit2 = Unit.a;
                z = false;
                wceVar4.w(false);
                unit = Unit.a;
                wceVar = wceVar4;
            }
            if (unit == null) {
                wceVar.F0(2108442517);
                e78.d(wceVar, phw.g(l7lVar, y29.H));
                Unit unit3 = Unit.a;
                wceVar.w(z);
            } else {
                wceVar.F0(-1733120077);
                wceVar.w(z);
            }
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new s2n((byte) 8);
                wceVar.R0(objO3);
            }
            o7l o7lVarC = yhv.c(l7lVar, true, (Function1) objO3);
            x05 x05VarA3 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarC);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA3, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            String str = ltnVar.b;
            if (str == null) {
                wceVar.F0(2128981390);
                r3 = 0;
                wceVar.w(false);
            } else {
                r3 = 0;
                wceVar.F0(2128981391);
                ghj.z(R.string.location, str, null, wceVar, 0, 4);
                Unit unit4 = Unit.a;
                wceVar.w(false);
            }
            uoy uoyVar = ltnVar.g;
            if (uoyVar == 0) {
                wceVar.F0(2129241449);
                wceVar.w(r3);
            } else {
                wceVar.F0(2129241450);
                String strC2 = uoyVar.c(wceVar, r3);
                uoy uoyVar2 = ltnVar.h;
                if (uoyVar2 == 0) {
                    wceVar.F0(-654484071);
                } else {
                    wceVar.F0(1502908264);
                    strC = uoyVar2.c(wceVar, r3);
                }
                wceVar.w(r3);
                ghj.z(R.string.navigator_elevation, strC2, strC, wceVar, 0, 0);
                Unit unit5 = Unit.a;
                wceVar.w(r3);
            }
            String str2 = ltnVar.d;
            if (str2 == null) {
                wceVar.F0(2129637567);
                wceVar.w(r3);
            } else {
                wceVar.F0(2129637568);
                ghj.z(R.string.date_picker_bottom_sheet_header, str2, null, wceVar, 0, 4);
                Unit unit6 = Unit.a;
                wceVar.w(r3);
            }
            String str3 = ltnVar.e;
            if (str3 == null) {
                wceVar.F0(2129889349);
                wceVar.w(r3);
            } else {
                wceVar.F0(2129889350);
                ghj.z(R.string.navigator_stat_label_time, str3, null, wceVar, 0, 4);
                Unit unit7 = Unit.a;
                wceVar.w(r3);
            }
            jwo.r(wceVar, true, true, true);
        } else {
            wceVar2.w0();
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
    private final Object b(Object obj, Object obj2, Object obj3) {
        x5t x5tVar = (x5t) this.d;
        Function2 function2 = (Function2) this.e;
        uhl uhlVar = (uhl) this.f;
        l5t l5tVar = (l5t) this.g;
        uhl uhlVar2 = (uhl) this.c;
        aso asoVar = (aso) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        asoVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(asoVar) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE0 = ut3.E0(phw.d(l7lVar, 1.0f), asoVar);
            zfx.b.getClass();
            o7l o7lVarN = yg8.n(ut3.H0(o7lVarE0, y29.G, 0.0f, 2), py8.d.d(wceVar), bb20.k);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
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
            wa1 wa1Var4 = ik5.d;
            o7l o7lVarJ0 = ut3.J0(szr.V(sh5.c(wceVar, o7lVarF, wa1Var4, 1.0f, true), szr.L(wceVar), 14), 0.0f, y29.E, 0.0f, 0.0f, 13);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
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
            wceVar.F0(-324992622);
            tfg tfgVar = l5tVar.c;
            ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
            for (q5t q5tVar : tfgVar.b) {
                arrayList.add(new Pair(q5tVar, new jl4(uq50.d0(wceVar, q5tVar.getLabel()), null)));
            }
            wceVar.w(false);
            boolean zH = wceVar.h(arrayList);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add((jl4) ((Pair) it.next()).c);
                }
                objO0 = isg.c0(arrayList2);
                wceVar.R0(objO0);
            }
            tfg tfgVar2 = (tfg) objO0;
            boolean zH2 = wceVar.h((List) uhlVar2.getValue()) | wceVar.h(arrayList);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : arrayList) {
                    if (((List) uhlVar2.getValue()).contains(((Pair) obj4).b)) {
                        arrayList3.add(obj4);
                    }
                }
                ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add((jl4) ((Pair) it2.next()).c);
                }
                objO1 = isg.d0(arrayList4);
                wceVar.R0(objO1);
            }
            bgg bggVar = (bgg) objO1;
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.suggest_trail_select_issues_title);
            viy viyVar = viy.Size200;
            mx8 mx8Var = zfx.a;
            l29 l29Var = l29.d;
            uhy uhyVar = new uhy(3);
            Boolean bool = Boolean.TRUE;
            vlfVar.J(bpyVar, null, uhyVar, l29Var, viyVar, 0, 0, null, bool, null, wceVar, 100687872, 738);
            vlfVar.I(new bpy(R.string.suggest_trail_select_issues_description), null, new uhy(3), o29.d, uiy.Size100, 0, 0, null, bool, null, wceVar, 100687872, 0, 738);
            zfx.b.getClass();
            float f = y29.E;
            e78.d(wceVar, phw.g(l7lVar, f));
            egc egcVar = egc.j;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            boolean zJ = wceVar.j(arrayList);
            Object objO2 = wceVar.o0();
            if (zJ || objO2 == pk5Var) {
                objO2 = new tzo(arrayList, uhlVar2);
                wceVar.R0(objO2);
            }
            egcVar.r(tfgVar2, o7lVarE, (Function1) objO2, bggVar, null, wceVar, 48, 36);
            vlfVar.J(jwo.g(l7lVar, y29.H, wceVar, R.string.suggest_trail_tell_us_more), null, new uhy(3), l29Var, viyVar, 0, 0, null, null, null, wceVar, 24576, 994);
            e78.d(wceVar, phw.g(l7lVar, f));
            vlf vlfVar2 = vlf.v;
            String str = (String) uhlVar.getValue();
            bpy bpyVar2 = l5tVar.b;
            fih fihVar = new fih(3, 0, 7, 118);
            boolean zH3 = wceVar.h(uhlVar);
            Object objO3 = wceVar.o0();
            if (zH3 || objO3 == pk5Var) {
                objO3 = new hip(uhlVar, (byte) 22);
                wceVar.R0(objO3);
            }
            vlfVar2.L(null, null, str, bpyVar2, fihVar, null, 7, null, false, (Function1) objO3, null, null, wceVar, 12779520, 0, 6987);
            wceVar.w(true);
            jy9 jy9Var = jy9.r;
            bpy bpyVar3 = new bpy(R.string.button_submit);
            o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), 0.0f, f, 1);
            xp3 xp3Var = xp3.MEDIUM;
            bpy bpyVar4 = new bpy(R.string.button_submit);
            boolean z = x5tVar instanceof w5t;
            boolean z2 = (StringsKt.T((String) uhlVar.getValue()) || ((List) uhlVar2.getValue()).isEmpty()) ? false : true;
            boolean zH4 = wceVar.h(x5tVar) | wceVar.h(function2) | wceVar.h(uhlVar);
            Object objO4 = wceVar.o0();
            if (zH4 || objO4 == pk5Var) {
                objO4 = new sxs(x5tVar, function2, uhlVar, uhlVar2, (byte) 1);
                wceVar.R0(objO4);
            }
            jy9Var.E(bpyVar4, bpyVar3, (Function0) objO4, o7lVarH0, xp3Var, z2, z, null, null, 0, 0, wceVar, 24576, 3968);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        ykt yktVar = (ykt) this.d;
        qnt qntVar = (qnt) this.e;
        pjt pjtVar = (pjt) this.f;
        skt sktVar = (skt) this.g;
        uhl uhlVar = (uhl) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((ek3) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            boolean z = yktVar.u;
            pk5 pk5Var = qk5.a;
            if (z) {
                wceVar.F0(-336897399);
                cot cotVar = yktVar.v;
                boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                Object objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new vyp(uhlVar, (byte) 29);
                    wceVar.R0(objO0);
                }
                doj.i(qntVar, cotVar, pjtVar, zBooleanValue, (Function0) objO0, wceVar, 24576);
                wceVar.w(false);
            } else {
                wceVar.F0(-336553454);
                cot cotVar2 = yktVar.v;
                cr0 cr0Var = cr0.TrailDetails;
                boolean zBooleanValue2 = ((Boolean) uhlVar.getValue()).booleanValue();
                Object objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new kmt(uhlVar, (byte) 0);
                    wceVar.R0(objO1);
                }
                mcj.A(sktVar, cotVar2, cr0Var, zBooleanValue2, (Function0) objO1, wceVar, 24960);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        v5u v5uVar = (v5u) this.d;
        w5x w5xVar = (w5x) this.e;
        lf7 lf7Var = (lf7) this.f;
        Function0 function0 = (Function0) this.g;
        uhl uhlVar = (uhl) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((s6w) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new hip(uhlVar, (byte) 24);
                wceVar.R0(objO0);
            }
            pgj.o(v5uVar, w5xVar, lf7Var, (Function1) objO0, wceVar, 3072);
            boolean zH = wceVar.h(function0);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new zyp(function0, (byte) 20);
                wceVar.R0(objO1);
            }
            yg8.b(0, 1, wceVar, (Function0) objO1, false);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        h0p h0pVar = (h0p) this.d;
        k3w k3wVar = (k3w) this.e;
        Function1 function1 = (Function1) this.c;
        Function1 function2 = (Function1) this.f;
        gh5 gh5Var = (gh5) this.g;
        y05 y05Var = (y05) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        y05Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(y05Var) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            r2j.q(h0pVar, y05Var.b(1.0f, l7l.b, true), k3wVar.h, 0, szr.K(2023430393, wceVar, new pq(szr.K(1529828646, wceVar, new fv1((byte) 15, (Object) k3wVar, (Object) function2, (Object) gh5Var, function1)), (byte) 3)), wceVar, 24576);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object g(Object obj, Object obj2, Object obj3) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.d;
        e21 e21Var = (e21) this.e;
        fqw fqwVar = (fqw) this.f;
        fqw fqwVar2 = (fqw) this.g;
        fqw fqwVar3 = (fqw) this.c;
        ook ookVar = (ook) obj;
        znk znkVar = (znk) obj2;
        ookVar.getClass();
        znkVar.getClass();
        jdq jdqVarS = znkVar.S(((b96) obj3).a);
        fqwVar.h(jdqVarS.c);
        Float f = (Float) linkedHashMap.get(f7w.MidExpanded);
        float fFloatValue = f != null ? f.floatValue() : 0.0f;
        float fE = e21Var.e();
        if (Float.isNaN(fE)) {
            fE = 0.0f;
        }
        float fG = (-fqwVar.g()) - fqwVar2.g();
        return ook.w0(ookVar, jdqVarS.b, gmk.b(fqwVar3.g()), new uyc(jdqVarS, Math.max(0.0f, Math.max(gmk.b(fE) + fG, fFloatValue + fG)), (byte) 3));
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        tby tbyVar = (tby) this.d;
        tq4 tq4Var = (tq4) this.e;
        String str = (String) this.f;
        String str2 = (String) this.g;
        mmm mmmVar = (mmm) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((od1) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            boolean zJ = wceVar.j(tq4Var) | wceVar.h(str) | wceVar.h(str2) | wceVar.h(mmmVar);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                wbl wblVar = new wbl(tq4Var, str, str2, mmmVar, (byte) 21);
                wceVar.R0(wblVar);
                objO0 = wblVar;
            }
            uhj.o(tbyVar, (Function1) objO0, null, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object i(Object obj, Object obj2, Object obj3) {
        al5 al5Var = (al5) this.d;
        Function1 function1 = (Function1) this.c;
        zyu zyuVar = (zyu) this.e;
        hqw hqwVar = (hqw) this.f;
        to6 to6Var = (to6) this.g;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        layoutInflater.getClass();
        viewGroup.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.trail_component_top_content, viewGroup, false);
        if (zBooleanValue) {
            viewGroup.addView(viewInflate);
        }
        int i = R.id.topContentTabLayout;
        DenaliTabLayout denaliTabLayout = (DenaliTabLayout) h7z.a(viewInflate, R.id.topContentTabLayout);
        if (denaliTabLayout != null) {
            i = R.id.topContentViewPager;
            ViewPager2 viewPager2 = (ViewPager2) h7z.a(viewInflate, R.id.topContentViewPager);
            if (viewPager2 != null) {
                ijz ijzVar = new ijz((LinearLayout) viewInflate, denaliTabLayout, viewPager2);
                s5p s5pVar = new s5p(function1, (byte) 15);
                w5z w5zVar = new w5z(new swf(new y5z(zyuVar, function1, hqwVar), new y5z(to6Var, zyuVar, hqwVar, (byte) 0)));
                viewPager2.setAdapter(w5zVar);
                new j5y(denaliTabLayout, viewPager2, new kty(w5zVar, s5pVar, (byte) 3), 0).a();
                viewPager2.b(new z5z(al5Var, w5zVar, viewPager2));
                return ijzVar;
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    private final Object j(Object obj, Object obj2, Object obj3) {
        owt owtVar = (owt) this.d;
        Function0 function0 = (Function0) this.e;
        String str = (String) this.f;
        uhl uhlVar = (uhl) this.g;
        w5x w5xVar = (w5x) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((od1) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            yh6 yh6Var = ofj.g;
            o7l o7lVarC = b.c(e78.T(hzg.i(phw.n(ut3.J0(ut3.F0(a930.k(l7l.b, ((Number) w5xVar.getValue()).floatValue()), 24.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7), 72.0f), owtVar), "trail_details_static_map_thumbnail"), false, null, null, function0, 15);
            mx8 mx8Var = zfx.a;
            o7l o7lVarX = isg.X(uq50.m(o7lVarC, 2.0f, e19.d.d(wceVar), owtVar), 16.0f, null, false, 30);
            boolean zH = wceVar.h(uhlVar);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new kbx(uhlVar, (byte) 9);
                wceVar.R0(objO0);
            }
            p45.b(str, null, o7lVarX, null, null, (Function1) objO0, null, yh6Var, wceVar, 48, 6, 64376);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        Set set = (Set) this.d;
        Map map = (Map) this.e;
        Function1 function1 = (Function1) this.c;
        Function1 function2 = (Function1) this.f;
        Function0 function0 = (Function0) this.g;
        uv00 uv00Var = (uv00) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        uv00Var.getClass();
        y60 y60Var = uv00Var.a;
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(uv00Var) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            long j = y60Var.b;
            boolean zContains = set.contains(Long.valueOf(j));
            nf5 nf5Var = (nf5) map.get(new v30(j));
            if (nf5Var == null) {
                nf5Var = mf5.a;
            }
            xb00 xb00Var = new xb00(y60Var.b, new apy(uv00Var.b), new apy(uv00Var.d), uv00Var.f, uv00Var.e, uv00Var.h, uv00Var.j, zContains, nf5Var);
            boolean zH = wceVar.h(function1) | ((iIntValue & 14) == 4);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new hny((Object) function1, (Object) uv00Var, (byte) 21);
                wceVar.R0(objO0);
            }
            Function0 function3 = (Function0) objO0;
            boolean zH2 = wceVar.h(function2) | wceVar.g(j);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new iqm(function2, j, (byte) 2);
                wceVar.R0(objO1);
            }
            qej.F(xb00Var, function3, (Function0) objO1, function0, null, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        v820 v820Var;
        l7l l7lVar;
        wce wceVar;
        boolean z;
        ypr yprVar = (ypr) this.d;
        v820 v820Var2 = (v820) this.e;
        ik3 ik3Var = (ik3) this.f;
        w5x w5xVar = (w5x) this.g;
        uhl uhlVar = (uhl) this.c;
        th3 th3Var = (th3) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        th3Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(th3Var) ? 4 : 2;
        }
        wce wceVar2 = (wce) rk5Var;
        if (wceVar2.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            l7l l7lVar2 = l7l.b;
            o7l o7lVarV = szr.V(f9j.y(l7lVar2, yprVar), szr.L(wceVar2), 14);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarV);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            o7l o7lVarG = phw.g(l7lVar2, ik3Var.b());
            int i = iIntValue;
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarG);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            w820 w820Var = (w820) w5xVar.getValue();
            int i2 = i & 14;
            boolean z2 = i2 == 4;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                v820Var = v820Var2;
                objO0 = new z320(v820Var, th3Var, (byte) 1);
                wceVar2.R0(objO0);
            } else {
                v820Var = v820Var2;
            }
            Function1 function1 = (Function1) objO0;
            boolean zJ = wceVar2.j(v820Var);
            Object objO1 = wceVar2.o0();
            if (zJ || objO1 == pk5Var) {
                l7lVar = l7lVar2;
                wceVar = wceVar2;
                z = false;
                nu00 nu00Var = new nu00(1, v820Var, v820.class, "updateAchievementPage", "updateAchievementPage(I)V", 0, (byte) 25);
                wceVar.R0(nu00Var);
                objO1 = nu00Var;
            } else {
                wceVar = wceVar2;
                l7lVar = l7lVar2;
                z = false;
            }
            Function1 function2 = (Function1) ((dfh) objO1);
            boolean zJ2 = wceVar.j(v820Var);
            Object objO2 = wceVar.o0();
            if (zJ2 || objO2 == pk5Var) {
                nu00 nu00Var2 = new nu00(1, v820Var, v820.class, "updateDateSelectionOption", "updateDateSelectionOption(I)V", 0, (byte) 26);
                wceVar.R0(nu00Var2);
                objO2 = nu00Var2;
            }
            Function1 function3 = (Function1) ((dfh) objO2);
            boolean zJ3 = wceVar.j(v820Var);
            Object objO3 = wceVar.o0();
            if (zJ3 || objO3 == pk5Var) {
                nu00 nu00Var3 = new nu00(1, v820Var, v820.class, "selectNextProgressGraph", "selectNextProgressGraph(I)V", 0, (byte) 27);
                wceVar.R0(nu00Var3);
                objO3 = nu00Var3;
            }
            Function1 function4 = (Function1) ((dfh) objO3);
            boolean z3 = i2 == 4 ? true : z;
            Object objO4 = wceVar.o0();
            if (z3 || objO4 == pk5Var) {
                objO4 = new kjy(v820Var, th3Var, (byte) 23);
                wceVar.R0(objO4);
            }
            Function2 function5 = (Function2) objO4;
            boolean zJ4 = wceVar.j(v820Var);
            Object objO5 = wceVar.o0();
            if (zJ4 || objO5 == pk5Var) {
                nu00 nu00Var4 = new nu00(1, v820Var, v820.class, "selectStat", "selectStat(Lcom/qazaqtour/stats/ui/progress/model/ProgressStat;)V", 0, (byte) 28);
                wceVar.R0(nu00Var4);
                objO5 = nu00Var4;
            }
            Function1 function6 = (Function1) ((dfh) objO5);
            boolean zJ5 = wceVar.j(v820Var);
            Object objO6 = wceVar.o0();
            if (zJ5 || objO6 == pk5Var) {
                js10 js10Var = new js10(0, v820Var, v820.class, "findTrail", "findTrail()V", 0, (byte) 10);
                wceVar.R0(js10Var);
                objO6 = js10Var;
            }
            Function0 function0 = (Function0) ((dfh) objO6);
            boolean zJ6 = wceVar.j(v820Var);
            Object objO7 = wceVar.o0();
            if (zJ6 || objO7 == pk5Var) {
                js10 js10Var2 = new js10(0, v820Var, v820.class, "dispatchBackEvent", "dispatchBackEvent()V", 0, (byte) 11);
                wceVar.R0(js10Var2);
                objO7 = js10Var2;
            }
            Function0 function7 = (Function0) ((dfh) objO7);
            boolean zJ7 = wceVar.j(v820Var);
            Object objO8 = wceVar.o0();
            if (zJ7 || objO8 == pk5Var) {
                js10 js10Var3 = new js10(0, v820Var, v820.class, "refresh", "refresh()V", 0, (byte) 12);
                wceVar.R0(js10Var3);
                objO8 = js10Var3;
            }
            Function0 function8 = (Function0) ((dfh) objO8);
            boolean zJ8 = wceVar.j(v820Var);
            Object objO9 = wceVar.o0();
            if (zJ8 || objO9 == pk5Var) {
                js10 js10Var4 = new js10(0, v820Var, v820.class, "onAchievementsViewed", "onAchievementsViewed()V", 0, (byte) 9);
                wceVar.R0(js10Var4);
                objO9 = js10Var4;
            }
            wce wceVar3 = wceVar;
            zfj.D(w820Var, function1, function2, function3, function4, function5, function6, function0, function7, function8, (Function0) ((dfh) objO9), wceVar3, 0);
            upr.b(((Boolean) uhlVar.getValue()).booleanValue(), yprVar, fk3.a.a(l7lVar, jy9.d), 0L, 0L, wceVar3, 64);
            wceVar3.w(true);
            wceVar3.w(true);
            pi3 pi3VarA = th3Var.a();
            if (i2 == 4) {
                z = true;
            }
            boolean zJ9 = wceVar3.j(v820Var) | z;
            Object objO10 = wceVar3.o0();
            if (zJ9 || objO10 == pk5Var) {
                objO10 = new qh10(th3Var, v820Var, null, (byte) 10);
                wceVar3.R0(objO10);
            }
            isg.k(wceVar3, pi3VarA, (Function2) objO10);
        } else {
            wceVar2.w0();
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v50, types: [int] */
    /* JADX WARN: Type inference failed for: r7v59 */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v65 */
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
        byte b;
        boolean z;
        ?? r7;
        boolean z2;
        Object obj4;
        Object f32Var;
        qt qtVar;
        byte b2 = this.b;
        l7l l7lVar = l7l.b;
        byte b3 = 2;
        pk5 pk5Var = qk5.a;
        Object obj5 = this.c;
        Object obj6 = this.g;
        Object obj7 = this.f;
        Object obj8 = this.e;
        Object obj9 = this.d;
        switch (b2) {
            case 0:
                h0p h0pVar = (h0p) obj9;
                tfg tfgVar = (tfg) obj8;
                ufx ufxVar = (ufx) obj7;
                w820 w820Var = (w820) obj6;
                Function1 function1 = (Function1) obj5;
                ub ubVar = (ub) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ubVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ((wce) rk5Var).h(ubVar) : ((wce) rk5Var).j(ubVar) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (!wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    wceVar.w0();
                } else if ((ubVar instanceof rb) || (ubVar instanceof sb)) {
                    wceVar.F0(707418358);
                    fos.a(wceVar, 0);
                    wceVar.w(false);
                } else {
                    if (!(ubVar instanceof tb)) {
                        throw yjx.p(wceVar, 707415841, false);
                    }
                    wceVar.F0(707420260);
                    nat.v(h0pVar, tfgVar, ufxVar, w820Var.g, function1, null, wceVar, 0);
                    wceVar.w(false);
                }
                return Unit.a;
            case 1:
                g6d g6dVar = (g6d) obj8;
                x24 x24Var = (x24) obj7;
                cfz cfzVar = (cfz) obj6;
                MotionEvent motionEvent = (MotionEvent) obj2;
                ((gcl) obj).getClass();
                motionEvent.getClass();
                ((Function1) obj5).invoke(it1.a);
                uug uugVar = (uug) ((uhl) obj9).getValue();
                if (uugVar != null) {
                    long j = uugVar.a;
                    g6dVar.getClass();
                    cfzVar.getClass();
                    sbd sbdVar = (sbd) ((nqw) g6dVar.e).getValue();
                    if (sbdVar != null) {
                        sbd sbdVarA = g6d.a(motionEvent, cfzVar);
                        double d = ((double) ((sbdVarA.a - sbdVar.a) / ((int) (j >> 32)))) * x24Var.a;
                        double d2 = ((double) ((sbdVarA.b - sbdVar.b) / ((int) (j & 4294967295L)))) * x24Var.b;
                        e6x e6xVar = g6dVar.c;
                        dr9 dr9Var = (dr9) ((nqw) g6dVar.b).getValue();
                        dr9Var.getClass();
                        dr9 dr9Var2 = new dr9(d + dr9Var.a, d2 + dr9Var.b);
                        e6xVar.getClass();
                        e6xVar.m(null, dr9Var2);
                    }
                }
                return Unit.a;
            case 2:
                gh5 gh5Var = (gh5) obj9;
                zf7 zf7Var = (zf7) obj8;
                w5x w5xVar = (w5x) obj7;
                w5x w5xVar2 = (w5x) obj6;
                w5x w5xVar3 = (w5x) obj5;
                ebi ebiVar = (ebi) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ebiVar.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((wce) rk5Var2).h(ebiVar) : ((wce) rk5Var2).j(ebiVar) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    gh5Var.invoke(wceVar2, 0);
                    e78.d(wceVar2, phw.g(l7lVar, y29.E));
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, l7lVar);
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
                    Object objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new u03(w5xVar, (byte) 5);
                        wceVar2.R0(objO0);
                    }
                    eg4.e(ebiVar, zf7Var, ln1.Z(l7lVar, (Function1) objO0), wceVar2, (iIntValue2 & 14) | 384);
                    Object objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new u03(w5xVar2, (byte) 6);
                        wceVar2.R0(objO1);
                    }
                    o7l o7lVarG = phw.g(ln1.Z(l7lVar, (Function1) objO1), 128.0f);
                    if (((Boolean) w5xVar3.getValue()).booleanValue()) {
                        o7lVarG = a930.o(o7lVarG);
                    }
                    cb60.d(0, 0, wceVar2, o7lVarG);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 3:
                inq inqVar = (inq) obj9;
                o7l o7lVar = (o7l) obj8;
                Function0 function0 = (Function0) obj7;
                Function0 function2 = (Function0) obj6;
                Function1 function3 = (Function1) obj5;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    oie.q(inqVar, o7lVar, function0, function2, function3, wceVar3, 0, 0);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 4:
                String str = (String) obj9;
                uhl uhlVar = (uhl) obj8;
                Function0 function4 = (Function0) obj7;
                Function0 function5 = (Function0) obj6;
                Function0 function6 = (Function0) obj5;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    idu iduVarA = hdu.a(al6.b, jy9.m, wceVar4, 48);
                    int iHashCode2 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP2 = wceVar4.p();
                    o7l o7lVarF2 = e78.F(wceVar4, o7lVarE);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar2);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, iduVarA, ik5.g);
                    h7z.f(wceVar4, q2qVarP2, ik5.f);
                    h7z.b(wceVar4, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar4, ik5.k);
                    h7z.f(wceVar4, o7lVarF2, ik5.d);
                    vlf.u.I(dpy.f(str), null, null, null, null, 0, 0, null, null, null, wceVar4, 0, 0, 1022);
                    e78.d(wceVar4, new uvh(1.0f, true));
                    ofj ofjVar = ofj.p;
                    mx8 mx8Var = mx8.a;
                    ofjVar.o(bx8.w, str, null, null, null, wceVar4, 0, 28);
                    wceVar4.w(true);
                    boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                    Object objO2 = wceVar4.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new ki7(uhlVar, b3);
                        wceVar4.R0(objO2);
                    }
                    k71.a(zBooleanValue, (Function0) objO2, null, (((long) Float.floatToRawIntBits(54.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), null, null, szr.K(-73052700, wceVar4, new fa9(function4, function5, function6, (byte) 0)), wceVar4, 1575984, 52);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 5:
                qy9 qy9Var = (qy9) obj9;
                Function1 function7 = (Function1) obj5;
                Function1 function8 = (Function1) obj8;
                Function0 function9 = (Function0) obj7;
                Function0 function10 = (Function0) obj6;
                y05 y05Var = (y05) obj;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                vlf vlfVar = vlf.u;
                y05Var.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ((wce) rk5Var5).h(y05Var) ? (byte) 4 : (byte) 2;
                }
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    String str2 = qy9Var.g;
                    String str3 = qy9Var.d;
                    if (str2 != null) {
                        wceVar5.F0(244874642);
                        apy apyVarF = dpy.f(qy9Var.g);
                        mx8 mx8Var2 = zfx.a;
                        vlfVar.I(apyVarF, null, null, d29.d, null, 0, 0, null, null, null, wceVar5, 0, 0, 1014);
                        wceVar5.w(false);
                        return Unit.a;
                    }
                    wceVar5.F0(245062998);
                    wceVar5.w(false);
                    apy apyVar = new apy("Name");
                    uiy uiyVar = uiy.Size200;
                    vlfVar.I(apyVar, null, null, null, uiyVar, 0, 0, null, null, null, wceVar5, 24576, 0, 1006);
                    e78.d(wceVar5, phw.g(l7lVar, 4.0f));
                    vlf vlfVar2 = vlf.v;
                    String str4 = qy9Var.a;
                    apy apyVar2 = new apy("e.g. my-test");
                    String str5 = qy9Var.c;
                    vlfVar2.M(null, str4, null, str5 != null ? new mxt(new apy(str5), new apy(str5), 4) : null, apyVar2, null, false, null, new fih(0, 1, 6, 115), null, null, function7, null, null, wceVar5, 0, 0, 14053);
                    e78.d(wceVar5, phw.g(l7lVar, 12.0f));
                    vlfVar.I(new apy("Payload JSON"), null, null, null, uiyVar, 0, 0, null, null, null, wceVar5, 24576, 0, 1006);
                    e78.d(wceVar5, phw.g(l7lVar, 4.0f));
                    nat.p(qy9Var.b, function8, y05Var.b(1.0f, phw.e(l7lVar, 1.0f), true), wceVar5, 0);
                    if (str3 != null) {
                        wceVar5.F0(246211176);
                        e78.d(wceVar5, phw.g(l7lVar, 4.0f));
                        apy apyVar3 = new apy(str3);
                        mx8 mx8Var3 = zfx.a;
                        vlfVar.I(apyVar3, null, null, d29.d, null, 0, 0, null, null, null, wceVar5, 0, 0, 1014);
                        b = 0;
                        wceVar5.w(false);
                    } else {
                        b = 0;
                        wceVar5.F0(246409142);
                        wceVar5.w(false);
                    }
                    o7l o7lVarE2 = jwo.e(l7lVar, 16.0f, wceVar5, l7lVar, 1.0f);
                    idu iduVarA2 = hdu.a(new j42(8.0f, true, new e42(jy9.q, b)), jy9.l, wceVar5, 6);
                    int iHashCode3 = Long.hashCode(wceVar5.T);
                    q2q q2qVarP3 = wceVar5.p();
                    o7l o7lVarF3 = e78.F(wceVar5, o7lVarE2);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar5.J0();
                    if (wceVar5.S) {
                        wceVar5.o(vuhVar3);
                    } else {
                        wceVar5.U0();
                    }
                    h7z.f(wceVar5, iduVarA2, ik5.g);
                    h7z.f(wceVar5, q2qVarP3, ik5.f);
                    h7z.b(wceVar5, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar5, ik5.k);
                    h7z.f(wceVar5, o7lVarF3, ik5.d);
                    jy9 jy9Var = jy9.r;
                    jy9Var.B(new apy("Cancel"), null, function9, null, null, false, false, null, 0, 0, wceVar5, 48, 4088);
                    jy9Var.E(new apy("Save"), null, function10, null, null, false, false, null, null, 0, 0, wceVar5, 48, 4088);
                    wceVar5.w(true);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 6:
                c7b c7bVar = (c7b) obj9;
                vhi vhiVar = (vhi) obj8;
                Function1 function11 = (Function1) obj5;
                w5x w5xVar4 = (w5x) obj7;
                uhl uhlVar2 = (uhl) obj6;
                y05 y05Var2 = (y05) obj;
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                y05Var2.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ((wce) rk5Var6).h(y05Var2) ? 4 : 2;
                }
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    e0t.r.h((p2v) w5xVar4.getValue(), new w6b(vhiVar, uhlVar2), null, wceVar6, 0);
                    j740.b(y05Var2, c7bVar.c, null, bpa.e(null, null, 15), bpa.l(null, null, 15), null, szr.K(535116808, wceVar6, new vr(c7bVar, vhiVar, (byte) 20)), wceVar6, (iIntValue6 & 14) | 1600512, 18);
                    e1i e1iVarA = h1i.a(0, 0, wceVar6, 3);
                    Object objO3 = wceVar6.o0();
                    if (objO3 == pk5Var) {
                        objO3 = isg.y(h.b, wceVar6);
                        wceVar6.R0(objO3);
                    }
                    to6 to6Var = (to6) objO3;
                    WeakHashMap weakHashMap = p530.x;
                    float fA = uq50.j(wsy.a(wceVar6).o, wceVar6).a();
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    cso csoVarN = ut3.N(0.0f, 0.0f, 0.0f, fA, 7);
                    boolean zJ = wceVar6.j(c7bVar) | wceVar6.j(to6Var) | wceVar6.j(vhiVar) | wceVar6.h(function11);
                    Object objO4 = wceVar6.o0();
                    if (zJ || objO4 == pk5Var) {
                        ai aiVar = new ai((Object) c7bVar, (Object) to6Var, (Object) vhiVar, (Object) function11, (byte) 16);
                        wceVar6.R0(aiVar);
                        objO4 = aiVar;
                    }
                    p45.d(o7lVarD, e1iVarA, csoVarN, null, null, null, false, null, (Function1) objO4, wceVar6, 6, 504);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 7:
                tfg tfgVar2 = (tfg) obj8;
                kvb kvbVar = (kvb) obj9;
                vi7 vi7Var = (vi7) obj7;
                j39 j39Var = (j39) obj6;
                uhl uhlVar3 = (uhl) obj5;
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                boolean z3 = (iIntValue7 & 17) != 16;
                int i = 1 & iIntValue7;
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(i, z3)) {
                    boolean zH = wceVar7.h(j39Var);
                    Object objO5 = wceVar7.o0();
                    if (zH || objO5 == pk5Var) {
                        objO5 = new lvb(j39Var, uhlVar3, (byte) 0);
                        wceVar7.R0(objO5);
                    }
                    doj.h(tfgVar2, kvbVar, vi7Var, cn3.n0(l7lVar, (Function1) objO5), wceVar7, 0);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 8:
                List<nt20> list = (List) obj9;
                Function0 function12 = (Function0) obj8;
                Function0 function13 = (Function0) obj7;
                Function0 function14 = (Function0) obj6;
                Function0 function15 = (Function0) obj5;
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    for (nt20 nt20Var : list) {
                        boolean zH2 = wceVar8.h(function12) | wceVar8.j(nt20Var) | wceVar8.h(function13) | wceVar8.h(function14) | wceVar8.h(function15);
                        Object objO6 = wceVar8.o0();
                        if (zH2 || objO6 == pk5Var) {
                            objO6 = new n9e(function12, nt20Var, function13, function14, function15);
                            wceVar8.R0(objO6);
                        }
                        k71.b((Function0) objO6, null, false, null, null, szr.K(26017008, wceVar8, new uu1(nt20Var, (byte) 28)), wceVar8, 196608, 30);
                    }
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 9:
                Function1 function16 = (Function1) obj5;
                String str6 = (String) obj9;
                Function1 function17 = (Function1) obj8;
                Function2 function18 = (Function2) obj7;
                uhl uhlVar4 = (uhl) obj6;
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((gik) obj).getClass();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    Object[] objArr = new Object[0];
                    boolean zH3 = wceVar9.h(function16);
                    Object objO7 = wceVar9.o0();
                    if (zH3 || objO7 == pk5Var) {
                        objO7 = new dtj((byte) 1, null, function16);
                        wceVar9.R0(objO7);
                    }
                    f6j.d(objArr, (y3e) objO7, wceVar9, 0);
                    boolean zH4 = wceVar9.h(function17);
                    Object objO8 = wceVar9.o0();
                    if (zH4 || objO8 == pk5Var) {
                        objO8 = new j37(function17, uhlVar4, true ? (byte) 1 : (byte) 0);
                        wceVar9.R0(objO8);
                    }
                    wv7.h(str6, (Function2) objO8, wceVar9, 0);
                    if (function18 == null) {
                        wceVar9.F0(-1240353358);
                    } else {
                        wceVar9.F0(1761103919);
                        function18.invoke(wceVar9, 0);
                    }
                    wceVar9.w(false);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 10:
                dpm dpmVar = (dpm) obj9;
                aum aumVar = (aum) obj8;
                q5z q5zVar = (q5z) obj7;
                uhl uhlVar5 = (uhl) obj6;
                w5x w5xVar5 = (w5x) obj5;
                ek3 ek3Var = (ek3) obj;
                rk5 rk5Var10 = (rk5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ek3Var.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= ((wce) rk5Var10).h(ek3Var) ? 4 : 2;
                }
                wce wceVar10 = (wce) rk5Var10;
                if (!wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    wceVar10.w0();
                } else if (((npm) uhlVar5.getValue()).c == null || !((Boolean) w5xVar5.getValue()).booleanValue()) {
                    wceVar10.F0(1795546770);
                    wceVar10.w(false);
                } else {
                    wceVar10.F0(1795136423);
                    boolean zJ2 = wceVar10.j(aumVar);
                    Object objO9 = wceVar10.o0();
                    if (zJ2 || objO9 == pk5Var) {
                        objO9 = new ijm(1, aumVar, aum.class, "receiveMessage", "receiveMessage(Lcom/qazaqtour/navigator/statecontainer/NavigatorMessageHandler$Message;)V", 0, (byte) 12);
                        wceVar10.R0(objO9);
                    }
                    Function1 function19 = (Function1) ((dfh) objO9);
                    boolean zJ3 = wceVar10.j(q5zVar);
                    Object objO10 = wceVar10.o0();
                    if (zJ3 || objO10 == pk5Var) {
                        objO10 = new slm(q5zVar, (byte) 2);
                        wceVar10.R0(objO10);
                    }
                    bgm.c(ek3Var, dpmVar, function19, (Function1) objO10, wceVar10, iIntValue10 & 14);
                    wceVar10.w(false);
                }
                return Unit.a;
            case 11:
                bfo bfoVar = (bfo) obj9;
                Function0 function20 = (Function0) obj8;
                Function0 function21 = (Function0) obj7;
                Function0 function22 = (Function0) obj6;
                Function0 function23 = (Function0) obj5;
                rk5 rk5Var11 = (rk5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((agd) obj).getClass();
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(1 & iIntValue11, (iIntValue11 & 17) != 16)) {
                    fti.a(bfoVar, function20, wceVar11, 0);
                    fti.p(bfoVar, function21, function22, function23, wceVar11, 0);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            case 12:
                return a(obj, obj2, obj3);
            case 13:
                o7l o7lVar2 = (o7l) obj9;
                final stn stnVar = (stn) obj8;
                Function1 function24 = (Function1) obj5;
                final Function1 function25 = (Function1) obj7;
                Function0 function26 = (Function0) obj6;
                rk5 rk5Var12 = (rk5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar12 = (wce) rk5Var12;
                if (wceVar12.t0(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar12, 48);
                    int iHashCode4 = Long.hashCode(wceVar12.T);
                    q2q q2qVarP4 = wceVar12.p();
                    o7l o7lVarF4 = e78.F(wceVar12, o7lVar2);
                    jk5.j0.getClass();
                    vuh vuhVar4 = ik5.b;
                    wceVar12.J0();
                    if (wceVar12.S) {
                        wceVar12.o(vuhVar4);
                    } else {
                        wceVar12.U0();
                    }
                    h7z.f(wceVar12, x05VarA, ik5.g);
                    h7z.f(wceVar12, q2qVarP4, ik5.f);
                    h7z.b(wceVar12, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar12, ik5.k);
                    h7z.f(wceVar12, o7lVarF4, ik5.d);
                    vlf vlfVar3 = vlf.u;
                    fun funVar = stnVar.a;
                    apy apyVarF2 = dpy.f(funVar.b);
                    riy riyVar = riy.Size300;
                    zfx.b.getClass();
                    float f = y29.G;
                    vlfVar3.y(apyVarF2, ut3.J0(ut3.H0(l7lVar, f, 0.0f, 2), 0.0f, 0.0f, 0.0f, y29.E, 7), null, null, riyVar, null, null, 0, 0, null, wceVar12, 24576, 0, 1004);
                    eun eunVar = funVar.e;
                    boolean z4 = funVar.f;
                    if (eunVar != null) {
                        if (eunVar instanceof bun) {
                            wceVar12.F0(-1748928468);
                            boolean z5 = false;
                            chj.d(funVar.c, z4, function24, wceVar12, 0);
                            Integer num = ((bun) eunVar).a;
                            if (num == null) {
                                wceVar12.F0(-1748598443);
                                wceVar12.w(false);
                            } else {
                                wceVar12.F0(-1748598442);
                                int iIntValue13 = num.intValue();
                                boolean zH5 = wceVar12.h(function25) | wceVar12.j(stnVar);
                                Object objO11 = wceVar12.o0();
                                if (zH5 || objO11 == pk5Var) {
                                    z2 = false;
                                    final boolean z6 = false ? 1 : 0;
                                    Function0 function27 = new Function0() { // from class: hun
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            byte b4 = z6;
                                            stn stnVar2 = stnVar;
                                            Function1 function28 = function25;
                                            switch (b4) {
                                                case 0:
                                                    function28.invoke(stnVar2.a.a);
                                                    break;
                                                default:
                                                    function28.invoke(stnVar2.a.a);
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    wceVar12.R0(function27);
                                    obj4 = function27;
                                } else {
                                    z2 = false;
                                    obj4 = objO11;
                                }
                                chj.z(iIntValue13, (Function0) obj4, wceVar12, z2 ? 1 : 0);
                                wceVar12.w(z2);
                                Unit unit = Unit.a;
                                z5 = z2;
                            }
                            wceVar12.w(z5);
                            r7 = z5;
                        } else {
                            z = false;
                            r7 = 0;
                            r7 = 0;
                            if (eunVar instanceof dun) {
                                wceVar12.F0(-1748267920);
                                chj.d(((dun) eunVar).a, z4, function24, wceVar12, 0);
                                boolean zH6 = wceVar12.h(function25) | wceVar12.j(stnVar);
                                Object objO12 = wceVar12.o0();
                                Object obj10 = objO12;
                                if (zH6 || objO12 == pk5Var) {
                                    final byte b4 = true ? (byte) 1 : (byte) 0;
                                    Function0 function28 = new Function0() { // from class: hun
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            byte b5 = b4;
                                            stn stnVar2 = stnVar;
                                            Function1 function29 = function25;
                                            switch (b5) {
                                                case 0:
                                                    function29.invoke(stnVar2.a.a);
                                                    break;
                                                default:
                                                    function29.invoke(stnVar2.a.a);
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    wceVar12.R0(function28);
                                    obj10 = function28;
                                }
                                r7 = 0;
                                chj.z(R.string.observation_safety_show_original, (Function0) obj10, wceVar12, 0);
                                wceVar12.w(false);
                            } else if (eunVar instanceof cun) {
                                wceVar12.F0(-1747681493);
                                chj.s(function26, wceVar12, 0);
                                wceVar12.w(false);
                            } else if (eunVar instanceof aun) {
                                wceVar12.F0(-1747468244);
                                chj.q(wceVar12, 0);
                                wceVar12.w(false);
                            }
                        }
                        e78.d(wceVar12, phw.g(l7lVar, f));
                        s9j.c(wceVar12, r7);
                        wceVar12.w(true);
                    } else {
                        z = false;
                    }
                    throw yjx.p(wceVar12, 1467600473, z);
                }
                wceVar12.w0();
                return Unit.a;
            case 14:
                qt qtVar2 = (qt) obj9;
                Function1 function29 = (Function1) obj5;
                to6 to6Var2 = (to6) obj8;
                Function1 function30 = (Function1) obj7;
                uhl uhlVar6 = (uhl) obj6;
                rk5 rk5Var13 = (rk5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar13 = (wce) rk5Var13;
                if (wceVar13.t0(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    o7l o7lVarN = phw.n(l7lVar, 108.0f);
                    boolean zJ4 = wceVar13.j(to6Var2) | wceVar13.h(function30) | wceVar13.j(qtVar2);
                    Object objO13 = wceVar13.o0();
                    if (zJ4 || objO13 == pk5Var) {
                        f32Var = new f32(to6Var2, function30, qtVar2, uhlVar6, (byte) 24);
                        qtVar = qtVar2;
                        wceVar13.R0(f32Var);
                    } else {
                        f32Var = objO13;
                        qtVar = qtVar2;
                    }
                    lwi.n(o7lVarN, qtVar, function29, (Function0) f32Var, null, 0L, mwr.l, wceVar13, 12804166);
                } else {
                    wceVar13.w0();
                }
                return Unit.a;
            case 15:
                return b(obj, obj2, obj3);
            case 16:
                return c(obj, obj2, obj3);
            case 17:
                return e(obj, obj2, obj3);
            case 18:
                return f(obj, obj2, obj3);
            case 19:
                return g(obj, obj2, obj3);
            case 20:
                return h(obj, obj2, obj3);
            case 21:
                return i(obj, obj2, obj3);
            case 22:
                return j(obj, obj2, obj3);
            case 23:
                return k(obj, obj2, obj3);
            case 24:
                return l(obj, obj2, obj3);
            default:
                Function0 function31 = (Function0) obj9;
                Function0 function32 = (Function0) obj8;
                q3j q3jVar = (q3j) obj7;
                uhl uhlVar7 = (uhl) obj6;
                uhl uhlVar8 = (uhl) obj5;
                rk5 rk5Var14 = (rk5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar14 = (wce) rk5Var14;
                if (wceVar14.t0(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    vlf vlfVar4 = vlf.j;
                    x8g x8gVarC = ((vgq) uhlVar7.getValue()).c();
                    String string = ((vgq) uhlVar7.getValue()).a().b(wceVar14).toString();
                    String string2 = ((vgq) uhlVar7.getValue()).b().b(wceVar14).toString();
                    boolean zH7 = wceVar14.h(q3jVar) | wceVar14.h(function31) | wceVar14.h(function32);
                    Object objO14 = wceVar14.o0();
                    if (zH7 || objO14 == pk5Var) {
                        objO14 = new n9e(q3jVar, function31, function32, uhlVar7, uhlVar8);
                        wceVar14.R0(objO14);
                    }
                    vlfVar4.G(x8gVarC, string2, string, null, false, null, null, null, (Function0) objO14, wceVar14, 0, 248);
                } else {
                    wceVar14.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ lb(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
        this.c = obj5;
    }

    public /* synthetic */ lb(Object obj, Object obj2, Function1 function1, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = function1;
        this.f = obj3;
        this.g = obj4;
    }

    public /* synthetic */ lb(Object obj, Function1 function1, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.d = obj;
        this.c = function1;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
    }

    public /* synthetic */ lb(Function1 function1, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = function1;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
    }
}

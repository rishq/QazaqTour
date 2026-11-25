package defpackage;

import android.content.Context;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fo10 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ List c;
    public final /* synthetic */ Set d;
    public final /* synthetic */ Set e;
    public final /* synthetic */ Function1 f;

    public /* synthetic */ fo10(List list, Set set, Set set2, Function1 function1, int i) {
        this.c = list;
        this.d = set;
        this.e = set2;
        this.f = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r16v0, types: [vlf] */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v14, types: [jy9] */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.coroutines.Continuation, x8g] */
    /* JADX WARN: Type inference failed for: r5v0, types: [egc] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v19, types: [egc] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v19, types: [ry8, tfx] */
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
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ?? r17;
        tfg tfgVar;
        tfg tfgVar2;
        vlf vlfVar;
        switch (this.b) {
            case 0:
                vlf vlfVar2 = vlf.t;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ?? r5 = egc.j;
                ja3 ja3Var = jy9.l;
                h42 h42Var = al6.b;
                ?? r16 = vlf.u;
                ?? r11 = (wce) rk5Var;
                if (r11.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    r16.I(new apy("Filter Upsell Types"), null, null, null, uiy.Size150, 0, 0, null, null, null, r11, 24576, 0, 1006);
                    Object objO0 = r11.o0();
                    Object obj3 = qk5.a;
                    if (objO0 == obj3) {
                        wra entries = mp10.getEntries();
                        ArrayList arrayList = new ArrayList(jz4.q(10, entries));
                        Iterator it = entries.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new jl4(((mp10) it.next()).getDisplayName(), null));
                        }
                        objO0 = isg.c0(arrayList);
                        r11.R0(objO0);
                    }
                    tfg tfgVar3 = (tfg) objO0;
                    Set set = this.d;
                    boolean zH = r11.h(set);
                    Object objO1 = r11.o0();
                    if (zH || objO1 == obj3) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj4 : tfgVar3.b) {
                            jl4 jl4Var = (jl4) obj4;
                            wra<mp10> entries2 = mp10.getEntries();
                            if (entries2 == null || !entries2.isEmpty()) {
                                for (mp10 mp10Var : entries2) {
                                    if (Intrinsics.f(mp10Var.getDisplayName(), jl4Var.a) && set.contains(mp10Var)) {
                                        arrayList2.add(obj4);
                                    }
                                    break;
                                }
                            }
                        }
                        objO1 = isg.d0(arrayList2);
                        r11.R0(objO1);
                    }
                    bgg bggVar = (bgg) objO1;
                    zyu zyuVarL = szr.L(r11);
                    l7l l7lVar = l7l.b;
                    o7l o7lVarQ = szr.Q(l7lVar, zyuVarL, true, false);
                    idu iduVarA = hdu.a(h42Var, ja3Var, r11, 0);
                    int iHashCode = Long.hashCode(r11.T);
                    q2q q2qVarP = r11.p();
                    o7l o7lVarF = e78.F(r11, o7lVarQ);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    h7z.f(r11, iduVarA, ik5.g);
                    h7z.f(r11, q2qVarP, ik5.f);
                    h7z.b(r11, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(r11, ik5.k);
                    h7z.f(r11, o7lVarF, ik5.d);
                    Function1 function1 = this.f;
                    boolean zH2 = r11.h(function1);
                    Object objO2 = r11.o0();
                    byte b = 15;
                    if (zH2 || objO2 == obj3) {
                        objO2 = new chy(function1, b);
                        r11.R0(objO2);
                    }
                    ?? r1 = 0;
                    r5.r(tfgVar3, null, (Function1) objO2, bggVar, null, r11, 6, 38);
                    r11.w(true);
                    Set set2 = set;
                    if ((set2 instanceof Collection) && set2.isEmpty()) {
                        r11.F0(1761793078);
                        r11.w(false);
                    } else {
                        Iterator it2 = set2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                r11.F0(1761793078);
                                r11.w(false);
                            } else if (luv.b(mp10.Paywall).contains((mp10) it2.next())) {
                                r11.F0(1760004657);
                                nnx.Companion.getClass();
                                List listA = knx.a();
                                Unit unit = Unit.a;
                                boolean zH3 = r11.h(function1) | r11.j(listA);
                                Object objO3 = r11.o0();
                                if (zH3 || objO3 == obj3) {
                                    objO3 = new qh10(function1, listA, r1, (byte) 2);
                                    r11.R0(objO3);
                                }
                                isg.k(r11, unit, (Function2) objO3);
                                r16.I(new apy("Filter Feature Tier"), null, null, null, uiy.Size150, 0, 0, null, null, null, r11, 24576, 0, 1006);
                                Object objO4 = r11.o0();
                                if (objO4 == obj3) {
                                    List list = listA;
                                    ArrayList arrayList3 = new ArrayList(jz4.q(10, list));
                                    Iterator it3 = list.iterator();
                                    while (it3.hasNext()) {
                                        arrayList3.add(new jl4(go10.k((nnx) it3.next()), r1));
                                    }
                                    objO4 = isg.c0(arrayList3);
                                    r11.R0(objO4);
                                }
                                tfg tfgVar4 = (tfg) objO4;
                                Set set3 = this.e;
                                boolean zH4 = r11.h(set3);
                                Object objO5 = r11.o0();
                                if (zH4 || objO5 == obj3) {
                                    ArrayList arrayList4 = new ArrayList();
                                    ?? r6 = r5;
                                    for (Object obj5 : tfgVar4.b) {
                                        jl4 jl4Var2 = (jl4) obj5;
                                        List list2 = listA;
                                        ?? r18 = r6;
                                        if ((list2 instanceof Collection) && list2.isEmpty()) {
                                            tfgVar2 = tfgVar4;
                                        }
                                        Iterator it4 = list2.iterator();
                                        while (true) {
                                            if (!it4.hasNext()) {
                                                tfgVar2 = tfgVar4;
                                            }
                                            nnx nnxVar = (nnx) it4.next();
                                            Iterator it5 = it4;
                                            tfgVar2 = tfgVar4;
                                            if (go10.k(nnxVar).equals(jl4Var2.a) && set3.contains(nnxVar)) {
                                                arrayList4.add(obj5);
                                            }
                                            it4 = it5;
                                            tfgVar4 = tfgVar2;
                                            break;
                                            break;
                                        }
                                        break;
                                        r6 = r18;
                                        tfgVar4 = tfgVar2;
                                    }
                                    r17 = r6;
                                    tfgVar = tfgVar4;
                                    objO5 = isg.d0(arrayList4);
                                    r11.R0(objO5);
                                } else {
                                    r17 = r5;
                                    tfgVar = tfgVar4;
                                }
                                bgg bggVar2 = (bgg) objO5;
                                o7l o7lVarQ2 = szr.Q(l7lVar, szr.L(r11), true, false);
                                idu iduVarA2 = hdu.a(h42Var, ja3Var, r11, 0);
                                int iHashCode2 = Long.hashCode(r11.T);
                                q2q q2qVarP2 = r11.p();
                                o7l o7lVarF2 = e78.F(r11, o7lVarQ2);
                                jk5.j0.getClass();
                                vuh vuhVar2 = ik5.b;
                                r11.J0();
                                if (r11.S) {
                                    r11.o(vuhVar2);
                                } else {
                                    r11.U0();
                                }
                                h7z.f(r11, iduVarA2, ik5.g);
                                h7z.f(r11, q2qVarP2, ik5.f);
                                h7z.b(r11, Integer.valueOf(iHashCode2), ik5.j);
                                h7z.e(r11, ik5.k);
                                h7z.f(r11, o7lVarF2, ik5.d);
                                boolean zJ = r11.j(listA) | r11.h(function1);
                                Object objO6 = r11.o0();
                                if (zJ || objO6 == obj3) {
                                    objO6 = new x03(listA, function1);
                                    r11.R0(objO6);
                                }
                                r17.r(tfgVar, null, (Function1) objO6, bggVar2, null, r11, 6, 38);
                                r11.w(true);
                                r11.w(false);
                            } else {
                                r1 = 0;
                            }
                        }
                    }
                    Object objO7 = r11.o0();
                    if (objO7 == obj3) {
                        vlfVar = vlfVar2;
                        objO7 = b.d(Boolean.FALSE, vlfVar);
                        r11.R0(objO7);
                    } else {
                        vlfVar = vlfVar2;
                    }
                    uhl uhlVar = (uhl) objO7;
                    List list3 = this.c;
                    boolean zH5 = r11.h((Pair) CollectionsKt.firstOrNull(list3));
                    Object objO8 = r11.o0();
                    if (zH5 || objO8 == obj3) {
                        Pair pair = (Pair) CollectionsKt.firstOrNull(list3);
                        if (pair == null) {
                            pair = new Pair(null, UpsellTrigger.Generic.SettingsUpgradeCta);
                        }
                        objO8 = b.d(pair, vlfVar);
                        r11.R0(objO8);
                    }
                    uhl uhlVar2 = (uhl) objO8;
                    i1r i1rVar = (i1r) ((Pair) uhlVar2.getValue()).b;
                    UpsellTrigger upsellTrigger = (UpsellTrigger) ((Pair) uhlVar2.getValue()).c;
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    Object objO9 = r11.o0();
                    if (objO9 == obj3) {
                        objO9 = new b000(uhlVar, (byte) 9);
                        r11.R0(objO9);
                    }
                    o7l o7lVarC = androidx.compose.foundation.b.c(o7lVarE, false, null, null, (Function0) objO9, 15);
                    mx8 mx8Var = zfx.a;
                    go10.j(i1rVar, upsellTrigger, ut3.G0(yg8.n(o7lVarC, ry8.d.d(r11), bb20.k), 12.0f, 12.0f), true, r11, 3072, 0);
                    b39.b(sao.z((Context) r11.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1993531675, r11, new zgy((Object) uhlVar, (Object) list3, (Object) uhlVar2, (byte) 26)), r11, 3072, 6);
                    ?? r19 = jy9.r;
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    apy apyVar = new apy("Open Upsell");
                    boolean zH6 = r11.h(function1) | r11.h(uhlVar2);
                    Object objO10 = r11.o0();
                    if (zH6 || objO10 == obj3) {
                        objO10 = new bq5(function1, uhlVar2, (byte) 15);
                        r11.R0(objO10);
                    }
                    r19.E(apyVar, null, (Function0) objO10, o7lVarE2, null, false, false, null, null, 0, 0, r11, 3120, 4080);
                } else {
                    r11.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                go10.d(this.c, this.d, this.e, this.f, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ fo10(Set set, Function1 function1, Set set2, List list) {
        this.d = set;
        this.f = function1;
        this.e = set2;
        this.c = list;
    }
}

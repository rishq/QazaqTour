package defpackage;

import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class blm implements m7v {
    public static final blm a = new blm();
    public static final q2z b = q2z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_map;
    }

    @Override // defpackage.m7v
    public final List c() {
        List listJ = iz4.j("Navigator FlexMap Sandbox", "Navigator map layers", "FlexMap sandbox");
        wra entries = xkm.getEntries();
        ArrayList arrayList = new ArrayList(jz4.q(10, entries));
        Iterator<E> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(((xkm) it.next()).getLabel());
        }
        return CollectionsKt.s0(listJ, arrayList);
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    /* JADX WARN: Failed to calculate best type for var: r14v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 wce, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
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
    public final void e(plm plmVar, Function0 function0, rk5 rk5Var, int i) {
        l7l l7lVar;
        float f;
        plmVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1936511096);
        int i2 = i | (wceVar.j(plmVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            uhl uhlVarU = hvo.u(plmVar.l, wceVar, 0);
            l7l l7lVar2 = l7l.b;
            o7l o7lVarD = phw.d(l7lVar2, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarY = o41.Y(yg8.n(o7lVarD, py8.d.d(wceVar), bb20.k));
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarY);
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
            vlf.u.y(new apy("Navigator FlexMap Sandbox"), ut3.G0(l7lVar2, 16.0f, 8.0f), null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24624, 0, 1004);
            o7l o7lVarE = phw.e(l7lVar2, 1.0f);
            if (0.55f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            int i3 = i2 & 14;
            alm.b(plmVar, o7lVarE.d(new uvh(0.55f > Float.MAX_VALUE ? Float.MAX_VALUE : 0.55f, true)), wceVar, 8 | i3);
            qlm qlmVar = (qlm) uhlVarU.getValue();
            boolean z = i3 == 4 || wceVar.j(plmVar);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                l7lVar = l7lVar2;
                f = 1.0f;
                ijm ijmVar = new ijm(1, plmVar, plm.class, "onAction", "onAction(Lcom/alltrails/debug/drawer/toolboxes/map/navigatorsandbox/NavigatorSandboxViewModel$Action;)V", 0, (byte) 2);
                wceVar.R0(ijmVar);
                objO0 = ijmVar;
            } else {
                l7lVar = l7lVar2;
                f = 1.0f;
            }
            Function1 function1 = (Function1) ((dfh) objO0);
            o7l o7lVarE2 = phw.e(l7lVar, f);
            if (0.45f <= 0) {
                emg.a("invalid weight; must be greater than zero");
            }
            x9j.g(qlmVar, function1, function0, ut3.F0(o41.O(szr.V(o7lVarE2.d(new uvh(0.45f <= Float.MAX_VALUE ? 0.45f : Float.MAX_VALUE, true)), szr.L(wceVar), 14)), 16.0f), wceVar, (i2 << 3) & 896);
            wceVar.w(r12);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new psi((Object) this, (Object) plmVar, function0, i, (byte) 19);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Navigator FlexMap Sandbox";
    }
}

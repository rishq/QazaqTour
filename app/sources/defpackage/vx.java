package defpackage;

import androidx.compose.runtime.b;
import io.ktor.client.engine.UtilsKt;
import io.ktor.util.StringValuesKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vx implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function2 c;

    public /* synthetic */ vx(Function2 function2, byte b) {
        this.b = b;
        this.c = function2;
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
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        wce wceVar;
        byte b = this.b;
        float f = 1.0f;
        byte b2 = 2;
        byte b3 = 3;
        Function2 function2 = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    bx9 bx9Var = ka6.a;
                    long j = ((vz4) wceVar2.n(wa6.a)).a;
                    if (!((t05) wceVar2.n(u05.a)).g() ? uq50.R(j) >= 0.5d : uq50.R(j) <= 0.5d) {
                        f = 0.87f;
                    }
                    isg.b(bx9Var.a(Float.valueOf(f)), szr.K(-1654653485, wceVar2, new vx(function2, b3)), wceVar2, 56);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    bx9 bx9Var2 = ka6.a;
                    long j2 = ((vz4) wceVar3.n(wa6.a)).a;
                    isg.b(bx9Var2.a(Float.valueOf((!((t05) wceVar3.n(u05.a)).g() ? ((double) uq50.R(j2)) < 0.5d : ((double) uq50.R(j2)) > 0.5d) ? 0.6f : 0.74f)), szr.K(-2126650894, wceVar3, new vx(function2, b2)), wceVar3, 56);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 2:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var3;
                if (wceVar4.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    wmy.a(((q510) wceVar4.n(r510.b)).j, function2, wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 3:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var4;
                if (wceVar5.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    wmy.a(((q510) wceVar5.n(r510.b)).g, function2, wceVar5, 0);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 4:
                vlf vlfVar = vlf.t;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                fb20 fb20Var = fb20.n;
                wce wceVar6 = (wce) rk5Var5;
                if (wceVar6.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    Object objO0 = wceVar6.o0();
                    pk5 pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = b.d(Boolean.FALSE, vlfVar);
                        wceVar6.R0(objO0);
                    }
                    uhl uhlVar = (uhl) objO0;
                    Object objO1 = wceVar6.o0();
                    if (objO1 == pk5Var) {
                        objO1 = b.d(null, vlfVar);
                        wceVar6.R0(objO1);
                    }
                    uhl uhlVar2 = (uhl) objO1;
                    Object objO2 = wceVar6.o0();
                    if (objO2 == pk5Var) {
                        objO2 = b.d(null, vlfVar);
                        wceVar6.R0(objO2);
                    }
                    uhl uhlVar3 = (uhl) objO2;
                    byte b4 = 8;
                    if (!((Boolean) uhlVar.getValue()).booleanValue()) {
                        wceVar6.F0(-970613820);
                        Object objO3 = wceVar6.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new k9(uhlVar, (byte) 8);
                            wceVar6.R0(objO3);
                        }
                        nw4.k((Function0) objO3, wceVar6, 6);
                        wceVar6.w(false);
                        return Unit.a;
                    }
                    wceVar6.F0(-970519642);
                    wceVar6.w(false);
                    l7l l7lVar = l7l.b;
                    o7l o7lVarK = a930.k(phw.v(phw.t(l7lVar, 0.0f, 320.0f, 1), 3), 0.95f);
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarF0 = ut3.F0(yg8.n(o7lVarK, py8.d.d(wceVar6), pwt.b(8.0f)), 16.0f);
                    x05 x05VarA = v05.a(new j42(4.0f, true, new b31((byte) 25)), jy9.o, wceVar6, 6);
                    int iHashCode = Long.hashCode(wceVar6.T);
                    q2q q2qVarP = wceVar6.p();
                    o7l o7lVarF = e78.F(wceVar6, o7lVarF0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar6.J0();
                    if (wceVar6.S) {
                        wceVar6.o(vuhVar);
                    } else {
                        wceVar6.U0();
                    }
                    h7z.f(wceVar6, x05VarA, ik5.g);
                    h7z.f(wceVar6, q2qVarP, ik5.f);
                    h7z.b(wceVar6, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar6, ik5.k);
                    h7z.f(wceVar6, o7lVarF, ik5.d);
                    vlf vlfVar2 = vlf.u;
                    vlfVar2.J(new apy("Is this bandwidth level accurate?"), null, null, null, null, 0, 0, null, null, null, wceVar6, 0, 1022);
                    boolean zF = Intrinsics.f((Boolean) uhlVar2.getValue(), Boolean.TRUE);
                    Object objO4 = wceVar6.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new b03(uhlVar2, uhlVar3, (byte) 0);
                        wceVar6.R0(objO4);
                    }
                    fb20Var.u(zF, (Function0) objO4, null, false, null, null, false, yqk.a, wceVar6, 12582960, 124);
                    Boolean bool = (Boolean) uhlVar2.getValue();
                    Boolean bool2 = Boolean.FALSE;
                    boolean zF2 = Intrinsics.f(bool, bool2);
                    Object objO5 = wceVar6.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new k9(uhlVar2, (byte) 9);
                        wceVar6.R0(objO5);
                    }
                    fb20Var.u(zF2, (Function0) objO5, null, false, null, null, false, yqk.b, wceVar6, 12582960, 124);
                    if (Intrinsics.f((Boolean) uhlVar2.getValue(), bool2)) {
                        vlfVar2.I(jg3.d(wceVar6, -1171362993, "If no, why?"), null, null, null, null, 0, 0, null, null, null, wceVar6, 0, 0, 1022);
                        wceVar = wceVar6;
                        for (nhg nhgVar : nhg.getEntries()) {
                            boolean z = ((nhg) uhlVar3.getValue()) == nhgVar;
                            boolean zF3 = wceVar.f(nhgVar.ordinal());
                            Object objO6 = wceVar.o0();
                            if (zF3 || objO6 == pk5Var) {
                                objO6 = new pb(nhgVar, uhlVar3, (byte) 17);
                                wceVar.R0(objO6);
                            }
                            fb20Var.u(z, (Function0) objO6, null, false, null, null, false, szr.K(1051671673, wceVar, new r0(nhgVar, b4)), wceVar, 12582912, 124);
                        }
                        wceVar.w(false);
                    } else {
                        wceVar = wceVar6;
                        wceVar.F0(-1170919972);
                        wceVar.w(false);
                    }
                    if (Intrinsics.f((Boolean) uhlVar2.getValue(), Boolean.TRUE) || (Intrinsics.f((Boolean) uhlVar2.getValue(), Boolean.FALSE) && ((nhg) uhlVar3.getValue()) != null)) {
                        wceVar.F0(-1170749255);
                        jy9 jy9Var = jy9.r;
                        o7l o7lVarE = phw.e(l7lVar, 1.0f);
                        apy apyVar = new apy("Submit");
                        Function2 function3 = this.c;
                        boolean zH = wceVar.h(function3);
                        Object objO7 = wceVar.o0();
                        if (zH || objO7 == pk5Var) {
                            f32 f32Var = new f32(uhlVar2, function3, uhlVar3, uhlVar, (byte) 2);
                            wceVar.R0(f32Var);
                            objO7 = f32Var;
                        }
                        jy9Var.E(apyVar, null, (Function0) objO7, o7lVarE, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-1170332708);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 5:
                uhs uhsVar = (uhs) obj;
                Boolean bool3 = (Boolean) obj2;
                bool3.booleanValue();
                uhsVar.getClass();
                function2.invoke(uhsVar, bool3);
                return Unit.a;
            case 6:
                Integer num = (Integer) obj;
                num.intValue();
                j7v j7vVar = (j7v) obj2;
                j7vVar.getClass();
                function2.invoke(num, j7vVar);
                return Unit.a;
            case 7:
                return StringValuesKt.flattenForEach$lambda$6(function2, (String) obj, (List) obj2);
            default:
                return UtilsKt.mergeHeaders$lambda$2(function2, (String) obj, (List) obj2);
        }
    }
}

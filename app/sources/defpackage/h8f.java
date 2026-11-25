package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h8f implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ k8f c;

    public /* synthetic */ h8f(k8f k8fVar, byte b) {
        this.b = b;
        this.c = k8fVar;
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
        uhl uhlVarU;
        byte b = this.b;
        byte b2 = 2;
        k8f k8fVar = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-841249571, wceVar, new h8f(k8fVar, b2)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                k8fVar.r((rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                kg6 kg6Var = k8fVar.e;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (!wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    wceVar2.w0();
                } else if (kg6Var instanceof jf6) {
                    wceVar2.F0(-986982711);
                    k8fVar.q(wceVar2, 0);
                    wceVar2.w(false);
                } else if (kg6Var instanceof ig6) {
                    wceVar2.F0(-986980275);
                    k8fVar.s((ig6) kg6Var, wceVar2, 8);
                    wceVar2.w(false);
                } else if (Intrinsics.f(kg6Var, dg6.b)) {
                    wceVar2.F0(-986977684);
                    k8fVar.r(wceVar2, 0);
                    wceVar2.w(false);
                } else if (Intrinsics.f(kg6Var, jg6.b)) {
                    wceVar2.F0(-986974860);
                    k8fVar.t(wceVar2, 0);
                    wceVar2.w(false);
                } else {
                    if (!(kg6Var instanceof nf6) && !(kg6Var instanceof ff6) && !(kg6Var instanceof gf6) && !(kg6Var instanceof lf6) && !(kg6Var instanceof mf6) && !(kg6Var instanceof rf6) && !(kg6Var instanceof wf6) && !(kg6Var instanceof zf6) && !(kg6Var instanceof ag6) && !(kg6Var instanceof gg6) && !(kg6Var instanceof hg6) && !Intrinsics.f(kg6Var, of6.b) && !Intrinsics.f(kg6Var, sf6.b) && !Intrinsics.f(kg6Var, tf6.b) && !Intrinsics.f(kg6Var, hf6.b) && !Intrinsics.f(kg6Var, if6.b) && !Intrinsics.f(kg6Var, kf6.b) && !Intrinsics.f(kg6Var, pf6.b) && !Intrinsics.f(kg6Var, qf6.b) && !Intrinsics.f(kg6Var, uf6.b) && !Intrinsics.f(kg6Var, vf6.b) && !Intrinsics.f(kg6Var, xf6.b)) {
                        yf6 yf6Var = yf6.b;
                        if (!Intrinsics.f(kg6Var, yf6Var) && !Intrinsics.f(kg6Var, bg6.b) && !Intrinsics.f(kg6Var, eg6.b) && !Intrinsics.f(kg6Var, fg6.b) && !Intrinsics.f(kg6Var, yf6Var)) {
                            throw yjx.p(wceVar2, -986982742, false);
                        }
                    }
                    wceVar2.F0(-986907359);
                    wceVar2.w(false);
                }
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                k8fVar.t((rk5) obj, p45.i0(1));
                return Unit.a;
            case 4:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    c6x c6xVar = k8fVar.i;
                    if (c6xVar == null) {
                        wceVar3.F0(-1607968297);
                        wceVar3.w(false);
                        uhlVarU = null;
                    } else {
                        wceVar3.F0(-1021701270);
                        uhlVarU = hvo.u(c6xVar, wceVar3, 0);
                        wceVar3.w(false);
                    }
                    yf4 yf4Var = uhlVarU != null ? (yf4) uhlVarU.getValue() : null;
                    if (yf4Var == null) {
                        wceVar3.F0(-1021686671);
                        wceVar3.w(false);
                    } else if (yf4Var instanceof xf4) {
                        wceVar3.F0(-1607875885);
                        ArrayList arrayList = ((xf4) yf4Var).a;
                        boolean zJ = wceVar3.j(k8fVar);
                        Object objO0 = wceVar3.o0();
                        pk5 pk5Var = qk5.a;
                        if (zJ || objO0 == pk5Var) {
                            objO0 = new i8f(k8fVar, (byte) 1);
                            wceVar3.R0(objO0);
                        }
                        Function1 function1 = (Function1) objO0;
                        boolean zJ2 = wceVar3.j(k8fVar);
                        Object objO1 = wceVar3.o0();
                        if (zJ2 || objO1 == pk5Var) {
                            objO1 = new i8f(k8fVar, (byte) 2);
                            wceVar3.R0(objO1);
                        }
                        pjf.e(arrayList, function1, (Function1) objO1, null, wceVar3, 0);
                        wceVar3.w(false);
                    } else {
                        if (!(yf4Var instanceof wf4)) {
                            throw yjx.p(wceVar3, -1021702285, false);
                        }
                        wceVar3.F0(-1021686671);
                        wceVar3.w(false);
                    }
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                k8fVar.q((rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ h8f(k8f k8fVar, int i, byte b) {
        this.b = b;
        this.c = k8fVar;
    }
}

package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class eu10 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ UserDetailsFragment c;

    public /* synthetic */ eu10(UserDetailsFragment userDetailsFragment, byte b) {
        this.b = b;
        this.c = userDetailsFragment;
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
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        boolean z = false;
        UserDetailsFragment userDetailsFragment = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                kmu kmuVar = UserDetailsFragment.z;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1419354648, wceVar, new eu10(userDetailsFragment, b2)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                kmu kmuVar2 = UserDetailsFragment.z;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uhl uhlVarD0 = ut3.d0(userDetailsFragment.r, wceVar2, 0);
                    uhl uhlVarD1 = ut3.d0(userDetailsFragment.b0().M, wceVar2, 0);
                    uhl uhlVarU = hvo.u(userDetailsFragment.b0().N, wceVar2, 0);
                    boolean z2 = ((Boolean) uhlVarD0.getValue()).booleanValue() || ((u1o) uhlVarU.getValue()).c;
                    i1r i1rVar = (i1r) uhlVarD1.getValue();
                    jx10 jx10VarB0 = userDetailsFragment.b0();
                    boolean zJ = wceVar2.j(jx10VarB0);
                    Object objO0 = wceVar2.o0();
                    if (zJ || objO0 == pk5Var) {
                        js10 js10Var = new js10(0, jx10VarB0, jx10.class, "onRetryConnectionClicked", "onRetryConnectionClicked()V", 0, (byte) 6);
                        wceVar2.R0(js10Var);
                        objO0 = js10Var;
                    }
                    dfh dfhVar = ((u1o) uhlVarU.getValue()).b ? (dfh) objO0 : null;
                    boolean zJ2 = wceVar2.j(userDetailsFragment);
                    Object objO1 = wceVar2.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new hu10(userDetailsFragment, b2);
                        wceVar2.R0(objO1);
                    }
                    Function0 function0 = (Function0) objO1;
                    Function0 function1 = (Function0) dfhVar;
                    boolean zJ3 = wceVar2.j(userDetailsFragment);
                    Object objO2 = wceVar2.o0();
                    if (zJ3 || objO2 == pk5Var) {
                        objO2 = new lu10(userDetailsFragment, z ? (byte) 1 : (byte) 0);
                        wceVar2.R0(objO2);
                    }
                    tsi.h(z2, function0, l7l.b, false, i1rVar, function1, null, (Function1) objO2, wceVar2, 384, 72);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                kmu kmuVar3 = UserDetailsFragment.z;
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar3.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1891954764, wceVar3, new eu10(userDetailsFragment, (byte) 4)), wceVar3, 3072, 6);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                kmu kmuVar4 = UserDetailsFragment.z;
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar4.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-2127035285, wceVar4, new eu10(userDetailsFragment, (byte) 5)), wceVar4, 3072, 6);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 4:
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                kmu kmuVar5 = UserDetailsFragment.z;
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    s2l s2lVar = s2l.e;
                    zfx.b.getClass();
                    o7l o7lVarH0 = ut3.H0(l7l.b, y29.G, 0.0f, 2);
                    jx10 jx10VarB1 = userDetailsFragment.b0();
                    boolean zJ4 = wceVar5.j(jx10VarB1);
                    Object objO3 = wceVar5.o0();
                    if (zJ4 || objO3 == pk5Var) {
                        objO3 = new js10(0, jx10VarB1, jx10.class, "onNullStateCTAClicked", "onNullStateCTAClicked()V", 0, (byte) 7);
                        wceVar5.R0(objO3);
                    }
                    s2lVar.x(384, wceVar5, o7lVarH0, (Function0) ((dfh) objO3));
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 5:
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                kmu kmuVar6 = UserDetailsFragment.z;
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    t5a t5aVar = userDetailsFragment.f;
                    if (t5aVar == null) {
                        Intrinsics.l("embeddedUpsellDependencies");
                        throw null;
                    }
                    c6a.a(t5aVar, null, nn1.h, wceVar6, 384, 2);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 6:
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar7.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1325335455, wceVar7, new eu10(userDetailsFragment, (byte) 7)), wceVar7, 3072, 6);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 7:
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(1 & iIntValue8, (iIntValue8 & 3) != 2)) {
                    kmu kmuVar7 = UserDetailsFragment.z;
                    uhl uhlVarD2 = ut3.d0(userDetailsFragment.b0().P, wceVar8, 0);
                    fgj fgjVar = (fgj) ut3.d0(userDetailsFragment.b0().O, wceVar8, 0).getValue();
                    if (fgjVar == null) {
                        wceVar8.F0(-565546118);
                        wceVar8.w(false);
                    } else {
                        wceVar8.F0(-565546117);
                        if (((Boolean) uhlVarD2.getValue()).booleanValue()) {
                            wceVar8.F0(-644474344);
                            vtk vtkVar = new vtk(mnx.INSTANCE, new apy("Explore your Plus membership"), null);
                            jx10 jx10VarB2 = userDetailsFragment.b0();
                            boolean zJ5 = wceVar8.j(jx10VarB2);
                            Object objO4 = wceVar8.o0();
                            if (zJ5 || objO4 == pk5Var) {
                                nu00 nu00Var = new nu00(1, jx10VarB2, jx10.class, "onMemberBenefitsAction", "onMemberBenefitsAction(Lcom/alltrails/user/profile/ui/MemberBenefitsAction;)V", 0, (byte) 20);
                                wceVar8.R0(nu00Var);
                                objO4 = nu00Var;
                            }
                            iaj.n(vtkVar, fgjVar, (Function1) ((dfh) objO4), wceVar8, 8);
                            wceVar8.w(false);
                        } else {
                            wceVar8.F0(-643868387);
                            jx10 jx10VarB3 = userDetailsFragment.b0();
                            boolean zJ6 = wceVar8.j(jx10VarB3);
                            Object objO5 = wceVar8.o0();
                            if (zJ6 || objO5 == pk5Var) {
                                nu00 nu00Var2 = new nu00(1, jx10VarB3, jx10.class, "onMemberBenefitsAction", "onMemberBenefitsAction(Lcom/alltrails/user/profile/ui/MemberBenefitsAction;)V", 0, (byte) 21);
                                wceVar8.R0(nu00Var2);
                                objO5 = nu00Var2;
                            }
                            egj.j(fgjVar, (Function1) ((dfh) objO5), wceVar8, 0);
                            wceVar8.w(false);
                        }
                        wceVar8.w(false);
                    }
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            default:
                Uri uri = (Uri) obj;
                Intent intent = (Intent) obj2;
                uri.getClass();
                intent.getClass();
                userDetailsFragment.w = uri;
                userDetailsFragment.y.a(intent, null);
                return Unit.a;
        }
    }
}

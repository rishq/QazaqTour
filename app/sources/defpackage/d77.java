package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.custom.route.details.ui.CustomRouteDetailsActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d77 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CustomRouteDetailsActivity c;

    public /* synthetic */ d77(CustomRouteDetailsActivity customRouteDetailsActivity, byte b) {
        this.b = b;
        this.c = customRouteDetailsActivity;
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
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = CustomRouteDetailsActivity.z;
                byte b = 1;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(167766228, wceVar, new d77(this.c, b)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = CustomRouteDetailsActivity.z;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    CustomRouteDetailsActivity customRouteDetailsActivity = this.c;
                    uhl uhlVarU = hvo.u(customRouteDetailsActivity.v().E, wceVar2, 0);
                    uhl uhlVarU2 = hvo.u((g1s) customRouteDetailsActivity.v().d.c, wceVar2, 0);
                    uhl uhlVarU3 = hvo.u(customRouteDetailsActivity.v().e.c, wceVar2, 0);
                    uhl uhlVarU4 = hvo.u(customRouteDetailsActivity.v().c.b, wceVar2, 0);
                    uhl uhlVarU5 = hvo.u(customRouteDetailsActivity.v().N, wceVar2, 0);
                    uhl uhlVarU6 = hvo.u(customRouteDetailsActivity.v().K, wceVar2, 0);
                    uhl uhlVarU7 = hvo.u(customRouteDetailsActivity.v().L, wceVar2, 0);
                    uhl uhlVarU8 = hvo.u((g1s) customRouteDetailsActivity.v().h.e, wceVar2, 0);
                    uhl uhlVarU9 = hvo.u((g1s) customRouteDetailsActivity.v().i.e, wceVar2, 0);
                    uhl uhlVarU10 = hvo.u(customRouteDetailsActivity.v().g.d, wceVar2, 0);
                    uhl uhlVarU11 = hvo.u(customRouteDetailsActivity.v().F, wceVar2, 0);
                    Object objO0 = wceVar2.o0();
                    pk5 pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = customRouteDetailsActivity.v();
                        wceVar2.R0(objO0);
                    }
                    ka7 ka7Var = (ka7) objO0;
                    o7l o7lVarD = phw.d(l7l.b, 1.0f);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarD);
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
                    bx9 bx9Var = biw.a;
                    vlf.c.s(false, szr.K(1625056313, wceVar2, new rq((Object) ka7Var, (Object) uhlVarU2, (Object) uhlVarU4, (Object) uhlVarU8, (Object) uhlVarU9, (Object) uhlVarU10, (Object) uhlVarU5, (Object) uhlVarU6, (Object) uhlVarU7, (byte) 1)), wceVar2, 48, 1);
                    y0k y0kVar = (y0k) uhlVarU3.getValue();
                    ka7 ka7VarV = customRouteDetailsActivity.v();
                    boolean zJ = wceVar2.j(ka7VarV);
                    Object objO1 = wceVar2.o0();
                    if (zJ || objO1 == pk5Var) {
                        objO1 = new jy6(0, ka7VarV, ka7.class, "clearMapLayerDownloadDialog", "clearMapLayerDownloadDialog()V", 0, (byte) 18);
                        wceVar2.R0(objO1);
                    }
                    c8j.b(y0kVar, (Function0) ((dfh) objO1), wceVar2, 0);
                    j740.g(((ra7) uhlVarU.getValue()).a, null, bpa.f(null, 3), bpa.g(null, 3), null, uf30.a, wceVar2, 200064, 18);
                    customRouteDetailsActivity.s((ra7) uhlVarU.getValue(), ka7Var, wceVar2, 64);
                    customRouteDetailsActivity.t(((ra7) uhlVarU.getValue()).c, ((ra7) uhlVarU.getValue()).d, (u1o) uhlVarU11.getValue(), ka7Var, wceVar2, 32774);
                    vox voxVar = ((ra7) uhlVarU.getValue()).e;
                    boolean zJ2 = wceVar2.j(ka7Var);
                    Object objO2 = wceVar2.o0();
                    if (zJ2 || objO2 == pk5Var) {
                        objO2 = new ft4(1, ka7Var, t77.class, "onSaveTrailSuggestion", "onSaveTrailSuggestion(Ljava/lang/String;)V", 0, (byte) 20);
                        wceVar2.R0(objO2);
                    }
                    Function1 function1 = (Function1) ((dfh) objO2);
                    boolean zJ3 = wceVar2.j(ka7Var);
                    Object objO3 = wceVar2.o0();
                    if (zJ3 || objO3 == pk5Var) {
                        objO3 = new jy6(0, ka7Var, t77.class, "onDismissTrailSuggestionDialog", "onDismissTrailSuggestionDialog()V", 0, (byte) 19);
                        wceVar2.R0(objO3);
                    }
                    p2j.u(voxVar, function1, (Function0) ((dfh) objO3), wceVar2, 0);
                    i6r i6rVar = (i6r) uhlVarU10.getValue();
                    boolean zJ4 = wceVar2.j(ka7Var);
                    Object objO4 = wceVar2.o0();
                    if (zJ4 || objO4 == pk5Var) {
                        objO4 = new ft4(1, ka7Var, t77.class, "onSavePrivacyLevelCtaClick", "onSavePrivacyLevelCtaClick(Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceLevel;)V", 0, (byte) 21);
                        wceVar2.R0(objO4);
                    }
                    Function1 function2 = (Function1) ((dfh) objO4);
                    boolean zJ5 = wceVar2.j(ka7Var);
                    Object objO5 = wceVar2.o0();
                    if (zJ5 || objO5 == pk5Var) {
                        objO5 = new jy6(0, ka7Var, t77.class, "onDismissPrivacyLevelBottomSheet", "onDismissPrivacyLevelBottomSheet()V", 0, (byte) 20);
                        wceVar2.R0(objO5);
                    }
                    fti.q(i6rVar, function2, (Function0) ((dfh) objO5), null, wceVar2, 8);
                    customRouteDetailsActivity.u(((ra7) uhlVarU.getValue()).f, ka7Var, wceVar2, 64);
                    bti.u((blv) customRouteDetailsActivity.q.getValue(), null, null, null, wceVar2, 8, 14);
                    isi.E((vjv) customRouteDetailsActivity.r.getValue(), (nz5) customRouteDetailsActivity.s.getValue(), null, null, null, wceVar2, 72, 28);
                    ml6.k((fs6) customRouteDetailsActivity.t.getValue(), null, wceVar2, 8);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}

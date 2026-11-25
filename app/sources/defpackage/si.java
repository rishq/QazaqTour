package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.ui.activityMap.ActivityMapActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class si implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ActivityMapActivity c;

    public /* synthetic */ si(ActivityMapActivity activityMapActivity, byte b) {
        this.b = b;
        this.c = activityMapActivity;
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
        byte b = 1;
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = ActivityMapActivity.w;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(805097880, wceVar, new si(this.c, b)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = ActivityMapActivity.w;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    chg chgVar = chg.m;
                    o7l o7lVarD = phw.d(l7l.b, 1.0f);
                    ActivityMapActivity activityMapActivity = this.c;
                    Bundle extras = activityMapActivity.getIntent().getExtras();
                    i60 i60VarH = activityMapActivity.H();
                    uad uadVar = (uad) activityMapActivity.u.getValue();
                    tki tkiVar = (tki) activityMapActivity.v.getValue();
                    boolean zJ = wceVar2.j(activityMapActivity);
                    Object objO0 = wceVar2.o0();
                    pk5 pk5Var = qk5.a;
                    if (zJ || objO0 == pk5Var) {
                        z0 z0Var = new z0(1, activityMapActivity, ActivityMapActivity.class, "showMapOptionsFragment", "showMapOptionsFragment(Lcom/qazaqtour/flexmap/ui/FlexmapContract$EventEmitter$FlexMapEvent$OnShowMapOptionsEvent;)V", 0, (byte) 3);
                        wceVar2.R0(z0Var);
                        objO0 = z0Var;
                    }
                    Function1 function1 = (Function1) ((dfh) objO0);
                    boolean zJ2 = wceVar2.j(activityMapActivity);
                    Object objO1 = wceVar2.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new u8(activityMapActivity, (byte) 4);
                        wceVar2.R0(objO1);
                    }
                    int i3 = uad.t;
                    chgVar.i(extras, i60VarH, function1, (Function0) objO1, o7lVarD, null, uadVar, tkiVar, wceVar2, 119562304, 32);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}

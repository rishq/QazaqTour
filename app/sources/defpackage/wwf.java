package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wwf extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ HomepageActivity i;
    public final /* synthetic */ Bundle j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wwf(HomepageActivity homepageActivity, Bundle bundle, Continuation continuation) {
        super(2, continuation);
        this.i = homepageActivity;
        this.j = bundle;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new wwf(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((wwf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        HomepageActivity homepageActivity = this.i;
        if (!z) {
            hzg.W(obj);
            Intent intent = homepageActivity.getIntent();
            intent.getClass();
            int intExtra = intent.getIntExtra("StartupDelayedUpsellKey", -1);
            v4x v4xVar = intExtra > -1 ? v4x.values()[intExtra] : null;
            homepageActivity.getIntent().removeExtra("StartupDelayedUpsellKey");
            if (v4xVar != null && this.j == null) {
                long jM651getDelayUwyO8pc = v4xVar.m651getDelayUwyO8pc();
                this.h = true;
                if (cn1.J(jM651getDelayUwyO8pc, this) == vo6Var) {
                    return vo6Var;
                }
            }
            return Unit.a;
        }
        if (!z) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        UpsellTrigger.Generic generic = UpsellTrigger.Generic.PostAuth;
        int i = HomepageActivity.O1;
        y.h("HomepageActivity", "ActivityUtil.showDelayedPlusUpgrade");
        Object value = homepageActivity.B.getValue();
        value.getClass();
        ((car) ((baw) value)).c(homepageActivity, generic, null);
        return Unit.a;
    }
}

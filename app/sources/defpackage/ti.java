package defpackage;

import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.activityMap.ActivityMapActivity;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.model.MapIdentifier;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ti extends lwx implements Function2 {
    public final /* synthetic */ ActivityMapActivity h;
    public final /* synthetic */ MapIdentifier i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti(ActivityMapActivity activityMapActivity, MapIdentifier mapIdentifier, Continuation continuation) {
        super(2, continuation);
        this.h = activityMapActivity;
        this.i = mapIdentifier;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new ti(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ti) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        ActivityMapActivity activityMapActivity = this.h;
        da2 da2Var = activityMapActivity.s;
        if (da2Var == null) {
            Intrinsics.l("downloadDefaultLayerUseCase");
            throw null;
        }
        y supportFragmentManager = activityMapActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        da2Var.c("OutdoorLensActivity", this.i, activityMapActivity, supportFragmentManager, activityMapActivity, UpsellTrigger.Feature.Paywall.MapLayerSheetDownloadLayer, activityMapActivity, new au1((byte) 6), (896 & 256) != 0 ? new y92((byte) 2) : null);
        return Unit.a;
    }
}

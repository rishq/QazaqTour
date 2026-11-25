package defpackage;

import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.observations.ObservationsActivity;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.model.MapIdentifier;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jvn extends lwx implements Function2 {
    public final /* synthetic */ ObservationsActivity h;
    public final /* synthetic */ MapIdentifier i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jvn(ObservationsActivity observationsActivity, MapIdentifier mapIdentifier, Continuation continuation) {
        super(2, continuation);
        this.h = observationsActivity;
        this.i = mapIdentifier;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new jvn(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((jvn) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        ObservationsActivity observationsActivity = this.h;
        da2 da2Var = observationsActivity.r;
        if (da2Var == null) {
            Intrinsics.l("attemptDefaultLayerDownloadUseCase");
            throw null;
        }
        y supportFragmentManager = observationsActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        ObservationsActivity observationsActivity2 = this.h;
        da2Var.a(this.i, observationsActivity, supportFragmentManager, observationsActivity2, new ymg(observationsActivity2, (byte) 10), UpsellTrigger.Feature.Paywall.ObservationResultPageTrailCardDownload, new au1((byte) 5), (320 & 128) != 0 ? new y92((byte) 1) : new hvn(observationsActivity2, (byte) 3));
        return Unit.a;
    }
}

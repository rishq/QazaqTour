package defpackage;

import androidx.fragment.app.y;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.model.MapIdentifier;
import com.alltrails.outdoor.lens.ui.OutdoorLensActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gdo extends lwx implements Function2 {
    public final /* synthetic */ OutdoorLensActivity h;
    public final /* synthetic */ MapIdentifier i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gdo(OutdoorLensActivity outdoorLensActivity, MapIdentifier mapIdentifier, Continuation continuation) {
        super(2, continuation);
        this.h = outdoorLensActivity;
        this.i = mapIdentifier;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new gdo(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((gdo) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        int i = OutdoorLensActivity.t;
        OutdoorLensActivity outdoorLensActivity = this.h;
        da2 da2Var = (da2) outdoorLensActivity.e.getValue();
        y supportFragmentManager = outdoorLensActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        UpsellTrigger.Feature.Paywall paywall = UpsellTrigger.Feature.Paywall.OutdoorLensScreenMapDownload;
        MapIdentifier mapIdentifier = this.i;
        OutdoorLensActivity outdoorLensActivity2 = this.h;
        da2Var.c("OutdoorLensActivity", mapIdentifier, outdoorLensActivity, supportFragmentManager, outdoorLensActivity2, paywall, outdoorLensActivity2, new au1((byte) 6), (896 & 256) != 0 ? new y92((byte) 2) : null);
        return Unit.a;
    }
}

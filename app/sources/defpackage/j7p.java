package defpackage;

import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.parks.ParkDetailsActivity;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.model.MapIdentifier;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j7p extends lwx implements Function2 {
    public final /* synthetic */ ParkDetailsActivity h;
    public final /* synthetic */ s8p i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7p(ParkDetailsActivity parkDetailsActivity, s8p s8pVar, Continuation continuation) {
        super(2, continuation);
        this.h = parkDetailsActivity;
        this.i = s8pVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new j7p(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((j7p) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        ParkDetailsActivity parkDetailsActivity = this.h;
        da2 da2Var = parkDetailsActivity.r;
        if (da2Var == null) {
            Intrinsics.l("attemptDefaultLayerDownloadUseCase");
            throw null;
        }
        s8p s8pVar = this.i;
        long j = s8pVar.a;
        b40.a aVar = s8pVar.c;
        Long l = aVar != null ? new Long(aVar.m28unboximpl()) : null;
        b40.c cVar = s8pVar.b;
        MapIdentifier mapIdentifier = new MapIdentifier(l, cVar != null ? new Long(cVar.m35unboximpl()) : null, new Long(j), null, 8, null);
        y supportFragmentManager = parkDetailsActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        da2Var.a(mapIdentifier, parkDetailsActivity, supportFragmentManager, parkDetailsActivity, new yuf(parkDetailsActivity, (byte) 12), UpsellTrigger.Feature.Paywall.ParkDetailsPageTrailCardDownload, new au1((byte) 5), (320 & 128) != 0 ? new y92((byte) 1) : new egn((Object) parkDetailsActivity, (byte) 12));
        return Unit.a;
    }
}

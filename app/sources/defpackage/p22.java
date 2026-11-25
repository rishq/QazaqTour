package defpackage;

import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.areas.AreaTrailListActivity;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.model.MapIdentifier;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p22 extends lwx implements Function2 {
    public final /* synthetic */ AreaTrailListActivity h;
    public final /* synthetic */ p32 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p22(AreaTrailListActivity areaTrailListActivity, p32 p32Var, Continuation continuation) {
        super(2, continuation);
        this.h = areaTrailListActivity;
        this.i = p32Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new p22(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((p22) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        AreaTrailListActivity areaTrailListActivity = this.h;
        da2 da2Var = areaTrailListActivity.r;
        if (da2Var == null) {
            Intrinsics.l("attemptDefaultLayerDownloadUseCase");
            throw null;
        }
        p32 p32Var = this.i;
        long j = p32Var.a;
        b40.a aVar = p32Var.c;
        Long l = aVar != null ? new Long(aVar.m28unboximpl()) : null;
        b40.c cVar = p32Var.b;
        MapIdentifier mapIdentifier = new MapIdentifier(l, cVar != null ? new Long(cVar.m35unboximpl()) : null, new Long(j), null, 8, null);
        y supportFragmentManager = areaTrailListActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        da2Var.a(mapIdentifier, areaTrailListActivity, supportFragmentManager, areaTrailListActivity, new n030((Object) areaTrailListActivity), new UpsellTrigger.Feature.PaywallWithParams.MapViewDownloadCta(new v30(p32Var.a)), new au1((byte) 5), (320 & 128) != 0 ? new y92((byte) 1) : new w1(areaTrailListActivity, (byte) 14));
        return Unit.a;
    }
}

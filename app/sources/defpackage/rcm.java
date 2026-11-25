package defpackage;

import android.app.Activity;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rcm implements add {
    public final /* synthetic */ aum b;
    public final /* synthetic */ Activity c;

    public rcm(aum aumVar, Activity activity) {
        this.b = aumVar;
        this.c = activity;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        ((Boolean) obj).getClass();
        b110 b110Var = b110.b;
        aum aumVar = this.b;
        aumVar.R(b110Var);
        shj.X(aumVar, this.c, null, new UpsellTrigger.Feature.PaywallWithParams.RouteDirectionsEndOfActivityCta(3, null));
        return Unit.a;
    }
}

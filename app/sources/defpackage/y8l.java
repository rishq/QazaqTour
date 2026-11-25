package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y8l {
    public final ofy a;

    public y8l(ofy ofyVar) {
        ofyVar.getClass();
        this.a = ofyVar;
    }

    public final void a(UpsellTrigger upsellTrigger, onx onxVar) {
        upsellTrigger.getClass();
        onxVar.getClass();
        tfj.j(this.a.a(), qfj.ERROR, "ModularUpsellPerformanceLogger", "upsell_unable_to_upgrade_error", null, sjk.e(new Pair("upsell_trigger", upsellTrigger.toString()), new Pair("user_tier", onxVar.toString())), luv.b(pfj.a), 8);
    }
}

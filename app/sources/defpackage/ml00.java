package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.model.filter.Filter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ml00 extends kw2 {
    public ml00() {
        super("visitor_usage", R.string.fragment_trail_search_filter_trail_traffic_label);
    }

    @Override // defpackage.kw2
    public final Filter a(Filter filter, vzc vzcVar) {
        filter.getClass();
        vzcVar.getClass();
        ArrayList arrayListO0 = CollectionsKt.O0(filter.getTrailTraffic());
        hj30.G(Filter.Traffic.valueOf(vzcVar.b()), arrayListO0);
        j(Filter.copy$default(filter, null, null, false, null, null, null, null, null, null, null, null, null, null, arrayListO0, null, null, null, null, null, null, null, null, null, false, false, 33546239, null));
        return this.c;
    }

    @Override // defpackage.kw2
    public final Filter b(Filter filter) {
        filter.getClass();
        return Filter.copy$default(filter, null, null, false, null, null, null, null, null, null, null, null, null, null, y9a.b, null, null, null, null, null, null, null, null, null, false, false, 33546239, null);
    }

    @Override // defpackage.kw2
    public final List d() {
        return iz4.j(new mfz("Light", R.string.trail_traffic_not_very_busy), new mfz("Moderate", R.string.trail_traffic_somewhat_busy), new mfz("Heavy", R.string.trail_traffic_busy));
    }

    @Override // defpackage.kw2
    public final boolean f() {
        return false;
    }

    @Override // defpackage.kw2
    public final qzc h() {
        return qzc.MULTI_SELECT;
    }

    @Override // defpackage.kw2
    public final g1d i() {
        return g1d.TRAIL_TRAFFIC;
    }
}

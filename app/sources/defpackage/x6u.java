package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.model.filter.Filter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x6u extends kw2 {
    public x6u() {
        super("route_type", R.string.fragment_trail_search_filter_route_type_label);
    }

    @Override // defpackage.kw2
    public final Filter a(Filter filter, vzc vzcVar) {
        filter.getClass();
        vzcVar.getClass();
        ArrayList arrayListO0 = CollectionsKt.O0(filter.getRouteTypes());
        hj30.G(Filter.RouteType.valueOf(vzcVar.b()), arrayListO0);
        j(Filter.copy$default(filter, null, null, false, null, null, null, null, null, null, null, null, null, arrayListO0, null, null, null, null, null, null, null, null, null, null, false, false, 33550335, null));
        return this.c;
    }

    @Override // defpackage.kw2
    public final Filter b(Filter filter) {
        filter.getClass();
        return Filter.copy$default(filter, null, null, false, null, null, null, null, null, null, null, null, null, y9a.b, null, null, null, null, null, null, null, null, null, null, false, false, 33550335, null);
    }

    @Override // defpackage.kw2
    public final List d() {
        return iz4.j(new y6u("PointToPoint", R.string.route_type_point_to_point), new y6u("OutAndBack", R.string.route_type_out_amp_back), new y6u("Loop", R.string.route_type_loop));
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
        return g1d.ROUTE_TYPE;
    }
}

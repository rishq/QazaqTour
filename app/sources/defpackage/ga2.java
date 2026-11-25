package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.model.filter.Filter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ga2 extends kw2 {
    public ga2() {
        super("features", R.string.attractions);
    }

    @Override // defpackage.kw2
    public final Filter a(Filter filter, vzc vzcVar) {
        filter.getClass();
        vzcVar.getClass();
        ArrayList arrayListO0 = CollectionsKt.O0(filter.getFeatureUids());
        hj30.G(vzcVar.b(), arrayListO0);
        j(Filter.copy$default(filter, null, null, false, null, null, null, null, null, null, null, arrayListO0, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33553407, null));
        return this.c;
    }

    @Override // defpackage.kw2
    public final Filter b(Filter filter) {
        filter.getClass();
        return Filter.copy$default(filter, null, null, false, null, null, null, null, null, null, null, y9a.b, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33553407, null);
    }

    @Override // defpackage.kw2
    public final List d() {
        return iz4.j(new fa2(Filter.AttractionType.Views.getId(), R.string.views), new fa2(Filter.AttractionType.Forest.getId(), R.string.forest), new fa2(Filter.AttractionType.WildFlowers.getId(), R.string.wild_flowers), new fa2(Filter.AttractionType.Lake.getId(), R.string.lake), new fa2(Filter.AttractionType.River.getId(), R.string.river), new fa2(Filter.AttractionType.Waterfall.getId(), R.string.waterfall), new fa2(Filter.AttractionType.Wildlife.getId(), R.string.wildlife), new fa2(Filter.AttractionType.Beach.getId(), R.string.beach), new fa2(Filter.AttractionType.Cave.getId(), R.string.cave), new fa2(Filter.AttractionType.HotSprings.getId(), R.string.hot_springs), new fa2(Filter.AttractionType.HistoricSite.getId(), R.string.historic_site), new fa2(Filter.AttractionType.RailsTrails.getId(), R.string.rail_trails), new fa2(Filter.AttractionType.Event.getId(), R.string.event), new fa2(Filter.AttractionType.CityWalk.getId(), R.string.city_walk), new fa2(Filter.AttractionType.PubCrawl.getId(), R.string.pub_walk));
    }

    @Override // defpackage.kw2
    public final qzc h() {
        return qzc.MULTI_SELECT;
    }

    @Override // defpackage.kw2
    public final g1d i() {
        return g1d.ATTRACTIONS;
    }
}

package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.model.filter.Filter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tpx extends kw2 {
    public tpx() {
        super("features", R.string.who_can_access);
    }

    @Override // defpackage.kw2
    public final Filter a(Filter filter, vzc vzcVar) {
        filter.getClass();
        vzcVar.getClass();
        ArrayList arrayListO0 = CollectionsKt.O0(filter.getSuitabilityUids());
        hj30.G(vzcVar.b(), arrayListO0);
        j(Filter.copy$default(filter, null, null, false, null, null, null, null, null, null, null, null, arrayListO0, null, null, null, null, null, null, null, null, null, null, null, false, false, 33552383, null));
        return this.c;
    }

    @Override // defpackage.kw2
    public final Filter b(Filter filter) {
        filter.getClass();
        return Filter.copy$default(filter, null, null, false, null, null, null, null, null, null, null, null, y9a.b, null, null, null, null, null, null, null, null, null, null, null, false, false, 33552383, null);
    }

    @Override // defpackage.kw2
    public final List d() {
        return iz4.j(new upx(Filter.SuitabilityType.Dogs.getId(), R.string.dogs), new upx(Filter.SuitabilityType.Kids.getId(), R.string.kids), new upx(Filter.SuitabilityType.Ada.getId(), R.string.ada, wzc.a), new upx(Filter.SuitabilityType.Strollers.getId(), R.string.strollers), new upx(Filter.SuitabilityType.Paved.getId(), R.string.paved), new upx(Filter.SuitabilityType.PartiallyPaved.getId(), R.string.partially_paved));
    }

    @Override // defpackage.kw2
    public final qzc h() {
        return qzc.MULTI_SELECT;
    }

    @Override // defpackage.kw2
    public final g1d i() {
        return g1d.SUITABILITY;
    }
}

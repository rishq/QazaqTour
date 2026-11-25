package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.model.filter.Filter;
import com.alltrails.model.filter.RangeFilter;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h0a extends gxr {
    public h0a(boolean z) {
        super("elevation_gain", R.string.elevation_gain_label, z);
    }

    @Override // defpackage.kw2
    public final Filter a(Filter filter, vzc vzcVar) {
        filter.getClass();
        vzcVar.getClass();
        xiw xiwVar = (xiw) vzcVar;
        RangeFilter rangeFilterX = x(xiwVar);
        if (xiwVar.g()) {
            rangeFilterX = null;
        }
        j(Filter.copy$default(filter, null, null, false, null, rangeFilterX, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554415, null));
        return this.c;
    }

    @Override // defpackage.kw2
    public final Filter b(Filter filter) {
        filter.getClass();
        return Filter.copy$default(filter, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554415, null);
    }

    @Override // defpackage.kw2
    public final List d() {
        return a.c(new i0a(this.g, (g3a) v()));
    }

    @Override // defpackage.kw2
    public final g1d i() {
        return g1d.ELEVATION_GAIN;
    }

    @Override // defpackage.gxr
    public final int q() {
        Double dP = p();
        if (dP != null) {
            return k(dP.doubleValue());
        }
        return 14;
    }

    @Override // defpackage.gxr
    public final int u() {
        Double dT = t();
        if (dT != null) {
            return k(dT.doubleValue());
        }
        return 0;
    }
}

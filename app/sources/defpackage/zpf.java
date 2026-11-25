package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.model.filter.Filter;
import com.qazaqtour.model.filter.RangeFilter;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zpf extends gxr {
    public zpf(boolean z) {
        super("highest_point", R.string.highest_point_label, z);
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
        j(Filter.copy$default(filter, null, null, false, null, null, rangeFilterX, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554399, null));
        return this.c;
    }

    @Override // defpackage.kw2
    public final Filter b(Filter filter) {
        filter.getClass();
        return Filter.copy$default(filter, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554399, null);
    }

    @Override // defpackage.kw2
    public final List d() {
        return a.c(new aqf(this.g, r(), (bqf) v()));
    }

    @Override // defpackage.kw2
    public final g1d i() {
        return g1d.HIGHEST_POINT;
    }

    @Override // defpackage.gxr
    public final double l(double d) {
        return this.g ? d : n3l.h(d);
    }

    @Override // defpackage.gxr
    public final double n(double d) {
        return this.g ? d : d / 3.280839895d;
    }

    @Override // defpackage.gxr
    public final Double p() {
        RangeFilter highestPoint = this.c.getHighestPoint();
        if (highestPoint != null) {
            return highestPoint.getMax();
        }
        return null;
    }

    @Override // defpackage.gxr
    public final int q() {
        Double dP = p();
        return dP != null ? k(dP.doubleValue()) : r();
    }

    @Override // defpackage.gxr
    public final int r() {
        return this.g ? 15 : 30;
    }

    @Override // defpackage.gxr
    public final Double t() {
        RangeFilter highestPoint = this.c.getHighestPoint();
        if (highestPoint != null) {
            return highestPoint.getMin();
        }
        return null;
    }

    @Override // defpackage.gxr
    public final int u() {
        Double dT = t();
        if (dT != null) {
            return k(dT.doubleValue());
        }
        return 0;
    }

    @Override // defpackage.gxr
    public final sjw v() {
        return this.g ? bqf.b : bqf.c;
    }
}

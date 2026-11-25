package defpackage;

import com.alltrails.model.filter.Filter;
import com.alltrails.model.filter.RangeFilter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class xiw extends vzc {
    public int c;
    public int d;

    @Override // defpackage.vzc
    public final boolean c(Filter filter) {
        RangeFilter rangeFilterD = d(filter);
        if ((rangeFilterD != null ? rangeFilterD.getMin() : null) != null) {
            return true;
        }
        RangeFilter rangeFilterD2 = d(filter);
        return (rangeFilterD2 != null ? rangeFilterD2.getMax() : null) != null;
    }

    public RangeFilter d(Filter filter) {
        if (filter != null) {
            return filter.getElevationGain();
        }
        return null;
    }

    public int e() {
        return 14;
    }

    public int f() {
        return 0;
    }

    public final boolean g() {
        return this.c == f() && this.d == e();
    }
}

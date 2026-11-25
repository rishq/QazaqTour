package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.model.filter.Filter;
import com.qazaqtour.model.filter.RangeFilter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class aqf extends xiw {
    public final boolean e;
    public final int f;
    public final bqf g;

    public aqf(boolean z, int i, bqf bqfVar) {
        super("HighestPointFilterField", R.string.highest_point_label);
        this.e = z;
        this.f = i;
        this.g = bqfVar;
    }

    @Override // defpackage.vzc
    public final int a() {
        return R.string.highest_point_label;
    }

    @Override // defpackage.xiw
    public final RangeFilter d(Filter filter) {
        if (filter != null) {
            return filter.getHighestPoint();
        }
        return null;
    }

    @Override // defpackage.xiw
    public final int e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof aqf) {
            aqf aqfVar = (aqf) obj;
            return this.e == aqfVar.e && this.f == aqfVar.f && this.g == aqfVar.g;
        }
        return false;
    }

    @Override // defpackage.xiw
    public final int f() {
        return 0;
    }

    public final int hashCode() {
        return this.g.hashCode() + d6e.a(this.f, d6e.a(0, jg3.b(Integer.hashCode(R.string.highest_point_label) * 31, 31, this.e), 31), 31);
    }

    public final String toString() {
        return "HighestPointFilterField(stringResId=" + R.string.highest_point_label + ", isMetric=" + this.e + ", lowestAllowedSliderValue=0, highestAllowedSliderValue=" + this.f + ", transformer=" + this.g + ")";
    }
}

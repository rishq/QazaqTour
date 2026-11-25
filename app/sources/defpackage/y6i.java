package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.model.filter.Filter;
import com.alltrails.model.filter.RangeFilter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y6i extends xiw {
    public final boolean e;
    public final int f;
    public final z6i g;

    public y6i(boolean z, int i, z6i z6iVar) {
        super("LengthFilterField", R.string.bottom_sheet_stat_distance);
        this.e = z;
        this.f = i;
        this.g = z6iVar;
    }

    @Override // defpackage.vzc
    public final int a() {
        return R.string.bottom_sheet_stat_distance;
    }

    @Override // defpackage.xiw
    public final RangeFilter d(Filter filter) {
        if (filter != null) {
            return filter.getLength();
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
        if (obj instanceof y6i) {
            y6i y6iVar = (y6i) obj;
            return this.e == y6iVar.e && this.f == y6iVar.f && this.g == y6iVar.g;
        }
        return false;
    }

    @Override // defpackage.xiw
    public final int f() {
        return 0;
    }

    public final int hashCode() {
        return this.g.hashCode() + d6e.a(this.f, d6e.a(0, jg3.b(Integer.hashCode(R.string.bottom_sheet_stat_distance) * 31, 31, this.e), 31), 31);
    }

    public final String toString() {
        return "LengthFilterField(stringResId=" + R.string.bottom_sheet_stat_distance + ", isMetric=" + this.e + ", lowestAllowedSliderValue=0, highestAllowedSliderValue=" + this.f + ", transformer=" + this.g + ")";
    }
}

package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i0a extends xiw {
    public final boolean e;
    public final g3a f;

    public i0a(boolean z, g3a g3aVar) {
        super("ElevationFilterField", R.string.elevation_gain_label);
        this.e = z;
        this.f = g3aVar;
    }

    @Override // defpackage.vzc
    public final int a() {
        return R.string.elevation_gain_label;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i0a) {
            i0a i0aVar = (i0a) obj;
            return this.e == i0aVar.e && this.f == i0aVar.f;
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() + d6e.a(14, d6e.a(0, jg3.b(Integer.hashCode(R.string.elevation_gain_label) * 31, 31, this.e), 31), 31);
    }

    public final String toString() {
        return "ElevationFilterField(stringResId=" + R.string.elevation_gain_label + ", isMetric=" + this.e + ", lowestAllowedSliderValue=0, highestAllowedSliderValue=14, transformer=" + this.f + ")";
    }
}

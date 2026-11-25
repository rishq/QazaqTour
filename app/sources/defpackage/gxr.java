package defpackage;

import com.alltrails.model.filter.RangeFilter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class gxr extends kw2 {
    public final boolean g;

    public gxr(String str, int i, boolean z) {
        super(str, i);
        this.g = z;
    }

    @Override // defpackage.kw2
    public final boolean f() {
        return false;
    }

    @Override // defpackage.kw2
    public final qzc h() {
        return qzc.RANGE_SLIDER;
    }

    public final int k(double d) {
        int iB = v().b(gmk.a(l(d)));
        if (iB > r()) {
            return r();
        }
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    public double l(double d) {
        return this.g ? d : n3l.h(d);
    }

    public final double m(int i) {
        if (i > r()) {
            i = r();
        } else if (i < 0) {
            i = 0;
        }
        return n(v().a(i));
    }

    public double n(double d) {
        return this.g ? d : d / 3.280839895d;
    }

    public final double o() {
        Double dP = p();
        return dP != null ? l(dP.doubleValue()) : l(m(r()));
    }

    public Double p() {
        RangeFilter elevationGain = this.c.getElevationGain();
        if (elevationGain != null) {
            return elevationGain.getMax();
        }
        return null;
    }

    public abstract int q();

    public int r() {
        return 14;
    }

    public final double s() {
        Double dT = t();
        if (dT != null) {
            return l(dT.doubleValue());
        }
        return 0.0d;
    }

    public Double t() {
        RangeFilter elevationGain = this.c.getElevationGain();
        if (elevationGain != null) {
            return elevationGain.getMin();
        }
        return null;
    }

    public abstract int u();

    public sjw v() {
        return this.g ? g3a.c : g3a.d;
    }

    public final boolean w() {
        return q() == r();
    }

    public final RangeFilter x(xiw xiwVar) {
        xiwVar.getClass();
        Integer numValueOf = xiwVar.c <= xiwVar.f() ? null : Integer.valueOf(xiwVar.c);
        Double dValueOf = numValueOf != null ? Double.valueOf(m(numValueOf.intValue())) : null;
        Integer numValueOf2 = xiwVar.d >= xiwVar.e() ? null : Integer.valueOf(xiwVar.d);
        return new RangeFilter(dValueOf, numValueOf2 != null ? Double.valueOf(m(numValueOf2.intValue())) : null);
    }
}

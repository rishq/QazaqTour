package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.model.filter.Filter;
import com.qazaqtour.model.filter.RangeFilter;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w6i extends gxr {
    public w6i(boolean z) {
        super("length", R.string.stats_length, z);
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
        j(Filter.copy$default(filter, null, null, false, null, null, null, rangeFilterX, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554367, null));
        return this.c;
    }

    @Override // defpackage.kw2
    public final Filter b(Filter filter) {
        filter.getClass();
        return Filter.copy$default(filter, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554367, null);
    }

    @Override // defpackage.kw2
    public final List d() {
        int iR = r();
        boolean z = this.g;
        return a.c(new y6i(z, iR, z ? z6i.c : z6i.d));
    }

    @Override // defpackage.kw2
    public final g1d i() {
        return g1d.LENGTH;
    }

    @Override // defpackage.gxr
    public final double l(double d) {
        return (this.g ? new xih(n3l.i(d)) : new w3l(n3l.j(d))).getValue();
    }

    @Override // defpackage.gxr
    public final double n(double d) {
        return d / (this.g ? 0.001d : 6.21371E-4d);
    }

    @Override // defpackage.gxr
    public final Double p() {
        RangeFilter length = this.c.getLength();
        if (length != null) {
            return length.getMax();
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
        return this.g ? 45 : 34;
    }

    @Override // defpackage.gxr
    public final Double t() {
        RangeFilter length = this.c.getLength();
        if (length != null) {
            return length.getMin();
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
        return this.g ? z6i.c : z6i.d;
    }
}

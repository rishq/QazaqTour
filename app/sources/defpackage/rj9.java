package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.model.filter.Filter;
import com.qazaqtour.model.filter.LocationFilter;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rj9 extends kw2 {
    public final boolean g;

    public rj9(boolean z) {
        super("distance_away", R.string.distance_away);
        this.g = z;
    }

    @Override // defpackage.kw2
    public final Filter a(Filter filter, vzc vzcVar) {
        Integer numValueOf;
        double d;
        double d2;
        filter.getClass();
        vzcVar.getClass();
        sj9 sj9Var = (sj9) vzcVar;
        if (sj9Var.d >= sj9Var.d()) {
            return b(filter);
        }
        if (sj9Var.d < sj9Var.d()) {
            boolean z = sj9Var.c;
            int i = sj9Var.d;
            int i2 = 0;
            if (z) {
                if (i != 0) {
                    i2 = i != 1 ? (i - 1) * 20 : 10;
                }
                d = i2;
                d2 = 0.001d;
            } else {
                if (i != 0) {
                    if (i != 1) {
                        i2 = i != 2 ? (i - 2) * 20 : 10;
                    } else {
                        i2 = 5;
                    }
                }
                d = i2;
                d2 = 6.21371E-4d;
            }
            numValueOf = Integer.valueOf((int) (d / d2));
        } else {
            numValueOf = null;
        }
        LocationFilter location = filter.getLocation();
        return Filter.copy$default(filter, null, null, false, location != null ? LocationFilter.copy$default(location, null, null, null, null, null, false, 61, null) : null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, numValueOf, null, false, false, 23068663, null);
    }

    @Override // defpackage.kw2
    public final Filter b(Filter filter) {
        filter.getClass();
        Object objFirstOrNull = CollectionsKt.firstOrNull(this.d);
        sj9 sj9Var = objFirstOrNull instanceof sj9 ? (sj9) objFirstOrNull : null;
        if (sj9Var != null) {
            sj9Var.d = sj9Var.d();
        }
        return Filter.copy$default(filter, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 27262975, null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    @Override // defpackage.kw2
    public final List d() {
        Integer numValueOf;
        Integer distanceAway = this.c.getDistanceAway();
        boolean z = this.g;
        if (distanceAway != null) {
            int iIntValue = distanceAway.intValue();
            int i = 0;
            if (z) {
                int iA = gmk.a(n3l.i(iIntValue));
                if (iA != 0) {
                    if (iA != 10) {
                        i = (iA / 20) + 1;
                    } else {
                        i = 1;
                    }
                }
            } else {
                int iA2 = gmk.a(n3l.j(iIntValue));
                if (iA2 != 0) {
                    if (iA2 != 5) {
                        i = 2;
                        if (iA2 != 10) {
                            i = 2 + (iA2 / 20);
                        }
                    } else {
                        i = 1;
                    }
                }
            }
            numValueOf = Integer.valueOf(i);
        } else {
            numValueOf = null;
        }
        return a.c(new sj9(z, numValueOf));
    }

    @Override // defpackage.kw2
    public final boolean f() {
        return false;
    }

    @Override // defpackage.kw2
    public final qzc h() {
        return qzc.DISTANCE_AWAY;
    }

    @Override // defpackage.kw2
    public final g1d i() {
        return g1d.DISTANCE_AWAY;
    }
}

package defpackage;

import com.qazaqtour.model.filter.Filter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mfz extends vzc {
    public final String c;
    public final int d;

    public mfz(String str, int i) {
        super(str, i);
        this.c = str;
        this.d = i;
    }

    @Override // defpackage.vzc
    public final int a() {
        return this.d;
    }

    @Override // defpackage.vzc
    public final String b() {
        return this.c;
    }

    @Override // defpackage.vzc
    public final boolean c(Filter filter) {
        List<Filter.Traffic> trailTraffic;
        if (filter == null || (trailTraffic = filter.getTrailTraffic()) == null) {
            return false;
        }
        List<Filter.Traffic> list = trailTraffic;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((Filter.Traffic) it.next()) == Filter.Traffic.valueOf(this.c)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mfz)) {
            return false;
        }
        mfz mfzVar = (mfz) obj;
        return this.c.equals(mfzVar.c) && this.d == mfzVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return jwo.j(this.d, "TrafficFilterField(uid=", this.c, ", stringResId=", ")");
    }
}

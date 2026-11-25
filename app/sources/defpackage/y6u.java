package defpackage;

import com.alltrails.model.filter.Filter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y6u extends vzc {
    public final String c;
    public final int d;

    public y6u(String str, int i) {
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
        List<Filter.RouteType> routeTypes;
        if (filter == null || (routeTypes = filter.getRouteTypes()) == null) {
            return false;
        }
        List<Filter.RouteType> list = routeTypes;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((Filter.RouteType) it.next()) == Filter.RouteType.valueOf(this.c)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y6u)) {
            return false;
        }
        y6u y6uVar = (y6u) obj;
        return this.c.equals(y6uVar.c) && this.d == y6uVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return jwo.j(this.d, "RouteTypeFilterField(uid=", this.c, ", stringResId=", ")");
    }
}

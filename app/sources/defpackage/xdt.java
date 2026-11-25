package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xdt implements ydt {
    public final List a;
    public final List b;

    public xdt(vei veiVar, List list) {
        veiVar.getClass();
        list.getClass();
        this.a = veiVar;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xdt)) {
            return false;
        }
        xdt xdtVar = (xdt) obj;
        return Intrinsics.f(this.a, xdtVar.a) && Intrinsics.f(this.b, xdtVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return coi.i("Success(reversedRoutes=", ", routeAlerts=", ")", this.a, this.b);
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f8u {
    public final ArrayList a;
    public final List b;
    public final ArrayList c;
    public final gbu d;

    public f8u(ArrayList arrayList, vei veiVar, ArrayList arrayList2, gbu gbuVar) {
        veiVar.getClass();
        this.a = arrayList;
        this.b = veiVar;
        this.c = arrayList2;
        this.d = gbuVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f8u)) {
            return false;
        }
        f8u f8uVar = (f8u) obj;
        return this.a.equals(f8uVar.a) && Intrinsics.f(this.b, f8uVar.b) && this.c.equals(f8uVar.c) && this.d.equals(f8uVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + jwo.c(this.c, fbu.b(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        return "RoutingInfo(routingTypes=" + this.a + ", costings=" + this.b + ", activityTypes=" + this.c + ", preferenceOptions=" + this.d + ")";
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tyt {
    public final ArrayList a;
    public final List b;
    public final List c;

    public tyt(ArrayList arrayList, List list, List list2) {
        list.getClass();
        list2.getClass();
        this.a = arrayList;
        this.b = list;
        this.c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tyt)) {
            return false;
        }
        tyt tytVar = (tyt) obj;
        return this.a.equals(tytVar.a) && Intrinsics.f(this.b, tytVar.b) && Intrinsics.f(this.c, tytVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RouteData(polylineData=");
        sb.append(this.a);
        sb.append(", costings=");
        sb.append(this.b);
        sb.append(", alerts=");
        return u.l(")", sb, this.c);
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z0l {
    public final List a;
    public final wbv b;

    public z0l(List list, wbv wbvVar) {
        this.a = list;
        this.b = wbvVar;
    }

    public static z0l a(z0l z0lVar, ArrayList arrayList, wbv wbvVar, int i) {
        List list = arrayList;
        if ((i & 1) != 0) {
            list = z0lVar.a;
        }
        if ((i & 2) != 0) {
            wbvVar = z0lVar.b;
        }
        z0lVar.getClass();
        return new z0l(list, wbvVar);
    }

    public final boolean b() {
        List list = this.a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((y0l) it.next()).a.d != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0l)) {
            return false;
        }
        z0l z0lVar = (z0l) obj;
        return this.a.equals(z0lVar.a) && this.b == z0lVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        wbv wbvVar = this.b;
        return iHashCode + (wbvVar == null ? 0 : wbvVar.hashCode());
    }

    public final String toString() {
        return "Segment(points=" + this.a + ", color=" + this.b + ")";
    }
}

package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ht20 implements p73 {
    public final LinkedHashMap b;
    public final List c;

    public ht20(LinkedHashMap linkedHashMap, List list) {
        list.getClass();
        this.b = linkedHashMap;
        this.c = list;
    }

    public static ht20 c(ht20 ht20Var, LinkedHashMap linkedHashMap) {
        List list = ht20Var.c;
        list.getClass();
        return new ht20(linkedHashMap, list);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ht20) {
            return this == obj;
        }
        return this == obj;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "WaypointListViewState(waypointMap=" + this.b + ", initializingModels=" + this.c + ")";
    }
}

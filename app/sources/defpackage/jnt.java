package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jnt implements p73 {
    public final LinkedHashMap b;

    public jnt(LinkedHashMap linkedHashMap) {
        this.b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jnt) {
            return this == obj;
        }
        return this == obj;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "ReviewListViewState(reviewMap=" + this.b + ")";
    }
}

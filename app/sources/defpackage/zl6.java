package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class zl6 extends ta20 {
    public final ArrayList y;

    public zl6(ArrayList arrayList) {
        this.y = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zl6) && this.y.equals(((zl6) obj).y);
    }

    public final int hashCode() {
        return this.y.hashCode();
    }

    public final List j0() {
        return this.y;
    }

    public final String toString() {
        return coi.j("Polygon(coordinates=", ")", this.y);
    }
}

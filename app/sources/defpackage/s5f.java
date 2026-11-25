package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s5f implements v5f {
    public final ArrayList a;
    public final ArrayList b;
    public final boolean c;

    public s5f(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s5f)) {
            return false;
        }
        s5f s5fVar = (s5f) obj;
        return this.a.equals(s5fVar.a) && this.b.equals(s5fVar.b) && this.c == s5fVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + jwo.c(this.b, jwo.c(this.a, Integer.hashCode(3) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseMaps(columns=3, prominentLayerUids=");
        sb.append(this.a);
        sb.append(", overflowLayerUids=");
        sb.append(this.b);
        sb.append(", startsExpanded=");
        return u.m(")", sb, this.c);
    }
}

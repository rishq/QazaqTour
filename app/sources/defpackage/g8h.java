package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g8h {
    public final dra a;
    public final List b;
    public final List c;

    public g8h(dra draVar, List list, List list2) {
        this.a = draVar;
        this.b = list;
        this.c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g8h)) {
            return false;
        }
        g8h g8hVar = (g8h) obj;
        return this.a.equals(g8hVar.a) && this.b.equals(g8hVar.b) && this.c.equals(g8hVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JoinModelPoi(poi=");
        sb.append(this.a);
        sb.append(", trailsNearby=");
        sb.append(this.b);
        sb.append(", relatedReviewIds=");
        return u.l(")", sb, this.c);
    }
}

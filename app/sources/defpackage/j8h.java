package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j8h {
    public final cb8 a;
    public final List b;
    public final List c;
    public final List d;

    public j8h(cb8 cb8Var, List list, List list2, List list3) {
        this.a = cb8Var;
        this.b = list;
        this.c = list2;
        this.d = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j8h)) {
            return false;
        }
        j8h j8hVar = (j8h) obj;
        return this.a.equals(j8hVar.a) && this.b.equals(j8hVar.b) && this.c.equals(j8hVar.c) && this.d.equals(j8hVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.b(fbu.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "JoinModelTrailVisitations(trailVisitations=" + this.a + ", busyLabelsTokens=" + this.b + ", dailyEntries=" + this.c + ", monthlyEntries=" + this.d + ")";
    }
}

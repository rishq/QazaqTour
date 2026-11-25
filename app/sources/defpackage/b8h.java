package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b8h {
    public final cqa a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;

    public b8h(cqa cqaVar, List list, List list2, List list3, List list4) {
        this.a = cqaVar;
        this.b = list;
        this.c = list2;
        this.d = list3;
        this.e = list4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b8h)) {
            return false;
        }
        b8h b8hVar = (b8h) obj;
        return this.a.equals(b8hVar.a) && this.b.equals(b8hVar.b) && this.c.equals(b8hVar.c) && this.d.equals(b8hVar.d) && this.e.equals(b8hVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.b(fbu.b(fbu.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JoinModelLogSession(session=");
        sb.append(this.a);
        sb.append(", spans=");
        sb.append(this.b);
        sb.append(", locations=");
        rr4.C(sb, this.c, ", sessionProperties=", this.d, ", events=");
        return u.l(")", sb, this.e);
    }
}

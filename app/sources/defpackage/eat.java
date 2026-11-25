package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class eat {
    public final String a;
    public final String b;
    public final List c;

    public eat(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eat)) {
            return false;
        }
        eat eatVar = (eat) obj;
        return this.a.equals(eatVar.a) && this.b.equals(eatVar.b) && this.c.equals(eatVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.l(")", rr4.w("ResolvedTab(id=", l0l.a(this.a), ", titleKey=", bj9.a(this.b), ", sections="), this.c);
    }
}

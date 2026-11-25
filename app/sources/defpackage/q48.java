package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q48 {
    public final apy a;
    public final cpy b;
    public final boolean c;

    public q48(apy apyVar, cpy cpyVar, boolean z) {
        this.a = apyVar;
        this.b = cpyVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q48)) {
            return false;
        }
        q48 q48Var = (q48) obj;
        return this.a.equals(q48Var.a) && this.b.equals(q48Var.b) && this.c == q48Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + rr4.b(this.b, this.a.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Day(date=");
        sb.append(this.a);
        sb.append(", precipitation=");
        sb.append(this.b);
        sb.append(", isTodayRow=");
        return u.m(")", sb, this.c);
    }
}

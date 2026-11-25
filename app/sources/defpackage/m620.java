package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m620 implements n620 {
    public final String a;
    public final boolean b;
    public final String c;

    public m620(String str, String str2, boolean z) {
        this.a = str;
        this.b = z;
        this.c = str2;
    }

    @Override // defpackage.n620
    public final String a() {
        return this.a;
    }

    @Override // defpackage.n620
    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m620)) {
            return false;
        }
        m620 m620Var = (m620) obj;
        return this.a.equals(m620Var.a) && this.b == m620Var.b && this.c.equals(m620Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + jg3.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.p(sh5.r(this.b, "Terminated(userSessionId=", this.a, ", backgroundOnly=", ", reason="), this.c, ")");
    }
}

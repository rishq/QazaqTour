package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class l620 implements n620 {
    public final String a;
    public final boolean b;

    public l620(String str, boolean z) {
        this.a = str;
        this.b = z;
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
        if (!(obj instanceof l620)) {
            return false;
        }
        l620 l620Var = (l620) obj;
        return this.a.equals(l620Var.a) && this.b == l620Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Restored(userSessionId=" + this.a + ", backgroundOnly=" + this.b + ")";
    }
}

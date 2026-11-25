package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kkf {
    public final z7g a;
    public final boolean b;
    public final ufx c;
    public final boolean d;
    public final boolean e;

    public kkf(z7g z7gVar, boolean z, ufx ufxVar, boolean z2, boolean z3) {
        this.a = z7gVar;
        this.b = z;
        this.c = ufxVar;
        this.d = z2;
        this.e = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kkf)) {
            return false;
        }
        kkf kkfVar = (kkf) obj;
        return this.a.equals(kkfVar.a) && this.b == kkfVar.b && this.c.equals(kkfVar.c) && this.d == kkfVar.d && this.e == kkfVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + jg3.b(h18.c(this.c, jg3.b(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HeaderToolbarViewState(buttonElevation=");
        sb.append(this.a);
        sb.append(", shouldDisableTouchPassthrough=");
        sb.append(this.b);
        sb.append(", backgroundColor=");
        sb.append(this.c);
        sb.append(", showDivider=");
        sb.append(this.d);
        sb.append(", showShare=");
        return u.m(")", sb, this.e);
    }
}

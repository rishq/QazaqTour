package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w8q {
    public final pd00 a;
    public final boolean b;
    public final List c;

    public w8q(pd00 pd00Var, boolean z) {
        this.a = pd00Var;
        this.b = z;
        this.c = iz4.j(new x8q(z), new y8q(pd00Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w8q)) {
            return false;
        }
        w8q w8qVar = (w8q) obj;
        return this.a.equals(w8qVar.a) && this.b == w8qVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PhotoItem(trailPhoto=" + this.a + ", selected=" + this.b + ")";
    }
}

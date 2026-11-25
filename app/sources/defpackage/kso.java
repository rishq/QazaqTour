package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kso extends sso {
    public final h1j a;
    public final int b;
    public final int c;
    public final int d;

    public kso(h1j h1jVar, int i, int i2, int i3) {
        h1jVar.getClass();
        this.a = h1jVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        if (h1jVar == h1j.REFRESH) {
            k530.l("Drop load type must be PREPEND or APPEND");
            throw null;
        }
        if (c() > 0) {
            if (i3 >= 0) {
                return;
            }
            wg3.l(fbu.f(i3, "Invalid placeholdersRemaining "));
            throw null;
        }
        throw new IllegalArgumentException(("Drop count must be > 0, but was " + c()).toString());
    }

    public final int c() {
        return (this.c - this.b) + 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kso)) {
            return false;
        }
        kso ksoVar = (kso) obj;
        return this.a == ksoVar.a && this.b == ksoVar.b && this.c == ksoVar.c && this.d == ksoVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + d6e.a(this.c, d6e.a(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        String str;
        int i = jso.a[this.a.ordinal()];
        if (i == 1) {
            str = "end";
        } else {
            if (i != 2) {
                k530.l("Drop load type must be PREPEND or APPEND");
                return null;
            }
            str = "front";
        }
        StringBuilder sbU = u.u("PageEvent.Drop from the ", str, " (\n                    |   minPageOffset: ");
        sbU.append(this.b);
        sbU.append("\n                    |   maxPageOffset: ");
        sbU.append(this.c);
        sbU.append("\n                    |   placeholdersRemaining: ");
        sbU.append(this.d);
        sbU.append("\n                    |)");
        return ndx.d(sbU.toString());
    }
}

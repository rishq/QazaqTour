package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d1t implements p73 {
    public final y0t b;
    public final boolean c;
    public final boolean d;

    public d1t(y0t y0tVar, boolean z, boolean z2) {
        y0tVar.getClass();
        this.b = y0tVar;
        this.c = z;
        this.d = z2;
    }

    public static d1t c(d1t d1tVar, y0t y0tVar, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            y0tVar = d1tVar.b;
        }
        if ((i & 2) != 0) {
            z = d1tVar.c;
        }
        if ((i & 4) != 0) {
            z2 = d1tVar.d;
        }
        d1tVar.getClass();
        y0tVar.getClass();
        return new d1t(y0tVar, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1t)) {
            return false;
        }
        d1t d1tVar = (d1t) obj;
        return this.b == d1tVar.b && this.c == d1tVar.c && this.d == d1tVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RemoveContactsViewState(error=");
        sb.append(this.b);
        sb.append(", hasSyncedContacts=");
        sb.append(this.c);
        sb.append(", loading=");
        return u.m(")", sb, this.d);
    }
}

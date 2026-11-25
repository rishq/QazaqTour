package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e1j {
    public static final e1j f;
    public final c1j a;
    public final c1j b;
    public final c1j c;
    public final boolean d;
    public final boolean e;

    static {
        b1j b1jVar = b1j.c;
        f = new e1j(b1jVar, b1jVar, b1jVar);
    }

    public e1j(c1j c1jVar, c1j c1jVar2, c1j c1jVar3) {
        this.a = c1jVar;
        this.b = c1jVar2;
        this.c = c1jVar3;
        this.d = (c1jVar instanceof z0j) || (c1jVar3 instanceof z0j) || (c1jVar2 instanceof z0j);
        this.e = (c1jVar instanceof b1j) && (c1jVar3 instanceof b1j) && (c1jVar2 instanceof b1j);
    }

    public static e1j a(e1j e1jVar, int i) {
        int i2 = i & 1;
        c1j c1jVar = b1j.c;
        c1j c1jVar2 = i2 != 0 ? e1jVar.a : c1jVar;
        c1j c1jVar3 = (i & 2) != 0 ? e1jVar.b : c1jVar;
        if ((i & 4) != 0) {
            c1jVar = e1jVar.c;
        }
        return new e1j(c1jVar2, c1jVar3, c1jVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1j)) {
            return false;
        }
        e1j e1jVar = (e1j) obj;
        return this.a.equals(e1jVar.a) && this.b.equals(e1jVar.b) && this.c.equals(e1jVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LoadStates(refresh=" + this.a + ", prepend=" + this.b + ", append=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}

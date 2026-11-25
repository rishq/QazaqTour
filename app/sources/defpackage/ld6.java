package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ld6 {
    public final ksw a;
    public final String b;
    public final boolean c;
    public final d4y d;
    public final dhb e;
    public final boolean f;

    public ld6(ksw kswVar, String str, boolean z, d4y d4yVar, dhb dhbVar, boolean z2) {
        this.a = kswVar;
        this.b = str;
        this.c = z;
        this.d = d4yVar;
        this.e = dhbVar;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ld6)) {
            return false;
        }
        ld6 ld6Var = (ld6) obj;
        return this.a == ld6Var.a && this.b.equals(ld6Var.b) && this.c == ld6Var.c && this.d.equals(ld6Var.d) && this.e.equals(ld6Var.e) && this.f == ld6Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + ((this.e.hashCode() + ((this.d.hashCode() + jg3.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31)) * 31);
    }

    public final String toString() {
        return "Inputs(orderBy=" + this.a + ", searchText=" + this.b + ", editMode=" + this.c + ", systemQuickLookup=" + this.d + ", mapIdentifierLookup=" + this.e + ", isConnected=" + this.f + ")";
    }
}

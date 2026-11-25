package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bsu implements csu {
    public final uo9 a;
    public final wo9 b;

    public bsu(uo9 uo9Var, wo9 wo9Var) {
        uo9Var.getClass();
        wo9Var.getClass();
        this.a = uo9Var;
        this.b = wo9Var;
    }

    @Override // defpackage.csu
    public final wo9 a() {
        return this.b;
    }

    @Override // defpackage.csu
    public final uo9 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bsu)) {
            return false;
        }
        bsu bsuVar = (bsu) obj;
        return this.a == bsuVar.a && this.b == bsuVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Empty(selectedFilter=" + this.a + ", selectedSort=" + this.b + ")";
    }
}

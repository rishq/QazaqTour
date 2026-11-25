package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class asu implements csu {
    public final List a;
    public final uo9 b;
    public final wo9 c;

    public asu(List list, uo9 uo9Var, wo9 wo9Var) {
        uo9Var.getClass();
        wo9Var.getClass();
        this.a = list;
        this.b = uo9Var;
        this.c = wo9Var;
    }

    @Override // defpackage.csu
    public final wo9 a() {
        return this.c;
    }

    @Override // defpackage.csu
    public final uo9 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof asu)) {
            return false;
        }
        asu asuVar = (asu) obj;
        return this.a.equals(asuVar.a) && this.b == asuVar.b && this.c == asuVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Downloads(downloads=" + this.a + ", selectedFilter=" + this.b + ", selectedSort=" + this.c + ")";
    }
}

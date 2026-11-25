package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qe2 extends nf2 {
    public final o3a b;

    public qe2(o3a o3aVar) {
        o3aVar.getClass();
        this.b = o3aVar;
    }

    public final o3a a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qe2) && this.b == ((qe2) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "LoadEmailAvailabilitySuccess(emailAvailability=" + this.b + ")";
    }
}

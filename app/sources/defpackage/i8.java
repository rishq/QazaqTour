package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i8 implements j8 {
    public final tfg b;

    public i8(tfg tfgVar) {
        this.b = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i8) && this.b.equals(((i8) obj).b);
    }

    public final int hashCode() {
        return this.b.b.hashCode();
    }

    public final String toString() {
        return cy3.j(this.b, "Ready(sections=", ")");
    }
}

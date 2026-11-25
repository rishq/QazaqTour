package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class om10 implements pm10 {
    public final c5w a;

    public om10(c5w c5wVar) {
        this.a = c5wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof om10) && this.a.equals(((om10) obj).a);
    }

    public final int hashCode() {
        return Integer.hashCode(this.a.a.a);
    }

    public final String toString() {
        return "StatusBadge(badge=" + this.a + ")";
    }
}

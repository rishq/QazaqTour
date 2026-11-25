package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sw8 {
    public final hp8 a;

    public final boolean equals(Object obj) {
        if (obj instanceof sw8) {
            return this.a == ((sw8) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DenaliColorMap(value=" + this.a + ")";
    }
}

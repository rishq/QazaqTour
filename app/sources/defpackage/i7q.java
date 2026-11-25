package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i7q implements j7q {
    public final w9w a;

    public i7q(w9w w9wVar) {
        w9wVar.getClass();
        this.a = w9wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i7q) && this.a == ((i7q) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ManualUpload(showPhotosPermissionStatus=" + this.a + ")";
    }
}

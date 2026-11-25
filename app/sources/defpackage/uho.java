package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uho extends yho {
    public final qlo a;

    public uho(qlo qloVar) {
        qloVar.getClass();
        this.a = qloVar;
    }

    @Override // defpackage.yho
    public final qlo a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uho) && this.a == ((uho) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Error(overlayType=" + this.a + ")";
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yws extends z7j {
    public final z7j f;
    public final int g;

    public yws(z7j z7jVar, int i) {
        this.f = z7jVar;
        this.g = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yws)) {
            return false;
        }
        yws ywsVar = (yws) obj;
        return ywsVar.f.equals(this.f) && ywsVar.g == this.g;
    }

    public final int hashCode() {
        return this.f.hashCode() + (this.g * 31);
    }
}

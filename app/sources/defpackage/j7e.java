package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j7e extends s7e {
    public final String a;
    public final i8e b;

    public j7e(String str, i8e i8eVar) {
        i8eVar.getClass();
        this.a = str;
        this.b = i8eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j7e)) {
            return false;
        }
        j7e j7eVar = (j7e) obj;
        return this.a.equals(j7eVar.a) && this.b == j7eVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GalleryExitTapped(section=" + t9e.a(this.a) + ", view=" + this.b + ")";
    }
}

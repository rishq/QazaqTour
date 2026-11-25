package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l7e extends s7e {
    public final String a;
    public final i8e b;

    public l7e(String str, i8e i8eVar) {
        i8eVar.getClass();
        this.a = str;
        this.b = i8eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l7e)) {
            return false;
        }
        l7e l7eVar = (l7e) obj;
        return this.a.equals(l7eVar.a) && this.b == l7eVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GallerySectionTapped(section=" + t9e.a(this.a) + ", view=" + this.b + ")";
    }
}

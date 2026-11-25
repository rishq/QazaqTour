package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s2p implements Comparable {
    public final String b;
    public final String c;

    public s2p(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        s2p s2pVar = (s2p) obj;
        int iCompareTo = this.b.compareTo(s2pVar.b);
        return iCompareTo == 0 ? this.c.compareTo(s2pVar.c) : iCompareTo;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s2p)) {
            return false;
        }
        s2p s2pVar = (s2p) obj;
        return s2pVar.b.equals(this.b) && s2pVar.c.equals(this.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + this.b.hashCode();
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class erg implements frg {
    public final woy a;
    public final drg b;
    public final boolean c;

    public erg(woy woyVar, drg drgVar, boolean z) {
        this.a = woyVar;
        this.b = drgVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof erg)) {
            return false;
        }
        erg ergVar = (erg) obj;
        return this.a.equals(ergVar.a) && this.b.equals(ergVar.b) && this.c == ergVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Show(text=");
        sb.append(this.a);
        sb.append(", buttonViewState=");
        sb.append(this.b);
        sb.append(", isLoading=");
        return u.m(")", sb, this.c);
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class usz implements etz {
    public final b6z a;
    public final b6z b;

    public usz(b6z b6zVar, b6z b6zVar2) {
        this.a = b6zVar;
        this.b = b6zVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof usz)) {
            return false;
        }
        usz uszVar = (usz) obj;
        return this.a == uszVar.a && this.b == uszVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TopContentTabClick(tab=" + this.a + ", default=" + this.b + ")";
    }
}

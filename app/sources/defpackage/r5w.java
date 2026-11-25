package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r5w {
    public final f7w a;
    public final f7w b;

    public r5w(f7w f7wVar, f7w f7wVar2) {
        f7wVar.getClass();
        f7wVar2.getClass();
        this.a = f7wVar;
        this.b = f7wVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r5w)) {
            return false;
        }
        r5w r5wVar = (r5w) obj;
        return this.a == r5wVar.a && this.b == r5wVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DirectionalState(current=" + this.a + ", target=" + this.b + ")";
    }
}

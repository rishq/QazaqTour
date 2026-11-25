package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t5w {
    public final f7w a;
    public final f7w b;
    public final float c;

    public t5w(f7w f7wVar, f7w f7wVar2, float f) {
        f7wVar.getClass();
        f7wVar2.getClass();
        this.a = f7wVar;
        this.b = f7wVar2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t5w)) {
            return false;
        }
        t5w t5wVar = (t5w) obj;
        return this.a == t5wVar.a && this.b == t5wVar.b && Float.compare(this.c, t5wVar.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SheetBracket(lower=");
        sb.append(this.a);
        sb.append(", upper=");
        sb.append(this.b);
        sb.append(", fraction=");
        return cy3.g(this.c, ")", sb);
    }
}

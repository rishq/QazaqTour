package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u0p extends tsi {
    public final lwo b;
    public final lwo c;

    public u0p(lwo lwoVar, lwo lwoVar2) {
        lwoVar2.getClass();
        this.b = lwoVar;
        this.c = lwoVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u0p)) {
            return false;
        }
        lwo lwoVar = this.b;
        int i = lwoVar.c;
        u0p u0pVar = (u0p) obj;
        lwo lwoVar2 = u0pVar.c;
        lwo lwoVar3 = u0pVar.b;
        if (i != lwoVar3.c || lwoVar.d != lwoVar3.d || lwoVar.f() != lwoVar3.f() || lwoVar.b != lwoVar3.b) {
            return false;
        }
        lwo lwoVar4 = this.c;
        return lwoVar4.c == lwoVar2.c && lwoVar4.d == lwoVar2.d && lwoVar4.f() == lwoVar2.f() && lwoVar4.b == lwoVar2.b;
    }

    public final int hashCode() {
        return this.c.hashCode() + this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PagingDataEvent.Refresh loaded newList\n                    |   newList (\n                    |       placeholdersBefore: ");
        lwo lwoVar = this.b;
        sb.append(lwoVar.c);
        sb.append("\n                    |       placeholdersAfter: ");
        sb.append(lwoVar.d);
        sb.append("\n                    |       size: ");
        sb.append(lwoVar.f());
        sb.append("\n                    |       dataCount: ");
        sb.append(lwoVar.b);
        sb.append("\n                    |   )\n                    |   previousList (\n                    |       placeholdersBefore: ");
        lwo lwoVar2 = this.c;
        sb.append(lwoVar2.c);
        sb.append("\n                    |       placeholdersAfter: ");
        sb.append(lwoVar2.d);
        sb.append("\n                    |       size: ");
        sb.append(lwoVar2.f());
        sb.append("\n                    |       dataCount: ");
        sb.append(lwoVar2.b);
        sb.append("\n                    |   )\n                    |");
        return ndx.d(sb.toString());
    }
}

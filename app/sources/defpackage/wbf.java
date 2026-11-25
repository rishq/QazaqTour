package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wbf extends bcf {
    public final int a;
    public final zbf b;
    public final String c;

    public wbf(int i, zbf zbfVar, String str) {
        this.a = i;
        this.b = zbfVar;
        this.c = str;
    }

    @Override // defpackage.bcf
    public final zbf a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wbf)) {
            return false;
        }
        wbf wbfVar = (wbf) obj;
        return this.a == wbfVar.a && this.b == wbfVar.b && this.c.equals(wbfVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MainSection(order=");
        sb.append(this.a);
        sb.append(", sectionType=");
        sb.append(this.b);
        sb.append(", content=");
        return u.p(sb, this.c, ")");
    }
}

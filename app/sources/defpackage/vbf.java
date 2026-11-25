package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vbf extends bcf {
    public final int a;
    public final zbf b;
    public final String c;
    public final String d;

    public vbf(int i, zbf zbfVar, String str, String str2) {
        this.a = i;
        this.b = zbfVar;
        this.c = str;
        this.d = str2;
    }

    @Override // defpackage.bcf
    public final zbf a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vbf)) {
            return false;
        }
        vbf vbfVar = (vbf) obj;
        return this.a == vbfVar.a && this.b == vbfVar.b && this.c.equals(vbfVar.c) && this.d.equals(vbfVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CoverSection(order=");
        sb.append(this.a);
        sb.append(", sectionType=");
        sb.append(this.b);
        sb.append(", title=");
        return rr4.r(sb, this.c, ", curatedBy=", this.d, ")");
    }
}

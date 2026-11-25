package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class acf extends bcf {
    public final int a;
    public final zbf b;
    public final ArrayList c;

    public acf(int i, zbf zbfVar, ArrayList arrayList) {
        this.a = i;
        this.b = zbfVar;
        this.c = arrayList;
    }

    @Override // defpackage.bcf
    public final zbf a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof acf)) {
            return false;
        }
        acf acfVar = (acf) obj;
        return this.a == acfVar.a && this.b == acfVar.b && this.c.equals(acfVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailsSection(order=");
        sb.append(this.a);
        sb.append(", sectionType=");
        sb.append(this.b);
        sb.append(", trails=");
        return jwo.k(")", sb, this.c);
    }
}

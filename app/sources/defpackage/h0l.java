package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h0l {
    public final String a;
    public final ArrayList b;
    public final dav c;
    public final ygv d;
    public final Set e;

    public h0l(String str, ArrayList arrayList, dav davVar, ygv ygvVar, Set set, int i) {
        set = (i & 32) != 0 ? jaa.b : set;
        set.getClass();
        this.a = str;
        this.b = arrayList;
        this.c = davVar;
        this.d = ygvVar;
        this.e = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0l)) {
            return false;
        }
        h0l h0lVar = (h0l) obj;
        return this.a.equals(h0lVar.a) && this.b.equals(h0lVar.b) && this.c.equals(h0lVar.c) && this.d.equals(h0lVar.d) && this.e.equals(h0lVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + jwo.c(this.b, this.a.hashCode() * 961, 31)) * 31)) * 31);
    }

    public final String toString() {
        return "MenuSection(id=" + d6e.B("MenuSectionId(value=", this.a, ")") + ", headerKey=null, entries=" + this.b + ", presentation=" + this.c + ", selection=" + this.d + ", hiddenInModes=" + this.e + ")";
    }
}

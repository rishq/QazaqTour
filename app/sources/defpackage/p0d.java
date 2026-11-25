package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p0d implements r0d {
    public final apy a;
    public final String b;
    public final ArrayList c;

    public p0d(apy apyVar, String str, ArrayList arrayList) {
        this.a = apyVar;
        this.b = str;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0d)) {
            return false;
        }
        p0d p0dVar = (p0d) obj;
        return this.a.equals(p0dVar.a) && this.b.equals(p0dVar.b) && this.c.equals(p0dVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SingleSelect(title=");
        sb.append(this.a);
        sb.append(", uid=");
        sb.append(this.b);
        sb.append(", options=");
        return jwo.k(")", sb, this.c);
    }
}

package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s2v implements t2v {
    public final cpy a;
    public final String b;
    public final int c;
    public final String d;

    public s2v(int i, cpy cpyVar, String str) {
        str.getClass();
        this.a = cpyVar;
        this.b = str;
        this.c = i;
        this.d = i > 0 ? String.valueOf(i) : null;
    }

    public static s2v a(s2v s2vVar, String str, int i, int i2) {
        cpy cpyVar = s2vVar.a;
        if ((i2 & 2) != 0) {
            str = s2vVar.b;
        }
        if ((i2 & 4) != 0) {
            i = s2vVar.c;
        }
        str.getClass();
        return new s2v(i, cpyVar, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s2v)) {
            return false;
        }
        s2v s2vVar = (s2v) obj;
        return this.a.equals(s2vVar.a) && Intrinsics.f(this.b, s2vVar.b) && this.c == s2vVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewsSearchBox(searchHint=");
        sb.append(this.a);
        sb.append(", searchText=");
        sb.append(this.b);
        sb.append(", filterCount=");
        return d6e.q(sb, ")", this.c);
    }
}

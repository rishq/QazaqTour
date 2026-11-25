package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cpp {
    public final ozr a;
    public final bpp b;
    public final String c;

    static {
        bpp bppVar = bpp.t;
    }

    public cpp(ozr ozrVar, bpp bppVar, String str) {
        bppVar.getClass();
        this.a = ozrVar;
        this.b = bppVar;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cpp)) {
            return false;
        }
        cpp cppVar = (cpp) obj;
        return this.a.equals(cppVar.a) && Intrinsics.f(this.b, cppVar.b) && Intrinsics.f(this.c, cppVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParsedStyleFile(raw=");
        sb.append(this.a);
        sb.append(", parsed=");
        sb.append(this.b);
        sb.append(", parseError=");
        return u.p(sb, this.c, ")");
    }
}

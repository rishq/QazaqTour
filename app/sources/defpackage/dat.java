package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dat {
    public final String a;
    public final String b;
    public final dav c;
    public final ygv d;
    public final List e;

    public dat(String str, String str2, dav davVar, ygv ygvVar, List list) {
        this.a = str;
        this.b = str2;
        this.c = davVar;
        this.d = ygvVar;
        this.e = list;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0021  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof dat) {
                dat datVar = (dat) obj;
                if (this.a.equals(datVar.a)) {
                    String str = datVar.b;
                    String str2 = this.b;
                    if (str2 == null) {
                        if (str == null) {
                            zEquals = true;
                        } else {
                            zEquals = false;
                        }
                    } else if (str == null) {
                        zEquals = false;
                    } else {
                        zEquals = str2.equals(str);
                    }
                    if (zEquals && this.c.equals(datVar.c) && this.d.equals(datVar.d) && this.e.equals(datVar.e)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String strB = d6e.B("MenuSectionId(value=", this.a, ")");
        String str = this.b;
        StringBuilder sbW = rr4.w("ResolvedSection(id=", strB, ", headerKey=", str == null ? "null" : bj9.a(str), ", presentation=");
        sbW.append(this.c);
        sbW.append(", selection=");
        sbW.append(this.d);
        sbW.append(", entries=");
        return u.l(")", sbW, this.e);
    }
}

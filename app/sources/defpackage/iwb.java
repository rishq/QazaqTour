package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iwb extends pwb {
    public final String a;
    public final String b;
    public final String c;

    public iwb(String str, String str2, String str3) {
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iwb)) {
            return false;
        }
        iwb iwbVar = (iwb) obj;
        return this.a.equals(iwbVar.a) && Intrinsics.f(this.b, iwbVar.b) && Intrinsics.f(this.c, iwbVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.p(rr4.w("NlsQuery(objectId=", this.a, ", name=", this.b, ", nameWithFormatting="), this.c, ")");
    }
}

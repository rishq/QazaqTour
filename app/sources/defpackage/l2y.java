package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l2y {
    public final String a;
    public final String b;
    public final String c;
    public final tfg d;

    public l2y(String str, String str2, String str3, tfg tfgVar) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l2y)) {
            return false;
        }
        l2y l2yVar = (l2y) obj;
        return this.a.equals(l2yVar.a) && Intrinsics.f(this.b, l2yVar.b) && this.c.equals(l2yVar.c) && this.d.equals(l2yVar.d);
    }

    public final int hashCode() {
        return this.d.b.hashCode() + fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ReportUi(status=", this.a, ", startedAt=", this.b, ", duration=");
        sbW.append(this.c);
        sbW.append(", tasks=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}

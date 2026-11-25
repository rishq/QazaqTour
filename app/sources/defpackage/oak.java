package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oak extends rak {
    public final String b;
    public final long c;
    public final String d;
    public final double e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oak(double d, long j, String str, String str2) {
        super(str);
        str.getClass();
        str2.getClass();
        this.b = str;
        this.c = j;
        this.d = str2;
        this.e = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oak)) {
            return false;
        }
        oak oakVar = (oak) obj;
        return Intrinsics.f(this.b, oakVar.b) && this.c == oakVar.c && Intrinsics.f(this.d, oakVar.d) && Double.compare(this.e, oakVar.e) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.e) + fbu.a(u.b(this.b.hashCode() * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.c, "Selected(source=", this.b, ", remoteId=");
        cy3.s(sbT, ", name=", this.d, ", popularity=");
        return d6e.f(this.e, ")", sbT);
    }
}

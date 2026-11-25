package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lgv extends ngv {
    public final String a;
    public final long b;
    public final long c;

    public lgv(String str, long j, long j2) {
        str.getClass();
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lgv)) {
            return false;
        }
        lgv lgvVar = (lgv) obj;
        return Intrinsics.f(this.a, lgvVar.a) && this.b == lgvVar.b && this.c == lgvVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + u.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return hza.c(this.c, ", localId=", ")", u.t(this.b, "List(name=", this.a, ", remoteId="));
    }
}

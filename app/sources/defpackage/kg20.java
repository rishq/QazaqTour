package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kg20 implements ng20 {
    public final String a;
    public final long b;
    public final long c;

    public kg20(String str, long j, long j2) {
        str.getClass();
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kg20)) {
            return false;
        }
        kg20 kg20Var = (kg20) obj;
        return Intrinsics.f(this.a, kg20Var.a) && this.b == kg20Var.b && this.c == kg20Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + u.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return hza.c(this.c, ", totalBytes=", ")", u.t(this.b, "InProgress(key=", vi20.a(this.a), ", bytesSent="));
    }
}

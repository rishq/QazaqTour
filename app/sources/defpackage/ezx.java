package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ezx {
    public final azx a;
    public final long b;
    public final Long c;

    public ezx(azx azxVar, long j, Long l) {
        this.a = azxVar;
        this.b = j;
        this.c = l;
    }

    public static ezx a(ezx ezxVar, azx azxVar, Long l, int i) {
        long j = ezxVar.b;
        if ((i & 4) != 0) {
            l = ezxVar.c;
        }
        return new ezx(azxVar, j, l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ezx)) {
            return false;
        }
        ezx ezxVar = (ezx) obj;
        return this.a.equals(ezxVar.a) && this.b == ezxVar.b && Intrinsics.f(this.c, ezxVar.c);
    }

    public final int hashCode() {
        int iB = u.b(this.a.hashCode() * 31, 31, this.b);
        Long l = this.c;
        return iB + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "SyncReport(outcome=" + this.a + ", startedAtMillis=" + this.b + ", durationMillis=" + this.c + ")";
    }
}

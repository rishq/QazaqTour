package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dpi {
    public final long a;
    public final long b;
    public final r020.b c;
    public final long d;
    public final long e;
    public final long f;

    public dpi(long j, long j2, r020.b bVar, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = bVar;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dpi)) {
            return false;
        }
        dpi dpiVar = (dpi) obj;
        return this.a == dpiVar.a && this.b == dpiVar.b && this.c == dpiVar.c && this.d == dpiVar.d && this.e == dpiVar.e && this.f == dpiVar.f;
    }

    public final int hashCode() {
        int iB = u.b(Long.hashCode(this.a) * 31, 31, this.b);
        r020.b bVar = this.c;
        return Long.hashCode(this.f) + u.b(u.b((iB + (bVar == null ? 0 : bVar.hashCode())) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        Locale locale = Locale.getDefault();
        locale.getClass();
        return String.format(locale, "List localId: %d, remoteId: %d, userRemoteId: %d, listItemLocalId: %d, listItemRemoteId: %d", Arrays.copyOf(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.f), Long.valueOf(this.d), Long.valueOf(this.e)}, 5));
    }
}

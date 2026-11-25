package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s930 {
    public final String a;
    public final t830 b;
    public final z58 c;
    public final long d;
    public final long e;
    public final long f;
    public final a96 g;
    public final int h;
    public final yy2 i;
    public final long j;
    public final long k;
    public final int l;
    public final int m;
    public final long n;
    public final int o;
    public final ArrayList p;
    public final ArrayList q;

    public s930(String str, t830 t830Var, z58 z58Var, long j, long j2, long j3, a96 a96Var, int i, yy2 yy2Var, long j4, long j5, int i2, int i3, long j6, int i4, ArrayList arrayList, ArrayList arrayList2) {
        str.getClass();
        t830Var.getClass();
        yy2Var.getClass();
        this.a = str;
        this.b = t830Var;
        this.c = z58Var;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = a96Var;
        this.h = i;
        this.i = yy2Var;
        this.j = j4;
        this.k = j5;
        this.l = i2;
        this.m = i3;
        this.n = j6;
        this.o = i4;
        this.p = arrayList;
        this.q = arrayList2;
    }

    public final u830 a() {
        long j;
        long jA;
        ArrayList arrayList = this.q;
        z58 z58Var = !arrayList.isEmpty() ? (z58) arrayList.get(0) : z58.c;
        UUID uuidFromString = UUID.fromString(this.a);
        uuidFromString.getClass();
        HashSet hashSet = new HashSet(this.p);
        z58Var.getClass();
        long j2 = this.e;
        s830 s830Var = j2 != 0 ? new s830(j2, this.f) : null;
        t830 t830Var = t830.ENQUEUED;
        int i = this.h;
        long j3 = this.d;
        t830 t830Var2 = this.b;
        if (t830Var2 == t830Var) {
            String str = t930.x;
            j = j3;
            jA = fhz.a(t830Var2 == t830Var && i > 0, i, this.i, this.j, this.k, this.l, j2 != 0, j, this.f, j2, this.n);
        } else {
            j = j3;
            jA = Long.MAX_VALUE;
        }
        return new u830(uuidFromString, this.b, hashSet, this.c, z58Var, i, this.m, this.g, j, s830Var, jA, this.o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s930)) {
            return false;
        }
        s930 s930Var = (s930) obj;
        return Intrinsics.f(this.a, s930Var.a) && this.b == s930Var.b && this.c.equals(s930Var.c) && this.d == s930Var.d && this.e == s930Var.e && this.f == s930Var.f && this.g.equals(s930Var.g) && this.h == s930Var.h && this.i == s930Var.i && this.j == s930Var.j && this.k == s930Var.k && this.l == s930Var.l && this.m == s930Var.m && this.n == s930Var.n && this.o == s930Var.o && this.p.equals(s930Var.p) && this.q.equals(s930Var.q);
    }

    public final int hashCode() {
        return this.q.hashCode() + jwo.c(this.p, d6e.a(this.o, u.b(d6e.a(this.m, d6e.a(this.l, u.b(u.b((this.i.hashCode() + d6e.a(this.h, (this.g.hashCode() + u.b(u.b(u.b((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d), 31, this.e), 31, this.f)) * 31, 31)) * 31, 31, this.j), 31, this.k), 31), 31), 31, this.n), 31), 31);
    }

    public final String toString() {
        return "WorkInfoPojo(id=" + this.a + ", state=" + this.b + ", output=" + this.c + ", initialDelay=" + this.d + ", intervalDuration=" + this.e + ", flexDuration=" + this.f + ", constraints=" + this.g + ", runAttemptCount=" + this.h + ", backoffPolicy=" + this.i + ", backoffDelayDuration=" + this.j + ", lastEnqueueTime=" + this.k + ", periodCount=" + this.l + ", generation=" + this.m + ", nextScheduleTimeOverride=" + this.n + ", stopReason=" + this.o + ", tags=" + this.p + ", progress=" + this.q + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}

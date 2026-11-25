package defpackage;

import java.util.HashSet;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u830 {
    public final UUID a;
    public final t830 b;
    public final HashSet c;
    public final z58 d;
    public final z58 e;
    public final int f;
    public final int g;
    public final a96 h;
    public final long i;
    public final s830 j;
    public final long k;
    public final int l;

    public u830(UUID uuid, t830 t830Var, HashSet hashSet, z58 z58Var, z58 z58Var2, int i, int i2, a96 a96Var, long j, s830 s830Var, long j2, int i3) {
        uuid.getClass();
        t830Var.getClass();
        z58Var2.getClass();
        this.a = uuid;
        this.b = t830Var;
        this.c = hashSet;
        this.d = z58Var;
        this.e = z58Var2;
        this.f = i;
        this.g = i2;
        this.h = a96Var;
        this.i = j;
        this.j = s830Var;
        this.k = j2;
        this.l = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !u830.class.equals(obj.getClass())) {
            return false;
        }
        u830 u830Var = (u830) obj;
        if (this.f == u830Var.f && this.g == u830Var.g && Intrinsics.f(this.a, u830Var.a) && this.b == u830Var.b && this.d.equals(u830Var.d) && this.h.equals(u830Var.h) && this.i == u830Var.i && Intrinsics.f(this.j, u830Var.j) && this.k == u830Var.k && this.l == u830Var.l && this.c.equals(u830Var.c)) {
            return Intrinsics.f(this.e, u830Var.e);
        }
        return false;
    }

    public final int hashCode() {
        int iB = u.b((this.h.hashCode() + ((((((this.e.hashCode() + ((this.c.hashCode() + ((this.d.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + this.f) * 31) + this.g) * 31)) * 31, 31, this.i);
        s830 s830Var = this.j;
        return Integer.hashCode(this.l) + u.b((iB + (s830Var != null ? s830Var.hashCode() : 0)) * 31, 31, this.k);
    }

    public final String toString() {
        return "WorkInfo{id='" + this.a + "', state=" + this.b + ", outputData=" + this.d + ", tags=" + this.c + ", progress=" + this.e + ", runAttemptCount=" + this.f + ", generation=" + this.g + ", constraints=" + this.h + ", initialDelayMillis=" + this.i + ", periodicityInfo=" + this.j + ", nextScheduleTimeMillis=" + this.k + "}, stopReason=" + this.l;
    }
}

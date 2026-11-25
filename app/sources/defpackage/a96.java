package defpackage;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a96 {
    public static final a96 i;
    public final l0n a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final long g;
    public final Set h;

    static {
        l0n l0nVar = l0n.NOT_REQUIRED;
        l0nVar.getClass();
        i = new a96(l0nVar, false, false, false, false, -1L, -1L, jaa.b);
    }

    public a96(a96 a96Var) {
        a96Var.getClass();
        this.b = a96Var.b;
        this.c = a96Var.c;
        this.a = a96Var.a;
        this.d = a96Var.d;
        this.e = a96Var.e;
        this.h = a96Var.h;
        this.f = a96Var.f;
        this.g = a96Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !a96.class.equals(obj.getClass())) {
            return false;
        }
        a96 a96Var = (a96) obj;
        if (this.b == a96Var.b && this.c == a96Var.c && this.d == a96Var.d && this.e == a96Var.e && this.f == a96Var.f && this.g == a96Var.g && this.a == a96Var.a) {
            return Intrinsics.f(this.h, a96Var.h);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.a.hashCode() * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31;
        long j = this.f;
        int i2 = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.g;
        return this.h.hashCode() + ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + this.a + ", requiresCharging=" + this.b + ", requiresDeviceIdle=" + this.c + ", requiresBatteryNotLow=" + this.d + ", requiresStorageNotLow=" + this.e + ", contentTriggerUpdateDelayMillis=" + this.f + ", contentTriggerMaxDelayMillis=" + this.g + ", contentUriTriggers=" + this.h + ", }";
    }

    public a96(l0n l0nVar, boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, Set set) {
        l0nVar.getClass();
        set.getClass();
        this.a = l0nVar;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = j;
        this.g = j2;
        this.h = set;
    }
}

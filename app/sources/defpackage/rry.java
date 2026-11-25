package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rry {
    public final long a;
    public final Thread.State b;
    public final String c;
    public final int d;
    public final ArrayList e;
    public final int f;

    public rry(long j, Thread.State state, String str, int i, ArrayList arrayList, int i2) {
        this.a = j;
        this.b = state;
        this.c = str;
        this.d = i;
        this.e = arrayList;
        this.f = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rry)) {
            return false;
        }
        rry rryVar = (rry) obj;
        return this.a == rryVar.a && this.b == rryVar.b && Intrinsics.f(this.c, rryVar.c) && this.d == rryVar.d && this.e.equals(rryVar.e) && this.f == rryVar.f;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        Thread.State state = this.b;
        int iHashCode2 = (iHashCode + (state == null ? 0 : state.hashCode())) * 31;
        String str = this.c;
        return Integer.hashCode(this.f) + jwo.c(this.e, d6e.a(this.d, (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        return "ThreadSample(threadId=" + this.a + ", state=" + this.b + ", name=" + this.c + ", priority=" + this.d + ", lines=" + this.e + ", frameCount=" + this.f + ")";
    }
}

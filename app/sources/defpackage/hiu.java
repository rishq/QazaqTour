package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hiu {
    public final long a;
    public final tfg b;
    public final boolean c;

    public hiu(long j, tfg tfgVar, boolean z) {
        tfgVar.getClass();
        this.a = j;
        this.b = tfgVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hiu)) {
            return false;
        }
        hiu hiuVar = (hiu) obj;
        return this.a == hiuVar.a && Intrinsics.f(this.b, hiuVar.b) && this.c == hiuVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fbu.b(Long.hashCode(this.a) * 31, 31, this.b.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SaveToListContentViewState(currentUserId=");
        sb.append(this.a);
        sb.append(", lists=");
        sb.append(this.b);
        return coi.m(sb, ", clickEnabled=", this.c, ")");
    }
}

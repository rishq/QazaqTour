package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i9p implements k9p {
    public final long a;
    public final nn9 b;
    public final ntk c;
    public final long d;

    public i9p(long j, nn9 nn9Var, ntk ntkVar, long j2) {
        nn9Var.getClass();
        ntkVar.getClass();
        this.a = j;
        this.b = nn9Var;
        this.c = ntkVar;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i9p)) {
            return false;
        }
        i9p i9pVar = (i9p) obj;
        return this.a == i9pVar.a && Intrinsics.f(this.b, i9pVar.b) && Intrinsics.f(this.c, i9pVar.c) && this.d == i9pVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + jg3.a(this.c.a, (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Data(parkId=");
        sb.append(this.a);
        sb.append(", downloadState=");
        sb.append(this.b);
        sb.append(", downloadSizeMb=");
        sb.append(this.c);
        sb.append(", numberOfTrails=");
        return d6e.r(sb, ")", this.d);
    }
}

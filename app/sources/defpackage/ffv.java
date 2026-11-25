package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ffv extends ifv {
    public final String b;
    public final List c;
    public final long d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ffv(String str, List list, long j) {
        super(false);
        str.getClass();
        list.getClass();
        this.b = str;
        this.c = list;
        this.d = j;
    }

    @Override // defpackage.ifv
    public final String a() {
        return this.b;
    }

    @Override // defpackage.ifv
    public final List b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ffv)) {
            return false;
        }
        ffv ffvVar = (ffv) obj;
        return Intrinsics.f(this.b, ffvVar.b) && Intrinsics.f(this.c, ffvVar.c) && this.d == ffvVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + fbu.b(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Activity(routeName=");
        sb.append(this.b);
        sb.append(", routeStats=");
        sb.append(this.c);
        sb.append(", remoteId=");
        return d6e.r(sb, ")", this.d);
    }
}

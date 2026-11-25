package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class usq {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final float f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final long j;
    public final float k;
    public final long l;
    public final long m;

    public usq(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, ArrayList arrayList, long j5, float f2, long j6, long j7) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = z;
        this.f = f;
        this.g = i;
        this.h = z2;
        this.i = arrayList;
        this.j = j5;
        this.k = f2;
        this.l = j6;
        this.m = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof usq)) {
            return false;
        }
        usq usqVar = (usq) obj;
        return uq50.D(this.a, usqVar.a) && this.b == usqVar.b && z1o.d(this.c, usqVar.c) && z1o.d(this.d, usqVar.d) && this.e == usqVar.e && Float.compare(this.f, usqVar.f) == 0 && this.g == usqVar.g && this.h == usqVar.h && this.i.equals(usqVar.i) && z1o.d(this.j, usqVar.j) && Float.compare(this.k, usqVar.k) == 0 && z1o.d(this.l, usqVar.l) && z1o.d(this.m, usqVar.m);
    }

    public final int hashCode() {
        return Long.hashCode(this.m) + u.b(h18.b(u.b(jwo.c(this.i, jg3.b(d6e.a(this.g, h18.b(jg3.b(u.b(u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), this.f, 31), 31), 31, this.h), 31), 31, this.j), this.k, 31), 31, this.l);
    }

    public final String toString() {
        return "PointerInputEventData(id=" + ((Object) uq50.n0(this.a)) + ", uptime=" + this.b + ", positionOnScreen=" + ((Object) z1o.k(this.c)) + ", position=" + ((Object) z1o.k(this.d)) + ", down=" + this.e + ", pressure=" + this.f + ", type=" + ((Object) ctq.a(this.g)) + ", activeHover=" + this.h + ", historical=" + this.i + ", scrollDelta=" + ((Object) z1o.k(this.j)) + ", scaleGestureFactor=" + this.k + ", panGestureOffset=" + ((Object) z1o.k(this.l)) + ", originalEventPosition=" + ((Object) z1o.k(this.m)) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}

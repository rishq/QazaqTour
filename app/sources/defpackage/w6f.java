package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w6f {
    public final x8g a;
    public final ufx b;
    public final ufx c;
    public final e9g d = a9g.b;

    public w6f(x8g x8gVar, ufx ufxVar, ufx ufxVar2) {
        this.a = x8gVar;
        this.b = ufxVar;
        this.c = ufxVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w6f)) {
            return false;
        }
        w6f w6fVar = (w6f) obj;
        return Intrinsics.f(this.a, w6fVar.a) && Intrinsics.f(this.b, w6fVar.b) && Intrinsics.f(this.c, w6fVar.c) && Intrinsics.f(this.d, w6fVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + h18.c(this.c, h18.c(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "GroundReportPinIcon(icon=" + this.a + ", backgroundColor=" + this.b + ", iconColor=" + this.c + ", iconStyle=" + this.d + ")";
    }
}

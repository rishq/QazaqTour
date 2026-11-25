package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z3u implements a4u {
    public final long a;
    public final int b;
    public final quq c;

    public z3u(long j, int i, quq quqVar) {
        this.a = j;
        this.b = i;
        this.c = quqVar;
    }

    @Override // defpackage.a4u
    public final Integer a() {
        return Integer.valueOf(this.b);
    }

    @Override // defpackage.a4u
    public final quq b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3u)) {
            return false;
        }
        z3u z3uVar = (z3u) obj;
        return this.a == z3uVar.a && this.b == z3uVar.b && Intrinsics.f(this.c, z3uVar.c);
    }

    public final int hashCode() {
        int iA = d6e.a(this.b, Long.hashCode(this.a) * 31, 31);
        quq quqVar = this.c;
        return iA + (quqVar == null ? 0 : quqVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbN = yjx.n(this.a, "SegmentSwitch(localMapId=", ", segmentIndex=", this.b);
        sbN.append(", polylineWithSections=");
        sbN.append(this.c);
        sbN.append(")");
        return sbN.toString();
    }
}

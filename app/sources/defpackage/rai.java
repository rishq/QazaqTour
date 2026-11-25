package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rai {
    public final ufx a;
    public final ufx b;
    public final float c;

    public rai(ufx ufxVar, ufx ufxVar2, float f) {
        this.a = ufxVar;
        this.b = ufxVar2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rai)) {
            return false;
        }
        rai raiVar = (rai) obj;
        return Intrinsics.f(this.a, raiVar.a) && Intrinsics.f(this.b, raiVar.b) && Float.compare(this.c, raiVar.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + h18.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineGraphMarkerColors(color=");
        sb.append(this.a);
        sb.append(", borderColor=");
        sb.append(this.b);
        sb.append(", alpha=");
        return cy3.g(this.c, ")", sb);
    }
}

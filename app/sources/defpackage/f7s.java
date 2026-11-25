package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f7s {
    public final String a;
    public final float b;
    public final float c;

    public f7s(String str, float f, float f2) {
        str.getClass();
        this.a = str;
        this.b = f;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f7s)) {
            return false;
        }
        f7s f7sVar = (f7s) obj;
        return Intrinsics.f(this.a, f7sVar.a) && Float.compare(this.b, f7sVar.b) == 0 && Float.compare(this.c, f7sVar.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + h18.b(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailSnapshot(name=");
        sb.append(this.a);
        sb.append(", geostatsLength=");
        sb.append(this.b);
        sb.append(", geostatsElevationGain=");
        return cy3.g(this.c, ")", sb);
    }
}

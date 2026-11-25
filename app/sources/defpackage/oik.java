package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oik {
    public final String a;
    public final float b;
    public final Long c;

    public oik(String str, float f, Long l) {
        str.getClass();
        this.a = str;
        this.b = f;
        this.c = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oik)) {
            return false;
        }
        oik oikVar = (oik) obj;
        return Intrinsics.f(this.a, oikVar.a) && Float.compare(this.b, oikVar.b) == 0 && Intrinsics.f(this.c, oikVar.c);
    }

    public final int hashCode() {
        int iB = h18.b(this.a.hashCode() * 31, this.b, 31);
        Long l = this.c;
        return iB + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Bundle(status=");
        sb.append(this.a);
        sb.append(", completionFraction=");
        sb.append(this.b);
        sb.append(", sizeBytes=");
        return h18.m(sb, this.c, ")");
    }
}

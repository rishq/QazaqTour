package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h7w {
    public static final h7w h = new h7w(0.0f, 0.0f, m6w.b, 0.0f, false, 0.0f, false);
    public final float a;
    public final float b;
    public final p6w c;
    public final float d;
    public final boolean e;
    public final float f;
    public final boolean g;

    public h7w(float f, float f2, p6w p6wVar, float f3, boolean z, float f4, boolean z2) {
        p6wVar.getClass();
        this.a = f;
        this.b = f2;
        this.c = p6wVar;
        this.d = f3;
        this.e = z;
        this.f = f4;
        this.g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h7w)) {
            return false;
        }
        h7w h7wVar = (h7w) obj;
        return Float.compare(this.a, h7wVar.a) == 0 && Float.compare(this.b, h7wVar.b) == 0 && Intrinsics.f(this.c, h7wVar.c) && Float.compare(this.d, h7wVar.d) == 0 && this.e == h7wVar.e && Float.compare(this.f, h7wVar.f) == 0 && this.g == h7wVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + h18.b(jg3.b(h18.b((this.c.hashCode() + h18.b(Float.hashCode(this.a) * 31, this.b, 31)) * 31, this.d, 31), 31, this.e), this.f, 31);
    }

    public final String toString() {
        StringBuilder sbU = rr4.u("SheetStateConfig(anchorOffset=", this.a, ", cornerRadius=", this.b, ", detentHeight=");
        sbU.append(this.c);
        sbU.append(", dragHandleAlpha=");
        sbU.append(this.d);
        sbU.append(", hasDragHandle=");
        sbU.append(this.e);
        sbU.append(", topPadding=");
        sbU.append(this.f);
        sbU.append(", isFullScreen=");
        return u.m(")", sbU, this.g);
    }
}

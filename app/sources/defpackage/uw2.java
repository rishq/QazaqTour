package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uw2 {
    public final String a;
    public final boolean b;
    public final tw2 c;

    public uw2(String str, boolean z, tw2 tw2Var) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = tw2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uw2)) {
            return false;
        }
        uw2 uw2Var = (uw2) obj;
        return Intrinsics.f(this.a, uw2Var.a) && this.b == uw2Var.b && Intrinsics.f(this.c, uw2Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + jg3.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "AvatarUiModel(displayName=", this.a, ", isPro=", ", imageSource=");
        sbR.append(this.c);
        sbR.append(")");
        return sbR.toString();
    }
}

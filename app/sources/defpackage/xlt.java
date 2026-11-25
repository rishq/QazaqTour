package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xlt {
    public final cpy a;
    public final Integer b;
    public final boolean c;

    public xlt(bpy bpyVar, Integer num, boolean z) {
        this.a = bpyVar;
        this.b = num;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xlt)) {
            return false;
        }
        xlt xltVar = (xlt) obj;
        return Intrinsics.f(this.a, xltVar.a) && Intrinsics.f(this.b, xltVar.b) && this.c == xltVar.c;
    }

    public final int hashCode() {
        cpy cpyVar = this.a;
        int iHashCode = (cpyVar == null ? 0 : cpyVar.hashCode()) * 31;
        Integer num = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewItemFollowViewState(contentDescriptionRes=");
        sb.append(this.a);
        sb.append(", drawableRes=");
        sb.append(this.b);
        sb.append(", isUpdating=");
        return u.m(")", sb, this.c);
    }
}

package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i9f {
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;

    public i9f(String str, String str2, Integer num, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i9f)) {
            return false;
        }
        i9f i9fVar = (i9f) obj;
        return this.a.equals(i9fVar.a) && this.b.equals(i9fVar.b) && this.c.equals(i9fVar.c) && Intrinsics.f(this.d, i9fVar.d);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Integer num = this.d;
        return iA + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("GuideContentListItemViewState(title=", this.a, ", analyticsTitle=", this.b, ", content=");
        sbW.append(this.c);
        sbW.append(", illustration=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}

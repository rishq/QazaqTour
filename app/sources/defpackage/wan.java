package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wan extends s2j {
    public final long b;
    public final String c;

    public wan(long j, String str) {
        str.getClass();
        this.b = j;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wan)) {
            return false;
        }
        wan wanVar = (wan) obj;
        return this.b == wanVar.b && Intrinsics.f(this.c, wanVar.c);
    }

    public final int hashCode() {
        return fbu.a(Long.hashCode(this.b) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.b, "HeaderBindingModel(id=", ", title=", this.c);
        sbS.append(", iconImageResId=null)");
        return sbS.toString();
    }
}

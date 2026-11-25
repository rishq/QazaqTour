package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yht {
    public final String a;
    public final String b;
    public final boolean c;

    public yht(String str, String str2, boolean z) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yht)) {
            return false;
        }
        yht yhtVar = (yht) obj;
        return this.a.equals(yhtVar.a) && Intrinsics.f(this.b, yhtVar.b) && this.c == yhtVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.m(")", rr4.w("ReviewFilterOption(uid=", this.a, ", title=", this.b, ", isSelected="), this.c);
    }
}

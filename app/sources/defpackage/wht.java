package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wht {
    public final String a;
    public final String b;
    public final boolean c;

    public wht(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public static wht a(wht whtVar, boolean z) {
        String str = whtVar.a;
        String str2 = whtVar.b;
        whtVar.getClass();
        str.getClass();
        str2.getClass();
        return new wht(str, str2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wht)) {
            return false;
        }
        wht whtVar = (wht) obj;
        return Intrinsics.f(this.a, whtVar.a) && Intrinsics.f(this.b, whtVar.b) && this.c == whtVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.m(")", rr4.w("ReviewFilterOption(uid=", this.a, ", title=", this.b, ", isSelected="), this.c);
    }
}

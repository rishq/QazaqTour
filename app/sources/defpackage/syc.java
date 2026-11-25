package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class syc {
    public final apy a;
    public final String b;
    public final boolean c;

    public syc(apy apyVar, String str, boolean z) {
        str.getClass();
        this.a = apyVar;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof syc)) {
            return false;
        }
        syc sycVar = (syc) obj;
        return this.a.equals(sycVar.a) && Intrinsics.f(this.b, sycVar.b) && this.c == sycVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fbu.a(this.a.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FilterCheckboxOption(title=");
        sb.append(this.a);
        sb.append(", uid=");
        sb.append(this.b);
        sb.append(", isSelected=");
        return u.m(")", sb, this.c);
    }
}

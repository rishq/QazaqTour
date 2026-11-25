package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mdn {
    public final String a;
    public final ldn b;

    public mdn(String str, ldn ldnVar) {
        str.getClass();
        ldnVar.getClass();
        this.a = str;
        this.b = ldnVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mdn)) {
            return false;
        }
        mdn mdnVar = (mdn) obj;
        return Intrinsics.f(this.a, mdnVar.a) && this.b == mdnVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Link(href=" + this.a + ", linkType=" + this.b + ")";
    }
}

package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b0x {
    public final String a;
    public final b2p b;

    public b0x(String str, b2p b2pVar) {
        str.getClass();
        b2pVar.getClass();
        this.a = str;
        this.b = b2pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0x)) {
            return false;
        }
        b0x b0xVar = (b0x) obj;
        return Intrinsics.f(this.a, b0xVar.a) && Intrinsics.f(this.b, b0xVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "StackItem(label=" + this.a + ", painter=" + this.b + ")";
    }
}

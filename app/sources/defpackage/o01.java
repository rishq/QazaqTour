package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o01 {
    public final String a;
    public final tfg b;

    public o01(tfg tfgVar, String str) {
        str.getClass();
        this.a = str;
        this.b = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o01)) {
            return false;
        }
        o01 o01Var = (o01) obj;
        return Intrinsics.f(this.a, o01Var.a) && this.b.equals(o01Var.b);
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Event(name=" + this.a + ", properties=" + this.b + ")";
    }
}

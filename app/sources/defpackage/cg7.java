package defpackage;

import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cg7 implements eg7 {
    public final List a;
    public final String b;

    public cg7(List list) {
        String string = UUID.randomUUID().toString();
        string.getClass();
        list.getClass();
        this.a = list;
        this.b = string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cg7)) {
            return false;
        }
        cg7 cg7Var = (cg7) obj;
        return Intrinsics.f(this.a, cg7Var.a) && this.b.equals(cg7Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Bounds(bounds=" + this.a + ", requestId=" + this.b + ")";
    }
}

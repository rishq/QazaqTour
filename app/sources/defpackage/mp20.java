package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mp20 {
    public final List a;
    public final List b;
    public final List c;

    public mp20(List list, List list2, List list3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.a = list;
        this.b = list2;
        this.c = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mp20)) {
            return false;
        }
        mp20 mp20Var = (mp20) obj;
        return Intrinsics.f(this.a, mp20Var.a) && Intrinsics.f(this.b, mp20Var.b) && Intrinsics.f(this.c, mp20Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.l(")", rr4.x("VisualMediaSelection(images=", ", videos=", ", unsupported=", this.a, this.b), this.c);
    }
}

package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class if00 {
    public final uf00 a;
    public final List b;

    public if00(uf00 uf00Var, List list) {
        list.getClass();
        this.a = uf00Var;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof if00)) {
            return false;
        }
        if00 if00Var = (if00) obj;
        return this.a.equals(if00Var.a) && Intrinsics.f(this.b, if00Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "TrailClusterResource(default=" + this.a + ", textOffset=" + this.b + ")";
    }
}

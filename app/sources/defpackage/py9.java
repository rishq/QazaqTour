package defpackage;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class py9 {
    public final Set a;
    public final Set b;

    public py9(Set set, Set set2) {
        set.getClass();
        set2.getClass();
        this.a = set;
        this.b = set2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof py9)) {
            return false;
        }
        py9 py9Var = (py9) obj;
        return Intrinsics.f(this.a, py9Var.a) && Intrinsics.f(this.b, py9Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ExistingNames(remote=" + this.a + ", customExcludingCurrent=" + this.b + ")";
    }
}

package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f6v implements g6v {
    public final tfg a;
    public final boolean b;

    public f6v(tfg tfgVar) {
        this.a = tfgVar;
        this.b = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f6v)) {
            return false;
        }
        f6v f6vVar = (f6v) obj;
        return Intrinsics.f(this.a, f6vVar.a) && this.b == f6vVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "Ready(suggestions=" + this.a + ", isFilteredResults=" + this.b + ")";
    }

    public f6v(tfg tfgVar, boolean z) {
        this.a = tfgVar;
        this.b = z;
    }
}

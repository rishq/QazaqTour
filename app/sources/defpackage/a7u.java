package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a7u implements e7u {
    public final int a;
    public final List b;

    public a7u(int i, List list) {
        list.getClass();
        this.a = i;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a7u)) {
            return false;
        }
        a7u a7uVar = (a7u) obj;
        return this.a == a7uVar.a && Intrinsics.f(this.b, a7uVar.b);
    }

    @Override // defpackage.e7u
    public final int getIndex() {
        return this.a;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "InsertPaths(index=" + this.a + ", paths=" + this.b + ")";
    }
}

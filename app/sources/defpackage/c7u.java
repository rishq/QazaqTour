package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c7u implements e7u {
    public final int a;
    public final b1u b;

    public c7u(int i, b1u b1uVar) {
        b1uVar.getClass();
        this.a = i;
        this.b = b1uVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c7u)) {
            return false;
        }
        c7u c7uVar = (c7u) obj;
        return this.a == c7uVar.a && Intrinsics.f(this.b, c7uVar.b);
    }

    @Override // defpackage.e7u
    public final int getIndex() {
        return this.a;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ReplaceHandle(index=" + this.a + ", handle=" + this.b + ")";
    }
}

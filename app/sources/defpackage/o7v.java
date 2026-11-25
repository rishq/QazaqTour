package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o7v {
    public final bpy a;
    public final bpy b;
    public final boolean c;

    public o7v(bpy bpyVar, bpy bpyVar2, boolean z) {
        this.a = bpyVar;
        this.b = bpyVar2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o7v)) {
            return false;
        }
        o7v o7vVar = (o7v) obj;
        return Intrinsics.f(this.a, o7vVar.a) && Intrinsics.f(this.b, o7vVar.b) && this.c == o7vVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + d6e.a(this.b.a, Integer.hashCode(this.a.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SecondaryButtonState(text=");
        sb.append(this.a);
        sb.append(", clickLabel=");
        sb.append(this.b);
        sb.append(", isRedButton=");
        return u.m(")", sb, this.c);
    }
}

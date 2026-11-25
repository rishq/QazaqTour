package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class onn {
    public final bpy a;
    public final x8g b;

    public onn(x8g x8gVar, bpy bpyVar) {
        this.a = bpyVar;
        this.b = x8gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof onn)) {
            return false;
        }
        onn onnVar = (onn) obj;
        return this.a.equals(onnVar.a) && Intrinsics.f(this.b, onnVar.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a.a) * 31;
        x8g x8gVar = this.b;
        return iHashCode + (x8gVar == null ? 0 : x8gVar.hashCode());
    }

    public final String toString() {
        return "PrimaryButtonState(text=" + this.a + ", icon=" + this.b + ")";
    }
}

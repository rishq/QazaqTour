package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h44 {
    public final dbg a;
    public final u4r b;

    public h44(dbg dbgVar, u4r u4rVar) {
        u4rVar.getClass();
        this.a = dbgVar;
        this.b = u4rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h44) {
            h44 h44Var = (h44) obj;
            if (this.a == h44Var.a && Intrinsics.f(this.b, h44Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CameraParams(imageCapture=" + this.a + ", previewView=" + this.b + ")";
    }
}

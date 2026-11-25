package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nh7 implements oh7 {
    public final b4i b;
    public final Function1 c;

    public nh7(b4i b4iVar, Function1 function1) {
        b4iVar.getClass();
        function1.getClass();
        this.b = b4iVar;
        this.c = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nh7)) {
            return false;
        }
        nh7 nh7Var = (nh7) obj;
        return Intrinsics.f(this.b, nh7Var.b) && Intrinsics.f(this.c, nh7Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "PreviewIntroBottomSheet(customRouteEditorBottomSheet=" + this.b + ", beginFeaturePreview=" + this.c + ")";
    }
}

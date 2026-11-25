package defpackage;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cuq {
    public final double[][] a;
    public final guq b;

    public cuq(double[][] dArr, guq guqVar) {
        dArr.getClass();
        guqVar.getClass();
        this.a = dArr;
        this.b = guqVar;
    }

    public final guq a() {
        return this.b;
    }

    public final double[][] b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!cuq.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        cuq cuqVar = (cuq) obj;
        return Intrinsics.f(this.b, cuqVar.b) && r52.b(this.a, cuqVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Arrays.deepHashCode(this.a) * 31);
    }
}

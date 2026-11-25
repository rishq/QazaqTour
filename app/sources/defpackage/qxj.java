package defpackage;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qxj implements zxj {
    public final List a;
    public final b40 b;

    public qxj(CopyOnWriteArrayList copyOnWriteArrayList, b40 b40Var) {
        copyOnWriteArrayList.getClass();
        this.a = copyOnWriteArrayList;
        this.b = b40Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qxj)) {
            return false;
        }
        qxj qxjVar = (qxj) obj;
        return Intrinsics.f(this.a, qxjVar.a) && Intrinsics.f(this.b, qxjVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        b40 b40Var = this.b;
        return iHashCode + (b40Var == null ? 0 : b40Var.hashCode());
    }

    public final String toString() {
        return "OnControllersReadyToIntegrate(mapControllers=" + this.a + ", map=" + this.b + ")";
    }
}

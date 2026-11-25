package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wb60 {
    public final Class a;
    public final qg60 b;

    public /* synthetic */ wb60(Class cls, qg60 qg60Var) {
        this.a = cls;
        this.b = qg60Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wb60)) {
            return false;
        }
        wb60 wb60Var = (wb60) obj;
        return wb60Var.a.equals(this.a) && wb60Var.b.equals(this.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public final String toString() {
        return d6e.B(this.a.getSimpleName(), ", object identifier: ", String.valueOf(this.b));
    }
}

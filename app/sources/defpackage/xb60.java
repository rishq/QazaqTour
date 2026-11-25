package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xb60 {
    public final Class a;
    public final Class b;

    public /* synthetic */ xb60(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xb60)) {
            return false;
        }
        xb60 xb60Var = (xb60) obj;
        return xb60Var.a.equals(this.a) && xb60Var.b.equals(this.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public final String toString() {
        return d6e.B(this.a.getSimpleName(), " with serialization type: ", this.b.getSimpleName());
    }
}

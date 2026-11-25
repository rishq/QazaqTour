package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u9x implements v9x {
    public final List a;
    public final double b;

    public u9x(List list) {
        list.getClass();
        this.a = list;
        this.b = x2j.Z(list) / 0.001d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u9x) && Intrinsics.f(this.a, ((u9x) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yjx.j("Success(coordinates=", ")", this.a);
    }
}

package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e1d {
    public static final e1d b = new e1d(iz4.j(new x0d(true), new y0d(true), new v0d(false), new w0d(false), new a1d(false), new b1d(false), new u0d(false), new z0d(false), new c1d(false)));
    public final List a;

    public e1d(List list) {
        list.getClass();
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e1d) && Intrinsics.f(this.a, ((e1d) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yjx.j("FilterTagState(tags=", ")", this.a);
    }
}

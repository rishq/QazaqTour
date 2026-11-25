package defpackage;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g76 {
    public final Object a;
    public final Object b;
    public final u76 c;
    public final t76 d;
    public final u76 e;
    public final t76 f;

    public g76(Object obj) {
        this.a = obj;
        new LinkedHashMap();
        this.b = obj;
        this.c = new u76(obj, -2, this);
        this.d = new t76(obj, 0, this);
        this.e = new u76(obj, -1, this);
        this.f = new t76(obj, 1, this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g76) {
            return Intrinsics.f(this.b, ((g76) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}

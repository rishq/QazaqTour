package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class w7a {
    public final String a;
    public final long b;
    public final Map c;

    public w7a(String str, Map map, long j) {
        str.getClass();
        this.a = str;
        this.b = j;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!w7a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        w7a w7aVar = (w7a) obj;
        return this.b == w7aVar.b && Intrinsics.f(this.a, w7aVar.a) && this.c.equals(w7aVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(Long.hashCode(this.b) * 31, 31, this.a);
    }
}

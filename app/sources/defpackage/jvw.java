package defpackage;

import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jvw implements ivw {
    public final qfj a;
    public final String b;
    public final String c;
    public final Throwable d;
    public final Map e;
    public final Set f;

    public jvw(qfj qfjVar, String str, String str2, Throwable th, Map map, Set set) {
        qfjVar.getClass();
        str.getClass();
        str2.getClass();
        map.getClass();
        set.getClass();
        this.a = qfjVar;
        this.b = str;
        this.c = str2;
        this.d = th;
        this.e = map;
        this.f = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jvw)) {
            return false;
        }
        jvw jvwVar = (jvw) obj;
        return this.a == jvwVar.a && Intrinsics.f(this.b, jvwVar.b) && Intrinsics.f(this.c, jvwVar.c) && Intrinsics.f(this.d, jvwVar.d) && Intrinsics.f(this.e, jvwVar.e) && Intrinsics.f(this.f, jvwVar.f);
    }

    @Override // defpackage.ivw
    public final String getName() {
        return d6e.o(this.b, "::", this.c);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Throwable th = this.d;
        return this.f.hashCode() + yjx.a((iA + (th == null ? 0 : th.hashCode())) * 31, 31, this.e);
    }

    public final String toString() {
        return "LogEvent(level=" + this.a + ", tag=" + this.b + ", message=" + this.c + ", throwable=" + this.d + ", properties=" + this.e + ", optional=" + this.f + ")";
    }
}

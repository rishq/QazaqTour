package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class uul {
    public final String a;
    public final int b;
    public final long c;

    public uul(String str, int i, long j) {
        this.a = str;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!getClass().equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        uul uulVar = (uul) obj;
        return this.b == uulVar.b && this.c == uulVar.c && Intrinsics.f(this.a, uulVar.a);
    }

    public final int hashCode() {
        return this.a.hashCode() + u.b(this.b * 31, 31, this.c);
    }
}

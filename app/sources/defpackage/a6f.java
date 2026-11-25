package defpackage;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a6f {
    public final String a;
    public final wzk b;
    public final Set c;
    public final boolean d;

    public a6f(String str, wzk wzkVar, Set set, boolean z) {
        wzkVar.getClass();
        set.getClass();
        this.a = str;
        this.b = wzkVar;
        this.c = set;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a6f)) {
            return false;
        }
        a6f a6fVar = (a6f) obj;
        return this.a.equals(a6fVar.a) && this.b == a6fVar.b && Intrinsics.f(this.c, a6fVar.c) && this.d == a6fVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + fbu.c(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "GridMenuRequest(context=" + d6e.B("MapPageContextKey(value=", this.a, ")") + ", mode=" + this.b + ", supportedLayers=" + this.c + ", hasTrailDetails=" + this.d + ")";
    }
}

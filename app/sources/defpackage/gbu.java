package defpackage;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gbu {
    public static final gbu d;
    public final Set a;
    public final Set b;
    public final Set c;

    static {
        jaa jaaVar = jaa.b;
        d = new gbu(jaaVar, jaaVar, jaaVar);
    }

    public gbu(Set set, Set set2, Set set3) {
        set.getClass();
        set2.getClass();
        set3.getClass();
        this.a = set;
        this.b = set2;
        this.c = set3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gbu)) {
            return false;
        }
        gbu gbuVar = (gbu) obj;
        return Intrinsics.f(this.a, gbuVar.a) && Intrinsics.f(this.b, gbuVar.b) && Intrinsics.f(this.c, gbuVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "RoutingPreferenceOptions(optimizeFor=" + this.a + ", elevationGain=" + this.b + ", surfaceTypes=" + this.c + ")";
    }
}

package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kbu {
    public static final kbu d = new kbu(null, null, jaa.b);
    public final ibu a;
    public final hbu b;
    public final Set c;

    public kbu(ibu ibuVar, hbu hbuVar, Set set) {
        set.getClass();
        this.a = ibuVar;
        this.b = hbuVar;
        this.c = set;
    }

    public static kbu a(kbu kbuVar, ibu ibuVar, hbu hbuVar, LinkedHashSet linkedHashSet, int i) {
        if ((i & 1) != 0) {
            ibuVar = kbuVar.a;
        }
        if ((i & 2) != 0) {
            hbuVar = kbuVar.b;
        }
        Set set = linkedHashSet;
        if ((i & 4) != 0) {
            set = kbuVar.c;
        }
        kbuVar.getClass();
        set.getClass();
        return new kbu(ibuVar, hbuVar, set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kbu)) {
            return false;
        }
        kbu kbuVar = (kbu) obj;
        return this.a == kbuVar.a && this.b == kbuVar.b && Intrinsics.f(this.c, kbuVar.c);
    }

    public final int hashCode() {
        ibu ibuVar = this.a;
        int iHashCode = (ibuVar == null ? 0 : ibuVar.hashCode()) * 31;
        hbu hbuVar = this.b;
        return this.c.hashCode() + ((iHashCode + (hbuVar != null ? hbuVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "RoutingPreferences(optimizeFor=" + this.a + ", elevationGain=" + this.b + ", surfaceTypes=" + this.c + ")";
    }
}

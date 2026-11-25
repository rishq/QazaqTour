package defpackage;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kex {
    public final Instant a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public final Integer f;
    public final List g;

    public kex(Instant instant, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, Integer num, List list) {
        this.a = instant;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = arrayList3;
        this.e = arrayList4;
        this.f = num;
        this.g = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kex)) {
            return false;
        }
        kex kexVar = (kex) obj;
        return this.a.equals(kexVar.a) && this.b.equals(kexVar.b) && this.c.equals(kexVar.c) && this.d.equals(kexVar.d) && this.e.equals(kexVar.e) && Intrinsics.f(this.f, kexVar.f) && this.g.equals(kexVar.g);
    }

    public final int hashCode() {
        int iC = jwo.c(this.e, jwo.c(this.d, jwo.c(this.c, jwo.c(this.b, this.a.hashCode() * 31, 31), 31), 31), 31);
        Integer num = this.f;
        return this.g.hashCode() + ((iC + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StyleCompositionSnapshot(capturedAt=");
        sb.append(this.a);
        sb.append(", styles=");
        sb.append(this.b);
        sb.append(", tilesets=");
        sb.append(this.c);
        sb.append(", stylePacks=");
        sb.append(this.d);
        sb.append(", expectations=");
        sb.append(this.e);
        sb.append(", observedTileServerPort=");
        sb.append(this.f);
        sb.append(", readErrors=");
        return u.l(")", sb, this.g);
    }
}

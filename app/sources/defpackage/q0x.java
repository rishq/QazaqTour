package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q0x implements r0x {
    public final List a;
    public final boolean b;
    public final uyb c;
    public final boolean d;

    public q0x(List list, boolean z, uyb uybVar, boolean z2) {
        uybVar.getClass();
        this.a = list;
        this.b = z;
        this.c = uybVar;
        this.d = z2;
    }

    public static q0x a(q0x q0xVar, List list, boolean z, uyb uybVar, boolean z2, int i) {
        if ((i & 1) != 0) {
            list = q0xVar.a;
        }
        if ((i & 2) != 0) {
            z = q0xVar.b;
        }
        if ((i & 4) != 0) {
            uybVar = q0xVar.c;
        }
        if ((i & 8) != 0) {
            z2 = q0xVar.d;
        }
        uybVar.getClass();
        return new q0x(list, z, uybVar, z2);
    }

    public final int b() {
        List list = this.a;
        int i = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((k0x) it.next()).e && (i = i + 1) < 0) {
                iz4.o();
                throw null;
            }
        }
        return i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0x)) {
            return false;
        }
        q0x q0xVar = (q0x) obj;
        return this.a.equals(q0xVar.a) && this.b == q0xVar.b && Intrinsics.f(this.c, q0xVar.c) && this.d == q0xVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + jg3.b(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "Ready(stamps=" + this.a + ", showExploreTheParkSheet=" + this.b + ", exploreTheParkViewState=" + this.c + ", showCollectStampErrorToast=" + this.d + ")";
    }
}

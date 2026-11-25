package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ida {
    public static final hda Companion = new hda();
    public final gda a;
    public final int b;

    public /* synthetic */ ida(int i, gda gdaVar, int i2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, dda.a.getDescriptor());
            throw null;
        }
        this.a = gdaVar;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ida)) {
            return false;
        }
        ida idaVar = (ida) obj;
        return Intrinsics.f(this.a, idaVar.a) && this.b == idaVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Location(center=" + this.a + ", maxRadius=" + this.b + ")";
    }

    public ida(gda gdaVar) {
        this.a = gdaVar;
        this.b = Level.ERROR_INT;
    }
}

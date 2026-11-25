package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f3a {
    public static final f3a f = new f3a(isg.H(new e3a[0]), null, isg.H(new Integer[0]), isg.H(new oai[0]));
    public final tfg a;
    public final q0u b;
    public final tfg c;
    public final tfg d;
    public final boolean e;

    public f3a(tfg tfgVar, q0u q0uVar, tfg tfgVar2, tfg tfgVar3) {
        this.a = tfgVar;
        this.b = q0uVar;
        this.c = tfgVar2;
        this.d = tfgVar3;
        List list = tfgVar.b;
        boolean z = true;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((e3a) it.next()).e) {
                    z = false;
                    break;
                }
            }
        }
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f3a)) {
            return false;
        }
        f3a f3aVar = (f3a) obj;
        return this.a.equals(f3aVar.a) && Intrinsics.f(this.b, f3aVar.b) && this.c.equals(f3aVar.c) && this.d.equals(f3aVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.b.hashCode() * 31;
        q0u q0uVar = this.b;
        return this.d.b.hashCode() + fbu.b((iHashCode + (q0uVar == null ? 0 : Long.hashCode(q0uVar.a))) * 31, 31, this.c.b);
    }

    public final String toString() {
        return "ElevationSegmentData(segments=" + this.a + ", selectedRouteSegmentId=" + this.b + ", dividerIndices=" + this.c + ", internalSegmentMarkers=" + this.d + ")";
    }
}

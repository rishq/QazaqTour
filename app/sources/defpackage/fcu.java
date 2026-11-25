package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class fcu {
    public static final bcu Companion = new bcu();
    public static final xvh[] d;
    public final tov a;
    public final List b;
    public final nov c;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        d = new xvh[]{myh.a(f2iVar, new o4u((byte) 24)), myh.a(f2iVar, new o4u((byte) 25)), null};
    }

    public /* synthetic */ fcu(int i, tov tovVar, List list, nov novVar) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, acu.a.getDescriptor());
            throw null;
        }
        this.a = tovVar;
        this.b = list;
        if ((i & 4) != 0) {
            this.c = novVar;
        } else {
            int i2 = 0;
            this.c = new nov(i2, i2, i2, ModuleDescriptor.MODULE_VERSION);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fcu)) {
            return false;
        }
        fcu fcuVar = (fcu) obj;
        return this.a == fcuVar.a && Intrinsics.f(this.b, fcuVar.b) && Intrinsics.f(this.c, fcuVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "RoutingRouteRequestApiModelLegacy(routingMode=" + this.a + ", locations=" + this.b + ", costings=" + this.c + ")";
    }
}

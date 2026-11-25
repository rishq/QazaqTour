package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class zbu {
    public static final sbu Companion = new sbu();
    public static final xvh[] e;
    public final tov a;
    public final List b;
    public final nov c;
    public final boolean d;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        e = new xvh[]{myh.a(f2iVar, new o4u((byte) 21)), myh.a(f2iVar, new o4u((byte) 22)), null, null};
    }

    public /* synthetic */ zbu(int i, tov tovVar, List list, nov novVar, boolean z) {
        if (11 != (i & 11)) {
            waj.j0(i, 11, rbu.a.getDescriptor());
            throw null;
        }
        this.a = tovVar;
        this.b = list;
        if ((i & 4) == 0) {
            int i2 = 0;
            this.c = new nov(i2, i2, i2, ModuleDescriptor.MODULE_VERSION);
        } else {
            this.c = novVar;
        }
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zbu)) {
            return false;
        }
        zbu zbuVar = (zbu) obj;
        return this.a == zbuVar.a && Intrinsics.f(this.b, zbuVar.b) && Intrinsics.f(this.c, zbuVar.c) && this.d == zbuVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "RoutingRouteRequestApiModel(routingMode=" + this.a + ", routes=" + this.b + ", costings=" + this.c + ", activityTypeChange=" + this.d + ")";
    }

    public zbu(tov tovVar, List list, nov novVar, boolean z) {
        tovVar.getClass();
        list.getClass();
        this.a = tovVar;
        this.b = list;
        this.c = novVar;
        this.d = z;
    }
}

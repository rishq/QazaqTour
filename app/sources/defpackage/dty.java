package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dty {
    public static final dty d;
    public final boolean a;
    public final String b;
    public final Map c;

    static {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        d = new dty(null, aaaVar, false);
    }

    public dty(String str, Map map, boolean z) {
        this.a = z;
        this.b = str;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dty)) {
            return false;
        }
        dty dtyVar = (dty) obj;
        return this.a == dtyVar.a && Intrinsics.f(this.b, dtyVar.b) && this.c.equals(dtyVar.c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "TilesetDiskReport(isMeasured=" + this.a + ", root=" + this.b + ", byTilesetId=" + this.c + ")";
    }
}

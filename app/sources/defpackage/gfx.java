package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class gfx {
    public static final ffx Companion = new ffx();
    public static final xvh[] d;
    public final Map a;
    public final List b;
    public final Map c;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        d = new xvh[]{myh.a(f2iVar, new qtw((byte) 16)), myh.a(f2iVar, new qtw((byte) 17)), myh.a(f2iVar, new qtw((byte) 18))};
    }

    public /* synthetic */ gfx(int i, Map map, List list, Map map2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, efx.a.getDescriptor());
            throw null;
        }
        this.a = map;
        this.b = list;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gfx)) {
            return false;
        }
        gfx gfxVar = (gfx) obj;
        return Intrinsics.f(this.a, gfxVar.a) && Intrinsics.f(this.b, gfxVar.b) && Intrinsics.f(this.c, gfxVar.c);
    }

    public final int hashCode() {
        int iB = fbu.b(this.a.hashCode() * 31, 31, this.b);
        Map map = this.c;
        return iB + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        return "StyleJson(sources=" + this.a + ", layers=" + this.b + ", featuresets=" + this.c + ")";
    }
}

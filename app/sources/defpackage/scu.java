package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class scu {
    public static final ocu Companion = new ocu();
    public static final xvh[] f;
    public final tov a;
    public final List b;
    public final Long c;
    public final eov d;
    public final nov e;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        f = new xvh[]{myh.a(f2iVar, new o4u((byte) 29)), myh.a(f2iVar, new mcu((byte) 0)), null, null, null};
    }

    public /* synthetic */ scu(int i, tov tovVar, List list, Long l, eov eovVar, nov novVar) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, ncu.a.getDescriptor());
            throw null;
        }
        this.a = tovVar;
        this.b = list;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = l;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = eovVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = novVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof scu)) {
            return false;
        }
        scu scuVar = (scu) obj;
        return this.a == scuVar.a && Intrinsics.f(this.b, scuVar.b) && Intrinsics.f(this.c, scuVar.c) && this.d == scuVar.d && Intrinsics.f(this.e, scuVar.e);
    }

    public final int hashCode() {
        int iB = fbu.b(this.a.hashCode() * 31, 31, this.b);
        Long l = this.c;
        int iHashCode = (iB + (l == null ? 0 : l.hashCode())) * 31;
        eov eovVar = this.d;
        int iHashCode2 = (iHashCode + (eovVar == null ? 0 : eovVar.hashCode())) * 31;
        nov novVar = this.e;
        return iHashCode2 + (novVar != null ? novVar.hashCode() : 0);
    }

    public final String toString() {
        return "RoutingTakeMeThereRequestApiModel(routingMode=" + this.a + ", locations=" + this.b + ", atMapId=" + this.c + ", activityUid=" + this.d + ", costings=" + this.e + ")";
    }

    public scu(tov tovVar, ArrayList arrayList, Long l, eov eovVar) {
        tovVar.getClass();
        this.a = tovVar;
        this.b = arrayList;
        this.c = l;
        this.d = eovVar;
        this.e = null;
    }
}

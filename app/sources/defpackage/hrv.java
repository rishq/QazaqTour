package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class hrv {
    public static final mqv Companion = new mqv();
    public static final xvh[] d;
    public final List a;
    public final List b;
    public final Map c;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        d = new xvh[]{myh.a(f2iVar, new mcu((byte) 28)), myh.a(f2iVar, new mcu((byte) 29)), myh.a(f2iVar, new kqv((byte) 0))};
    }

    public hrv(int i, List list, List list2, Map map) {
        this.a = (i & 1) == 0 ? y9a.b : list;
        if ((i & 2) == 0) {
            this.b = y9a.b;
        } else {
            this.b = list2;
        }
        if ((i & 4) != 0) {
            this.c = map;
            return;
        }
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this.c = aaaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hrv)) {
            return false;
        }
        hrv hrvVar = (hrv) obj;
        return Intrinsics.f(this.a, hrvVar.a) && Intrinsics.f(this.b, hrvVar.b) && Intrinsics.f(this.c, hrvVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbX = rr4.x("SessionDataExport(sessions=", ", permanentProperties=", ", processProperties=", this.a, this.b);
        sbX.append(this.c);
        sbX.append(")");
        return sbX.toString();
    }

    public hrv(ArrayList arrayList, ArrayList arrayList2, LinkedHashMap linkedHashMap) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = linkedHashMap;
    }
}

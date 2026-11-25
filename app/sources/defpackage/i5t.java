package defpackage;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i5t implements p73 {
    public final long b;
    public final v30 c;
    public final Map d;
    public final bgg e;
    public final boolean f;
    public final tfg g;
    public final Collection h;
    public final boolean i;

    public i5t(long j, v30 v30Var, Map map, bgg bggVar, boolean z) {
        map.getClass();
        bggVar.getClass();
        this.b = j;
        this.c = v30Var;
        this.d = map;
        this.e = bggVar;
        this.f = z;
        this.g = isg.c0(map.keySet());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (bggVar.b.contains((jl4) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.h = linkedHashMap.values();
        this.i = !this.e.isEmpty();
    }

    public static i5t c(i5t i5tVar, long j, v30 v30Var, LinkedHashMap linkedHashMap, bgg bggVar, boolean z, int i) {
        if ((i & 1) != 0) {
            j = i5tVar.b;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            v30Var = i5tVar.c;
        }
        v30 v30Var2 = v30Var;
        Map map = linkedHashMap;
        if ((i & 4) != 0) {
            map = i5tVar.d;
        }
        Map map2 = map;
        if ((i & 8) != 0) {
            bggVar = i5tVar.e;
        }
        bgg bggVar2 = bggVar;
        if ((i & 16) != 0) {
            z = i5tVar.f;
        }
        i5tVar.getClass();
        map2.getClass();
        bggVar2.getClass();
        return new i5t(j2, v30Var2, map2, bggVar2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i5t)) {
            return false;
        }
        i5t i5tVar = (i5t) obj;
        return this.b == i5tVar.b && Intrinsics.f(this.c, i5tVar.c) && Intrinsics.f(this.d, i5tVar.d) && Intrinsics.f(this.e, i5tVar.e) && this.f == i5tVar.f;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.b) * 31;
        v30 v30Var = this.c;
        return Boolean.hashCode(this.f) + fbu.c(this.e.b, yjx.a((iHashCode + (v30Var == null ? 0 : Long.hashCode(v30Var.a))) * 31, 31, this.d), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReportConditionsViewState(mapLocalId=");
        sb.append(this.b);
        sb.append(", trailRemoteId=");
        sb.append(this.c);
        sb.append(", conditionsMap=");
        sb.append(this.d);
        sb.append(", selectedConditions=");
        sb.append(this.e);
        return coi.m(sb, ", isToastErrorVisible=", this.f, ")");
    }
}

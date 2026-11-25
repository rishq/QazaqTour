package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tyj extends vyj {
    public final LinkedHashMap a;
    public final Map b;
    public final Map c;
    public final LinkedHashMap d;
    public final Map e;
    public final Map f;

    public tyj(LinkedHashMap linkedHashMap, Map map, Map map2, LinkedHashMap linkedHashMap2, Map map3, Map map4) {
        map.getClass();
        map2.getClass();
        map3.getClass();
        map4.getClass();
        this.a = linkedHashMap;
        this.b = map;
        this.c = map2;
        this.d = linkedHashMap2;
        this.e = map3;
        this.f = map4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tyj)) {
            return false;
        }
        tyj tyjVar = (tyj) obj;
        return this.a.equals(tyjVar.a) && Intrinsics.f(this.b, tyjVar.b) && Intrinsics.f(this.c, tyjVar.c) && this.d.equals(tyjVar.d) && Intrinsics.f(this.e, tyjVar.e) && Intrinsics.f(this.f, tyjVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + yjx.a((this.d.hashCode() + yjx.a(yjx.a(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31, 31, this.e);
    }

    public final String toString() {
        return "Available(localMapDictionary=" + this.a + ", localToRemoteId=" + this.b + ", remoteToLocalId=" + this.c + ", ownedSubstituteMapLocalIdForOriginalMapRemoteId=" + this.d + ", mapLayerDownloadsByMapLocalId=" + this.e + ", mapLayerDownloadTileStatuses=" + this.f + ")";
    }
}

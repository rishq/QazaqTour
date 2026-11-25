package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gel implements hel {
    public final String a;
    public final int b;
    public final tfg c;
    public final fel d;
    public final Map e;
    public final Map f;
    public final boolean g;

    public gel(String str, int i, tfg tfgVar, fel felVar, Map map, Map map2, boolean z) {
        str.getClass();
        map.getClass();
        map2.getClass();
        this.a = str;
        this.b = i;
        this.c = tfgVar;
        this.d = felVar;
        this.e = map;
        this.f = map2;
        this.g = z;
    }

    public static gel a(gel gelVar, fel felVar, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, boolean z, int i) {
        String str = gelVar.a;
        int i2 = gelVar.b;
        tfg tfgVar = gelVar.c;
        if ((i & 8) != 0) {
            felVar = gelVar.d;
        }
        fel felVar2 = felVar;
        Map map = linkedHashMap;
        if ((i & 16) != 0) {
            map = gelVar.e;
        }
        Map map2 = map;
        Map map3 = linkedHashMap2;
        if ((i & 32) != 0) {
            map3 = gelVar.f;
        }
        Map map4 = map3;
        if ((i & 64) != 0) {
            z = gelVar.g;
        }
        gelVar.getClass();
        str.getClass();
        map2.getClass();
        map4.getClass();
        return new gel(str, i2, tfgVar, felVar2, map2, map4, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gel)) {
            return false;
        }
        gel gelVar = (gel) obj;
        return Intrinsics.f(this.a, gelVar.a) && this.b == gelVar.b && this.c.equals(gelVar.c) && this.d.equals(gelVar.d) && Intrinsics.f(this.e, gelVar.e) && Intrinsics.f(this.f, gelVar.f) && this.g == gelVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + yjx.a(yjx.a((this.d.hashCode() + fbu.b(d6e.a(this.b, this.a.hashCode() * 31, 31), 31, this.c.b)) * 31, 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbS = u.s(this.b, "Parent(title=", sm30.H(this.a), ", segmentCount=", ", childCanonicalIds=");
        sbS.append(this.c);
        sbS.append(", segmentsState=");
        sbS.append(this.d);
        sbS.append(", segmentSavedStates=");
        sbS.append(this.e);
        sbS.append(", segmentDownloadStates=");
        sbS.append(this.f);
        sbS.append(", isRouteDownloaded=");
        return u.m(")", sbS, this.g);
    }
}

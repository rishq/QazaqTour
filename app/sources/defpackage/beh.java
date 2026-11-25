package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class beh {
    public static final beh k;
    public final pgh a;
    public final h6l b;
    public final Boolean c;
    public final cfh d;
    public final List e;
    public final List f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;

    static {
        y9a y9aVar = y9a.b;
        k = new beh(null, null, null, null, y9aVar, y9aVar, false, false, false, false);
    }

    public beh(pgh pghVar, h6l h6lVar, Boolean bool, cfh cfhVar, List list, List list2, boolean z, boolean z2, boolean z3, boolean z4) {
        list.getClass();
        list2.getClass();
        this.a = pghVar;
        this.b = h6lVar;
        this.c = bool;
        this.d = cfhVar;
        this.e = list;
        this.f = list2;
        this.g = z;
        this.h = z2;
        this.i = z3;
        this.j = z4;
    }

    public static beh a(beh behVar, pgh pghVar, h6l h6lVar, Boolean bool, cfh cfhVar, List list, List list2, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        if ((i & 1) != 0) {
            pghVar = behVar.a;
        }
        pgh pghVar2 = pghVar;
        if ((i & 2) != 0) {
            h6lVar = behVar.b;
        }
        h6l h6lVar2 = h6lVar;
        if ((i & 4) != 0) {
            bool = behVar.c;
        }
        Boolean bool2 = bool;
        if ((i & 8) != 0) {
            cfhVar = behVar.d;
        }
        cfh cfhVar2 = cfhVar;
        List list3 = (i & 16) != 0 ? behVar.e : list;
        List list4 = (i & 32) != 0 ? behVar.f : list2;
        boolean z5 = (i & 64) != 0 ? behVar.g : z;
        boolean z6 = (i & 128) != 0 ? behVar.h : z2;
        boolean z7 = (i & 256) != 0 ? behVar.i : z3;
        boolean z8 = (i & 512) != 0 ? behVar.j : z4;
        behVar.getClass();
        list3.getClass();
        list4.getClass();
        return new beh(pghVar2, h6lVar2, bool2, cfhVar2, list3, list4, z5, z6, z7, z8);
    }

    public final pgh b(String str, List list) {
        pgh pghVar;
        list.getClass();
        str.getClass();
        pgh pghVarG = r9c.g(this.e, list);
        pgh pghVar2 = this.a;
        if (pghVarG != null) {
            pgh pghVar3 = pghVar2 == null ? pgh.c : pghVar2;
            Map map = pghVarG.a;
            pghVar3.getClass();
            boolean z = pghVarG.b || pghVar3.b;
            if (map.isEmpty()) {
                pghVar = pghVar3.a(z);
            } else {
                Map map2 = pghVar3.a;
                if (map2.isEmpty()) {
                    pghVar = pghVarG.a(z);
                } else {
                    LinkedHashSet linkedHashSetY = CollectionsKt.Y(map.keySet(), map2.keySet());
                    if (!linkedHashSetY.isEmpty()) {
                        k530.d(u.q(new StringBuilder("Substitutors must not have intersecting keys: "), CollectionsKt.b0(linkedHashSetY, null, null, null, null, 63), ". Member: ", str));
                        return null;
                    }
                    pghVar = new pgh(sjk.h(map, map2), z);
                }
            }
            if (pghVar != null) {
                return pghVar;
            }
        }
        return pghVar2 == null ? pgh.c : pghVar2;
    }

    public final boolean c() {
        return this.d != null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    public final beh d(pgh pghVar) {
        pgh pghVar2;
        pghVar.getClass();
        pgh pghVar3 = this.a;
        if (pghVar3 != null) {
            Map map = pghVar3.a;
            Map map2 = pghVar.a;
            if (!pghVar3.b) {
                if (map.isEmpty()) {
                    pghVar3 = pghVar;
                } else {
                    boolean z = pghVar.b;
                    if (map2.isEmpty()) {
                        pghVar3 = pghVar3.a(z);
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            KTypeProjection kTypeProjectionB = (KTypeProjection) entry.getValue();
                            fgh fghVar = kTypeProjectionB.b;
                            rgh rghVar = kTypeProjectionB.a;
                            if (fghVar != null && rghVar != null) {
                                kTypeProjectionB = pghVar.b(fghVar, rghVar);
                            }
                            linkedHashMap.put(key, kTypeProjectionB);
                        }
                        LinkedHashSet linkedHashSetY = CollectionsKt.Y(linkedHashMap.keySet(), map2.keySet());
                        if (!linkedHashSetY.isEmpty()) {
                            bwm.m(linkedHashSetY, "Substitutors must not have intersecting keys: ");
                            return null;
                        }
                        pghVar3 = new pgh(sjk.h(linkedHashMap, map2), z);
                    }
                }
            }
            if (pghVar3 == null) {
                pghVar2 = pghVar;
            } else {
                pghVar2 = pghVar3;
            }
        } else {
            pghVar2 = pghVar;
        }
        return a(this, pghVar2, null, null, null, null, null, false, false, false, false, 1022);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof beh)) {
            return false;
        }
        beh behVar = (beh) obj;
        return Intrinsics.f(this.a, behVar.a) && this.b == behVar.b && Intrinsics.f(this.c, behVar.c) && Intrinsics.f(this.d, behVar.d) && Intrinsics.f(this.e, behVar.e) && Intrinsics.f(this.f, behVar.f) && this.g == behVar.g && this.h == behVar.h && this.i == behVar.i && this.j == behVar.j;
    }

    public final int hashCode() {
        pgh pghVar = this.a;
        int iHashCode = (pghVar == null ? 0 : pghVar.hashCode()) * 31;
        h6l h6lVar = this.b;
        int iHashCode2 = (iHashCode + (h6lVar == null ? 0 : h6lVar.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        cfh cfhVar = this.d;
        return Boolean.hashCode(this.j) + jg3.b(jg3.b(jg3.b(fbu.b(fbu.b((iHashCode3 + (cfhVar != null ? cfhVar.hashCode() : 0)) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KCallableOverriddenStorage(classTypeParametersSubstitutor=");
        sb.append(this.a);
        sb.append(", modality=");
        sb.append(this.b);
        sb.append(", isStatic=");
        sb.append(this.c);
        sb.append(", originalContainerIfFakeOverride=");
        sb.append(this.d);
        sb.append(", originalCallableTypeParameters=");
        sb.append(this.e);
        sb.append(", overridden=");
        sb.append(this.f);
        sb.append(", forceIsExternal=");
        sb.append(this.g);
        sb.append(", forceIsOperator=");
        sb.append(this.h);
        sb.append(", forceIsInfix=");
        sb.append(this.i);
        sb.append(", forceIsInline=");
        return fbu.n(sb, this.j, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}

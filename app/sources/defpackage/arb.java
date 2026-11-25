package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class arb {
    public static final Set o = w52.a0(new nqb[]{nqb.City, nqb.State, nqb.Country});
    public final psb a;
    public final sqb b;
    public final uob c;
    public final Integer d;
    public final Set e;
    public final Set f;
    public final Set g;
    public final yqb h;
    public final Set i;
    public final boolean j;
    public final boolean k;
    public final String l;
    public final Boolean m;
    public final pqb n;

    public arb(psb psbVar, sqb sqbVar, uob uobVar, Integer num, Set set, Set set2, Set set3, yqb yqbVar, boolean z, String str, Boolean bool, int i) {
        this(psbVar, sqbVar, uobVar, num, (i & 16) != 0 ? luv.b(vqb.Trail) : set, (i & 32) != 0 ? jaa.b : set2, (i & 64) != 0 ? jaa.b : set3, (i & 128) != 0 ? new xqb() : yqbVar, jaa.b, (i & 512) != 0 ? false : z, (i & 1024) == 0, (i & 2048) != 0 ? null : str, (i & 4096) != 0 ? null : bool, null);
    }

    public static arb a(arb arbVar, Set set, LinkedHashSet linkedHashSet, Set set2, pqb pqbVar, int i) {
        psb psbVar = arbVar.a;
        sqb sqbVar = arbVar.b;
        uob uobVar = arbVar.c;
        Integer num = arbVar.d;
        Set set3 = (i & 16) != 0 ? arbVar.e : set;
        Set set4 = (i & 32) != 0 ? arbVar.f : linkedHashSet;
        Set set5 = (i & 64) != 0 ? arbVar.g : set2;
        yqb yqbVar = arbVar.h;
        Set set6 = set3;
        Set set7 = set4;
        Set set8 = set5;
        Set set9 = arbVar.i;
        boolean z = arbVar.j;
        boolean z2 = arbVar.k;
        String str = arbVar.l;
        Boolean bool = arbVar.m;
        pqb pqbVar2 = (i & 8192) != 0 ? arbVar.n : pqbVar;
        arbVar.getClass();
        psbVar.getClass();
        sqbVar.getClass();
        uobVar.getClass();
        set6.getClass();
        set7.getClass();
        set8.getClass();
        yqbVar.getClass();
        set9.getClass();
        return new arb(psbVar, sqbVar, uobVar, num, set6, set7, set8, yqbVar, set9, z, z2, str, bool, pqbVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof arb)) {
            return false;
        }
        arb arbVar = (arb) obj;
        return this.a == arbVar.a && Intrinsics.f(this.b, arbVar.b) && Intrinsics.f(this.c, arbVar.c) && Intrinsics.f(this.d, arbVar.d) && Intrinsics.f(this.e, arbVar.e) && Intrinsics.f(this.f, arbVar.f) && Intrinsics.f(this.g, arbVar.g) && Intrinsics.f(this.h, arbVar.h) && Intrinsics.f(this.i, arbVar.i) && this.j == arbVar.j && this.k == arbVar.k && Intrinsics.f(this.l, arbVar.l) && Intrinsics.f(this.m, arbVar.m) && Intrinsics.f(this.n, arbVar.n);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        Integer num = this.d;
        int iB = jg3.b(jg3.b(fbu.c(this.i, (this.h.hashCode() + fbu.c(this.g, fbu.c(this.f, fbu.c(this.e, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31), 31), 31)) * 31, 31), 31, this.j), 31, this.k);
        String str = this.l;
        int iHashCode2 = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.m;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        pqb pqbVar = this.n;
        return iHashCode3 + (pqbVar != null ? pqbVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExploreSearchRequest(sort=");
        sb.append(this.a);
        sb.append(", location=");
        sb.append(this.b);
        sb.append(", filters=");
        sb.append(this.c);
        sb.append(", limit=");
        sb.append(this.d);
        sb.append(", recordTypesToReturn=");
        sb.append(this.e);
        sb.append(", recordAttributesToReturn=");
        sb.append(this.f);
        sb.append(", resultsToInclude=");
        sb.append(this.g);
        sb.append(", recordTypeLimits=");
        sb.append(this.h);
        sb.append(", analyticsTags=");
        sb.append(this.i);
        sb.append(", expandSearch=");
        sb.append(this.j);
        sb.append(", includeTrailUgc=");
        jg3.n(", nlsQuery=", this.l, ", nls=", sb, this.k);
        sb.append(this.m);
        sb.append(", userLocation=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }

    public arb(psb psbVar, sqb sqbVar, uob uobVar, Integer num, Set set, Set set2, Set set3, yqb yqbVar, Set set4, boolean z, boolean z2, String str, Boolean bool, pqb pqbVar) {
        psbVar.getClass();
        sqbVar.getClass();
        uobVar.getClass();
        set.getClass();
        set2.getClass();
        set3.getClass();
        yqbVar.getClass();
        set4.getClass();
        this.a = psbVar;
        this.b = sqbVar;
        this.c = uobVar;
        this.d = num;
        this.e = set;
        this.f = set2;
        this.g = set3;
        this.h = yqbVar;
        this.i = set4;
        this.j = z;
        this.k = z2;
        this.l = str;
        this.m = bool;
        this.n = pqbVar;
    }
}

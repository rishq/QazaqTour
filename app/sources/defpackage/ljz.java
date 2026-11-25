package defpackage;

import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ljz {
    public static final kjz d = new kjz();
    public static final LinkedHashMap e;
    public static final Set f;
    public final String a;
    public final String b;
    public final x8g c;

    static {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        Pair pair = new Pair("muddy", ex8.C);
        Pair pair2 = new Pair("bugs", ex8.A);
        Pair pair3 = new Pair("dusty", lx8.m);
        Pair pair4 = new Pair("snow", gx8.E);
        Pair pair5 = new Pair("icy", ex8.B);
        Pair pair6 = new Pair("pollen", gx8.m);
        ax8 ax8Var = ax8.k;
        Pair[] pairArr = {pair, pair2, pair3, pair4, pair5, pair6, new Pair("obstructions", ax8Var), new Pair("over-grown", gx8.k), new Pair("poor-air", ax8.g), new Pair("trash", ax8Var), new Pair("poison-plants", fx8.B)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(11));
        sjk.j(linkedHashMap, pairArr);
        e = linkedHashMap;
        Set setKeySet = linkedHashMap.keySet();
        setKeySet.getClass();
        f = setKeySet;
    }

    public ljz(String str, String str2, x8g x8gVar) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = x8gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ljz)) {
            return false;
        }
        ljz ljzVar = (ljz) obj;
        return Intrinsics.f(this.a, ljzVar.a) && Intrinsics.f(this.b, ljzVar.b) && Intrinsics.f(this.c, ljzVar.c);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        x8g x8gVar = this.c;
        return iA + (x8gVar == null ? 0 : x8gVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("TrailCondition(uid=", this.a, ", name=", this.b, ", icon=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}

package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lst {
    public final pyi a;
    public final Map b;
    public final Map c;
    public final boolean d;
    public final wf9 e;
    public final boolean f;
    public final Map g;

    public lst(pyi pyiVar, Map map, Map map2, boolean z, wf9 wf9Var, boolean z2, Map map3) {
        pyiVar.getClass();
        map.getClass();
        map2.getClass();
        wf9Var.getClass();
        map3.getClass();
        this.a = pyiVar;
        this.b = map;
        this.c = map2;
        this.d = z;
        this.e = wf9Var;
        this.f = z2;
        this.g = map3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lst)) {
            return false;
        }
        lst lstVar = (lst) obj;
        return Intrinsics.f(this.a, lstVar.a) && Intrinsics.f(this.b, lstVar.b) && Intrinsics.f(this.c, lstVar.c) && this.d == lstVar.d && Intrinsics.f(this.e, lstVar.e) && this.f == lstVar.f && Intrinsics.f(this.g, lstVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + jg3.b((this.e.hashCode() + jg3.b(yjx.a(yjx.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d)) * 31, 31, this.f);
    }

    public final String toString() {
        return "ReviewLoadData(reviewsLoad=" + this.a + ", translationStates=" + this.b + ", connections=" + this.c + ", isConnected=" + this.d + ", difficultyReasons=" + this.e + ", isMarkAsHelpfulEnabled=" + this.f + ", helpfulStates=" + this.g + ")";
    }
}

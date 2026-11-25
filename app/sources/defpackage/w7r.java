package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w7r {
    public final oao a;
    public final List b;
    public final gm3 c;
    public final oao d;

    public w7r(oao oaoVar, List list, gm3 gm3Var, oao oaoVar2) {
        list.getClass();
        this.a = oaoVar;
        this.b = list;
        this.c = gm3Var;
        this.d = oaoVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w7r)) {
            return false;
        }
        w7r w7rVar = (w7r) obj;
        return Intrinsics.f(this.a, w7rVar.a) && Intrinsics.f(this.b, w7rVar.b) && Intrinsics.f(this.c, w7rVar.c) && Intrinsics.f(this.d, w7rVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "PrivacyPreferenceUiConfig(header=" + this.a + ", levels=" + this.b + ", action=" + this.c + ", info=" + this.d + ")";
    }
}

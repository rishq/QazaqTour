package defpackage;

import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ig6 extends kg6 {
    public final cpy b;
    public final cpy c;
    public final cpy d;
    public final cpy e;
    public final cpy f;
    public final List g;

    /* JADX WARN: Illegal instructions before constructor call */
    public ig6(uoy uoyVar, apy apyVar, yoy yoyVar, apy apyVar2, bpy bpyVar, List list) {
        uoyVar.getClass();
        apyVar.getClass();
        yoyVar.getClass();
        apyVar2.getClass();
        bpyVar.getClass();
        list.getClass();
        byte[] bytes = "user-stats-card".getBytes(Charsets.UTF_8);
        bytes.getClass();
        super(UUID.nameUUIDFromBytes(bytes).getLeastSignificantBits());
        this.b = uoyVar;
        this.c = apyVar;
        this.d = yoyVar;
        this.e = apyVar2;
        this.f = bpyVar;
        this.g = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ig6)) {
            return false;
        }
        ig6 ig6Var = (ig6) obj;
        return Intrinsics.f(this.b, ig6Var.b) && Intrinsics.f(this.c, ig6Var.c) && Intrinsics.f(this.d, ig6Var.d) && Intrinsics.f(this.e, ig6Var.e) && Intrinsics.f(this.f, ig6Var.f) && Intrinsics.f(this.g, ig6Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + rr4.b(this.f, rr4.b(this.e, rr4.b(this.d, rr4.b(this.c, this.b.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserStats(heading=");
        sb.append(this.b);
        sb.append(", firstStatValue=");
        sb.append(this.c);
        sb.append(", firstStatLabel=");
        sh5.w(sb, this.d, ", secondStatValue=", this.e, ", secondStatLabel=");
        sb.append(this.f);
        sb.append(", visitedStamps=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}

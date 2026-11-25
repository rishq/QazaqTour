package defpackage;

import com.alltrails.invalid.localmunity.service.feed.models.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pc0 implements qc0 {
    public final Long a;
    public final int b;
    public final a c;
    public final af0 d;
    public final of0 e;
    public final boolean f;

    public /* synthetic */ pc0(Long l, int i, a aVar, af0 af0Var, of0 of0Var, int i2) {
        this((i2 & 1) != 0 ? 0L : l, i, aVar, af0Var, (i2 & 16) != 0 ? null : of0Var, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pc0)) {
            return false;
        }
        pc0 pc0Var = (pc0) obj;
        return Intrinsics.f(this.a, pc0Var.a) && this.b == pc0Var.b && Intrinsics.f(this.c, pc0Var.c) && this.d == pc0Var.d && this.e == pc0Var.e && this.f == pc0Var.f;
    }

    public final int hashCode() {
        Long l = this.a;
        int iA = d6e.a(this.b, (l == null ? 0 : l.hashCode()) * 31, 31);
        a aVar = this.c;
        int iHashCode = (this.d.hashCode() + ((iA + (aVar == null ? 0 : aVar.hashCode())) * 31)) * 31;
        of0 of0Var = this.e;
        return Boolean.hashCode(this.f) + ((iHashCode + (of0Var != null ? of0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Feed(remoteId=" + this.a + ", index=" + this.b + ", section=" + this.c + ", feedLocation=" + this.d + ", contentClickedType=" + this.e + ", useParentPostForContentType=" + this.f + ")";
    }

    public pc0(Long l, int i, a aVar, af0 af0Var, of0 of0Var, boolean z) {
        af0Var.getClass();
        this.a = l;
        this.b = i;
        this.c = aVar;
        this.d = af0Var;
        this.e = of0Var;
        this.f = z;
    }
}

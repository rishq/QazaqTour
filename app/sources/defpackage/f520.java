package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class f520 {
    public static final e520 Companion = new e520();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new wx10(2)), null};
    public final List a;
    public final String b;

    public /* synthetic */ f520(int i, String str, List list) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, d520.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f520)) {
            return false;
        }
        f520 f520Var = (f520) obj;
        return Intrinsics.f(this.a, f520Var.a) && Intrinsics.f(this.b, f520Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "UserResponse(permissions=" + this.a + ", activityPrivacyDefault=" + this.b + ")";
    }
}

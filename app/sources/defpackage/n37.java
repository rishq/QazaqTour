package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n37 {
    public final onx a;
    public final ArrayList b;

    public n37(onx onxVar, ArrayList arrayList) {
        onxVar.getClass();
        this.a = onxVar;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n37)) {
            return false;
        }
        n37 n37Var = (n37) obj;
        return Intrinsics.f(this.a, n37Var.a) && this.b.equals(n37Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "UserInfoSection(userTier=" + this.a + ", userAttributes=" + this.b + ")";
    }
}

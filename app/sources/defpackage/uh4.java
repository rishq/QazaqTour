package defpackage;

import android.content.ComponentName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uh4 {
    public final ComponentName a;
    public final String b;
    public final ys0 c;
    public final ws0 d;

    public uh4(ComponentName componentName, String str, ys0 ys0Var, ws0 ws0Var) {
        ws0Var.getClass();
        this.a = componentName;
        this.b = str;
        this.c = ys0Var;
        this.d = ws0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uh4)) {
            return false;
        }
        uh4 uh4Var = (uh4) obj;
        return Intrinsics.f(this.a, uh4Var.a) && Intrinsics.f(this.b, uh4Var.b) && this.c == uh4Var.c && this.d == uh4Var.d;
    }

    public final int hashCode() {
        ComponentName componentName = this.a;
        int iHashCode = (componentName == null ? 0 : componentName.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ys0 ys0Var = this.c;
        return this.d.hashCode() + ((iHashCode2 + (ys0Var != null ? ys0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ChannelValues(componentName=" + this.a + ", rawChannel=" + this.b + ", shareAsset=" + this.c + ", shareOption=" + this.d + ")";
    }
}

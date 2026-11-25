package defpackage;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gvp implements eaz {
    public final String b;
    public final String c;
    public final String d;
    public final Set e;

    public gvp(String str, String str2) {
        str.getClass();
        this.b = str;
        this.c = str2;
        this.d = u.k("PM[", str, "::", str2, "]");
        this.e = luv.b(w2l.t);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gvp)) {
            return false;
        }
        gvp gvpVar = (gvp) obj;
        return Intrinsics.f(this.b, gvpVar.b) && this.c.equals(gvpVar.c);
    }

    @Override // defpackage.eaz
    public final String getId() {
        return this.d;
    }

    @Override // defpackage.eaz
    public final Set getTargets() {
        return this.e;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return u.k("MonitorTrace(tag=", this.b, ", name=", this.c, ")");
    }
}

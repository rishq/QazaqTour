package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class spb implements vpb {
    public final rpb a;
    public final Throwable b;

    public spb(rpb rpbVar, Throwable th) {
        rpbVar.getClass();
        this.a = rpbVar;
        this.b = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof spb)) {
            return false;
        }
        spb spbVar = (spb) obj;
        return this.a == spbVar.a && Intrinsics.f(this.b, spbVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Throwable th = this.b;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "Error(cause=" + this.a + ", throwable=" + this.b + ")";
    }

    public /* synthetic */ spb(rpb rpbVar) {
        this(rpbVar, null);
    }
}

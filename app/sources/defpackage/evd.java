package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class evd {
    public static final evd c = new evd("");
    public final fvd a;
    public transient evd b;

    public evd(String str) {
        str.getClass();
        this.a = new fvd(this, str);
    }

    public final evd a(ckl cklVar) {
        cklVar.getClass();
        return new evd(this.a.a(cklVar), this);
    }

    public final evd b() {
        evd evdVar = this.b;
        if (evdVar != null) {
            return evdVar;
        }
        fvd fvdVar = this.a;
        if (fvdVar.c()) {
            k530.f("root");
            return null;
        }
        evd evdVar2 = new evd(fvdVar.e());
        this.b = evdVar2;
        return evdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof evd) {
            return Intrinsics.f(this.a, ((evd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }

    public evd(fvd fvdVar) {
        this.a = fvdVar;
    }

    public evd(fvd fvdVar, evd evdVar) {
        this.a = fvdVar;
        this.b = evdVar;
    }
}

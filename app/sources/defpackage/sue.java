package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sue implements uue {
    public final oue a;
    public final Throwable b;

    public sue(oue oueVar, Throwable th) {
        oueVar.getClass();
        this.a = oueVar;
        this.b = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sue)) {
            return false;
        }
        sue sueVar = (sue) obj;
        return Intrinsics.f(this.a, sueVar.a) && this.b.equals(sueVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Error(routeError=" + this.a + ", error=" + this.b + ")";
    }
}

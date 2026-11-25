package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zio implements djo {
    public final xty a;

    public zio(xty xtyVar) {
        this.a = xtyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zio) && Intrinsics.f(this.a, ((zio) obj).a);
    }

    public final int hashCode() {
        xty xtyVar = this.a;
        if (xtyVar == null) {
            return 0;
        }
        long j = xtyVar.a;
        vu9 vu9Var = wu9.c;
        return Long.hashCode(j);
    }

    public final String toString() {
        return "ForecastTime(time=" + this.a + ")";
    }
}

package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qvj {
    public final lcw a;
    public final double b;

    public qvj(lcw lcwVar, double d) {
        lcwVar.getClass();
        this.a = lcwVar;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qvj)) {
            return false;
        }
        qvj qvjVar = (qvj) obj;
        return Intrinsics.f(this.a, qvjVar.a) && Double.compare(this.b, qvjVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MapDisplayFragmentUserPositionViewState(location=" + this.a + ", bearing=" + this.b + ")";
    }
}

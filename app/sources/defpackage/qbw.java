package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qbw {
    private final lcw northeast;
    private final lcw southwest;

    public qbw(lcw lcwVar, lcw lcwVar2) {
        lcwVar.getClass();
        lcwVar2.getClass();
        this.southwest = lcwVar;
        this.northeast = lcwVar2;
    }

    public static /* synthetic */ qbw copy$default(qbw qbwVar, lcw lcwVar, lcw lcwVar2, int i, Object obj) {
        if ((i & 1) != 0) {
            lcwVar = qbwVar.southwest;
        }
        if ((i & 2) != 0) {
            lcwVar2 = qbwVar.northeast;
        }
        return qbwVar.copy(lcwVar, lcwVar2);
    }

    public final lcw component1() {
        return this.southwest;
    }

    public final lcw component2() {
        return this.northeast;
    }

    public final qbw copy(lcw lcwVar, lcw lcwVar2) {
        lcwVar.getClass();
        lcwVar2.getClass();
        return new qbw(lcwVar, lcwVar2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qbw)) {
            return false;
        }
        qbw qbwVar = (qbw) obj;
        return Intrinsics.f(this.southwest, qbwVar.southwest) && Intrinsics.f(this.northeast, qbwVar.northeast);
    }

    public final lcw getNortheast() {
        return this.northeast;
    }

    public final lcw getSouthwest() {
        return this.southwest;
    }

    public int hashCode() {
        return this.northeast.hashCode() + (this.southwest.hashCode() * 31);
    }

    public String toString() {
        return "SimpleBounds(southwest=" + this.southwest + ", northeast=" + this.northeast + ")";
    }
}

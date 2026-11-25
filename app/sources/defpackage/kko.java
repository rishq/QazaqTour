package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kko implements lko {
    public final gz20 a;

    public kko(gz20 gz20Var) {
        gz20Var.getClass();
        this.a = gz20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kko) && Intrinsics.f(this.a, ((kko) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Weather(weatherSheetViewState=" + this.a + ")";
    }
}

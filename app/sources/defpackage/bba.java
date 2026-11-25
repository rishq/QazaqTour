package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bba implements dba {
    public final r2k a;

    public bba(r2k r2kVar) {
        r2kVar.getClass();
        this.a = r2kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bba) && Intrinsics.f(this.a, ((bba) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Checkbox(mapLayerMenuOption=" + this.a + ")";
    }
}

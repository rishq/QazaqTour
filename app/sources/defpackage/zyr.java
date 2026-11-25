package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zyr {
    public final boolean a;
    public final yyr b;

    public /* synthetic */ zyr(yyr yyrVar, int i) {
        this(false, (i & 2) != 0 ? null : yyrVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zyr)) {
            return false;
        }
        zyr zyrVar = (zyr) obj;
        return this.a == zyrVar.a && Intrinsics.f(this.b, zyrVar.b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        yyr yyrVar = this.b;
        return iHashCode + (yyrVar == null ? 0 : yyrVar.hashCode());
    }

    public final String toString() {
        return "State(enabled=" + this.a + ", lastRecording=" + this.b + ")";
    }

    public zyr(boolean z, yyr yyrVar) {
        this.a = z;
        this.b = yyrVar;
    }
}

package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rwy implements thy {
    public final String b;

    public rwy(String str) {
        this.b = str;
    }

    @Override // defpackage.thy
    public final String G() {
        return thy.H(this.b, "toggle_check");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rwy) && Intrinsics.f(this.b, ((rwy) obj).b);
    }

    @Override // defpackage.thy
    public final String getName() {
        return "toggle_component";
    }

    public final int hashCode() {
        String str = this.b;
        return ((str == null ? 0 : str.hashCode()) * 31) + 1448227933;
    }

    public final String toString() {
        return d6e.B("ToggleTestTagParams(contentDescription=", this.b, ", additionalContext=toggle_check)");
    }
}

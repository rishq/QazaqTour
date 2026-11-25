package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yvi implements v13 {
    public final jri b;

    public yvi(jri jriVar) {
        jriVar.getClass();
        this.b = jriVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yvi) && Intrinsics.f(this.b, ((yvi) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "ServerUpdateEndTimeSuccess(updatedLiveShare=" + this.b + ")";
    }
}

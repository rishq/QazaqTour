package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rvi implements v13 {
    public final jri b;

    public rvi(jri jriVar) {
        this.b = jriVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rvi) && Intrinsics.f(this.b, ((rvi) obj).b);
    }

    public final int hashCode() {
        jri jriVar = this.b;
        if (jriVar == null) {
            return 0;
        }
        return jriVar.hashCode();
    }

    public final String toString() {
        return "FetchCurrentLiveShareSuccess(liveShare=" + this.b + ")";
    }
}

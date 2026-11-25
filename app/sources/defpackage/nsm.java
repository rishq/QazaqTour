package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nsm extends ul2 {
    public final a8k a;
    public final String b;

    public nsm(a8k a8kVar, String str) {
        a8kVar.getClass();
        this.a = a8kVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nsm)) {
            return false;
        }
        nsm nsmVar = (nsm) obj;
        return Intrinsics.f(this.a, nsmVar.a) && this.b.equals(nsmVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "OnCreateMapPhotoSelectionEvent(mapPhoto=" + this.a + ", selectionKey=" + this.b + ")";
    }
}

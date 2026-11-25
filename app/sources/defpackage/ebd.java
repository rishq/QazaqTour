package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ebd extends hbd {
    public final l7d a;

    public ebd(l7d l7dVar) {
        l7dVar.getClass();
        this.a = l7dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ebd) && Intrinsics.f(this.a, ((ebd) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DelayedInteractionEvent(nextInteraction=" + this.a + ")";
    }
}

package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class txj implements zxj {
    public final String a;
    public final k9d b;

    public txj(String str, k9d k9dVar) {
        str.getClass();
        this.a = str;
        this.b = k9dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof txj)) {
            return false;
        }
        txj txjVar = (txj) obj;
        return Intrinsics.f(this.a, txjVar.a) && this.b.equals(txjVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + fbu.a(106845623, 31, this.a);
    }

    public final String toString() {
        return "QueryAndSelectFeature(sourceId=pois, featureId=" + this.a + ", source=" + this.b + ")";
    }
}

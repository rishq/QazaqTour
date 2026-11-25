package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class aws {
    public final i1r a;
    public final cpy b;

    public aws(i1r i1rVar, voy voyVar) {
        i1rVar.getClass();
        voyVar.getClass();
        this.a = i1rVar;
        this.b = voyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aws)) {
            return false;
        }
        aws awsVar = (aws) obj;
        return this.a == awsVar.a && Intrinsics.f(this.b, awsVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MultiTierOffer(badge=" + this.a + ", pricingText=" + this.b + ")";
    }
}

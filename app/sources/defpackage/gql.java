package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gql {
    public final boolean a;
    public final cpy b;

    public gql(boolean z, cpy cpyVar) {
        cpyVar.getClass();
        this.a = z;
        this.b = cpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gql)) {
            return false;
        }
        gql gqlVar = (gql) obj;
        return this.a == gqlVar.a && Intrinsics.f(this.b, gqlVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "NavigationDetectorState(isUserOnTrail=" + this.a + ", descriptionText=" + this.b + ")";
    }
}

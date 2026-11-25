package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u6d {
    public final String a;
    public final x6d b;
    public final mad c;

    public u6d(String str, x6d x6dVar, mad madVar) {
        str.getClass();
        this.a = str;
        this.b = x6dVar;
        this.c = madVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u6d)) {
            return false;
        }
        u6d u6dVar = (u6d) obj;
        return Intrinsics.f(this.a, u6dVar.a) && this.b.equals(u6dVar.b) && this.c.equals(u6dVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "FlexMapClusterProperties(id=" + this.a + ", iconProperties=" + this.b + ", textProperties=" + this.c + ")";
    }
}

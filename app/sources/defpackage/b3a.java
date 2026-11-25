package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b3a implements d3a {
    public final tfg a;

    public /* synthetic */ b3a() {
        this(isg.H(new z2a[0]));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b3a) && Intrinsics.f(this.a, ((b3a) obj).a);
    }

    public final int hashCode() {
        return this.a.b.hashCode();
    }

    public final String toString() {
        return cy3.j(this.a, "ElevationGradeSections(sections=", ")");
    }

    public b3a(tfg tfgVar) {
        this.a = tfgVar;
    }
}

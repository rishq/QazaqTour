package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gd7 implements id7 {
    public final tfg a;

    public gd7(tfg tfgVar) {
        tfgVar.getClass();
        this.a = tfgVar;
    }

    @Override // defpackage.id7
    public final tfg b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gd7) && Intrinsics.f(this.a, ((gd7) obj).a);
    }

    public final int hashCode() {
        return this.a.b.hashCode();
    }

    public final String toString() {
        return cy3.j(this.a, "QuickAction(items=", ")");
    }
}

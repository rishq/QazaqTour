package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dk6 implements ek6 {
    public final tfg a;

    public dk6(ak6[] ak6VarArr) {
        this.a = isg.c0(w52.X(ak6VarArr));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dk6) && Intrinsics.f(this.a, ((dk6) obj).a);
    }

    public final int hashCode() {
        return this.a.b.hashCode() * 31;
    }

    public final String toString() {
        return cy3.j(this.a, "Group(items=", ", name=null)");
    }

    public dk6(int i, tfg tfgVar) {
        this.a = tfgVar;
    }
}

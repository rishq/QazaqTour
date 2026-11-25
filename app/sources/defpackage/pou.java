package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pou implements qou {
    public final j020 a;

    public pou(j020 j020Var) {
        j020Var.getClass();
        this.a = j020Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pou) && Intrinsics.f(this.a, ((pou) obj).a);
    }

    @Override // defpackage.qou
    public final uou getId() {
        return new uou(tou.UserList, this.a.e());
    }

    @Override // defpackage.qou
    public final String getName() {
        return this.a.getName();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "UserList(list=" + this.a + ")";
    }
}

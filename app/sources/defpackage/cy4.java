package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cy4 implements dy4 {
    public final ax4 a;

    public cy4(ax4 ax4Var) {
        ax4Var.getClass();
        this.a = ax4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cy4) && Intrinsics.f(this.a, ((cy4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Success(collaboratorPage=" + this.a + ")";
    }
}

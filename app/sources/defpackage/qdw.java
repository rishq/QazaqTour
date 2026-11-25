package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qdw implements i4e {
    public final /* synthetic */ la5 b;

    public qdw(la5 la5Var) {
        this.b = la5Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qdw) {
            return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        return new v4e(2, this.b, la5.class, "blockUser", "blockUser-XVR8PDI(JLjava/lang/String;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}

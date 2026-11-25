package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sfv implements g2o, i4e {
    public final /* synthetic */ Function0 b;

    public sfv(Function0 function0) {
        this.b = function0;
    }

    @Override // defpackage.g2o
    public final /* synthetic */ long a() {
        return ((z1o) this.b.invoke()).a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof g2o) && (obj instanceof i4e)) {
            return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        return this.b;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}

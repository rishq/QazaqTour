package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class smd implements i4e {
    public final /* synthetic */ Function1 b;

    public smd(Function1 function1) {
        this.b = function1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof smd) {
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

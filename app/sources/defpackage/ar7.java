package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ar7 implements i4e, ta10 {
    public final /* synthetic */ Function0 b;

    public ar7(Function0 function0) {
        this.b = function0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ar7) {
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

    @Override // defpackage.ta10
    public final /* synthetic */ void invoke() {
        this.b.invoke();
    }
}

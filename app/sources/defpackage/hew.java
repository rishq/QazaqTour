package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hew implements i4e, Function1 {
    public final /* synthetic */ w7f b;

    public hew(w7f w7fVar) {
        this.b = w7fVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hew) {
            return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        return new v4e(1, this.b, w7f.class, "getItem", "getItem(I)Lcom/xwray/groupie/Item;", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return yg8.F(((Number) obj).intValue(), this.b.b);
    }
}

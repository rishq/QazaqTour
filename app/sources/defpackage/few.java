package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class few implements i4e, Function0 {
    public final /* synthetic */ iew b;

    public few(iew iewVar) {
        this.b = iewVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof few) {
            return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        return new v4e(0, this.b, iew.class, "getVisibleItemRange", "getVisibleItemRange()Lkotlin/ranges/IntRange;", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        e layoutManager = this.b.b.b.w.getLayoutManager();
        layoutManager.getClass();
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        return new IntRange(linearLayoutManager.V0(), linearLayoutManager.W0(), 1);
    }
}

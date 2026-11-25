package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y4j implements i4e, Function0 {
    public final /* synthetic */ p5j b;

    public y4j(p5j p5jVar) {
        this.b = p5jVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y4j) {
            return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        return new v4e(0, this.b, p5j.class, "onNearbyClicked", "onNearbyClicked()V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        p5j p5jVar = this.b;
        p5jVar.d.a(es0.LocationFeed);
        dl20 dl20Var = p5jVar.c;
        dl20Var.getClass();
        qxa qxaVar = dl20Var.c;
        c5j c5jVar = c5j.a;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(c5jVar);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) c5jVar, (Continuation) null, (byte) 29), 3);
        return Unit.a;
    }
}

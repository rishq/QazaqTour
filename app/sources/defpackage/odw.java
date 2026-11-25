package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class odw implements i4e, Function1 {
    public final /* synthetic */ la5 b;

    public odw(la5 la5Var) {
        this.b = la5Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof odw) {
            return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        return new v4e(1, this.b, la5.class, "onCommentAuthorClicked", "onCommentAuthorClicked(J)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        dl20 dl20Var = this.b.d;
        dl20Var.getClass();
        ea5 ea5Var = new ea5(jLongValue);
        qxa qxaVar = dl20Var.c;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(ea5Var);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) ea5Var, (Continuation) null, (byte) 29), 3);
        return Unit.a;
    }
}

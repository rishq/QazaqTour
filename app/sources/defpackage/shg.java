package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class shg implements i4e, Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bgu c;

    public /* synthetic */ shg(bgu bguVar, byte b) {
        this.b = b;
        this.c = bguVar;
    }

    public final boolean equals(Object obj) {
        switch (this.b) {
            case 0:
                if ((obj instanceof shg) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof shg) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        switch (this.b) {
            case 0:
                break;
        }
        return new v4e(1, this.c, al6.class, "resume", "resume(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V", 1);
    }

    public final int hashCode() {
        switch (this.b) {
            case 0:
                break;
        }
        return getFunctionDelegate().hashCode();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        bgu bguVar = this.c;
        switch (b) {
            case 0:
                g36 g36Var = (g36) obj;
                g36Var.getClass();
                ect ectVar = gct.c;
                bguVar.resumeWith(g36Var);
                break;
            default:
                g36 g36Var2 = (g36) obj;
                g36Var2.getClass();
                ect ectVar2 = gct.c;
                bguVar.resumeWith(g36Var2);
                break;
        }
        return Unit.a;
    }
}

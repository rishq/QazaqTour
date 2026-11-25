package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class thg implements i4e, Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bgu c;

    public /* synthetic */ thg(bgu bguVar, byte b) {
        this.b = b;
        this.c = bguVar;
    }

    public final boolean equals(Object obj) {
        switch (this.b) {
            case 0:
                if ((obj instanceof thg) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof thg) && (obj instanceof i4e)) {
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
        return new v4e(1, this.c, al6.class, "resumeWithException", "resumeWithException(Lkotlin/coroutines/Continuation;Ljava/lang/Throwable;)V", 1);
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
                Throwable th = (Throwable) obj;
                th.getClass();
                ect ectVar = gct.c;
                bguVar.resumeWith(new fct(th));
                break;
            default:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                ect ectVar2 = gct.c;
                bguVar.resumeWith(new fct(th2));
                break;
        }
        return Unit.a;
    }
}

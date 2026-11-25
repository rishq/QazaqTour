package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dgs implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ mgs c;

    public /* synthetic */ dgs(mgs mgsVar, byte b) {
        this.b = b;
        this.c = mgsVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Continuation continuation = null;
        mgs mgsVar = this.c;
        switch (b) {
            case 0:
                ((Throwable) obj).getClass();
                mgsVar.h.b(new wit(null));
                break;
            case 1:
                mgsVar.h.b(new wit(Long.valueOf(((b40) obj).getTrailId())));
                break;
            default:
                b40 b40Var = (b40) obj;
                b40Var.getClass();
                ln1.f0(a930.G(mgsVar), null, null, new cbq(mgsVar, b40Var, continuation, (byte) 15), 3);
                break;
        }
        return Unit.a;
    }
}

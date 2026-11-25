package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e9m implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ z9m c;

    public /* synthetic */ e9m(z9m z9mVar, byte b) {
        this.b = b;
        this.c = z9mVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        byte b2 = 3;
        Continuation continuation = null;
        z9m z9mVar = this.c;
        switch (b) {
            case 0:
                return ut3.g0(z9mVar.h, z9mVar.i, z9mVar.k, new m11(4, continuation, b2));
            case 1:
                return new nfd(z9mVar.h, z9mVar.l, new n9m(b2, continuation, (byte) 0));
            case 2:
                return ued.c(z9mVar.j, new k1g(continuation, (Object) z9mVar, (byte) 11));
            default:
                return new a90(oo3.r(((pcz) z9mVar.c).H), (byte) 9);
        }
    }
}

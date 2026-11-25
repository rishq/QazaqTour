package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b5z implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ h5z c;

    public /* synthetic */ b5z(h5z h5zVar, byte b) {
        this.b = b;
        this.c = h5zVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Continuation continuation = null;
        h5z h5zVar = this.c;
        switch (b) {
            case 0:
                ln1.f0(a930.G(h5zVar), null, null, new e5z(h5zVar, null), 3);
                break;
            case 1:
                ln1.f0(a930.G(h5zVar), null, null, new f5z(h5zVar, continuation, (byte) 1), 3);
                break;
            default:
                ln1.f0(a930.G(h5zVar), null, null, new f5z(h5zVar, continuation, (byte) 0), 3);
                break;
        }
        return Unit.a;
    }
}

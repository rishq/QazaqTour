package defpackage;

import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xxc extends zwc implements cb30 {
    @Override // defpackage.cb30
    public final Object b(Object obj, Continuation continuation) throws IOException {
        if (this.b.get()) {
            k530.f("This scope has already been closed.");
            return null;
        }
        Object objE = b0f.E(this.a, new ww5(this, obj, null, (byte) 3), (yk6) continuation);
        return objE == vo6.COROUTINE_SUSPENDED ? objE : Unit.a;
    }
}

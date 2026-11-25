package defpackage;

import androidx.compose.runtime.b;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m47 {
    public final boolean a;
    public final AtomicReference b = new AtomicReference(null);
    public final fqw c = b.a(0.0f);

    public m47(boolean z) {
        this.a = z;
    }

    public final Object a(ra0 ra0Var) {
        Object objA0 = al6.a0(new qx5((Object) this, (Continuation) null, (byte) 15), ra0Var);
        return objA0 == vo6.COROUTINE_SUSPENDED ? objA0 : Unit.a;
    }
}

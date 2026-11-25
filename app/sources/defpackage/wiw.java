package defpackage;

import androidx.compose.runtime.b;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wiw implements qr9 {
    public final nw1 a;
    public final uhl b = b.d(Boolean.FALSE, vlf.t);
    public final viw c = new viw(this);
    public final kil d = new kil();

    public wiw(nw1 nw1Var) {
        this.a = nw1Var;
    }

    @Override // defpackage.qr9
    public final Object a(fil filVar, Function2 function2, Continuation continuation) {
        Object objA0 = al6.a0(new k3v(this, filVar, function2, null, HttpConstants.CR), continuation);
        return objA0 == vo6.COROUTINE_SUSPENDED ? objA0 : Unit.a;
    }
}

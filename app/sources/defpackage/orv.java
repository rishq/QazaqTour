package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class orv implements jrv {
    public static final krv e = new krv();
    public static final izq f = ut3.K0(irv.a, new vn2(vxr.m), 12);
    public final Context a;
    public final CoroutineContext b;
    public final AtomicReference c;
    public final nrv d;

    public orv(Context context, CoroutineContext coroutineContext) {
        context.getClass();
        coroutineContext.getClass();
        this.a = context;
        this.b = coroutineContext;
        this.c = new AtomicReference();
        dgh[] dghVarArr = krv.a;
        e.getClass();
        Continuation continuation = null;
        this.d = new nrv(new xdd(((k98) f.getValue(context, krv.a[0])).getData(), new mkq(3, continuation, (byte) 1), (byte) 1), this, (byte) 0);
        ln1.f0(al6.J(coroutineContext), null, null, new egt(this, continuation, (byte) 16), 3);
    }
}

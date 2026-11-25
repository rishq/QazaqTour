package defpackage;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import com.alltrails.alltrails.track.service.TrackRecorderService;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xbz extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ pcz i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xbz(pcz pczVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = pczVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        pcz pczVar = this.i;
        switch (b) {
            case 0:
                return new xbz(pczVar, continuation, (byte) 0);
            default:
                return new xbz(pczVar, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((xbz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((xbz) create((Location) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        pcz pczVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tfj.b(pczVar.t, "TrackRecorder", "clearRecorderState", null, 12);
                pczVar.L = 0L;
                pczVar.M = 0L;
                pczVar.b();
                pczVar.Q = null;
                pczVar.R = null;
                pczVar.S = null;
                pczVar.B();
                pczVar.D(eez.OFF);
                pczVar.a0.set(-1L);
                pczVar.t0.clear();
                pczVar.b0 = null;
                g0r g0rVar = pczVar.d;
                g0rVar.g(pczVar.W.ordinal());
                g0rVar.j(-1L, "NAVIGATOR_SESSION_TIMESTAMP");
                pczVar.P.g(n2f.NO_STATUS);
                Context context = (Context) ((WeakReference) pczVar.z.d).get();
                if (context != null) {
                    context.stopService(new Intent(context, (Class<?>) TrackRecorderService.class));
                }
                pczVar.d();
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                pczVar.c0.set(System.currentTimeMillis());
                break;
        }
        return Unit.a;
    }
}

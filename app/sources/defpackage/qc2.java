package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.google.android.gms.location.ActivityRecognitionResult;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qc2 extends BroadcastReceiver {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final /* synthetic */ Object d;

    public qc2(a420 a420Var, laz lazVar, Function1 function1) {
        this.b = a420Var;
        this.c = lazVar;
        this.d = function1;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ActivityRecognitionResult activityRecognitionResultZ;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    ((n3y) obj).e(new a7(this, (byte) 10));
                }
                break;
            default:
                context.getClass();
                intent.getClass();
                a420 a420Var = (a420) this.b;
                laz lazVar = (laz) obj;
                Function1 function1 = (Function1) this.d;
                kvw kvwVar = lazVar.d;
                tfj.c(kvwVar, "UserMotionMonitorImpl", "user motion event: $" + ActivityRecognitionResult.Z(intent), null, 12);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Long l = a420Var.i;
                boolean z = jElapsedRealtime - (l != null ? l.longValue() : jElapsedRealtime) > AbstractTrafficShapingHandler.DEFAULT_MAX_TIME;
                if (!z) {
                    tfj.i(kvwVar, "UserMotionMonitorImpl", "Minimum time threshold not met, not processing recognition events", null, 12);
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (!z) {
                    boolValueOf = null;
                }
                if (boolValueOf != null && (activityRecognitionResultZ = ActivityRecognitionResult.Z(intent)) != null) {
                    y1x y1xVar = a420Var.l;
                    if (y1xVar != null) {
                        y1xVar.a(null);
                    }
                    a420Var.l = null;
                    a420Var.l = ln1.f0(a420Var.c, a420Var.d, null, new wxo((Object) activityRecognitionResultZ, (Object) a420Var, (Object) function1, (Object) lazVar, (Continuation) null, (byte) 19), 2);
                    break;
                }
                break;
        }
    }

    public qc2(rc2 rc2Var, n3y n3yVar, g2b g2bVar) {
        this.d = rc2Var;
        this.c = n3yVar;
        this.b = g2bVar;
    }
}

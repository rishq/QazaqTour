package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f26 implements Handler.Callback {
    public final Context b;
    public final Handler c;
    public final HashMap d = new HashMap();

    public f26(Context context, Looper looper) {
        this.b = context;
        this.c = new Handler(looper, this);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        lng lngVar;
        int i = message.what;
        Handler handler = this.c;
        switch (i) {
            case 1:
                znv znvVar = (znv) message.obj;
                HashMap map = znvVar.f;
                ConcurrentLinkedQueue concurrentLinkedQueue = znvVar.c;
                for (Map.Entry entry : map.entrySet()) {
                    wgj.B("ServiceConnection", "Re-registering listener: " + entry.getKey());
                    znvVar.c((e63) entry.getValue());
                }
                concurrentLinkedQueue.add((e63) znvVar.d.d);
                for (e63 e63Var : new ArrayList(concurrentLinkedQueue)) {
                    if (concurrentLinkedQueue.remove(e63Var)) {
                        znvVar.c(e63Var);
                    }
                }
                handler.removeMessages(6, znvVar);
                handler.sendMessageDelayed(handler.obtainMessage(6, znvVar), AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                return true;
            case 2:
                znv znvVar2 = (znv) message.obj;
                lng lngVar2 = znvVar2.d;
                if (znvVar2.f.isEmpty()) {
                    lngVar2.getClass();
                    wgj.B("ServiceConnection", "No listeners registered, service HealthData is not automatically reconnected.");
                    return true;
                }
                znvVar2.j++;
                lngVar2.getClass();
                wgj.B("ServiceConnection", "Listeners for service HealthData are registered, reconnecting.");
                znvVar2.b();
                return true;
            case 3:
                e63 e63Var2 = (e63) message.obj;
                switch (e63Var2.a) {
                    case 0:
                        lngVar = (lng) e63Var2.b;
                        break;
                    default:
                        lngVar = ((xnv) e63Var2.b).a;
                        break;
                }
                String strJ = lngVar.j();
                HashMap map2 = this.d;
                znv znvVar3 = (znv) map2.get(strJ);
                if (znvVar3 == null) {
                    znvVar3 = new znv(this.b, lngVar, new z340((byte) 17), this);
                    map2.put(strJ, znvVar3);
                }
                IBinder iBinder = znvVar3.h;
                if (iBinder == null || !iBinder.isBinderAlive()) {
                    znvVar3.c.add(e63Var2);
                    znvVar3.b();
                } else {
                    znvVar3.c(e63Var2);
                }
                handler.removeMessages(6, znvVar3);
                handler.sendMessageDelayed(handler.obtainMessage(6, znvVar3), AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                return true;
            case 4:
                throw jwo.i(message.obj);
            case 5:
                throw jwo.i(message.obj);
            case 6:
                znv znvVar4 = (znv) message.obj;
                if (!handler.hasMessages(3) && !handler.hasMessages(4) && !handler.hasMessages(5)) {
                    if (znvVar4.c.isEmpty() && znvVar4.f.isEmpty()) {
                        znvVar4.e();
                        return true;
                    }
                    handler.removeMessages(6, znvVar4);
                    handler.sendMessageDelayed(handler.obtainMessage(6, znvVar4), AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                }
                return true;
            default:
                Log.e("ConnectionManager", "Received unknown message: " + message.what);
                return false;
        }
    }
}

package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.qazaqtour.infra.wear.datalayer.QazaqTourWearableListenerService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k170 extends Handler {
    public boolean a;
    public final ahg b;
    public final /* synthetic */ QazaqTourWearableListenerService c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k170(QazaqTourWearableListenerService qazaqtourWearableListenerService, Looper looper) {
        super(looper);
        this.c = qazaqtourWearableListenerService;
        Looper.getMainLooper();
        this.b = new ahg((byte) 1);
    }

    public final void a() {
        getLooper().quit();
        b("quit");
    }

    public final synchronized void b(String str) {
        if (this.a) {
            if (Log.isLoggable("WearableLS", 2)) {
                Log.v("WearableLS", "unbindService: " + str + ", " + String.valueOf(this.c.b));
            }
            try {
                this.c.unbindService(this.b);
            } catch (RuntimeException e) {
                Log.e("WearableLS", "Exception when unbinding from local service", e);
            }
            this.a = false;
        }
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        synchronized (this) {
            try {
                if (!this.a) {
                    if (Log.isLoggable("WearableLS", 2)) {
                        Log.v("WearableLS", "bindService: ".concat(String.valueOf(this.c.b)));
                    }
                    QazaqTourWearableListenerService qazaqtourWearableListenerService = this.c;
                    qazaqtourWearableListenerService.bindService(qazaqtourWearableListenerService.e, this.b, 1);
                    this.a = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            super.dispatchMessage(message);
            if (hasMessages(0)) {
            }
        } finally {
            if (!hasMessages(0)) {
                b("dispatch");
            }
        }
    }
}

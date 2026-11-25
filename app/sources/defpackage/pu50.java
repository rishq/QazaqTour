package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pu50 extends BroadcastReceiver {
    public final /* synthetic */ byte a;

    public /* synthetic */ pu50(byte b) {
        this.a = b;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.a) {
            case 0:
                uu50 uu50Var = uu50.d;
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    uu50Var.a(true, uu50Var.c);
                    uu50Var.b = true;
                    return;
                } else {
                    if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                        uu50Var.a(false, uu50Var.c);
                        uu50Var.b = false;
                        return;
                    }
                    return;
                }
            case 1:
                if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                    int intExtra = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                    if (intExtra == 0) {
                        av50.a = (byte) 1;
                        return;
                    } else {
                        if (intExtra == 1) {
                            av50.a = (byte) 2;
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                synchronized (mt60.b) {
                    mt60.c = false;
                    mt60.d = false;
                    zvz.W("Ad debug logging enablement is out of date.");
                    break;
                }
                q350.b(context);
                return;
        }
    }
}

package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.cloudmessaging.zzd;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class op60 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ az60 c;

    public /* synthetic */ op60(az60 az60Var, byte b) {
        this.b = b;
        this.c = az60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                break;
            default:
                az60 az60Var = this.c;
                synchronized (az60Var) {
                    if (az60Var.b == 1) {
                        az60Var.a("Timed out while binding");
                    }
                    break;
                }
                return;
        }
        while (true) {
            az60 az60Var2 = this.c;
            synchronized (az60Var2) {
                try {
                    if (az60Var2.b != 2) {
                        return;
                    }
                    if (az60Var2.e.isEmpty()) {
                        az60Var2.c();
                        return;
                    }
                    z070 z070Var = (z070) az60Var2.e.poll();
                    az60Var2.f.put(z070Var.a, z070Var);
                    ((ScheduledExecutorService) az60Var2.g.c).schedule(new g050(az60Var2, z070Var, (byte) 17), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(z070Var)));
                    }
                    b470 b470Var = az60Var2.g;
                    Messenger messenger = az60Var2.c;
                    byte b = z070Var.c;
                    Context context = (Context) b470Var.b;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = b;
                    messageObtain.arg1 = z070Var.a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", z070Var.a());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", z070Var.d);
                    messageObtain.setData(bundle);
                    try {
                        fzq fzqVar = az60Var2.d;
                        Messenger messenger2 = (Messenger) fzqVar.c;
                        if (messenger2 != null) {
                            messenger2.send(messageObtain);
                        } else {
                            zzd zzdVar = (zzd) fzqVar.d;
                            if (zzdVar == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            zzdVar.b.send(messageObtain);
                        }
                    } catch (RemoteException e) {
                        az60Var2.a(e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}

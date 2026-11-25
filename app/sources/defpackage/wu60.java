package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.cloudmessaging.zzt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wu60 implements Handler.Callback {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wu60(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        ComponentName componentName = null;
        switch (this.b) {
            case 0:
                int i = message.arg1;
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Received response to request: " + i);
                }
                az60 az60Var = (az60) this.c;
                synchronized (az60Var) {
                    try {
                        z070 z070Var = (z070) az60Var.f.get(i);
                        if (z070Var != null) {
                            az60Var.f.remove(i);
                            az60Var.c();
                            Bundle data = message.getData();
                            if (!data.getBoolean("unsupported", false)) {
                                switch (z070Var.e) {
                                    case 0:
                                        if (!data.getBoolean("ack", false)) {
                                            z070Var.b(new zzt("Invalid response to one way request", null));
                                        } else {
                                            z070Var.c(null);
                                        }
                                        break;
                                    default:
                                        Bundle bundle = data.getBundle("data");
                                        if (bundle == null) {
                                            bundle = Bundle.EMPTY;
                                        }
                                        z070Var.c(bundle);
                                        break;
                                }
                            } else {
                                z070Var.b(new zzt("Not supported by GmsCore", null));
                            }
                        } else {
                            Log.w("MessengerIpcClient", "Received response for unknown request: " + i);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return true;
            default:
                int i2 = message.what;
                if (i2 == 0) {
                    i070 i070Var = (i070) this.c;
                    synchronized (i070Var.d()) {
                        try {
                            rv60 rv60Var = (rv60) message.obj;
                            tx60 tx60Var = (tx60) i070Var.d().get(rv60Var);
                            if (tx60Var != null && tx60Var.b.isEmpty()) {
                                if (tx60Var.d) {
                                    rv60 rv60Var2 = tx60Var.f;
                                    i070 i070Var2 = tx60Var.h;
                                    i070Var2.f().removeMessages(1, rv60Var2);
                                    i070Var2.g().c(i070Var2.e(), tx60Var);
                                    tx60Var.d = false;
                                    tx60Var.c = (byte) 2;
                                }
                                i070Var.d().remove(rv60Var);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return true;
                }
                if (i2 != 1) {
                    return false;
                }
                i070 i070Var3 = (i070) this.c;
                synchronized (i070Var3.d()) {
                    try {
                        rv60 rv60Var3 = (rv60) message.obj;
                        tx60 tx60Var2 = (tx60) i070Var3.d().get(rv60Var3);
                        if (tx60Var2 != null && tx60Var2.c == 3) {
                            String strValueOf = String.valueOf(rv60Var3);
                            StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(strValueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName2 = tx60Var2.g;
                            if (componentName2 == null) {
                                rv60Var3.getClass();
                            } else {
                                componentName = componentName2;
                            }
                            if (componentName == null) {
                                String str = rv60Var3.b;
                                cn1.x(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            tx60Var2.onServiceDisconnected(componentName);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return true;
        }
    }
}

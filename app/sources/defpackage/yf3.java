package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yf3 extends BroadcastReceiver {
    public static yf3 c;
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public yf3(Context context) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.b = applicationContext;
    }

    public static final yf3 a() {
        if (qp6.a.contains(yf3.class)) {
            return null;
        }
        try {
            return c;
        } catch (Throwable th) {
            qp6.a(yf3.class, th);
            return null;
        }
    }

    public void finalize() throws Throwable {
        switch (this.a) {
            case 0:
                Set set = qp6.a;
                if (!set.contains(this)) {
                    try {
                        if (!set.contains(this)) {
                            try {
                                g7.j((Context) this.b).w(this);
                            } catch (Throwable th) {
                                qp6.a(this, th);
                                return;
                            }
                            break;
                        }
                    } catch (Throwable th2) {
                        qp6.a(this, th2);
                        return;
                    }
                }
                break;
            default:
                super.finalize();
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.a) {
            case 0:
                if (!qp6.a.contains(this)) {
                    try {
                        Set<String> setKeySet = null;
                        ao1 ao1Var = new ao1(context, (String) null);
                        String strJ = Intrinsics.j(intent == null ? null : intent.getStringExtra("event_name"), "bf_");
                        Bundle bundleExtra = intent == null ? null : intent.getBundleExtra("event_args");
                        Bundle bundle = new Bundle();
                        if (bundleExtra != null) {
                            setKeySet = bundleExtra.keySet();
                        }
                        if (setKeySet != null) {
                            for (String str : setKeySet) {
                                str.getClass();
                                bundle.putString(new Regex("[ -]*$").replace(new Regex("^[ -]*").replace(new Regex("[^0-9a-zA-Z _-]").replace(str, "-"), ""), ""), (String) bundleExtra.get(str));
                            }
                        }
                        y8c y8cVar = y8c.a;
                        if (s620.b()) {
                            ao1Var.d(bundle, strJ);
                        }
                    } catch (Throwable th) {
                        qp6.a(this, th);
                        return;
                    }
                    break;
                }
                break;
            default:
                context.getClass();
                intent.getClass();
                g93 g93Var = (g93) this.b;
                byte b = g93Var.g;
                intent.getClass();
                switch (b) {
                    case 0:
                        String action = intent.getAction();
                        if (action != null) {
                            tgj.d().a(h93.a, "Received ".concat(action));
                            switch (action.hashCode()) {
                                case -1886648615:
                                    if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                                        g93Var.b(Boolean.FALSE);
                                        break;
                                    }
                                    break;
                                case -54942926:
                                    if (action.equals("android.os.action.DISCHARGING")) {
                                        g93Var.b(Boolean.FALSE);
                                        break;
                                    }
                                    break;
                                case 948344062:
                                    if (action.equals("android.os.action.CHARGING")) {
                                        g93Var.b(Boolean.TRUE);
                                        break;
                                    }
                                    break;
                                case 1019184907:
                                    if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                                        g93Var.b(Boolean.TRUE);
                                        break;
                                    }
                                    break;
                            }
                        }
                        break;
                    case 1:
                        if (intent.getAction() != null) {
                            tgj.d().a(k93.a, "Received " + intent.getAction());
                            String action2 = intent.getAction();
                            if (action2 != null) {
                                int iHashCode = action2.hashCode();
                                if (iHashCode != -1980154005) {
                                    if (iHashCode == 490310653 && action2.equals("android.intent.action.BATTERY_LOW")) {
                                        g93Var.b(Boolean.FALSE);
                                    }
                                    break;
                                } else if (action2.equals("android.intent.action.BATTERY_OKAY")) {
                                    g93Var.b(Boolean.TRUE);
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        if (intent.getAction() != null) {
                            tgj.d().a(jax.a, "Received " + intent.getAction());
                            String action3 = intent.getAction();
                            if (action3 != null) {
                                int iHashCode2 = action3.hashCode();
                                if (iHashCode2 != -1181163412) {
                                    if (iHashCode2 == -730838620 && action3.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                                        g93Var.b(Boolean.TRUE);
                                    }
                                    break;
                                } else if (action3.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                                    g93Var.b(Boolean.FALSE);
                                    break;
                                }
                            }
                        }
                        break;
                }
                break;
        }
    }

    public yf3(g93 g93Var) {
        this.b = g93Var;
    }
}

package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.preference.PreferenceManager;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tk1 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Context c;

    public /* synthetic */ tk1(Context context, byte b) {
        this.b = b;
        this.c = context;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    @Override // java.lang.Runnable
    public final void run() {
        x7j x7jVar;
        Object systemService;
        Context context;
        byte b = this.b;
        Context context2 = this.c;
        switch (b) {
            case 0:
                int i = Build.VERSION.SDK_INT;
                if (i >= 33) {
                    ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (i >= 33) {
                            o52 o52Var = xk1.h;
                            o52Var.getClass();
                            h52 h52Var = new h52(o52Var);
                            while (true) {
                                if (h52Var.hasNext()) {
                                    xk1 xk1Var = (xk1) ((WeakReference) h52Var.next()).get();
                                    if (xk1Var != null && (context = ((il1) xk1Var).l) != null) {
                                        systemService = context.getSystemService("locale");
                                    }
                                } else {
                                    systemService = null;
                                }
                            }
                            if (systemService != null) {
                                x7jVar = new x7j(new y7j(vk1.a(systemService)));
                            } else {
                                x7jVar = x7j.b;
                            }
                        } else {
                            x7jVar = xk1.d;
                            if (x7jVar == null) {
                                x7jVar = x7j.b;
                            }
                        }
                        if (x7jVar.a.a.isEmpty()) {
                            String strU = oy2.U(context2);
                            Object systemService2 = context2.getSystemService("locale");
                            if (systemService2 != null) {
                                vk1.b(systemService2, uk1.a(strU));
                            }
                        }
                        context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                xk1.g = true;
                break;
            default:
                try {
                    PreferenceManager.getDefaultSharedPreferences(context2);
                } catch (Throwable unused) {
                    return;
                }
                break;
        }
    }
}

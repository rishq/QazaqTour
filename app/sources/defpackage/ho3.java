package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.PowerManager;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ho3 implements a350, c060 {
    public final /* synthetic */ byte b;
    public final Context c;

    public /* synthetic */ ho3(Context context, byte b) {
        this.b = b;
        this.c = context;
    }

    public static tfg e(List list) {
        ArrayList arrayListS = CollectionsKt.S(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListS) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return isg.c0(arrayList);
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        ((l150) obj).s(this.c);
    }

    @Override // defpackage.c060
    /* JADX INFO: renamed from: b */
    public Object mo550b() {
        byte b = this.b;
        Context context = this.c;
        switch (b) {
            case 4:
                eig eigVar = nn1.k;
                if (eigVar.c) {
                    return Boolean.TRUE;
                }
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    k530.l("Application Context cannot be null");
                    return null;
                }
                if (!eigVar.c) {
                    byte b2 = 1;
                    eigVar.c = true;
                    s12 s12VarD = s12.d();
                    s12VarD.getClass();
                    s12VarD.b = new fu50(new Handler(), applicationContext, s12VarD);
                    boolean z = applicationContext instanceof Application;
                    if (z) {
                        ((Application) applicationContext).registerActivityLifecycleCallbacks(hu50.e);
                    }
                    ml60.c = (UiModeManager) applicationContext.getSystemService("uimode");
                    WindowManager windowManager = yu50.a;
                    yu50.c = applicationContext.getResources().getDisplayMetrics().density;
                    yu50.a = (WindowManager) applicationContext.getSystemService("window");
                    applicationContext.registerReceiver(new pu50(b2), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
                    nu50.c.b = applicationContext.getApplicationContext();
                    gu50 gu50Var = gu50.e;
                    ku50 ku50Var = (ku50) gu50Var.d;
                    byte b3 = 0;
                    if (!gu50Var.a) {
                        if (z) {
                            ((Application) applicationContext).registerActivityLifecycleCallbacks(ku50Var);
                        }
                        ku50Var.d = gu50Var;
                        ku50Var.b = true;
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(runningAppProcessInfo);
                        ku50Var.c = runningAppProcessInfo.importance == 100;
                        gu50Var.b = ku50Var.c;
                        gu50Var.a = true;
                    }
                    uu50.d.a = new WeakReference(applicationContext);
                    IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
                    intentFilter.addAction("android.intent.action.SCREEN_ON");
                    applicationContext.registerReceiver(new pu50(b3), intentFilter);
                }
                return Boolean.valueOf(eigVar.c);
            default:
                return new z570(context);
        }
    }

    public boolean c() {
        Object systemService = this.c.getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        if (powerManager != null) {
            return powerManager.isPowerSaveMode();
        }
        return false;
    }

    public String d(long j) {
        ri1.a.getClass();
        return new oeg(ri1.a(this.c), d6e.j(j, "trails/", "/profile_photo"), beg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
    }
}

package defpackage;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.KeyguardManager;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d640 extends Thread {
    public boolean b;
    public boolean c;
    public final Object d;
    public final t040 e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final String n;
    public final boolean o;
    public final boolean p;

    public d640() {
        t040 t040Var = new t040((byte) 15);
        this.b = false;
        this.c = false;
        this.e = t040Var;
        this.d = new Object();
        this.g = ((Long) vb40.d.e()).intValue();
        this.h = ((Long) vb40.a.e()).intValue();
        this.i = ((Long) vb40.e.e()).intValue();
        this.j = ((Long) vb40.c.e()).intValue();
        qa40 qa40Var = xa40.V;
        qb40 qb40Var = qb40.d;
        this.k = ((Integer) qb40Var.c.a(qa40Var)).intValue();
        qa40 qa40Var2 = xa40.W;
        wa40 wa40Var = qb40Var.c;
        this.l = ((Integer) wa40Var.a(qa40Var2)).intValue();
        this.m = ((Integer) wa40Var.a(xa40.X)).intValue();
        this.f = ((Long) vb40.f.e()).intValue();
        this.n = (String) wa40Var.a(xa40.Z);
        this.o = ((Boolean) wa40Var.a(xa40.a0)).booleanValue();
        this.p = ((Boolean) wa40Var.a(xa40.b0)).booleanValue();
        ((Boolean) wa40Var.a(xa40.c0)).getClass();
        setName("ContentFetchTask");
    }

    public final xm a(View view, z540 z540Var) {
        if (view != null) {
            boolean globalVisibleRect = view.getGlobalVisibleRect(new Rect());
            if ((view instanceof TextView) && !(view instanceof EditText)) {
                CharSequence text = ((TextView) view).getText();
                if (!TextUtils.isEmpty(text)) {
                    z540Var.c(text.toString(), globalVisibleRect, view.getX(), view.getY(), view.getWidth(), view.getHeight());
                    return new xm(1, 0);
                }
            } else {
                if ((view instanceof WebView) && !(view instanceof gt40)) {
                    WebView webView = (WebView) view;
                    synchronized (z540Var.g) {
                        z540Var.m++;
                    }
                    webView.post(new c86(this, z540Var, webView, globalVisibleRect));
                    return new xm(0, 1);
                }
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int i = 0;
                    int i2 = 0;
                    for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                        xm xmVarA = a(viewGroup.getChildAt(i3), z540Var);
                        i += xmVarA.a;
                        i2 += xmVarA.b;
                    }
                    return new xm(i, i2);
                }
            }
        }
        return new xm(0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e6 A[Catch: Exception -> 0x0095, InterruptedException -> 0x0097, TryCatch #10 {InterruptedException -> 0x0097, Exception -> 0x0095, blocks: (B:34:0x006a, B:35:0x0070, B:46:0x0081, B:47:0x0088, B:80:0x00f6, B:53:0x0094, B:67:0x00cb, B:65:0x00bb, B:70:0x00d8, B:76:0x00e6, B:77:0x00ed, B:84:0x0101, B:75:0x00dd, B:48:0x0089, B:49:0x0090, B:58:0x009a, B:60:0x00a0, B:62:0x00aa, B:3:0x0001, B:4:0x0007, B:16:0x001c, B:19:0x0030, B:21:0x0036, B:22:0x003a, B:24:0x0040, B:26:0x004e, B:28:0x0054, B:30:0x005a, B:32:0x0064, B:74:0x00dc, B:5:0x0008, B:7:0x000f, B:8:0x0011, B:12:0x0016, B:36:0x0071, B:38:0x0077, B:39:0x0079, B:43:0x007d, B:78:0x00ee, B:79:0x00f5), top: B:116:0x006a, inners: #0, #2, #4, #5, #8 }] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        View viewFindViewById;
        Application application;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        PowerManager powerManager;
        Activity activity;
        while (true) {
            try {
                wgw wgwVar = g470.A.f;
                synchronized (wgwVar.d) {
                    try {
                        a640 a640Var = (a640) wgwVar.e;
                        viewFindViewById = null;
                        application = a640Var != null ? a640Var.c : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (application == null) {
                    zvz.R("ContentFetchTask: sleeping");
                    synchronized (this.d) {
                        this.c = true;
                        zvz.R("ContentFetchThread: paused, pause = true");
                    }
                    Thread.sleep(this.f * 1000);
                } else {
                    ActivityManager activityManager = (ActivityManager) application.getSystemService(ggz.ACTIVITY);
                    KeyguardManager keyguardManager = (KeyguardManager) application.getSystemService("keyguard");
                    if (activityManager == null || keyguardManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                        zvz.R("ContentFetchTask: sleeping");
                        synchronized (this.d) {
                            this.c = true;
                            zvz.R("ContentFetchThread: paused, pause = true");
                            Thread.sleep(this.f * 1000);
                        }
                    } else {
                        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ActivityManager.RunningAppProcessInfo next = it.next();
                                if (Process.myPid() == next.pid) {
                                    if (next.importance == 100 && !keyguardManager.inKeyguardRestrictedInputMode() && (powerManager = (PowerManager) application.getSystemService("power")) != null && powerManager.isScreenOn()) {
                                        try {
                                            wgw wgwVar2 = g470.A.f;
                                            synchronized (wgwVar2.d) {
                                                try {
                                                    a640 a640Var2 = (a640) wgwVar2.e;
                                                    activity = a640Var2 != null ? a640Var2.b : null;
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                            if (activity == null) {
                                                zvz.R("ContentFetchThread: no activity. Sleeping.");
                                                synchronized (this.d) {
                                                    this.c = true;
                                                    zvz.R("ContentFetchThread: paused, pause = true");
                                                }
                                            } else {
                                                try {
                                                    if (activity.getWindow() != null && activity.getWindow().getDecorView() != null) {
                                                        viewFindViewById = activity.getWindow().getDecorView().findViewById(R.id.content);
                                                    }
                                                } catch (Exception e) {
                                                    g470.A.g.h("ContentFetchTask.extractContent", e);
                                                    zvz.R("Failed getting root view of activity. Content not extracted.");
                                                }
                                                if (viewFindViewById != null) {
                                                    viewFindViewById.post(new d660(this, viewFindViewById, false, (byte) 19));
                                                }
                                            }
                                        } catch (InterruptedException e2) {
                                            zvz.U("Error in ContentFetchTask", e2);
                                        } catch (Exception e3) {
                                            zvz.U("Error in ContentFetchTask", e3);
                                            g470.A.g.h("ContentFetchTask.run", e3);
                                        }
                                    }
                                    Thread.sleep(this.f * 1000);
                                }
                            }
                            zvz.R("ContentFetchTask: sleeping");
                            synchronized (this.d) {
                                this.c = true;
                                zvz.R("ContentFetchThread: paused, pause = true");
                                Thread.sleep(this.f * 1000);
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                g470.A.g.h("ContentFetchTask.isInForeground", th3);
            }
            synchronized (this.d) {
                while (this.c) {
                    try {
                        zvz.R("ContentFetchTask: waiting");
                        this.d.wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
    }
}

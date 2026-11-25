package defpackage;

import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ia9 {
    public final ym6 a;
    public final r3y b;
    public final xxg c;
    public Boolean f;
    public final int h;
    public final v2y i;
    public final String j;
    public Boolean d = Boolean.FALSE;
    public String e = "";
    public final List g = iz4.j("/sbin/", "/system/bin/", "/system/xbin/", "/data/local/xbin/", "/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/");

    public ia9(ym6 ym6Var, vy2 vy2Var, r3y r3yVar, xxg xxgVar) {
        this.a = ym6Var;
        this.b = r3yVar;
        this.c = xxgVar;
        final byte b = 2;
        Runnable runnable = new Runnable(this) { // from class: ha9
            public final /* synthetic */ ia9 c;

            {
                this.c = this;
            }

            /* JADX WARN: Code duplicated, block: B:55:0x00d9  */
            @Override // java.lang.Runnable
            public final void run() {
                Object fctVar;
                String str;
                byte b2 = b;
                Display defaultDisplay = null;
                boolean z = true;
                int i = 0;
                ia9 ia9Var = this.c;
                switch (b2) {
                    case 0:
                        Regex regex = lax.a;
                        File file = new File("/dev/block");
                        try {
                            ect ectVar = gct.c;
                            String[] list = file.list();
                            if (list != null) {
                                int length = list.length;
                                boolean z2 = false;
                                boolean z3 = false;
                                while (i < length) {
                                    String str2 = list[i];
                                    Regex regex2 = lax.a;
                                    str2.getClass();
                                    if (regex2.f(str2)) {
                                        z2 = true;
                                    } else if (lax.b.f(str2)) {
                                        z3 = true;
                                    }
                                    i++;
                                    z2 = z2;
                                    z3 = z3;
                                }
                                if (z2 && !z3) {
                                    fctVar = Boolean.TRUE;
                                } else if (z2 || z3) {
                                    fctVar = Boolean.FALSE;
                                }
                                ect ectVar2 = gct.c;
                                ia9Var.f = (Boolean) (fctVar instanceof fct ? null : fctVar);
                                break;
                            }
                            fctVar = null;
                        } catch (Throwable th) {
                            ect ectVar3 = gct.c;
                            fctVar = new fct(th);
                        }
                        ect ectVar4 = gct.c;
                        ia9Var.f = (Boolean) (fctVar instanceof fct ? null : fctVar);
                        break;
                    case 1:
                        WindowManager windowManager = (WindowManager) ia9Var.a.invoke();
                        if (windowManager != null) {
                            try {
                                defaultDisplay = windowManager.getDefaultDisplay();
                            } catch (Exception e) {
                                ((zxg) ia9Var.c).c(lxg.d, e);
                                str = "";
                            }
                        }
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        if (defaultDisplay != null) {
                            defaultDisplay.getMetrics(displayMetrics);
                        }
                        str = String.format(Locale.US, "%dx%d", Arrays.copyOf(new Object[]{Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)}, 2));
                        ia9Var.e = str;
                        break;
                    default:
                        if (ut3.z0(ia9Var.b)) {
                            z = false;
                        } else {
                            Iterator it = ia9Var.g.iterator();
                            while (it.hasNext()) {
                                if (new File(d6e.m((String) it.next(), "su")).exists()) {
                                }
                            }
                            z = false;
                        }
                        ia9Var.d = Boolean.valueOf(z);
                        break;
                }
            }
        };
        ScheduledExecutorService scheduledExecutorService = vy2Var.a;
        scheduledExecutorService.submit(runnable).getClass();
        final byte b2 = 1;
        scheduledExecutorService.submit(new Runnable(this) { // from class: ha9
            public final /* synthetic */ ia9 c;

            {
                this.c = this;
            }

            /* JADX WARN: Code duplicated, block: B:55:0x00d9  */
            @Override // java.lang.Runnable
            public final void run() {
                Object fctVar;
                String str;
                byte b3 = b2;
                Display defaultDisplay = null;
                boolean z = true;
                int i = 0;
                ia9 ia9Var = this.c;
                switch (b3) {
                    case 0:
                        Regex regex = lax.a;
                        File file = new File("/dev/block");
                        try {
                            ect ectVar = gct.c;
                            String[] list = file.list();
                            if (list != null) {
                                int length = list.length;
                                boolean z2 = false;
                                boolean z3 = false;
                                while (i < length) {
                                    String str2 = list[i];
                                    Regex regex2 = lax.a;
                                    str2.getClass();
                                    if (regex2.f(str2)) {
                                        z2 = true;
                                    } else if (lax.b.f(str2)) {
                                        z3 = true;
                                    }
                                    i++;
                                    z2 = z2;
                                    z3 = z3;
                                }
                                if (z2 && !z3) {
                                    fctVar = Boolean.TRUE;
                                } else if (z2 || z3) {
                                    fctVar = Boolean.FALSE;
                                }
                                ect ectVar4 = gct.c;
                                ia9Var.f = (Boolean) (fctVar instanceof fct ? null : fctVar);
                                break;
                            }
                            fctVar = null;
                        } catch (Throwable th) {
                            ect ectVar3 = gct.c;
                            fctVar = new fct(th);
                        }
                        ect ectVar5 = gct.c;
                        ia9Var.f = (Boolean) (fctVar instanceof fct ? null : fctVar);
                        break;
                    case 1:
                        WindowManager windowManager = (WindowManager) ia9Var.a.invoke();
                        if (windowManager != null) {
                            try {
                                defaultDisplay = windowManager.getDefaultDisplay();
                            } catch (Exception e) {
                                ((zxg) ia9Var.c).c(lxg.d, e);
                                str = "";
                            }
                        }
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        if (defaultDisplay != null) {
                            defaultDisplay.getMetrics(displayMetrics);
                        }
                        str = String.format(Locale.US, "%dx%d", Arrays.copyOf(new Object[]{Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)}, 2));
                        ia9Var.e = str;
                        break;
                    default:
                        if (ut3.z0(ia9Var.b)) {
                            z = false;
                        } else {
                            Iterator it = ia9Var.g.iterator();
                            while (it.hasNext()) {
                                if (new File(d6e.m((String) it.next(), "su")).exists()) {
                                }
                            }
                            z = false;
                        }
                        ia9Var.d = Boolean.valueOf(z);
                        break;
                }
            }
        }).getClass();
        final byte b3 = 0;
        scheduledExecutorService.submit(new Runnable(this) { // from class: ha9
            public final /* synthetic */ ia9 c;

            {
                this.c = this;
            }

            /* JADX WARN: Code duplicated, block: B:55:0x00d9  */
            @Override // java.lang.Runnable
            public final void run() {
                Object fctVar;
                String str;
                byte b4 = b3;
                Display defaultDisplay = null;
                boolean z = true;
                int i = 0;
                ia9 ia9Var = this.c;
                switch (b4) {
                    case 0:
                        Regex regex = lax.a;
                        File file = new File("/dev/block");
                        try {
                            ect ectVar = gct.c;
                            String[] list = file.list();
                            if (list != null) {
                                int length = list.length;
                                boolean z2 = false;
                                boolean z3 = false;
                                while (i < length) {
                                    String str2 = list[i];
                                    Regex regex2 = lax.a;
                                    str2.getClass();
                                    if (regex2.f(str2)) {
                                        z2 = true;
                                    } else if (lax.b.f(str2)) {
                                        z3 = true;
                                    }
                                    i++;
                                    z2 = z2;
                                    z3 = z3;
                                }
                                if (z2 && !z3) {
                                    fctVar = Boolean.TRUE;
                                } else if (z2 || z3) {
                                    fctVar = Boolean.FALSE;
                                }
                                ect ectVar5 = gct.c;
                                ia9Var.f = (Boolean) (fctVar instanceof fct ? null : fctVar);
                                break;
                            }
                            fctVar = null;
                        } catch (Throwable th) {
                            ect ectVar3 = gct.c;
                            fctVar = new fct(th);
                        }
                        ect ectVar6 = gct.c;
                        ia9Var.f = (Boolean) (fctVar instanceof fct ? null : fctVar);
                        break;
                    case 1:
                        WindowManager windowManager = (WindowManager) ia9Var.a.invoke();
                        if (windowManager != null) {
                            try {
                                defaultDisplay = windowManager.getDefaultDisplay();
                            } catch (Exception e) {
                                ((zxg) ia9Var.c).c(lxg.d, e);
                                str = "";
                            }
                        }
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        if (defaultDisplay != null) {
                            defaultDisplay.getMetrics(displayMetrics);
                        }
                        str = String.format(Locale.US, "%dx%d", Arrays.copyOf(new Object[]{Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)}, 2));
                        ia9Var.e = str;
                        break;
                    default:
                        if (ut3.z0(ia9Var.b)) {
                            z = false;
                        } else {
                            Iterator it = ia9Var.g.iterator();
                            while (it.hasNext()) {
                                if (new File(d6e.m((String) it.next(), "su")).exists()) {
                                }
                            }
                            z = false;
                        }
                        ia9Var.d = Boolean.valueOf(z);
                        break;
                }
            }
        }).getClass();
        this.h = Runtime.getRuntime().availableProcessors();
        this.i = myh.b(new ga9((byte) 0));
        String str = null;
        if (Build.VERSION.SDK_INT >= 31) {
            String str2 = Build.SOC_MODEL;
            str2.getClass();
            String string = StringsKt.r0(str2).toString();
            if (string.length() > 0 && !string.equalsIgnoreCase("unknown")) {
                str = string;
            }
        }
        this.j = str;
    }
}

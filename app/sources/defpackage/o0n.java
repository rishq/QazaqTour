package defpackage;

import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o0n {
    public static o0n f;
    public int a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public o0n(gw7 gw7Var) {
        Intent intent = new Intent("android.intent.action.VIEW");
        this.c = intent;
        this.d = new pw5();
        this.a = 0;
        this.b = true;
        if (gw7Var != null) {
            intent.setPackage(((ComponentName) gw7Var.f).getPackageName());
            dw7 dw7Var = (dw7) gw7Var.e;
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", dw7Var);
            intent.putExtras(bundle);
        }
    }

    public static synchronized o0n b(Context context) {
        o0n o0nVar;
        o0nVar = f;
        if (o0nVar == null) {
            o0nVar = new o0n(context);
            f = o0nVar;
        }
        return o0nVar;
    }

    public lng a() {
        Intent intent = (Intent) this.c;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.b);
        ((pw5) this.d).getClass();
        intent.putExtras(new Bundle());
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.a);
        LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
        String languageTag = adjustedDefault.size() > 0 ? adjustedDefault.get(0).toLanguageTag() : null;
        if (!TextUtils.isEmpty(languageTag)) {
            Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", languageTag);
                intent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            ActivityOptions activityOptionsMakeBasic = (ActivityOptions) this.e;
            if (activityOptionsMakeBasic == null) {
                activityOptionsMakeBasic = ActivityOptions.makeBasic();
                this.e = activityOptionsMakeBasic;
            }
            n7.x(activityOptionsMakeBasic);
        }
        if (i >= 36) {
            if (((ActivityOptions) this.e) == null) {
                this.e = ActivityOptions.makeBasic();
            }
            y7.g((ActivityOptions) this.e, !intent.getBooleanExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", false));
        }
        ActivityOptions activityOptions = (ActivityOptions) this.e;
        return new lng(intent, activityOptions != null ? activityOptions.toBundle() : null, (byte) 19);
    }

    public int c() {
        int i;
        synchronized (this.e) {
            i = this.a;
        }
        return i;
    }

    public void d(int i) {
        Intent intent = (Intent) this.c;
        if (i < 0 || i > 2) {
            k530.l("Invalid value for the shareState argument");
            return;
        }
        this.a = i;
        if (i == 1) {
            intent.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
        } else if (i == 2) {
            intent.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
        } else {
            intent.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
        }
    }

    public void e(boolean z) {
        ((Intent) this.c).putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", z ? 1 : 0);
    }

    public void f() {
        ((Intent) this.c).putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", true);
    }

    public void g(int i) {
        CopyOnWriteArrayList<n0n> copyOnWriteArrayList = (CopyOnWriteArrayList) this.d;
        for (n0n n0nVar : copyOnWriteArrayList) {
            if (n0nVar.a.get() == null) {
                copyOnWriteArrayList.remove(n0nVar);
            }
        }
        synchronized (this.e) {
            try {
                if (this.b && this.a == i) {
                    return;
                }
                this.b = true;
                this.a = i;
                for (n0n n0nVar2 : (CopyOnWriteArrayList) this.d) {
                    n0nVar2.b.execute(new vke(n0nVar2, (byte) 14));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public o0n() {
        this.c = new Intent("android.intent.action.VIEW");
        this.d = new pw5();
        this.a = 0;
        this.b = true;
    }

    public o0n(Context context) {
        Executor executorF = oy2.F();
        this.c = executorF;
        this.d = new CopyOnWriteArrayList();
        this.e = new Object();
        this.a = 0;
        executorF.execute(new c9i(this, context, (byte) 16));
    }
}

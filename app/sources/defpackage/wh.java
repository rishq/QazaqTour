package defpackage;

import android.app.Application;
import androidx.activity.ComponentActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wh implements ehe {
    public volatile lx7 b;
    public final Object c = new Object();
    public final ComponentActivity d;
    public final ok e;
    public wgw f;

    public wh(ComponentActivity componentActivity) {
        this.d = componentActivity;
        this.e = new ok(componentActivity);
    }

    @Override // defpackage.ehe
    public final Object C() {
        if (this.b == null) {
            synchronized (this.c) {
                try {
                    if (this.b == null) {
                        this.b = b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.b;
    }

    public final void a() {
        wgw wgwVar = this.f;
        if (wgwVar != null) {
            wgwVar.d = null;
        }
    }

    public final lx7 b() {
        String str;
        ComponentActivity componentActivity = this.d;
        if (componentActivity.getApplication() instanceof ehe) {
            tx7 tx7Var = (tx7) ((vh) ml6.D(vh.class, this.e));
            return new lx7(tx7Var.c, tx7Var.d, new wrd(), new ga6(), new mr5(), new pk5((byte) 27), componentActivity);
        }
        if (Application.class.equals(componentActivity.getApplication().getClass())) {
            str = "Did you forget to specify your Application's class name in your manifest's <application />'s android:name attribute?";
        } else {
            str = "Found: " + componentActivity.getApplication().getClass();
        }
        throw new IllegalStateException("Hilt Activity must be attached to an @HiltAndroidApp Application. ".concat(str));
    }

    public final void c() {
        ok okVar = this.e;
        ComponentActivity componentActivity = okVar.b;
        kk kkVar = new kk(okVar.c, (byte) 0);
        ll20 viewModelStore = componentActivity.getViewModelStore();
        hw6 hw6VarS = baj.S(componentActivity);
        viewModelStore.getClass();
        hw6VarS.getClass();
        wgw wgwVar = ((mk) euw.m(new euw(viewModelStore, kkVar, hw6VarS), tos.a.b(mk.class))).d;
        this.f = wgwVar;
        if (((spu) wgwVar.e) == null && ((hw6) wgwVar.d) == null) {
            hw6 defaultViewModelCreationExtras = this.d.getDefaultViewModelCreationExtras();
            qej.J(wgwVar.c, "setExtras should only be called for an Activity that extends ComponentActivity", new Object[0]);
            if (((spu) wgwVar.e) != null) {
                return;
            }
            wgwVar.d = defaultViewModelCreationExtras;
        }
    }
}

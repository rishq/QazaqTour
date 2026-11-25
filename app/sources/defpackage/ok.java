package defpackage;

import androidx.activity.ComponentActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ok implements ehe {
    public final ComponentActivity b;
    public final ComponentActivity c;
    public volatile tx7 d;
    public final Object e = new Object();

    public ok(ComponentActivity componentActivity) {
        this.b = componentActivity;
        this.c = componentActivity;
    }

    @Override // defpackage.ehe
    public final Object C() {
        if (this.d == null) {
            synchronized (this.e) {
                try {
                    if (this.d == null) {
                        ComponentActivity componentActivity = this.b;
                        kk kkVar = new kk(this.c, (byte) 0);
                        ll20 viewModelStore = componentActivity.getViewModelStore();
                        hw6 hw6VarS = baj.S(componentActivity);
                        viewModelStore.getClass();
                        hw6VarS.getClass();
                        this.d = ((mk) euw.m(new euw(viewModelStore, kkVar, hw6VarS), tos.a.b(mk.class))).c;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.d;
    }
}

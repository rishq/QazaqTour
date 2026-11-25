package defpackage;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bt50 extends ge50 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Activity g;
    public final /* synthetic */ ji h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt50(ji jiVar, Activity activity, byte b) {
        super((je50) jiVar.c, true);
        this.f = b;
        switch (b) {
            case 1:
                this.g = activity;
                this.h = jiVar;
                super((je50) jiVar.c, true);
                break;
            case 2:
                this.g = activity;
                this.h = jiVar;
                super((je50) jiVar.c, true);
                break;
            case 3:
                this.g = activity;
                this.h = jiVar;
                super((je50) jiVar.c, true);
                break;
            case 4:
                this.g = activity;
                this.h = jiVar;
                super((je50) jiVar.c, true);
                break;
            default:
                this.g = activity;
                this.h = jiVar;
                break;
        }
    }

    @Override // defpackage.ge50
    public final void a() {
        switch (this.f) {
            case 0:
                h750 h750Var = ((je50) this.h.c).i;
                cn1.x(h750Var);
                h750Var.onActivityResumed(new ngn(this.g), this.c);
                break;
            case 1:
                h750 h750Var2 = ((je50) this.h.c).i;
                cn1.x(h750Var2);
                h750Var2.onActivityStarted(new ngn(this.g), this.c);
                break;
            case 2:
                h750 h750Var3 = ((je50) this.h.c).i;
                cn1.x(h750Var3);
                h750Var3.onActivityStopped(new ngn(this.g), this.c);
                break;
            case 3:
                h750 h750Var4 = ((je50) this.h.c).i;
                cn1.x(h750Var4);
                h750Var4.onActivityPaused(new ngn(this.g), this.c);
                break;
            default:
                h750 h750Var5 = ((je50) this.h.c).i;
                cn1.x(h750Var5);
                h750Var5.onActivityDestroyed(new ngn(this.g), this.c);
                break;
        }
    }
}

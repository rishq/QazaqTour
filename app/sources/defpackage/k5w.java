package defpackage;

import android.app.Activity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k5w implements ho8 {
    public int b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ m7i d;
    public final /* synthetic */ Activity e;
    public final /* synthetic */ fl1 f;

    public k5w(Function0 function0, m7i m7iVar, Activity activity, fl1 fl1Var) {
        this.c = function0;
        this.d = m7iVar;
        this.e = activity;
        this.f = fl1Var;
    }

    @Override // defpackage.ho8
    public final void onResume(l8i l8iVar) {
        l8iVar.getClass();
        int i = this.b;
        this.b = i + 1;
        if (i > 0) {
            this.c.invoke();
            this.d.c(this);
            try {
                this.e.unregisterReceiver(this.f);
            } catch (IllegalArgumentException unused) {
            }
        }
    }
}

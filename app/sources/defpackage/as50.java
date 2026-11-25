package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class as50 extends ge50 {
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Bundle h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ je50 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as50(je50 je50Var, String str, String str2, Bundle bundle, boolean z) {
        super(je50Var);
        this.f = str;
        this.g = str2;
        this.h = bundle;
        this.i = z;
        this.j = je50Var;
    }

    @Override // defpackage.ge50
    public final void a() {
        long j = this.b;
        h750 h750Var = this.j.i;
        cn1.x(h750Var);
        h750Var.logEvent(this.f, this.g, this.h, this.i, true, j);
    }
}

package defpackage;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a4y implements ho8 {
    public final jpi b;
    public final hm2 c;
    public final LinkedHashMap d;
    public final ia30 e;
    public al5 f;
    public boolean g;
    public final v93 h;
    public boolean i;

    public a4y(jpi jpiVar, hm2 hm2Var) {
        jpiVar.getClass();
        hm2Var.getClass();
        this.b = jpiVar;
        this.c = hm2Var;
        this.d = new LinkedHashMap();
        ia30 ia30Var = new ia30(jpiVar, new qfu((byte) 21), new onk((byte) 1), new qo4(this, (byte) 6), 50);
        this.e = ia30Var;
        this.f = new al5();
        y.e(toString(), "creation - " + ia30Var);
        this.h = v93.r(vc5.a);
    }

    public final void a(h220 h220Var) {
        if (Intrinsics.f(h220Var, h220.e)) {
            return;
        }
        this.d.put(Long.valueOf(h220Var.a.getLocalId()), Long.valueOf(h220Var.a.getRemoteId()));
    }

    public final void b() {
        y.a("SystemListMonitor", "onPause");
        this.f.dispose();
        this.e.a();
        this.g = false;
    }

    public final void c() {
        if (this.g) {
            y.a("SystemListMonitor", "onResume - Already wired");
            return;
        }
        this.g = true;
        y.a("SystemListMonitor", "onResume");
        this.f = new al5();
        this.e.c();
        d();
    }

    public final void d() {
        this.i = true;
        if (this.c.k.t()) {
            this.e.b();
            return;
        }
        y9a y9aVar = y9a.b;
        h220 h220Var = h220.e;
        this.h.g(new uc5(y9aVar, h220Var, h220Var, h220Var));
    }

    @Override // defpackage.ho8
    public final void onPause(l8i l8iVar) {
        b();
    }

    @Override // defpackage.ho8
    public final void onResume(l8i l8iVar) {
        l8iVar.getClass();
        c();
    }
}

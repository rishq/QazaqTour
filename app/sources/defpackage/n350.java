package defpackage;

import android.os.Bundle;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class n350 implements ut60 {
    public final /* synthetic */ je50 a;

    public n350(je50 je50Var) {
        this.a = je50Var;
    }

    @Override // defpackage.ut60
    public final long d() {
        return this.a.b();
    }

    @Override // defpackage.ut60
    public final String e() {
        t750 t750Var = new t750();
        je50 je50Var = this.a;
        je50Var.g(new il50(je50Var, t750Var, (byte) 2));
        return t750Var.d2(500L);
    }

    @Override // defpackage.ut60
    public final String f() {
        t750 t750Var = new t750();
        je50 je50Var = this.a;
        je50Var.g(new il50(je50Var, t750Var, (byte) 0));
        return t750Var.d2(50L);
    }

    @Override // defpackage.ut60
    public final void g(String str, String str2, Bundle bundle) {
        je50 je50Var = this.a;
        je50Var.g(new jg50(je50Var, str, str2, bundle, (byte) 1));
    }

    @Override // defpackage.ut60
    public final String h() {
        t750 t750Var = new t750();
        je50 je50Var = this.a;
        je50Var.g(new il50(je50Var, t750Var, (byte) 4));
        return t750Var.d2(500L);
    }

    @Override // defpackage.ut60
    public final void i(String str, String str2, Bundle bundle) {
        je50 je50Var = this.a;
        je50Var.g(new as50(je50Var, str, str2, bundle, true));
    }

    @Override // defpackage.ut60
    public final String j() {
        t750 t750Var = new t750();
        je50 je50Var = this.a;
        je50Var.g(new il50(je50Var, t750Var, (byte) 1));
        return t750Var.d2(500L);
    }

    @Override // defpackage.ut60
    public final void j0(Bundle bundle) {
        je50 je50Var = this.a;
        je50Var.g(new xe50(je50Var, bundle, (byte) 0));
    }

    @Override // defpackage.ut60
    public final Map k(String str, String str2, boolean z) {
        return this.a.d(str, str2, z);
    }

    @Override // defpackage.ut60
    public final int l(String str) {
        return this.a.a(str);
    }

    @Override // defpackage.ut60
    public final List m(String str, String str2) {
        return this.a.c(str, str2);
    }

    @Override // defpackage.ut60
    public final void t(String str) {
        je50 je50Var = this.a;
        je50Var.g(new sh50(je50Var, str, (byte) 1));
    }

    @Override // defpackage.ut60
    public final void z(String str) {
        je50 je50Var = this.a;
        je50Var.g(new xe50(je50Var, str, (byte) 2));
    }
}

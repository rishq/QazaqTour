package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yym extends r86 {
    public final ConnectivityManager f;
    public final xym g;

    public yym(Context context, i930 i930Var) {
        super(context, i930Var);
        Object systemService = this.b.getSystemService("connectivity");
        systemService.getClass();
        this.f = (ConnectivityManager) systemService;
        this.g = new xym(this, (byte) 0);
    }

    @Override // defpackage.r86
    public final Object a() {
        return zym.a(this.f);
    }

    @Override // defpackage.r86
    public final void c() {
        try {
            tgj.d().a(zym.a, "Registering network callback");
            kwm.a(this.f, this.g);
        } catch (IllegalArgumentException e) {
            tgj.d().c(zym.a, "Received exception while registering network callback", e);
        } catch (SecurityException e2) {
            tgj.d().c(zym.a, "Received exception while registering network callback", e2);
        }
    }

    @Override // defpackage.r86
    public final void d() {
        try {
            tgj.d().a(zym.a, "Unregistering network callback");
            iwm.c(this.f, this.g);
        } catch (IllegalArgumentException e) {
            tgj.d().c(zym.a, "Received exception while unregistering network callback", e);
        } catch (SecurityException e2) {
            tgj.d().c(zym.a, "Received exception while unregistering network callback", e2);
        }
    }
}

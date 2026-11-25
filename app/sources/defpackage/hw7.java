package defpackage;

import android.graphics.drawable.Drawable;
import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class hw7 implements ydy {
    public o6t b;

    public hw7() {
        if (ta20.T(Level.ALL_INT, Level.ALL_INT)) {
            return;
        }
        k530.l("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
        throw null;
    }

    @Override // defpackage.ydy
    public final void g(tfw tfwVar) {
        tfwVar.l(Level.ALL_INT, Level.ALL_INT);
    }

    @Override // defpackage.ydy
    public final o6t getRequest() {
        return this.b;
    }

    @Override // defpackage.ydy
    public final void h(o6t o6tVar) {
        this.b = o6tVar;
    }

    @Override // defpackage.i8i
    public final void onDestroy() {
    }

    @Override // defpackage.i8i
    public final void onStart() {
    }

    @Override // defpackage.i8i
    public final void onStop() {
    }

    @Override // defpackage.ydy
    public final void a(tfw tfwVar) {
    }

    @Override // defpackage.ydy
    public final void c(Drawable drawable) {
    }

    @Override // defpackage.ydy
    public final void i(Drawable drawable) {
    }
}

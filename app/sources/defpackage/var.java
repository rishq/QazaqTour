package defpackage;

import android.os.Handler;
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class var implements l8i {
    public static final var j = new var();
    public int b;
    public int c;
    public Handler f;
    public boolean d = true;
    public boolean e = true;
    public final p8i g = new p8i(this, true);
    public final z1 h = new z1(this, HttpConstants.CR);
    public final c6j i = new c6j((Object) this, (byte) 10);

    public final void a() {
        int i = this.c + 1;
        this.c = i;
        if (i == 1) {
            if (this.d) {
                this.g.f(j7i.ON_RESUME);
                this.d = false;
            } else {
                Handler handler = this.f;
                handler.getClass();
                handler.removeCallbacks(this.h);
            }
        }
    }

    @Override // defpackage.l8i
    public final m7i getLifecycle() {
        return this.g;
    }
}

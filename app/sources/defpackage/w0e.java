package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class w0e implements lsx {
    public final Context b;
    public final String c;
    public final jsx d;
    public final boolean e;
    public final boolean f;
    public final v2y g;
    public boolean h;

    public w0e(Context context, String str, jsx jsxVar, boolean z, boolean z2) {
        context.getClass();
        jsxVar.getClass();
        this.b = context;
        this.c = str;
        this.d = jsxVar;
        this.e = z;
        this.f = z2;
        this.g = myh.b(new de1(this, (byte) 8));
    }

    @Override // defpackage.lsx
    public final q0e L0() {
        return ((v0e) this.g.getValue()).a(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        v2y v2yVar = this.g;
        if (v2yVar.a()) {
            ((v0e) v2yVar.getValue()).close();
        }
    }

    @Override // defpackage.lsx
    public final String getDatabaseName() {
        return this.c;
    }

    @Override // defpackage.lsx
    public final void setWriteAheadLoggingEnabled(boolean z) {
        v2y v2yVar = this.g;
        if (v2yVar.a()) {
            ((v0e) v2yVar.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.h = z;
    }
}

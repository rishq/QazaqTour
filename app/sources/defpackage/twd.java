package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class twd implements ryd {
    public final m7i b;
    public final ryd c;
    public final qwd d;

    public twd(m7i m7iVar, ryd rydVar, qwd qwdVar) {
        this.b = m7iVar;
        this.c = rydVar;
        this.d = qwdVar;
    }

    public final void a() {
        this.b.c(this.d);
    }

    @Override // defpackage.ryd
    public final void d(Bundle bundle, String str) {
        this.c.d(bundle, str);
    }
}

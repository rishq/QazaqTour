package defpackage;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b74 extends a3j {
    public final Typeface b;
    public final a74 c;
    public boolean d;

    public b74(a74 a74Var, Typeface typeface) {
        this.b = typeface;
        this.c = a74Var;
    }

    @Override // defpackage.a3j
    public final void D(int i) {
        if (this.d) {
            return;
        }
        this.c.g(this.b);
    }

    @Override // defpackage.a3j
    public final void E(Typeface typeface, boolean z) {
        if (this.d) {
            return;
        }
        this.c.g(typeface);
    }
}

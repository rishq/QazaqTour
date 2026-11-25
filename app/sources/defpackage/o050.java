package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o050 implements sl60 {
    public final /* synthetic */ byte a;
    public final m050 b;

    public /* synthetic */ o050(m050 m050Var, byte b) {
        this.a = b;
        this.b = m050Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        m050 m050Var = this.b;
        switch (b) {
            case 0:
                return (Bundle) m050Var.c;
            case 1:
                return Integer.valueOf(m050Var.g);
            case 2:
                return (aq50) m050Var.d;
            default:
                return m050Var.n();
        }
    }
}

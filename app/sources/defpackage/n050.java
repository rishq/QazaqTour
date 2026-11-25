package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class n050 implements sl60 {
    public final /* synthetic */ byte a;
    public final m050 b;
    public final wl60 c;

    public /* synthetic */ n050(m050 m050Var, wl60 wl60Var, byte b) {
        this.a = b;
        this.b = m050Var;
        this.c = wl60Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        m050 m050Var = this.b;
        wl60 wl60Var = this.c;
        switch (b) {
            case 0:
                String str = (String) wl60Var.g();
                rg50 rg50Var = (rg50) m050Var.f;
                return rg50Var != null ? rg50Var : new rg50(str);
            default:
                ((iu40) wl60Var).a();
                Context context = (Context) m050Var.a;
                av50.b(context);
                return context;
        }
    }
}

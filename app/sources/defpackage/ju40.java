package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ju40 implements sl60 {
    public final /* synthetic */ byte a;
    public final gu40 b;

    public /* synthetic */ ju40(gu40 gu40Var, byte b) {
        this.a = b;
        this.b = gu40Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        gu40 gu40Var = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = gu40Var.d;
                av50.b(weakReference);
                return weakReference;
            case 1:
                return new rp1(gu40Var.b);
            case 2:
                return new es60(gu40Var.b, gu40Var.a);
            case 3:
                String strX = g470.A.c.x(gu40Var.b, gu40Var.a.b);
                av50.b(strX);
                return strX;
            default:
                return Long.valueOf(gu40Var.c);
        }
    }
}

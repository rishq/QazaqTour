package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vg50 implements sl60 {
    public final /* synthetic */ byte a;
    public final rl60 b;
    public final wl60 c;
    public final wl60 d;
    public final wl60 e;
    public final tl60 f;
    public final rl60 g;
    public final wl60 h;
    public final wl60 i;
    public final wl60 j;

    public vg50(tl60 tl60Var, rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3, q050 q050Var, su40 su40Var, rl60 rl60Var4, rl60 rl60Var5, rl60 rl60Var6) {
        this.a = (byte) 0;
        this.f = tl60Var;
        this.b = rl60Var;
        this.c = rl60Var2;
        this.g = rl60Var3;
        this.d = q050Var;
        this.e = su40Var;
        this.h = rl60Var4;
        this.i = rl60Var5;
        this.j = rl60Var6;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        wl60 wl60Var = this.j;
        wl60 wl60Var2 = this.i;
        wl60 wl60Var3 = this.h;
        rl60 rl60Var = this.g;
        tl60 tl60Var = this.f;
        wl60 wl60Var4 = this.e;
        wl60 wl60Var5 = this.d;
        wl60 wl60Var6 = this.c;
        rl60 rl60Var2 = this.b;
        switch (b) {
            case 0:
                return new ug50((dv40) tl60Var.a, (Context) rl60Var2.g(), (Executor) wl60Var6.g(), (i950) rl60Var.g(), ((q050) wl60Var5).a(), ((su40) wl60Var4).a(), new lf40(), (cg50) wl60Var3.g(), (ia50) wl60Var2.g(), (pa50) wl60Var.g());
            case 1:
                return new lh50((Context) rl60Var2.g(), ((su40) wl60Var6).a(), ((q050) wl60Var5).a(), (Executor) wl60Var4.g(), (iv40) tl60Var.a, (i950) rl60Var.g(), new lf40(), (cg50) wl60Var3.g(), (ia50) wl60Var2.g(), (pa50) wl60Var.g());
            default:
                return new lh50((Context) rl60Var2.g(), ((su40) wl60Var6).a(), ((q050) wl60Var5).a(), (Executor) wl60Var4.g(), (mv40) tl60Var.a, (i950) rl60Var.g(), new lf40(), (cg50) wl60Var3.g(), (ia50) wl60Var2.g(), (pa50) wl60Var.g());
        }
    }

    public /* synthetic */ vg50(rl60 rl60Var, su40 su40Var, q050 q050Var, rl60 rl60Var2, tl60 tl60Var, rl60 rl60Var3, rl60 rl60Var4, rl60 rl60Var5, rl60 rl60Var6, byte b) {
        this.a = b;
        this.b = rl60Var;
        this.c = su40Var;
        this.d = q050Var;
        this.e = rl60Var2;
        this.f = tl60Var;
        this.g = rl60Var3;
        this.h = rl60Var4;
        this.i = rl60Var5;
        this.j = rl60Var6;
    }
}

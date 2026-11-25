package defpackage;

import android.content.Context;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bx40 implements sl60 {
    public final /* synthetic */ byte a;
    public final wl60 b;
    public final lz40 c;

    public /* synthetic */ bx40(lz40 lz40Var, wl60 wl60Var, byte b) {
        this.a = b;
        this.c = lz40Var;
        this.b = wl60Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        lz40 lz40Var = this.c;
        wl60 wl60Var = this.b;
        switch (b) {
            case 0:
                return new ax40(lz40Var.a(), ((tu40) wl60Var).g());
            case 1:
                return new j050(lz40Var.a());
            case 2:
                return new q450(lz40Var.a(), (it50) wl60Var.g());
            default:
                return new j450((Context) wl60Var.g(), new HashSet(), lz40Var.a());
        }
    }

    public /* synthetic */ bx40(rl60 rl60Var, lz40 lz40Var, byte b) {
        this.a = b;
        this.b = rl60Var;
        this.c = lz40Var;
    }
}

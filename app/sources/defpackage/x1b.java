package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x1b {
    public static final int n;
    public static final boolean o;
    public final Context a;
    public final yc2 b;
    public zrx c;
    public final yc2 d;
    public zrx e;
    public final yc2 f;
    public final Looper g;
    public final wav h;
    public final r0v i;
    public final oo8 j;
    public final int k;
    public final int l;
    public boolean m;

    static {
        String str = va20.a;
        String strG = yqk.G(Build.DEVICE);
        n = (strG.contains("emulator") || strG.contains("emu64a") || strG.contains("emu64x") || strG.contains("generic") || strG.contains("vsoc")) ? 30000 : 10000;
        o = true;
    }

    public x1b(Context context) {
        yc2 yc2Var = new yc2(context, (byte) 1);
        yc2 yc2Var2 = new yc2(context, (byte) 2);
        yc2 yc2Var3 = new yc2(context, (byte) 3);
        he2 he2Var = new he2((byte) 2);
        yc2 yc2Var4 = new yc2(context, (byte) 4);
        context.getClass();
        this.a = context;
        this.b = yc2Var;
        this.c = yc2Var2;
        this.d = yc2Var3;
        this.e = he2Var;
        this.f = yc2Var4;
        this.g = va20.x();
        pc2 pc2Var = pc2.c;
        this.h = wav.d;
        this.i = r0v.b;
        this.j = new oo8(va20.Q(20L), va20.Q(500L));
        boolean z = o;
        this.k = z ? n : Integer.MAX_VALUE;
        this.l = z ? 60000 : Integer.MAX_VALUE;
        new us5((byte) 6);
    }

    public final m2b a() {
        ln1.F(!this.m);
        this.m = true;
        return new m2b(this);
    }
}

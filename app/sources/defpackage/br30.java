package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class br30 {
    public final x670 a;
    public final er30 b;
    public boolean c;
    public long f;
    public int d = 0;
    public long e = -9223372036854775807L;
    public long g = -9223372036854775807L;
    public float h = 1.0f;
    public we50 i = we50.a;

    public br30(Context context, x670 x670Var) {
        this.a = x670Var;
        this.b = new er30(context);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x020f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0221  */
    /* JADX WARN: Code duplicated, block: B:111:0x0228  */
    /* JADX WARN: Code duplicated, block: B:121:0x023e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:94:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e9  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011d, code lost:
    
        if (r11 > 100000) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0126, code lost:
    
        if (r29 >= r33) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x012b, code lost:
    
        if (r26.c != false) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(long r27, long r29, long r31, long r33, boolean r35, defpackage.vj3 r36) {
        /*
            Method dump skipped, instruction units count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.br30.a(long, long, long, long, boolean, vj3):int");
    }

    public final void b() {
        this.c = true;
        this.i.getClass();
        this.f = vi50.t(SystemClock.elapsedRealtime());
        er30 er30Var = this.b;
        er30Var.d = true;
        er30Var.m = 0L;
        er30Var.p = -1L;
        er30Var.n = -1L;
        cr30 cr30Var = er30Var.b;
        if (cr30Var != null) {
            DisplayManager displayManager = cr30Var.b;
            dr30 dr30Var = er30Var.c;
            dr30Var.getClass();
            dr30Var.c.sendEmptyMessage(2);
            Looper looperMyLooper = Looper.myLooper();
            i150.c(looperMyLooper);
            displayManager.registerDisplayListener(cr30Var, new Handler(looperMyLooper, null));
            er30.a(cr30Var.c, displayManager.getDisplay(0));
        }
        er30Var.d(false);
    }

    public final void c() {
        this.c = false;
        er30 er30Var = this.b;
        er30Var.d = false;
        cr30 cr30Var = er30Var.b;
        if (cr30Var != null) {
            cr30Var.b.unregisterDisplayListener(cr30Var);
            dr30 dr30Var = er30Var.c;
            dr30Var.getClass();
            dr30Var.c.sendEmptyMessage(3);
        }
        er30Var.b();
    }

    public final void d(float f) {
        i150.d(f > 0.0f);
        if (f == this.h) {
            return;
        }
        this.h = f;
        er30 er30Var = this.b;
        er30Var.i = f;
        er30Var.m = 0L;
        er30Var.p = -1L;
        er30Var.n = -1L;
        er30Var.d(false);
    }

    public final void e(int i) {
        this.d = Math.min(this.d, i);
    }
}

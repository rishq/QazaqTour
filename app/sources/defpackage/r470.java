package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r470 extends ci40 {
    public static final Object g = new Object();
    public final long b;
    public final long c;
    public final boolean d;
    public final o040 e;
    public final ex30 f;

    static {
        m160 m160Var = o160.c;
        g260 g260Var = g260.f;
        List list = Collections.EMPTY_LIST;
        g260 g260Var2 = g260.f;
        ez30 ez30Var = ez30.a;
        Uri uri = Uri.EMPTY;
        if (uri != null) {
            new vx30(uri, g260Var2);
        }
        new av30();
        b340 b340Var = b340.B;
    }

    public r470(long j, long j2, boolean z, o040 o040Var, ex30 ex30Var) {
        this.b = j;
        this.c = j2;
        this.d = z;
        o040Var.getClass();
        this.e = o040Var;
        this.f = ex30Var;
    }

    @Override // defpackage.ci40
    public final int a(Object obj) {
        return g != obj ? -1 : 0;
    }

    @Override // defpackage.ci40
    public final int b() {
        return 1;
    }

    @Override // defpackage.ci40
    public final int c() {
        return 1;
    }

    @Override // defpackage.ci40
    public final tg40 d(int i, tg40 tg40Var, boolean z) {
        i150.a(i, 1);
        Object obj = z ? g : null;
        k740 k740Var = k740.b;
        tg40Var.b(null, obj, 0, this.b, false);
        return tg40Var;
    }

    @Override // defpackage.ci40
    public final nh40 e(int i, nh40 nh40Var, long j) {
        i150.a(i, 1);
        Object obj = nh40.m;
        nh40Var.a(this.e, this.d, false, this.f, this.c);
        return nh40Var;
    }

    @Override // defpackage.ci40
    public final Object f(int i) {
        i150.a(i, 1);
        return g;
    }
}

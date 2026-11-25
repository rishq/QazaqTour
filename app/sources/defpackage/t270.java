package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t270 extends p270 {
    public static final Object e = new Object();
    public final Object c;
    public final Object d;

    public t270(ci40 ci40Var, Object obj, Object obj2) {
        super(ci40Var);
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.p270, defpackage.ci40
    public final int a(Object obj) {
        Object obj2;
        if (e == obj && (obj2 = this.d) != null) {
            obj = obj2;
        }
        return this.b.a(obj);
    }

    @Override // defpackage.p270, defpackage.ci40
    public final tg40 d(int i, tg40 tg40Var, boolean z) {
        this.b.d(i, tg40Var, z);
        Object obj = tg40Var.b;
        int i2 = vi50.a;
        if (Objects.equals(obj, this.d) && z) {
            tg40Var.b = e;
        }
        return tg40Var;
    }

    @Override // defpackage.p270, defpackage.ci40
    public final nh40 e(int i, nh40 nh40Var, long j) {
        this.b.e(i, nh40Var, j);
        Object obj = nh40Var.a;
        int i2 = vi50.a;
        if (Objects.equals(obj, this.c)) {
            nh40Var.a = nh40.m;
        }
        return nh40Var;
    }

    @Override // defpackage.p270, defpackage.ci40
    public final Object f(int i) {
        Object objF = this.b.f(i);
        int i2 = vi50.a;
        return Objects.equals(objF, this.d) ? e : objF;
    }
}

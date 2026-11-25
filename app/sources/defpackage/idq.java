package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class idq implements j39 {
    public boolean b;

    public static void A(idq idqVar, jdq jdqVar, long j) {
        int i = kdq.b;
        bro broVar = bro.j;
        idqVar.g(jdqVar);
        jdqVar.i0(mug.d(j, jdqVar.f), 0.0f, broVar);
    }

    public static void n(idq idqVar, jdq jdqVar, long j) {
        idqVar.g(jdqVar);
        jdqVar.i0(mug.d(j, jdqVar.f), 0.0f, null);
    }

    public static void v(idq idqVar, jdq jdqVar, int i, int i2) {
        int i3 = kdq.b;
        bro broVar = bro.j;
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (idqVar.d() == huh.Ltr || idqVar.f() == 0) {
            idqVar.g(jdqVar);
            jdqVar.i0(mug.d(j, jdqVar.f), 0.0f, broVar);
        } else {
            int iF = (idqVar.f() - jdqVar.b) - ((int) (j >> 32));
            idqVar.g(jdqVar);
            jdqVar.i0(mug.d((((long) iF) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), jdqVar.f), 0.0f, broVar);
        }
    }

    public static void w(idq idqVar, jdq jdqVar, long j) {
        int i = kdq.b;
        bro broVar = bro.j;
        if (idqVar.d() == huh.Ltr || idqVar.f() == 0) {
            idqVar.g(jdqVar);
            jdqVar.i0(mug.d(j, jdqVar.f), 0.0f, broVar);
        } else {
            int iF = (idqVar.f() - jdqVar.b) - ((int) (j >> 32));
            idqVar.g(jdqVar);
            jdqVar.i0(mug.d((((long) ((int) (j & 4294967295L))) & 4294967295L) | (((long) iF) << 32), jdqVar.f), 0.0f, broVar);
        }
    }

    public static /* synthetic */ void y(idq idqVar, jdq jdqVar, int i, int i2, Function1 function1, int i3) {
        if ((i3 & 8) != 0) {
            int i4 = kdq.b;
            function1 = bro.j;
        }
        idqVar.x(jdqVar, i, i2, 0.0f, function1);
    }

    public float a(s0g s0gVar) {
        return Float.NaN;
    }

    public abstract guh c();

    public abstract huh d();

    public abstract int f();

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(jdq jdqVar) {
        if (jdqVar instanceof obl) {
            ((obl) jdqVar).s(this.b);
        }
    }

    public final void h(jdq jdqVar, int i, int i2, float f) {
        g(jdqVar);
        jdqVar.i0(mug.d((((long) i2) & 4294967295L) | (((long) i) << 32), jdqVar.f), f, null);
    }

    public final void r(jdq jdqVar, int i, int i2, float f) {
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (d() == huh.Ltr || f() == 0) {
            g(jdqVar);
            jdqVar.i0(mug.d(j, jdqVar.f), f, null);
        } else {
            int iF = (f() - jdqVar.b) - ((int) (j >> 32));
            g(jdqVar);
            jdqVar.i0(mug.d((((long) iF) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), jdqVar.f), f, null);
        }
    }

    public final void x(jdq jdqVar, int i, int i2, float f, Function1 function1) {
        g(jdqVar);
        jdqVar.i0(mug.d((((long) i2) & 4294967295L) | (((long) i) << 32), jdqVar.f), f, function1);
    }
}

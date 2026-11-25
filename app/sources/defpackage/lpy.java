package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class lpy {
    public static String[] b;

    public static final void a(x7f x7fVar, pd20 pd20Var) {
        ArrayList arrayList = pd20Var.k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            rd20 rd20Var = (rd20) arrayList.get(i);
            if (rd20Var instanceof td20) {
                sqp sqpVar = new sqp();
                td20 td20Var = (td20) rd20Var;
                sqpVar.d = td20Var.c;
                sqpVar.n = true;
                sqpVar.c();
                sqpVar.s.k(td20Var.d);
                sqpVar.c();
                sqpVar.c();
                sqpVar.b = td20Var.e;
                sqpVar.c();
                sqpVar.c = td20Var.f;
                sqpVar.c();
                sqpVar.g = td20Var.g;
                sqpVar.c();
                sqpVar.e = td20Var.h;
                sqpVar.c();
                sqpVar.f = td20Var.i;
                sqpVar.o = true;
                sqpVar.c();
                sqpVar.h = td20Var.j;
                sqpVar.o = true;
                sqpVar.c();
                sqpVar.i = td20Var.k;
                sqpVar.o = true;
                sqpVar.c();
                sqpVar.j = td20Var.l;
                sqpVar.o = true;
                sqpVar.c();
                sqpVar.k = td20Var.m;
                sqpVar.p = true;
                sqpVar.c();
                sqpVar.l = td20Var.n;
                sqpVar.p = true;
                sqpVar.c();
                sqpVar.m = td20Var.o;
                sqpVar.p = true;
                sqpVar.c();
                x7fVar.e(i, sqpVar);
            } else if (rd20Var instanceof pd20) {
                x7f x7fVar2 = new x7f();
                pd20 pd20Var2 = (pd20) rd20Var;
                x7fVar2.k = pd20Var2.b;
                x7fVar2.c();
                x7fVar2.l = pd20Var2.c;
                x7fVar2.s = true;
                x7fVar2.c();
                x7fVar2.o = pd20Var2.f;
                x7fVar2.s = true;
                x7fVar2.c();
                x7fVar2.p = pd20Var2.g;
                x7fVar2.s = true;
                x7fVar2.c();
                x7fVar2.q = pd20Var2.h;
                x7fVar2.s = true;
                x7fVar2.c();
                x7fVar2.r = pd20Var2.i;
                x7fVar2.s = true;
                x7fVar2.c();
                x7fVar2.m = pd20Var2.d;
                x7fVar2.s = true;
                x7fVar2.c();
                x7fVar2.n = pd20Var2.e;
                x7fVar2.s = true;
                x7fVar2.c();
                x7fVar2.f = pd20Var2.j;
                x7fVar2.g = true;
                x7fVar2.c();
                a(x7fVar2, pd20Var2);
                x7fVar.e(i, x7fVar2);
            }
        }
    }

    public static int b(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 32) {
            return 5;
        }
        if (i == 64) {
            return 6;
        }
        if (i == 128) {
            return 7;
        }
        if (i == 256) {
            return 8;
        }
        if (i == 512) {
            return 9;
        }
        k530.l(fbu.f(i, "type needs to be >= FIRST and <= LAST, type="));
        return 0;
    }

    public static final sd20 c(reg regVar, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        j39 j39Var = (j39) wceVar.n(lm5.h);
        boolean zG = wceVar.g((((long) Float.floatToRawIntBits(j39Var.b())) & 4294967295L) | (((long) Float.floatToRawIntBits(regVar.i)) << 32));
        Object objO0 = wceVar.o0();
        if (zG || objO0 == qk5.a) {
            x7f x7fVar = new x7f();
            a(x7fVar, regVar.e);
            Unit unit = Unit.a;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(j39Var.x0(regVar.a))) << 32) | (((long) Float.floatToRawIntBits(j39Var.x0(regVar.b))) & 4294967295L);
            float fIntBitsToFloat = regVar.c;
            float fIntBitsToFloat2 = regVar.d;
            if (Float.isNaN(fIntBitsToFloat)) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
            }
            if (Float.isNaN(fIntBitsToFloat2)) {
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
            }
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2)));
            sd20 sd20Var = new sd20(x7fVar);
            long j = regVar.f;
            ee3 ee3Var = j != 16 ? new ee3(j, regVar.g) : null;
            boolean z = regVar.h;
            ((nqw) sd20Var.f).setValue(new bhw(jFloatToRawIntBits));
            ((nqw) sd20Var.g).setValue(Boolean.valueOf(z));
            nd20 nd20Var = sd20Var.h;
            ((nqw) nd20Var.f).setValue(ee3Var);
            ((nqw) nd20Var.h).setValue(new bhw(jFloatToRawIntBits2));
            wceVar.R0(sd20Var);
            objO0 = sd20Var;
        }
        return (sd20) objO0;
    }

    public static void d(TextView textView, int i) {
        oo3.A(i);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i != fontMetricsInt) {
            textView.setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }
}

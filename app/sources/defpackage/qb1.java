package defpackage;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class qb1 {
    public static final fzq a = fzq.O("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa", "rx", "ry");
    public static final fzq b = fzq.O("k");

    public static void a(jb1 jb1Var, elj eljVar) {
        Float fValueOf = Float.valueOf(0.0f);
        List list = (List) jb1Var.c;
        if (list.isEmpty()) {
            list.add(new iih(eljVar, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(eljVar.m)));
        } else if (((iih) list.get(0)).b == null) {
            list.set(0, new iih(eljVar, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(eljVar.m)));
        }
    }

    public static boolean b(jb1 jb1Var) {
        if (jb1Var != null) {
            return jb1Var.f0() && ((Float) ((iih) ((List) jb1Var.c).get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0122  */
    public static pb1 c(vah vahVar, elj eljVar) {
        ib1 ib1Var;
        boolean z = vahVar.o() == lah.BEGIN_OBJECT;
        if (z) {
            vahVar.b();
        }
        lb1 lb1VarA = null;
        rb1 rb1VarB = null;
        jb1 jb1VarO0 = null;
        ib1 ib1Var2 = null;
        jb1 jb1VarO1 = null;
        jb1 jb1VarO2 = null;
        jb1 jb1VarO3 = null;
        jb1 jb1VarO4 = null;
        jb1 jb1VarO5 = null;
        ib1 ib1VarP0 = null;
        jb1 jb1VarO6 = null;
        jb1 jb1VarO7 = null;
        while (vahVar.g()) {
            switch (vahVar.r(a)) {
                case 0:
                    vahVar.b();
                    while (vahVar.g()) {
                        if (vahVar.r(b) != 0) {
                            vahVar.w();
                            vahVar.y();
                        } else {
                            lb1VarA = mb1.a(vahVar, eljVar);
                        }
                    }
                    vahVar.e();
                    break;
                case 1:
                    rb1VarB = mb1.b(vahVar, eljVar);
                    break;
                case 2:
                    ib1Var2 = new ib1(lih.a(vahVar, eljVar, 1.0f, ofj.x, false), (byte) 3);
                    break;
                case 3:
                    jb1VarO5 = bb20.o0(vahVar, eljVar, false);
                    a(jb1VarO5, eljVar);
                    break;
                case 4:
                    jb1VarO0 = bb20.o0(vahVar, eljVar, false);
                    a(jb1VarO0, eljVar);
                    break;
                case 5:
                    ib1VarP0 = bb20.p0(vahVar, eljVar);
                    break;
                case 6:
                    jb1VarO6 = bb20.o0(vahVar, eljVar, false);
                    break;
                case 7:
                    jb1VarO7 = bb20.o0(vahVar, eljVar, false);
                    break;
                case 8:
                    jb1VarO1 = bb20.o0(vahVar, eljVar, false);
                    break;
                case 9:
                    jb1VarO2 = bb20.o0(vahVar, eljVar, false);
                    break;
                case 10:
                    jb1VarO3 = bb20.o0(vahVar, eljVar, false);
                    a(jb1VarO3, eljVar);
                    break;
                case 11:
                    jb1VarO4 = bb20.o0(vahVar, eljVar, false);
                    a(jb1VarO4, eljVar);
                    break;
                default:
                    vahVar.w();
                    vahVar.y();
                    break;
            }
        }
        if (z) {
            vahVar.e();
        }
        if (lb1VarA == null || (lb1VarA.f0() && ((PointF) ((iih) lb1VarA.b.get(0)).b).equals(0.0f, 0.0f))) {
            lb1VarA = null;
        }
        rb1 rb1Var = (rb1VarB == null || (!(rb1VarB instanceof nb1) && rb1VarB.f0() && ((PointF) ((iih) rb1VarB.d0().get(0)).b).equals(0.0f, 0.0f))) ? null : rb1VarB;
        jb1 jb1Var = b(jb1VarO0) ? null : jb1VarO0;
        if (ib1Var2 == null) {
            ib1Var = null;
        } else {
            if (ib1Var2.f0()) {
                huu huuVar = (huu) ((iih) ((List) ib1Var2.c).get(0)).b;
                if (huuVar.a == 1.0f && huuVar.b == 1.0f) {
                    ib1Var = null;
                }
            }
            ib1Var = ib1Var2;
        }
        return new pb1(lb1VarA, rb1Var, ib1Var, jb1Var, ib1VarP0, jb1VarO6, jb1VarO7, (jb1VarO1 == null || (jb1VarO1.f0() && ((Float) ((iih) ((List) jb1VarO1.c).get(0)).b).floatValue() == 0.0f)) ? null : jb1VarO1, (jb1VarO2 == null || (jb1VarO2.f0() && ((Float) ((iih) ((List) jb1VarO2.c).get(0)).b).floatValue() == 0.0f)) ? null : jb1VarO2, b(jb1VarO3) ? null : jb1VarO3, b(jb1VarO4) ? null : jb1VarO4, b(jb1VarO5) ? null : jb1VarO5);
    }
}

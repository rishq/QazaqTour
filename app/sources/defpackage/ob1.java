package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ob1 {
    public static final fzq a = fzq.O("s", "a");
    public static final fzq b = fzq.O("s", "e", "o", "r");
    public static final fzq c = fzq.O("fc", "sc", "sw", "t", "o");

    public static zk60 a(vah vahVar, elj eljVar) {
        vahVar.b();
        xs4 xs4Var = null;
        n640 n640Var = null;
        while (vahVar.g()) {
            int iR = vahVar.r(a);
            if (iR == 0) {
                vahVar.b();
                ib1 ib1Var = null;
                ib1 ib1VarP0 = null;
                ib1 ib1VarP1 = null;
                wny wnyVar = null;
                while (vahVar.g()) {
                    int iR2 = vahVar.r(b);
                    if (iR2 == 0) {
                        ib1Var = bb20.p0(vahVar, eljVar);
                    } else if (iR2 == 1) {
                        ib1VarP0 = bb20.p0(vahVar, eljVar);
                    } else if (iR2 == 2) {
                        ib1VarP1 = bb20.p0(vahVar, eljVar);
                    } else if (iR2 != 3) {
                        vahVar.w();
                        vahVar.y();
                    } else {
                        int iJ = vahVar.j();
                        if (iJ == 1 || iJ == 2) {
                            wnyVar = iJ == 1 ? wny.PERCENT : wny.INDEX;
                        } else {
                            eljVar.a("Unsupported text range units: " + iJ);
                            wnyVar = wny.INDEX;
                        }
                    }
                }
                vahVar.e();
                if (ib1Var == null && ib1VarP0 != null) {
                    ib1Var = new ib1(Collections.singletonList(new iih(0)), (byte) 1);
                }
                n640Var = new n640(ib1Var, ib1VarP0, ib1VarP1, wnyVar, (byte) 7);
            } else if (iR != 1) {
                vahVar.w();
                vahVar.y();
            } else {
                vahVar.b();
                ib1 ib1VarM0 = null;
                ib1 ib1VarM1 = null;
                jb1 jb1VarO0 = null;
                jb1 jb1VarO1 = null;
                ib1 ib1VarP2 = null;
                while (vahVar.g()) {
                    int iR3 = vahVar.r(c);
                    if (iR3 == 0) {
                        ib1VarM0 = bb20.m0(vahVar, eljVar);
                    } else if (iR3 == 1) {
                        ib1VarM1 = bb20.m0(vahVar, eljVar);
                    } else if (iR3 == 2) {
                        jb1VarO0 = bb20.o0(vahVar, eljVar, true);
                    } else if (iR3 == 3) {
                        jb1VarO1 = bb20.o0(vahVar, eljVar, true);
                    } else if (iR3 != 4) {
                        vahVar.w();
                        vahVar.y();
                    } else {
                        ib1VarP2 = bb20.p0(vahVar, eljVar);
                    }
                }
                vahVar.e();
                xs4Var = new xs4(ib1VarM0, ib1VarM1, jb1VarO0, jb1VarO1, ib1VarP2);
            }
        }
        vahVar.e();
        return new zk60(xs4Var, n640Var, (byte) 3);
    }
}

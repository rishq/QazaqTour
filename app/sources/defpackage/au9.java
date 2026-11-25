package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class au9 {
    public static final fzq f = fzq.O("ef");
    public static final fzq g = fzq.O("nm", "v");
    public ib1 a;
    public jb1 b;
    public jb1 c;
    public jb1 d;
    public jb1 e;

    public final zt9 a(vah vahVar, elj eljVar) {
        jb1 jb1Var;
        jb1 jb1Var2;
        jb1 jb1Var3;
        jb1 jb1Var4;
        while (vahVar.g()) {
            if (vahVar.r(f) != 0) {
                vahVar.w();
                vahVar.y();
            } else {
                vahVar.a();
                while (vahVar.g()) {
                    vahVar.b();
                    String strM = "";
                    while (vahVar.g()) {
                        int iR = vahVar.r(g);
                        if (iR == 0) {
                            strM = vahVar.m();
                        } else if (iR == 1) {
                            strM.getClass();
                            switch (strM) {
                                case "Distance":
                                    this.d = bb20.o0(vahVar, eljVar, true);
                                    break;
                                case "Opacity":
                                    this.b = bb20.o0(vahVar, eljVar, false);
                                    break;
                                case "Direction":
                                    this.c = bb20.o0(vahVar, eljVar, false);
                                    break;
                                case "Shadow Color":
                                    this.a = bb20.m0(vahVar, eljVar);
                                    break;
                                case "Softness":
                                    this.e = bb20.o0(vahVar, eljVar, true);
                                    break;
                                default:
                                    vahVar.y();
                                    break;
                            }
                        } else {
                            vahVar.w();
                            vahVar.y();
                        }
                    }
                    vahVar.e();
                }
                vahVar.c();
            }
        }
        ib1 ib1Var = this.a;
        if (ib1Var == null || (jb1Var = this.b) == null || (jb1Var2 = this.c) == null || (jb1Var3 = this.d) == null || (jb1Var4 = this.e) == null) {
            return null;
        }
        return new zt9(ib1Var, jb1Var, jb1Var2, jb1Var3, jb1Var4, (byte) 0);
    }
}

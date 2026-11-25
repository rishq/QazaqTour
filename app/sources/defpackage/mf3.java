package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mf3 {
    public static final fzq a = fzq.O("ef");
    public static final fzq b = fzq.O("ty", "v");

    public static xp30 a(vah vahVar, elj eljVar) {
        xp30 xp30Var = null;
        while (vahVar.g()) {
            if (vahVar.r(a) != 0) {
                vahVar.w();
                vahVar.y();
            } else {
                vahVar.a();
                while (vahVar.g()) {
                    vahVar.b();
                    xp30 xp30Var2 = null;
                    while (true) {
                        boolean z = false;
                        while (true) {
                            if (!vahVar.g()) {
                                break;
                            }
                            int iR = vahVar.r(b);
                            if (iR != 0) {
                                if (iR != 1) {
                                    vahVar.w();
                                    vahVar.y();
                                } else if (z) {
                                    xp30Var2 = new xp30(bb20.o0(vahVar, eljVar, true));
                                } else {
                                    vahVar.y();
                                }
                            } else if (vahVar.j() == 0) {
                                z = true;
                            }
                        }
                    }
                    vahVar.e();
                    if (xp30Var2 != null) {
                        xp30Var = xp30Var2;
                    }
                }
                vahVar.c();
            }
        }
        return xp30Var;
    }
}

package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s9o extends oao {
    public static final s9o e;
    public static final s9o f;
    public static final s9o g;
    public static final s9o h;
    public final /* synthetic */ byte d;

    static {
        int i = 1;
        e = new s9o(i, 2, (byte) 0);
        int i2 = 1;
        f = new s9o(i2, i2, (byte) 1);
        g = new s9o(i, 2, (byte) 2);
        int i3 = 1;
        h = new s9o(i3, i3, (byte) 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s9o(int i, int i2, byte b) {
        super(i, i2, (byte) 0);
        this.d = b;
    }

    @Override // defpackage.oao
    public final void a(m13 m13Var, dr1 dr1Var, ekw ekwVar, i60 i60Var, pao paoVar) {
        switch (this.d) {
            case 0:
                Object objInvoke = ((Function0) m13Var.d(0)).invoke();
                rce rceVar = (rce) m13Var.d(1);
                int iC = m13Var.c(0);
                rceVar.getClass();
                ekwVar.e0(ekwVar.c(rceVar), objInvoke);
                dr1Var.f(iC, objInvoke);
                dr1Var.l(objInvoke);
                break;
            case 1:
                rce rceVar2 = (rce) m13Var.d(0);
                int iC2 = m13Var.c(0);
                dr1Var.q();
                rceVar2.getClass();
                dr1Var.k(iC2, ekwVar.I(ekwVar.c(rceVar2)));
                break;
            case 2:
                Object objD = m13Var.d(0);
                rce rceVar3 = (rce) m13Var.d(1);
                int iC3 = m13Var.c(0);
                if (objD instanceof uxs) {
                    uxs uxsVar = (uxs) objD;
                    ((cil) i60Var.g).c(uxsVar);
                    ((ohl) i60Var.f).a(uxsVar);
                }
                Object objR = ekwVar.R(ekwVar.c(rceVar3), iC3, objD);
                if (objR instanceof uxs) {
                    i60Var.g((uxs) objR);
                } else if (objR instanceof f6s) {
                    ((f6s) objR).c();
                }
                break;
            default:
                Object objD2 = m13Var.d(0);
                int iC4 = m13Var.c(0);
                if (objD2 instanceof uxs) {
                    uxs uxsVar2 = (uxs) objD2;
                    ((cil) i60Var.g).c(uxsVar2);
                    ((ohl) i60Var.f).a(uxsVar2);
                }
                Object objR2 = ekwVar.R(ekwVar.t, iC4, objD2);
                if (objR2 instanceof uxs) {
                    i60Var.g((uxs) objR2);
                } else if (objR2 instanceof f6s) {
                    ((f6s) objR2).c();
                }
                break;
        }
    }

    @Override // defpackage.oao
    public rce b(m13 m13Var) {
        switch (this.d) {
            case 0:
                return (rce) m13Var.d(1);
            case 1:
                return (rce) m13Var.d(0);
            default:
                return super.b(m13Var);
        }
    }
}

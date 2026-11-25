package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class yyc implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cpy c;

    public /* synthetic */ yyc(cpy cpyVar) {
        this.b = (byte) 4;
        this.c = cpyVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        cpy cpyVar = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                khg.c(cpyVar, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                oie.n(cpyVar, (rk5) obj, p45.i0(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                al6.R(cpyVar, (rk5) obj, p45.i0(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                l3j.c(cpyVar, (rk5) obj, p45.i0(1));
                break;
            case 4:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    vlf vlfVar = vlf.u;
                    uiy uiyVar = uiy.Size200;
                    mx8 mx8Var = zfx.a;
                    vlfVar.I(this.c, null, null, j29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                } else {
                    wceVar.w0();
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                mbj.I(cpyVar, (rk5) obj, p45.i0(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                mbj.N(cpyVar, (rk5) obj, p45.i0(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                r9j.a(cpyVar, (rk5) obj, p45.i0(1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                waj.G(cpyVar, (rk5) obj, p45.i0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                qej.v(cpyVar, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ yyc(cpy cpyVar, int i, byte b) {
        this.b = b;
        this.c = cpyVar;
    }
}

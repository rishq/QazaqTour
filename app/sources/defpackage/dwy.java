package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class dwy implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cpy c;
    public final /* synthetic */ x8g d;
    public final /* synthetic */ e9g e;
    public final /* synthetic */ cpy f;
    public final /* synthetic */ Function0 g;
    public final /* synthetic */ Function0 h;

    public /* synthetic */ dwy(cpy cpyVar, x8g x8gVar, e9g e9gVar, cpy cpyVar2, Function0 function0, Function0 function1, byte b) {
        this.b = b;
        this.c = cpyVar;
        this.d = x8gVar;
        this.e = e9gVar;
        this.f = cpyVar2;
        this.g = function0;
        this.h = function1;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.b) {
            case 0:
                jdu jduVar = (jdu) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                jduVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((wce) rk5Var).h(jduVar) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    e3o.u.l(jduVar, this.c, this.d, iwy.c, this.e, this.f, this.g, this.h, wceVar, (iIntValue & 14) | 100666368);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                jdu jduVar2 = (jdu) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                jduVar2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).h(jduVar2) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    e3o.u.l(jduVar2, this.c, this.d, hwy.c, this.e, this.f, this.g, this.h, wceVar2, (iIntValue2 & 14) | 100666368);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}

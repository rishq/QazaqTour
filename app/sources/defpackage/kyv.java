package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kyv implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ ce30 c;
    public final /* synthetic */ cpy d;
    public final /* synthetic */ o7l e;
    public final /* synthetic */ gh5 f;

    public /* synthetic */ kyv(ce30 ce30Var, cpy cpyVar, o7l o7lVar, gh5 gh5Var) {
        this.c = ce30Var;
        this.d = cpyVar;
        this.e = o7lVar;
        this.f = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarD = phw.d(this.e, 1.0f);
                    zfx.b.getClass();
                    fti.x(this.c, this.d, ut3.J0(ut3.H0(o7lVarD, y29.E * 2.0f, 0.0f, 2), 0.0f, y29.J, 0.0f, y29.I, 5), null, szr.K(-1556541396, wceVar, new zom(this.f, (byte) 8)), wceVar, 24576, 8);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                t2j.w(this.c, this.d, this.e, this.f, (rk5) obj, p45.i0(3073));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ kyv(ce30 ce30Var, cpy cpyVar, o7l o7lVar, gh5 gh5Var, int i) {
        this.c = ce30Var;
        this.d = cpyVar;
        this.e = o7lVar;
        this.f = gh5Var;
    }
}

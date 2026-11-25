package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fo3 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ hv10 c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fo3(cso csoVar, hv10 hv10Var, float f, float f2) {
        this.f = csoVar;
        this.c = hv10Var;
        this.d = f;
        this.e = f2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.f;
        switch (b) {
            case 0:
                cso csoVar = (cso) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ta20.r(this.c, this.d, this.e, ut3.E0(l7l.b, csoVar), wceVar, 8);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                ta20.r(this.c, this.d, this.e, (o7l) obj3, (rk5) obj, p45.i0(9));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ fo3(hv10 hv10Var, float f, float f2, o7l o7lVar, int i) {
        this.c = hv10Var;
        this.d = f;
        this.e = f2;
        this.f = o7lVar;
    }
}

package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d8p implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ y8p c;
    public final /* synthetic */ p7p d;
    public final /* synthetic */ ahz e;
    public final /* synthetic */ dol f;

    public /* synthetic */ d8p(dol dolVar, y8p y8pVar, p7p p7pVar, ahz ahzVar) {
        this.f = dolVar;
        this.c = y8pVar;
        this.d = p7pVar;
        this.e = ahzVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    y8p y8pVar = this.c;
                    boolean zH = wceVar.h(y8pVar);
                    p7p p7pVar = this.d;
                    boolean zH2 = zH | wceVar.h(p7pVar);
                    ahz ahzVar = this.e;
                    boolean zJ = zH2 | wceVar.j(ahzVar);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new voi((Object) y8pVar, (Object) p7pVar, (Object) ahzVar, (byte) 17);
                        wceVar.R0(objO0);
                    }
                    p45.i(this.f, "park_details", null, null, null, null, null, null, (Function1) objO0, wceVar, 48, 1020);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                b3j.f(this.c, this.d, this.e, this.f, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ d8p(y8p y8pVar, p7p p7pVar, ahz ahzVar, dol dolVar, int i) {
        this.c = y8pVar;
        this.d = p7pVar;
        this.e = ahzVar;
        this.f = dolVar;
    }
}

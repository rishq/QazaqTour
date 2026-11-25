package defpackage;

import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.alltrails.ui.navigator.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pam implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ t6m c;

    public /* synthetic */ pam(t6m t6mVar, byte b) {
        this.b = b;
        this.c = t6mVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        b40 map;
        byte b = this.b;
        Continuation continuation = null;
        t6m t6mVar = this.c;
        switch (b) {
            case 0:
                tgm.f(((s6m) t6mVar).b, null, 3);
                break;
            case 1:
                s6m s6mVar = (s6m) t6mVar;
                a aVar = s6mVar.e;
                qlo qloVar = aVar.m2;
                if (qloVar != null) {
                    s6mVar.h.E6(new p6k(qloVar, MapPageContext.Navigator, v6k.UiHostAutoTrigger));
                    aVar.B6(ywl.b);
                }
                break;
            case 2:
                s6m s6mVar2 = (s6m) t6mVar;
                ifv ifvVar = ((npm) s6mVar2.E.b.getValue()).c;
                if (ifvVar != null) {
                    s6mVar2.e.B6(new syl(ifvVar));
                }
                break;
            case 3:
                s6m s6mVar3 = (s6m) t6mVar;
                aum aumVar = s6mVar3.f;
                if (((bum) aumVar.M.b.getValue()).c instanceof fom) {
                    aumVar.R(hnm.b);
                } else {
                    s6mVar3.e.B6(kxl.b);
                    aumVar.R(vjm.b);
                    s6mVar3.r.D6(null);
                    s6mVar3.b.X();
                    if (!((npm) s6mVar3.E.b.getValue()).v) {
                        s6mVar3.c.g();
                    }
                }
                break;
            case 4:
                a aVar2 = ((s6m) t6mVar).e;
                i3m i3mVar = aVar2.b2;
                bf20 bf20Var = aVar2.U1;
                i3mVar.c.b(new xu8((bf20Var == null || (map = bf20Var.getMap()) == null) ? 0L : map.getTrailId()));
                ln1.f0(a930.G(aVar2), null, null, new w8l(aVar2, continuation, (byte) 27), 3);
                break;
            case 5:
                ((s6m) t6mVar).e.B6(iyl.b);
                break;
            default:
                ((s6m) t6mVar).f();
                break;
        }
        return Unit.a;
    }
}

package defpackage;

import com.qazaqtour.qazaqtour.ui.homepage.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class usb implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ c c;
    public final /* synthetic */ q3c d;
    public final /* synthetic */ q5z e;
    public final /* synthetic */ acb f;
    public final /* synthetic */ vi7 g;
    public final /* synthetic */ z7b h;

    public /* synthetic */ usb(c cVar, q3c q3cVar, q5z q5zVar, acb acbVar, vi7 vi7Var, z7b z7bVar) {
        this.c = cVar;
        this.d = q3cVar;
        this.e = q5zVar;
        this.f = acbVar;
        this.g = vi7Var;
        this.h = z7bVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    int i = q5z.q;
                    p2j.r(this.c, this.d, this.e, this.f, this.g, this.h, wceVar, 520);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                p2j.r(this.c, this.d, this.e, this.f, this.g, this.h, (rk5) obj, p45.i0(521));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ usb(c cVar, q3c q3cVar, q5z q5zVar, acb acbVar, vi7 vi7Var, z7b z7bVar, int i) {
        this.c = cVar;
        this.d = q3cVar;
        this.e = q5zVar;
        this.f = acbVar;
        this.g = vi7Var;
        this.h = z7bVar;
    }
}

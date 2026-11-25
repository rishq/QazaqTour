package defpackage;

import com.qazaqtour.qazaqtour.ui.homepage.HomepageFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mxf implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ HomepageFragment c;

    public /* synthetic */ mxf(HomepageFragment homepageFragment, byte b) {
        this.b = b;
        this.c = homepageFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        HomepageFragment homepageFragment = this.c;
        Object[] objArr = 0;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                c56 c56Var = HomepageFragment.G;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zJ = wceVar.j(homepageFragment);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new lxf(homepageFragment, objArr == true ? 1 : 0);
                        wceVar.R0(objO0);
                    }
                    rj3.a(eo1.F(l7l.b, (Function1) objO0), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    c56 c56Var2 = HomepageFragment.G;
                    q5z q5zVar = (q5z) homepageFragment.B.getValue();
                    gh5 gh5Var = hvo.b;
                    int i = q5z.q;
                    c4z.b(q5zVar, null, 0.0f, 0.0f, null, gh5Var, wceVar2, 196616, 30);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}

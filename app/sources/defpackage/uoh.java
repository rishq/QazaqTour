package defpackage;

import androidx.compose.ui.tooling.PreviewActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class uoh implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ uoh(String str, String str2) {
        this.b = (byte) 2;
        this.c = str;
        this.d = str2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Exception {
        byte b = this.b;
        String str = this.d;
        String str2 = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                u8o.k(str2, str, rk5Var, p45.i0(1));
                break;
            case 1:
                num.getClass();
                x9j.n(str2, str, rk5Var, p45.i0(7));
                break;
            case 2:
                int iIntValue = num.intValue();
                int i = PreviewActivity.d;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    j62.N(str2, str, wceVar, new Object[0]);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                num.getClass();
                shj.J(str2, str, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ uoh(byte b, int i, String str, String str2) {
        this.b = b;
        this.c = str;
        this.d = str2;
    }
}

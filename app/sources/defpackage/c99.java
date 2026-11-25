package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c99 implements a4e {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Comparable f;

    public /* synthetic */ c99(q0k q0kVar, Function0 function0, float f, fp9 fp9Var) {
        this.e = q0kVar;
        this.c = function0;
        this.d = f;
        this.f = fp9Var;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        byte b = this.b;
        Comparable comparable = this.f;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                String str = (String) obj5;
                String str2 = (String) comparable;
                k72 k72Var = (k72) obj2;
                rk5 rk5Var = (rk5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((f2s) obj).getClass();
                k72Var.getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= (iIntValue & 64) == 0 ? ((wce) rk5Var).h(k72Var) : ((wce) rk5Var).j(k72Var) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 145) != 144)) {
                    sao.w(k72Var.a, this.c, null, str, str2, this.d, wceVar, 8);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                q0k q0kVar = (q0k) obj5;
                fp9 fp9Var = (fp9) comparable;
                bs bsVar = (bs) obj;
                String str3 = (String) obj2;
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                bsVar.getClass();
                str3.getClass();
                if ((iIntValue2 & 6) == 0) {
                    i = ((iIntValue2 & 8) == 0 ? ((wce) rk5Var2).h(bsVar) : ((wce) rk5Var2).j(bsVar) ? 4 : 2) | iIntValue2;
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= ((wce) rk5Var2).h(str3) ? 32 : 16;
                }
                int i2 = i;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
                    boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
                    Object objO0 = wceVar2.o0();
                    if (z || objO0 == qk5.a) {
                        objO0 = b.d(q0kVar, vlf.t);
                        wceVar2.R0(objO0);
                    }
                    uhl uhlVar = (uhl) objO0;
                    if (str3.equals(q0kVar.a)) {
                        uhlVar.setValue(q0kVar);
                    }
                    bsVar.a(null, null, null, null, szr.K(-781612903, wceVar2, new wrh((byte) 0, this.d, (Object) this.c, (Object) fp9Var, (Object) uhlVar)), wceVar2, 1572864 | ((i2 << 21) & 29360128), 63);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ c99(Function0 function0, String str, String str2, float f) {
        this.c = function0;
        this.e = str;
        this.f = str2;
        this.d = f;
    }
}

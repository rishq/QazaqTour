package defpackage;

import android.app.RemoteAction;
import android.graphics.drawable.Drawable;
import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fk7 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fk7(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                agd agdVar = (agd) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Number) obj3).intValue();
                agdVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((wce) rk5Var).h(agdVar) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    ((gh5) obj4).invoke(agdVar, wceVar, Integer.valueOf(iIntValue & 14));
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                long j = ((vz4) obj).a;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).g(j) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    lr8.b(((ljy) obj4).c, j, wceVar2, (iIntValue2 << 3) & SyslogConstants.LOG_ALERT);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                long j2 = ((vz4) obj).a;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    elv.t.B((Drawable) obj4, wceVar3, 48);
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                long j3 = ((vz4) obj).a;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    elv.t.C(((RemoteAction) obj4).getIcon(), wceVar4, 48);
                } else {
                    wceVar4.w0();
                }
                break;
        }
        return Unit.a;
    }
}

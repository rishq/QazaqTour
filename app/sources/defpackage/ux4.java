package defpackage;

import com.qazaqtour.model.MapIdentifier;
import com.qazaqtour.shared.premium.upsell.ui.embedded.k;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ux4 extends xp implements Function1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ux4(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        Continuation continuation = null;
        switch (this.b) {
            case 0:
                long j = ((h0t) obj).a;
                bw4 bw4Var = (bw4) this.receiver;
                bw4Var.getClass();
                ln1.f0(a930.G(bw4Var), null, null, new qv4(bw4Var, j, null, (byte) 2), 3);
                return Unit.a;
            case 1:
                e6x e6xVar = ((lh7) this.receiver).c;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, mh7.b));
                return Unit.a;
            case 2:
                return ((yq7) this.receiver).N6();
            case 3:
                return ((yq7) this.receiver).N6();
            case 4:
                pmr pmrVar = (pmr) obj;
                pmrVar.getClass();
                return ((d310) this.receiver).d(pmrVar, true);
            case 5:
                q3c.d7((q3c) this.receiver, ((Boolean) obj).booleanValue());
                return Unit.a;
            case 6:
                y60 y60Var = (y60) obj;
                y60Var.getClass();
                ygz.v((p8o) this.receiver, y60Var, null, 6);
                return Unit.a;
            case 7:
                y60 y60Var2 = (y60) obj;
                y60Var2.getClass();
                ygz.E((ygz) this.receiver, y60Var2, null, 6);
                return Unit.a;
            case 8:
                MapIdentifier mapIdentifier = (MapIdentifier) obj;
                mapIdentifier.getClass();
                ygz.H((ygz) this.receiver, mapIdentifier, null, 6);
                return Unit.a;
            case 9:
                y60 y60Var3 = (y60) obj;
                y60Var3.getClass();
                ygz.v((ygz) this.receiver, y60Var3, null, 6);
                return Unit.a;
            case 10:
                y60 y60Var4 = (y60) obj;
                y60Var4.getClass();
                ygz.E((ygz) this.receiver, y60Var4, null, 6);
                return Unit.a;
            case 11:
                long j2 = ((v30) obj).a;
                htn htnVar = (htn) this.receiver;
                htnVar.getClass();
                ln1.f0(a930.G(htnVar), null, null, new lv8(htnVar, j2, null, (byte) 8), 3);
                return Unit.a;
            case 12:
                pll pllVar = (pll) obj;
                pllVar.getClass();
                ((Set) this.receiver).add(pllVar);
                return Unit.a;
            case 13:
                long jLongValue = ((Number) obj).longValue();
                g5q g5qVar = (g5q) this.receiver;
                g5qVar.getClass();
                ln1.f0(a930.G(g5qVar), null, null, new e5q(g5qVar, jLongValue, null, (byte) 2), 3);
                return Unit.a;
            case 14:
                long jLongValue2 = ((Number) obj).longValue();
                g5q g5qVar2 = (g5q) this.receiver;
                g5qVar2.getClass();
                ln1.f0(a930.G(g5qVar2), null, null, new e5q(g5qVar2, jLongValue2, null, (byte) 3), 3);
                return Unit.a;
            case 15:
                int iIntValue = ((Number) obj).intValue();
                stt sttVar = (stt) this.receiver;
                sttVar.getClass();
                ln1.f0(a930.G(sttVar), null, null, new go3(sttVar, iIntValue, continuation, (byte) 11), 3);
                return Unit.a;
            case 16:
                ((cil) this.receiver).c((cyu) obj);
                return Unit.a;
            case 17:
                rgx rgxVar = (rgx) obj;
                rgxVar.getClass();
                dol.c((dol) this.receiver, rgxVar, null, 6);
                return Unit.a;
            default:
                svz svzVar = (svz) obj;
                svzVar.getClass();
                jhv jhvVar = (jhv) this.receiver;
                jhvVar.getClass();
                ln1.f0(a930.G(jhvVar), null, null, new k(jhvVar, svzVar, null), 3);
                return Unit.a;
        }
    }
}

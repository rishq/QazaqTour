package defpackage;

import com.alltrails.model.MapIdentifier;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wlx implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ wlx(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.g = obj5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        boolean z = false;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.c;
        Object obj6 = this.e;
        Object obj7 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((zlx) obj7).b((ftg) obj6, (Function1) obj5, (nmx) obj4, (j2t) obj3, (rk5) obj, p45.i0(25089));
                break;
            case 1:
                ((Integer) obj2).getClass();
                s7j.w((ci9) obj7, (o7l) obj6, (Set) obj4, (Function1) obj5, (gh5) obj3, (rk5) obj, p45.i0(224641));
                break;
            case 2:
                ((Integer) obj2).getClass();
                q2j.D((pgy) obj7, (Function0) obj6, (Function1) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 3:
                jhy jhyVar = (jhy) obj7;
                Function0 function0 = (Function0) obj6;
                Function1 function1 = (Function1) obj5;
                Function0 function2 = (Function0) obj4;
                o7l o7lVar = (o7l) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ihy ihyVar = (ihy) jhyVar;
                    pgy pgyVar = ihyVar.a;
                    zfx.b.getClass();
                    q2j.D(pgyVar, function0, function1, function2, ut3.H0(o7lVar, y29.G, 0.0f, 2), wceVar, 0);
                    t2j.G(ihyVar, function1, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                p2j.z((apy) obj7, (lzq) obj6, (fih) obj4, (Function1) obj5, (o7l) obj3, (rk5) obj, p45.i0(3505));
                break;
            case 5:
                ((Integer) obj2).getClass();
                shz.h((cpy) obj7, (cpy) obj6, (gh5) obj5, (gh5) obj4, (o7l) obj3, (rk5) obj, p45.i0(3457));
                break;
            case 6:
                n500 n500Var = (n500) obj7;
                d000 d000Var = (d000) obj6;
                w5x w5xVar = (w5x) obj4;
                uhl uhlVar = (uhl) obj3;
                MapIdentifier mapIdentifier = (MapIdentifier) obj;
                qc00 qc00Var = (qc00) obj2;
                mapIdentifier.getClass();
                qc00Var.getClass();
                if (((o500) ((uhl) obj5).getValue()).m && qc00Var != qc00.Downloaded && !n500Var.e.c) {
                    z = true;
                }
                Long trailRemoteId = mapIdentifier.getTrailRemoteId();
                v30 v30Var = trailRemoteId != null ? new v30(trailRemoteId.longValue()) : null;
                if (!z || v30Var == null) {
                    d000Var.a(new qpz(mapIdentifier, qc00Var));
                } else {
                    hpf hpfVar = (hpf) w5xVar.getValue();
                    gpf gpfVar = hpfVar instanceof gpf ? (gpf) hpfVar : null;
                    String str = gpfVar != null ? gpfVar.a : null;
                    uhlVar.setValue(new kup(mapIdentifier, qc00Var, str));
                    ln1.f0(a930.G(n500Var), null, null, new lhy(n500Var, v30Var, str, (Continuation) null), 3);
                }
                break;
            case 7:
                ((Integer) obj2).getClass();
                t2j.y((jrq) obj7, (goz) obj6, (j200) obj5, (k200) obj4, (o7l) obj3, (rk5) obj, p45.i0(4097));
                break;
            case 8:
                ((Integer) obj2).getClass();
                qej.F((xb00) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                isi.L((yj00) obj7, (Function1) obj5, (o7l) obj6, (fyv) obj4, (Function1) obj3, (rk5) obj, p45.i0(385));
                break;
            case 10:
                ((Integer) obj2).getClass();
                waj.J((hu00) obj7, (Function1) obj5, (Function0) obj6, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                e9j.A((tfg) obj7, (Function2) obj6, (Function2) obj5, (Function2) obj4, (o7l) obj3, (rk5) obj, p45.i0(24577));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ wlx(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.g = obj5;
    }

    public /* synthetic */ wlx(Object obj, Object obj2, Object obj3, Function1 function1, Object obj4, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = function1;
        this.g = obj4;
    }

    public /* synthetic */ wlx(Object obj, Function1 function1, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = function1;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
    }
}

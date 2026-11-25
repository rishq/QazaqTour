package defpackage;

import com.qazaqtour.qazaqtour.ui.sharing.BaseShareFragment;
import com.qazaqtour.qazaqtour.ui.sharing.MapShareFragment;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o63 implements wb {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o63(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.wb
    public final void run() throws q2 {
        Object value;
        LinkedHashMap linkedHashMap;
        byte b = this.b;
        Continuation continuation = null;
        byte b2 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                dgh[] dghVarArr = BaseShareFragment.r;
                ((MapShareFragment) obj2).n0((r63) obj);
                return;
            case 1:
                tfj.c(((ofy) obj2).a(), "LocationObservableUseCase", d6e.B("Location observable - ", (String) obj, ": Unsubscribed"), null, 12);
                return;
            case 2:
                v1k v1kVar = (v1k) obj;
                Iterator it = ((List) obj2).iterator();
                while (it.hasNext()) {
                    v1kVar.Y(new d1k(((s0k) it.next()).b, 0L));
                }
                return;
            case 3:
                ogk ogkVar = (ogk) obj;
                ((v1k) obj2).Y(new d1k(ogkVar.a, ogkVar.b));
                return;
            case 4:
                qnk qnkVar = (qnk) obj2;
                ihn ihnVar = (ihn) obj;
                qnkVar.l.c();
                nnk nnkVar = new nnk(qnkVar, b2);
                vnh vnhVar = new vnh(new onk(b2), new pnk(qnkVar, ihnVar, b2), new kck(ihnVar, b2));
                try {
                    ihn ihnVar2 = new ihn(vnhVar);
                    vnhVar.c(ihnVar2);
                    try {
                        nnkVar.f(ihnVar2);
                        return;
                    } catch (Throwable th) {
                        hvo.K(th);
                        ihnVar2.b(th);
                        return;
                    }
                } catch (NullPointerException e) {
                    throw e;
                } catch (Throwable th2) {
                    hvo.K(th2);
                    eo1.E(th2);
                    NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                    nullPointerException.initCause(th2);
                    throw nullPointerException;
                }
            case 5:
                e1o e1oVar = (e1o) obj2;
                ln1.f0(e1oVar.g, e1oVar.f, null, new tim((Object) e1oVar, obj, continuation, (byte) 26), 2);
                ((zyj) ((skd) e1oVar.c.c).e).d();
                return;
            case 6:
                q6s q6sVar = (q6s) obj;
                Iterator it2 = ((List) obj2).iterator();
                while (it2.hasNext()) {
                    ((qdf) q6sVar.c).a((s0k) it2.next(), Boolean.FALSE);
                }
                return;
            case 7:
                hnt hntVar = (hnt) obj2;
                cot cotVar = (cot) obj;
                b6x b6xVar = hntVar.c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((jnt) b6xVar.U4()).getClass();
                    vs5 vs5Var = hntVar.e;
                    jnt jntVarC6 = hntVar.U4();
                    long j = cotVar.a;
                    vs5Var.getClass();
                    jntVarC6.getClass();
                    linkedHashMap = jntVarC6.b;
                    linkedHashMap.remove(Long.valueOf(j));
                } while (!e6xVar.k(value, new jnt(linkedHashMap)));
                hntVar.k.s(p2y.ReviewDeleted);
                return;
            case 8:
                qty qtyVar = (qty) obj2;
                u0k u0kVar = (u0k) obj;
                if (!uq50.p(qtyVar.e)) {
                    throw new q2((byte) 10);
                }
                l58 l58VarA = qtyVar.d().A();
                l58VarA.getClass();
                khg.x0(l58VarA.a, false, true, new nb4((Object) l58VarA, (Object) u0kVar, (byte) 25));
                return;
            default:
                tfj.i(((laz) obj).d, ke00.a, "performSyncObservable completed", null, 12);
                ((je00) obj2).w();
                return;
        }
    }
}

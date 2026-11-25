package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pty extends lwx implements y3e {
    public boolean h;
    public /* synthetic */ add i;
    public /* synthetic */ Object j;
    public final /* synthetic */ qty k;
    public final /* synthetic */ long l;
    public final /* synthetic */ long m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pty(Continuation continuation, qty qtyVar, long j, long j2) {
        super(3, continuation);
        this.k = qtyVar;
        this.l = j;
        this.m = j2;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        pty ptyVar = new pty((Continuation) obj3, this.k, this.l, this.m);
        ptyVar.i = (add) obj;
        ptyVar.j = obj2;
        return ptyVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        add addVar = this.i;
        Object obj2 = this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            List list = (List) obj2;
            list.getClass();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                s0k s0kVar = (s0k) it.next();
                qty qtyVar = this.k;
                String str = qtyVar.d;
                String str2 = qtyVar.d;
                StringBuilder sb = new StringBuilder("found existing: ");
                sb.append(s0kVar);
                sb.append(", overwriting with new local and remote id ");
                long j = this.l;
                sb.append(j);
                sb.append(", ");
                long j2 = this.m;
                sb.append(j2);
                y.a(str, sb.toString());
                Iterator it2 = it;
                vo6 vo6Var2 = vo6Var;
                s0k s0kVarA = s0k.a(s0kVar, 0L, this.l, null, 0, new Long(j2), 6141);
                kty ktyVar = new kty((Object) qtyVar, (Object) s0kVarA, (byte) 0);
                ff3 ff3Var = new ff3(1);
                try {
                    smk smkVar = new smk(ff3Var);
                    ff3Var.c(smkVar);
                    try {
                        ktyVar.e(smkVar);
                    } catch (Throwable th) {
                        hvo.K(th);
                        if (!smkVar.c(th)) {
                            eo1.E(th);
                        }
                    }
                    ff3Var.b();
                    y.a(str2, "did save: " + s0kVarA);
                    List<u0k> list2 = (List) qtyVar.d().A().a(s0kVar.a).d();
                    list2.getClass();
                    for (u0k u0kVar : list2) {
                        String string = ogk.a(thj.M(u0kVar.c), j, null, 14).toString();
                        l58 l58VarA = qtyVar.d().A();
                        String str3 = u0kVar.c;
                        l58VarA.getClass();
                        str3.getClass();
                        khg.x0(l58VarA.a, false, true, new uf(string, str3, (byte) 2));
                        y.a(str2, "did save: " + u0kVar + " with new key " + string);
                    }
                    it = it2;
                    vo6Var = vo6Var2;
                } catch (NullPointerException e) {
                    throw e;
                } catch (Throwable th2) {
                    hvo.K(th2);
                    NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
                    nullPointerException.initCause(th2);
                    throw nullPointerException;
                }
            }
            vo6 vo6Var3 = vo6Var;
            Object obj3 = Unit.a;
            this.i = null;
            this.j = null;
            this.h = true;
            cn1.L(addVar);
            Object objEmit = addVar.emit(obj3, this);
            vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
            if (objEmit != vo6Var4) {
                objEmit = obj3;
            }
            if (objEmit == vo6Var4) {
                obj3 = objEmit;
            }
            if (obj3 == vo6Var3) {
                return vo6Var3;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}

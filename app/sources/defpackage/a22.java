package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a22 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ vhi i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a22(vhi vhiVar, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = vhiVar;
        this.j = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new a22(this.i, this.j, continuation, (byte) 0);
            case 1:
                return new a22(this.i, this.j, continuation, (byte) 1);
            default:
                return new a22(this.i, this.j, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((a22) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0146  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        UUID uuidFromString;
        byte b = this.h;
        vhi vhiVar = this.i;
        long j = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ofy ofyVar = (ofy) vhiVar.j;
                a8h a8hVarB = ((lc8) vhiVar.d).b(j);
                if (a8hVarB != null && (str = a8hVarB.a.e) != null) {
                    try {
                        uuidFromString = UUID.fromString(str);
                        uuidFromString.getClass();
                    } catch (IllegalArgumentException unused) {
                        uuidFromString = null;
                    }
                    o12 o12Var = uuidFromString != null ? new o12(uuidFromString) : null;
                    UUID uuid = o12Var != null ? o12Var.a : null;
                    if (uuid != null) {
                        tfj.i(ofyVar.a(), "AreaRepositoryImpl", cy3.i(j, "Cancelling area download for ", " with workerId ", "MetaWorkerId(id=" + uuid + ")"), null, 12);
                        y830 y830Var = (y830) vhiVar.k;
                        y830Var.getClass();
                        y830Var.d.a(new v64(y830Var, uuid));
                    } else {
                        tfj.i(ofyVar.a(), "AreaRepositoryImpl", d6e.i(j, "No workerId found for area download "), null, 12);
                    }
                    break;
                } else {
                    tfj.i(ofyVar.a(), "AreaRepositoryImpl", d6e.i(j, "No workerId found for area download "), null, 12);
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                vhi vhiVar2 = this.i;
                a8h a8hVarB2 = ((lc8) vhiVar2.d).b(j);
                if (a8hVarB2 == null) {
                    return null;
                }
                List list = a8hVarB2.b;
                fc8 fc8Var = a8hVarB2.a;
                long j2 = fc8Var.a;
                String str2 = fc8Var.b;
                int size = list.size();
                gc8 gc8Var = (gc8) CollectionsKt.firstOrNull(list);
                return vhiVar2.g(j2, str2, size, gc8Var != null ? new v30(gc8Var.b) : null, fb20.G(fc8Var.g));
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ofy ofyVar2 = (ofy) vhiVar.j;
                lc8 lc8Var = (lc8) vhiVar.d;
                a8h a8hVarB3 = lc8Var.b(j);
                if (a8hVarB3 != null) {
                    fc8 fc8Var2 = a8hVarB3.a;
                    int i = fc8Var2.h + 1;
                    lc8Var.c(fc8.a(fc8Var2, null, null, null, i, 383));
                    tfj.i(ofyVar2.a(), "AreaRepositoryImpl", d6e.i(j, "Retrying area download for "), null, 12);
                    y830 y830Var2 = (y830) vhiVar.k;
                    String str3 = fc8Var2.b;
                    List list2 = a8hVarB3.b;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        phd.g(((gc8) it.next()).b, arrayList);
                    }
                    n12 n12Var = new n12(str3, arrayList, new m22(fc8Var2.a, ((ov9) vhiVar.l).u(fc8Var2.c), njk.valueOf(fc8Var2.d), y50.valueOf(fc8Var2.f)), i);
                    y830Var2.getClass();
                    w2l.Q0(y830Var2, n12Var);
                } else {
                    tfj.i(ofyVar2.a(), "AreaRepositoryImpl", d6e.i(j, "No request found for area download "), null, 12);
                }
                return Unit.a;
        }
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d320 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ long k;
    public final /* synthetic */ long l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d320(Object obj, long j, long j2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = j;
        this.l = j2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                d320 d320Var = new d320((p320) obj2, this.k, this.l, continuation, (byte) 0);
                d320Var.i = obj;
                return d320Var;
            case 1:
                d320 d320Var2 = new d320((p320) obj2, this.k, this.l, continuation, (byte) 1);
                d320Var2.i = obj;
                return d320Var2;
            case 2:
                d320 d320Var3 = new d320((p320) obj2, this.k, this.l, continuation, (byte) 2);
                d320Var3.i = obj;
                return d320Var3;
            default:
                d320 d320Var4 = new d320((o120) obj2, this.k, this.l, continuation, (byte) 3);
                d320Var4.i = obj;
                return d320Var4;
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
            case 2:
                break;
        }
        return ((d320) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        ArrayList fctVar;
        Object fctVar2;
        ArrayList fctVar3;
        Object fctVar4;
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                p320 p320Var = (p320) obj2;
                long j = this.k;
                long j2 = this.l;
                try {
                    ect ectVar = gct.c;
                    py10 py10Var = p320Var.d;
                    List list = (List) khg.x0(py10Var.a, true, false, new lb8(j, j2, py10Var));
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list) {
                        long j3 = ((m020) obj3).b;
                        if (j3 == 1001 || j3 == 1003) {
                            arrayList.add(obj3);
                        }
                    }
                    fctVar = new ArrayList(jz4.q(10, arrayList));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        fctVar.add(((m020) it.next()).a());
                        break;
                    }
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                return new gct(fctVar);
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                p320 p320Var2 = (p320) obj2;
                long j4 = this.k;
                long j5 = this.l;
                try {
                    ect ectVar3 = gct.c;
                    m020 m020VarA = p320Var2.d.a(j4, j5);
                    m020VarA.getClass();
                    fctVar2 = m020VarA.a();
                    break;
                } catch (Throwable th2) {
                    ect ectVar4 = gct.c;
                    fctVar2 = new fct(th2);
                }
                return new gct(fctVar2);
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                p320 p320Var3 = (p320) obj2;
                long j6 = this.k;
                long j7 = this.l;
                try {
                    ect ectVar5 = gct.c;
                    py10 py10Var2 = p320Var3.d;
                    List list2 = (List) khg.x0(py10Var2.a, true, false, new lb8(j6, j7, py10Var2));
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj4 : list2) {
                        long j8 = ((m020) obj4).b;
                        if (j8 != 1003 && j8 != 1001) {
                            arrayList2.add(obj4);
                        }
                    }
                    fctVar3 = new ArrayList(jz4.q(10, arrayList2));
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        fctVar3.add(((m020) it2.next()).a());
                        break;
                    }
                } catch (Throwable th3) {
                    ect ectVar6 = gct.c;
                    fctVar3 = new fct(th3);
                }
                return new gct(fctVar3);
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                o120 o120Var = (o120) obj2;
                long j9 = this.k;
                long j10 = this.l;
                try {
                    ect ectVar7 = gct.c;
                    fctVar4 = (r020) khg.x0(((a120) o120Var.a).a, true, false, new lb8((byte) 6, j9, j10));
                    break;
                } catch (Throwable th4) {
                    ect ectVar8 = gct.c;
                    fctVar4 = new fct(th4);
                }
                Throwable thB = gct.b(fctVar4);
                if (thB == null) {
                    return (r020) fctVar4;
                }
                tfj.h(o120Var.b.a(), "UserListItemRepository", u.j("Could not get list item with list local ID: ", j220.c(j9), " and entity remote ID: ", b120.b(j10)), thB, null, null, 24);
                return null;
        }
    }
}

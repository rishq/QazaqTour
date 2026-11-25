package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mip extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ nip j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mip(nip nipVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = nipVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        nip nipVar = this.j;
        switch (b) {
            case 0:
                mip mipVar = new mip(nipVar, continuation, (byte) 0);
                mipVar.i = obj;
                return mipVar;
            default:
                mip mipVar2 = new mip(nipVar, continuation, (byte) 1);
                mipVar2.i = obj;
                return mipVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((mip) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((mip) create((n0x) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        kip kipVar;
        ArrayList arrayList;
        Object value2;
        byte b = this.h;
        nip nipVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                List list = (List) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = nipVar.e;
                do {
                    value = e6xVar.getValue();
                    kipVar = (kip) value;
                    List<qkl> list2 = list;
                    arrayList = new ArrayList(jz4.q(10, list2));
                    for (qkl qklVar : list2) {
                        mkl mklVar = qklVar.a;
                        long j = mklVar.a;
                        vie vieVar = mklVar.c;
                        String str = mklVar.e;
                        arrayList.add(new ukl(j, vieVar, str != null ? new n6p(str) : null, qklVar.b));
                    }
                } while (!e6xVar.k(value, kip.a(kipVar, null, null, isg.c0(arrayList), null, 11)));
                break;
            default:
                n0x n0xVar = (n0x) obj2;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (n0xVar instanceof m0x) {
                    e6x e6xVar2 = nipVar.e;
                    do {
                        value2 = e6xVar2.getValue();
                    } while (!e6xVar2.k(value2, kip.a((kip) value2, null, null, null, isg.c0(((m0x) n0xVar).a), 7)));
                }
                break;
        }
        return Unit.a;
    }
}

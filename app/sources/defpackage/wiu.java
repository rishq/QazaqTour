package defpackage;

import com.alltrails.alltrails.community.service.privacy.a;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wiu extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ bju i;
    public final /* synthetic */ long j;
    public boolean k;
    public final /* synthetic */ long l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wiu(bju bjuVar, long j, boolean z, long j2, Continuation continuation) {
        super(2, continuation);
        this.i = bjuVar;
        this.j = j;
        this.k = z;
        this.l = j2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new wiu(this.i, this.j, this.l, continuation);
            default:
                return new wiu(this.i, this.j, this.k, this.l, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((wiu) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Map map;
        f120 f120Var;
        Continuation continuation = null;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.k;
                bju bjuVar = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.k = true;
                    if (bjuVar.D6(this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                bjuVar.p(this.j, this.l, false);
                bjuVar.z();
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                long j = this.j;
                bju bjuVar2 = this.i;
                h020 h020VarC6 = bjuVar2.C6(j);
                if (h020VarC6 != null) {
                    boolean z3 = this.k;
                    if (z3) {
                        z = !z3;
                        map = h020VarC6.j;
                        f120Var = bjuVar2.o;
                        if (f120Var != null) {
                            Intrinsics.l("saveToListItem");
                            throw null;
                        }
                        bjuVar2.F6(h020.i(h020VarC6, bju.H6(map, f120Var.c, z), z));
                    } else {
                        f120 f120Var2 = bjuVar2.o;
                        if (f120Var2 == null) {
                            Intrinsics.l("saveToListItem");
                            throw null;
                        }
                        if (h020VarC6.i ? Intrinsics.f(f120Var2.d, a.Companion.getPUBLIC()) : true) {
                            z = !z3;
                            map = h020VarC6.j;
                            f120Var = bjuVar2.o;
                            if (f120Var != null) {
                                Intrinsics.l("saveToListItem");
                                throw null;
                            }
                            bjuVar2.F6(h020.i(h020VarC6, bju.H6(map, f120Var.c, z), z));
                        } else {
                            dl20 dl20Var = bjuVar2.c;
                            f120 f120Var3 = bjuVar2.o;
                            if (f120Var3 == null) {
                                Intrinsics.l("saveToListItem");
                                throw null;
                            }
                            riu riuVar = new riu(this.l, f120Var3);
                            qxa qxaVar = dl20Var.c;
                            if (qxaVar != null) {
                                ((p8b) qxaVar).b(riuVar);
                            }
                            ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) riuVar, continuation, (byte) 29), 3);
                        }
                    }
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wiu(bju bjuVar, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.i = bjuVar;
        this.j = j;
        this.l = j2;
    }
}

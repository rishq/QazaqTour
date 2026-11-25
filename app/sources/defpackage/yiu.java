package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yiu extends lwx implements Function2 {
    public final /* synthetic */ bju h;
    public final /* synthetic */ h020 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yiu(bju bjuVar, h020 h020Var, Continuation continuation) {
        super(2, continuation);
        this.h = bjuVar;
        this.i = h020Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new yiu(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((yiu) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        bju bjuVar = this.h;
        hz0 hz0Var = bjuVar.i;
        long j = this.i.a;
        hk0 hk0Var = ik0.Companion;
        if (j == 1000) {
            str = "Favorites";
        } else {
            str = j == 1001 ? "Completed" : "CustomList";
        }
        hk0Var.getClass();
        ik0 ik0VarA = hk0.a(str);
        f120 f120Var = bjuVar.o;
        if (f120Var == null) {
            Intrinsics.l("saveToListItem");
            throw null;
        }
        long j2 = f120Var.a;
        nl0 nl0Var = ol0.Companion;
        r020.b bVarA = i120.a(f120Var.c);
        bVarA.getClass();
        int i = cz0.d[bVarA.ordinal()];
        if (i == 1) {
            str2 = "cloned";
        } else if (i == 2) {
            str2 = ggz.ACTIVITY;
        } else {
            if (i != 3) {
                k530.a();
                return null;
            }
            str2 = "trail";
        }
        nl0Var.getClass();
        hz0Var.b(new uhu(j, ik0VarA, j2, nl0.a(str2)));
        return Unit.a;
    }
}

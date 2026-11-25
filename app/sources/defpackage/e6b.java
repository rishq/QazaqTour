package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class e6b extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object[] k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e6b(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        add addVar = (add) obj;
        Object[] objArr = (Object[]) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.h) {
            case 0:
                e6b e6bVar = new e6b(3, continuation, (byte) 0);
                e6bVar.j = addVar;
                e6bVar.k = objArr;
                return e6bVar.invokeSuspend(Unit.a);
            default:
                e6b e6bVar2 = new e6b(3, continuation, (byte) 1);
                e6bVar2.j = addVar;
                e6bVar2.k = objArr;
                return e6bVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        l96 l96Var;
        l96 l96Var2 = null;
        switch (this.h) {
            case 0:
                add addVar = this.j;
                Object[] objArr = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    List listX = w52.X((Boolean[]) objArr);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar.emit(listX, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    add addVar2 = this.j;
                    l96[] l96VarArr = (l96[]) this.k;
                    int length = l96VarArr.length;
                    int i = 0;
                    while (true) {
                        l96Var = j96.a;
                        if (i < length) {
                            l96 l96Var3 = l96VarArr[i];
                            if (Intrinsics.f(l96Var3, l96Var)) {
                                i++;
                            } else {
                                l96Var2 = l96Var3;
                            }
                        }
                    }
                    if (l96Var2 != null) {
                        l96Var = l96Var2;
                    }
                    this.i = true;
                    if (addVar2.emit(l96Var, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}

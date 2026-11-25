package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bs7 extends lwx implements a4e {
    public final /* synthetic */ byte h;
    public /* synthetic */ s7z i;
    public /* synthetic */ q8z j;
    public /* synthetic */ boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bs7(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = 4;
        s7z s7zVar = (s7z) obj;
        q8z q8zVar = (q8z) obj2;
        Boolean bool = (Boolean) obj3;
        switch (this.h) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                bs7 bs7Var = new bs7(i, (Continuation) obj4, (byte) 0);
                bs7Var.i = s7zVar;
                bs7Var.j = q8zVar;
                bs7Var.k = zBooleanValue;
                return bs7Var.invokeSuspend(Unit.a);
            case 1:
                boolean zBooleanValue2 = bool.booleanValue();
                bs7 bs7Var2 = new bs7(i, (Continuation) obj4, (byte) 1);
                bs7Var2.i = s7zVar;
                bs7Var2.j = q8zVar;
                bs7Var2.k = zBooleanValue2;
                return bs7Var2.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue3 = bool.booleanValue();
                bs7 bs7Var3 = new bs7(i, (Continuation) obj4, (byte) 2);
                bs7Var3.i = s7zVar;
                bs7Var3.j = q8zVar;
                bs7Var3.k = zBooleanValue3;
                return bs7Var3.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        d8z d8zVar = d8z.a;
        switch (b) {
            case 0:
                s7z s7zVar = this.i;
                q8z q8zVar = this.j;
                boolean z = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (s7zVar != null) {
                    if (s7zVar instanceof q7z) {
                        return new e8z(z);
                    }
                    if (s7zVar instanceof r7z) {
                        return new g8z(((r7z) s7zVar).a, q8zVar, z);
                    }
                    if (s7zVar instanceof p7z) {
                        return d8zVar;
                    }
                }
                k530.a();
                return null;
            case 1:
                s7z s7zVar2 = this.i;
                q8z q8zVar2 = this.j;
                boolean z2 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (s7zVar2 != null) {
                    if (s7zVar2 instanceof q7z) {
                        return new e8z(z2);
                    }
                    if (s7zVar2 instanceof r7z) {
                        r7z r7zVar = (r7z) s7zVar2;
                        ga00 ga00Var = r7zVar.c;
                        g800 g800Var = r7zVar.a;
                        return ga00Var != null ? new h8z(g800Var, q8zVar2, z2, ga00Var) : new g8z(g800Var, q8zVar2, z2);
                    }
                    if (s7zVar2 instanceof p7z) {
                        return d8zVar;
                    }
                }
                k530.a();
                return null;
            default:
                s7z s7zVar3 = this.i;
                q8z q8zVar3 = this.j;
                boolean z3 = this.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (s7zVar3 != null) {
                    if (s7zVar3 instanceof q7z) {
                        return new e8z(z3);
                    }
                    if (s7zVar3 instanceof r7z) {
                        return new g8z(((r7z) s7zVar3).a, q8zVar3, z3);
                    }
                    if (s7zVar3 instanceof p7z) {
                        return d8zVar;
                    }
                }
                k530.a();
                return null;
        }
    }
}

package defpackage;

import com.alltrails.alltrails.db.a;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yf10 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ag10 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yf10(ag10 ag10Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ag10Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ag10 ag10Var = this.j;
        switch (b) {
            case 0:
                return new yf10(ag10Var, continuation, (byte) 0);
            default:
                return new yf10(ag10Var, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((yf10) create((Locale) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((yf10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        ag10 ag10Var = this.j;
        byte b2 = 1;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    y.e("UpdateWorker", "Locale change detected, updating preload data");
                    zf10 zf10Var = zf10.LanguageChange;
                    zf10Var.getClass();
                    ag10Var.n = zf10Var;
                    de5 de5Var = new de5(new xf10(ag10Var, b2), (byte) 1);
                    this.i = true;
                    if (p45.m(de5Var, this) == vo6Var) {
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
                    a aVar = ag10Var.i;
                    this.i = true;
                    if (aVar.c(this) == vo6Var2) {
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

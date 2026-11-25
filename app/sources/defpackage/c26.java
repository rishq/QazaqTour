package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c26 {
    public final l46 a;
    public final anc b;
    public final z85 c;

    public c26(l46 l46Var, anc ancVar, z85 z85Var) {
        l46Var.getClass();
        z85Var.getClass();
        this.a = l46Var;
        this.b = ancVar;
        this.c = z85Var;
    }

    public static ax9 a(int i, int i2, int i3, ww9 ww9Var) {
        return new ax9(i, i2, i3, new yw9(Integer.valueOf(R.dimen.follow_list_null_state_top_margin)), ww9Var, 32);
    }

    public static if0 c(g46 g46Var) {
        if (g46Var instanceof a46) {
            return ((a46) g46Var).c ? if0.FirstPartyProfileFollows : if0.ThirdPartyProfileFollows;
        }
        if (g46Var instanceof b46) {
            return ((b46) g46Var).c ? if0.FirstPartyProfileFollows : if0.ThirdPartyProfileFollows;
        }
        if (g46Var instanceof e46) {
            return if0.ThirdPartyProfileFollows;
        }
        if ((g46Var instanceof c46) || (g46Var instanceof d46) || (g46Var instanceof f46)) {
            return if0.Unknown;
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, Function0 function0, Function0 function1, yk6 yk6Var) {
        b26 b26Var;
        if (yk6Var instanceof b26) {
            b26Var = (b26) yk6Var;
            int i = b26Var.l;
            if ((i & Level.ALL_INT) != 0) {
                b26Var.l = i - Level.ALL_INT;
            } else {
                b26Var = new b26(this, yk6Var);
            }
        } else {
            b26Var = new b26(this, yk6Var);
        }
        Object objK0 = b26Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = b26Var.l;
        if (i2 == 0) {
            hzg.W(objK0);
            b26Var.h = function0;
            b26Var.i = function1;
            b26Var.l = 1;
            anc ancVar = this.b;
            objK0 = ln1.K0((io6) ancVar.d, new ji1((Object) ancVar, j, (Continuation) null, (byte) 8), b26Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            function1 = b26Var.i;
            function0 = b26Var.h;
            hzg.W(objK0);
        }
        rpd rpdVar = (rpd) objK0;
        if (rpdVar != null) {
            if (rpdVar instanceof qpd) {
                function0.invoke();
            } else if (rpdVar instanceof ppd) {
                function1.invoke();
            }
            return Unit.a;
        }
        k530.a();
        return null;
    }
}

package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bx5 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ dl d;

    public /* synthetic */ bx5(add addVar, dl dlVar, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = dlVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        ax5 ax5Var;
        ex5 ex5Var;
        mx5 mx5Var;
        byte b = this.b;
        add addVar = this.c;
        dl dlVar = this.d;
        pen penVarN = null;
        switch (b) {
            case 0:
                if (continuation instanceof ax5) {
                    ax5Var = (ax5) continuation;
                    int i = ax5Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        ax5Var.i = i - Level.ALL_INT;
                    } else {
                        ax5Var = new ax5(this, continuation);
                    }
                } else {
                    ax5Var = new ax5(this, continuation);
                }
                Object obj2 = ax5Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = ax5Var.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    int i3 = ((gy5) obj).b;
                    Context context = (Context) dlVar.d;
                    String string = i3 > 0 ? context.getString(R.string.connect_contacts_permission_granted_title) : context.getString(R.string.connect_contacts_empty_permission_granted_title);
                    ax5Var.i = 1;
                    if (addVar.emit(string, ax5Var) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof ex5) {
                    ex5Var = (ex5) continuation;
                    int i4 = ex5Var.i;
                    if ((i4 & Level.ALL_INT) != 0) {
                        ex5Var.i = i4 - Level.ALL_INT;
                    } else {
                        ex5Var = new ex5(this, continuation);
                    }
                } else {
                    ex5Var = new ex5(this, continuation);
                }
                Object obj3 = ex5Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i5 = ex5Var.i;
                if (i5 == 0) {
                    hzg.W(obj3);
                    int i6 = ((gy5) obj).b;
                    Context context2 = (Context) dlVar.d;
                    String string2 = i6 > 0 ? context2.getString(R.string.connect_contacts_permission_granted_description) : context2.getString(R.string.connect_contacts_empty_permission_granted_description);
                    ex5Var.i = 1;
                    if (addVar.emit(string2, ex5Var) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i5 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            default:
                if (continuation instanceof mx5) {
                    mx5Var = (mx5) continuation;
                    int i7 = mx5Var.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        mx5Var.i = i7 - Level.ALL_INT;
                    } else {
                        mx5Var = new mx5(this, continuation);
                    }
                } else {
                    mx5Var = new mx5(this, continuation);
                }
                Object obj4 = mx5Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i8 = mx5Var.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    px5 px5Var = ((gy5) obj).d;
                    if (px5Var.equals(elv.e)) {
                        penVarN = dlVar.m();
                    } else if (px5Var.equals(gjk.e)) {
                        penVarN = dlVar.o();
                    } else if (px5Var.equals(fb20.e)) {
                        penVarN = dlVar.n();
                    }
                    mx5Var.i = 1;
                    if (addVar.emit(penVarN, mx5Var) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
        }
    }
}

package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.byot.ui.CustomRouteEditorActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zd7 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;
    public final /* synthetic */ CustomRouteEditorActivity d;

    public /* synthetic */ zd7(Object obj, CustomRouteEditorActivity customRouteEditorActivity, byte b) {
        this.b = b;
        this.c = (ycd) obj;
        this.d = customRouteEditorActivity;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        wd7 wd7Var;
        ae7 ae7Var;
        byte b = this.b;
        CustomRouteEditorActivity customRouteEditorActivity = this.d;
        ycd ycdVar = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof wd7) {
                    wd7Var = (wd7) continuation;
                    int i = wd7Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        wd7Var.i = i - Level.ALL_INT;
                    } else {
                        wd7Var = new wd7(this, continuation);
                    }
                } else {
                    wd7Var = new wd7(this, continuation);
                }
                Object obj = wd7Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = wd7Var.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    yd7 yd7Var = new yd7(addVar, customRouteEditorActivity, (byte) 0);
                    wd7Var.i = 1;
                    if (ycdVar.collect(yd7Var, wd7Var) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                if (continuation instanceof ae7) {
                    ae7Var = (ae7) continuation;
                    int i3 = ae7Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        ae7Var.i = i3 - Level.ALL_INT;
                    } else {
                        ae7Var = new ae7(this, continuation);
                    }
                } else {
                    ae7Var = new ae7(this, continuation);
                }
                Object obj2 = ae7Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = ae7Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    yd7 yd7Var2 = new yd7(addVar, customRouteEditorActivity, b2);
                    ae7Var.i = 1;
                    if (ycdVar.collect(yd7Var2, ae7Var) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
        }
    }
}

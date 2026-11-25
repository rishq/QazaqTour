package defpackage;

import android.content.res.Resources;
import ch.qos.logback.classic.Level;
import java.text.NumberFormat;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pod implements add {
    public final /* synthetic */ add b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ pn3 d;
    public final /* synthetic */ int e;

    public pod(add addVar, Function1 function1, pn3 pn3Var, int i) {
        this.b = addVar;
        this.c = function1;
        this.d = pn3Var;
        this.e = i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        ood oodVar;
        String str;
        if (continuation instanceof ood) {
            oodVar = (ood) continuation;
            int i = oodVar.i;
            if ((i & Level.ALL_INT) != 0) {
                oodVar.i = i - Level.ALL_INT;
            } else {
                oodVar = new ood(this, continuation);
            }
        } else {
            oodVar = new ood(this, continuation);
        }
        Object obj2 = oodVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = oodVar.i;
        if (i2 == 0) {
            hzg.W(obj2);
            Integer num = (Integer) this.c.invoke((znd) obj);
            Resources resources = this.d.a.getResources();
            if (num != null) {
                str = NumberFormat.getInstance().format(num);
                str.getClass();
            } else {
                str = "";
            }
            String string = resources.getString(this.e, str);
            oodVar.i = 1;
            if (this.b.emit(string, oodVar) == vo6Var) {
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
    }
}

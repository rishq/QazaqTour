package defpackage;

import android.content.Context;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.os.VibrationEffect;
import android.os.Vibrator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ksn implements add {
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function2 e;
    public final /* synthetic */ Function0 f;
    public final /* synthetic */ Function0 g;
    public final /* synthetic */ Function0 h;
    public final /* synthetic */ htn i;
    public final /* synthetic */ Context j;

    public ksn(Function1 function1, Function1 function2, Function0 function0, Function2 function3, Function0 function4, Function0 function5, Function0 function6, htn htnVar, Context context) {
        this.b = function1;
        this.c = function2;
        this.d = function0;
        this.e = function3;
        this.f = function4;
        this.g = function5;
        this.h = function6;
        this.i = htnVar;
        this.j = context;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        yqn yqnVar = (yqn) obj;
        if (yqnVar != null) {
            if (yqnVar instanceof sqn) {
                this.b.invoke(((sqn) yqnVar).a);
            } else if (yqnVar instanceof xqn) {
                this.c.invoke(new v30(((xqn) yqnVar).a));
            } else if (yqnVar instanceof tqn) {
                this.d.invoke();
            } else if (yqnVar instanceof uqn) {
                uqn uqnVar = (uqn) yqnVar;
                this.e.invoke(new mon(uqnVar.a), new Long(uqnVar.b));
            } else if (yqnVar instanceof vqn) {
                this.f.invoke();
            } else if (yqnVar instanceof wqn) {
                this.g.invoke();
                this.h.invoke();
            } else if (yqnVar instanceof rqn) {
                htn htnVar = this.i;
                Context context = this.j;
                context.getClass();
                try {
                    Ringtone ringtone = RingtoneManager.getRingtone(context, RingtoneManager.getDefaultUri(2));
                    pn3 pn3Var = htnVar.v;
                    VibrationEffect vibrationEffect = htnVar.A;
                    pn3Var.getClass();
                    vibrationEffect.getClass();
                    Vibrator vibrator = (Vibrator) pn3Var.a.getSystemService(Vibrator.class);
                    if (vibrator != null) {
                        vibrator.vibrate(vibrationEffect);
                    }
                    ringtone.play();
                } catch (Exception e) {
                    tfj.h(htnVar.g.a(), "ObservationPageViewModel", "Error playing ringtone: " + e, null, null, null, 28);
                }
            }
            return Unit.a;
        }
        k530.a();
        return null;
    }
}

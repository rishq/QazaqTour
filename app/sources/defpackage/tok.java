package defpackage;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tok extends s7j {
    public final MeasurementManager a;

    public tok(Context context) {
        context.getClass();
        Object systemService = context.getSystemService((Class<Object>) vgk.g());
        systemService.getClass();
        MeasurementManager measurementManagerA = vgk.a(systemService);
        measurementManagerA.getClass();
        this.a = measurementManagerA;
    }

    public Object W(Continuation<? super Integer> continuation) {
        d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        this.a.getMeasurementApiStatus(new lz1((byte) 1), new bl6(d74Var));
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    public Object X(Uri uri, InputEvent inputEvent, Continuation<? super Unit> continuation) {
        d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        this.a.registerSource(uri, inputEvent, new lz1((byte) 1), new bl6(d74Var));
        Object objO = d74Var.o();
        return objO == vo6.COROUTINE_SUSPENDED ? objO : Unit.a;
    }

    public Object Y(Uri uri, Continuation<? super Unit> continuation) {
        d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        this.a.registerTrigger(uri, new lz1((byte) 1), new bl6(d74Var));
        Object objO = d74Var.o();
        return objO == vo6.COROUTINE_SUSPENDED ? objO : Unit.a;
    }
}

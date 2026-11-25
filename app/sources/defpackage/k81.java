package defpackage;

import android.os.Handler;
import android.os.Looper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k81 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ bwq i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k81(bwq bwqVar, byte b) {
        super(1);
        this.h = b;
        this.i = bwqVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        bwq bwqVar = this.i;
        switch (b) {
            case 0:
                guh guhVarT = ((guh) obj).T();
                guhVarT.getClass();
                bwqVar.p(guhVarT);
                break;
            case 1:
                uug uugVar = (uug) obj;
                long j = uugVar.a;
                bwqVar.m41setPopupContentSizefhxjrPA(uugVar);
                bwqVar.q();
                break;
            default:
                Function0 function0 = (Function0) obj;
                Handler handler = bwqVar.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    function0.invoke();
                } else {
                    Handler handler2 = bwqVar.getHandler();
                    if (handler2 != null) {
                        handler2.post(new k31(function0, (byte) 7));
                    }
                }
                break;
        }
        return Unit.a;
    }
}

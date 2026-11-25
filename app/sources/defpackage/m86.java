package defpackage;

import android.os.Handler;
import android.os.Looper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m86 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ n86 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m86(n86 n86Var, byte b) {
        super(1);
        this.h = b;
        this.i = n86Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        n86 n86Var = this.i;
        switch (b) {
            case 0:
                Function0 function0 = (Function0) obj;
                if (Intrinsics.f(Looper.myLooper(), Looper.getMainLooper())) {
                    function0.invoke();
                } else {
                    Handler handler = n86Var.c;
                    if (handler == null) {
                        handler = new Handler(Looper.getMainLooper());
                        n86Var.c = handler;
                    }
                    handler.post(new k31(function0, (byte) 3));
                }
                break;
            default:
                n86Var.e = true;
                break;
        }
        return Unit.a;
    }
}

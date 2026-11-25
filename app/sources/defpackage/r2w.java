package defpackage;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r2w implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ fyv c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ r2w(fyv fyvVar, Function1 function1, byte b) {
        this.b = b;
        this.c = fyvVar;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function1 function1 = this.d;
        fyv fyvVar = this.c;
        Bitmap bitmap = (Bitmap) obj;
        switch (b) {
            case 0:
                bitmap.getClass();
                if (fyvVar != null) {
                    function1.invoke(new h2w(fyvVar, bitmap));
                }
                break;
            default:
                bitmap.getClass();
                if (fyvVar != null) {
                    function1.invoke(new h2w(fyvVar, bitmap));
                }
                break;
        }
        return Unit.a;
    }
}

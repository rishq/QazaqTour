package defpackage;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class uwk implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function2 c;
    public final /* synthetic */ int d;

    public /* synthetic */ uwk(Function2 function2, int i, byte b) {
        this.b = b;
        this.c = function2;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        int i = this.d;
        Function2 function2 = this.c;
        Bitmap bitmap = (Bitmap) obj;
        switch (b) {
            case 0:
                bitmap.getClass();
                function2.invoke(bitmap, Integer.valueOf(i));
                break;
            default:
                bitmap.getClass();
                function2.invoke(bitmap, Integer.valueOf(i));
                break;
        }
        return Unit.a;
    }
}

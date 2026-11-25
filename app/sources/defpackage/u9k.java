package defpackage;

import android.content.Context;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u9k extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ x9k i;
    public final /* synthetic */ String j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u9k(x9k x9kVar, String str, byte b) {
        super(1);
        this.h = b;
        this.i = x9kVar;
        this.j = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        String str = this.j;
        x9k x9kVar = this.i;
        switch (b) {
            case 0:
                Context context = (Context) obj;
                context.getClass();
                cuu cuuVar = new cuu(context);
                x9kVar.a.createPlugin(new ljq(str, new ztu(cuuVar)));
                return cuuVar;
            default:
                ((gj9) obj).getClass();
                return new wx2(x9kVar, str, (byte) 10);
        }
    }
}

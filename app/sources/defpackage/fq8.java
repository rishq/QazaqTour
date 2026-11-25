package defpackage;

import io.ktor.client.plugins.DefaultRequest;
import io.ktor.client.plugins.DefaultRequestKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fq8 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ fq8(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                return DefaultRequestKt.defaultRequest$lambda$0(function1, (DefaultRequest.DefaultRequestBuilder) obj);
            case 1:
                return new ft9((gt9) obj, function1);
            case 2:
                wpw wpwVar = (wpw) function1.invoke((bqw) obj);
                synchronized (cqw.c) {
                    cqw.d = cqw.d.n(wpwVar.g());
                    Unit unit = Unit.a;
                }
                return wpwVar;
            default:
                Long l = (Long) obj;
                l.getClass();
                return function1.invoke(l);
        }
    }
}

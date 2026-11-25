package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jws implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ uws d;

    public /* synthetic */ jws(Function1 function1, uws uwsVar, byte b) {
        this.b = b;
        this.c = function1;
        this.d = uwsVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        uws uwsVar = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(uwsVar);
                break;
            case 1:
                function1.invoke(Long.valueOf(uwsVar.b));
                break;
            case 2:
                function1.invoke(Long.valueOf(uwsVar.b));
                break;
            case 3:
                function1.invoke(new hlo(new imo(uwsVar.b)));
                break;
            case 4:
                function1.invoke(new hlo(new emo(uwsVar.b)));
                break;
            case 5:
                function1.invoke(new imo(uwsVar.b));
                break;
            default:
                function1.invoke(new emo(uwsVar.b));
                break;
        }
        return Unit.a;
    }
}

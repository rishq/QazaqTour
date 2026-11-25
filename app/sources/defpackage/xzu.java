package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xzu implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ fqw d;

    public /* synthetic */ xzu(Function1 function1, fqw fqwVar, byte b) {
        this.b = b;
        this.c = function1;
        this.d = fqwVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        fqw fqwVar = this.d;
        Function1 function1 = this.c;
        Float f = (Float) obj;
        switch (b) {
            case 0:
                function1.invoke(Float.valueOf(f.floatValue() / fqwVar.g()));
                break;
            default:
                fqwVar.h(f.floatValue());
                function1.invoke(f);
                break;
        }
        return Unit.a;
    }
}

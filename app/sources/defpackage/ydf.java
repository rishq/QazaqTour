package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ydf implements Function0 {
    public final /* synthetic */ Function2 b;
    public final /* synthetic */ zff c;
    public final /* synthetic */ int d;
    public final /* synthetic */ uhl e;

    public ydf(Function2 function2, zff zffVar, int i, uhl uhlVar) {
        this.b = function2;
        this.c = zffVar;
        this.d = i;
        this.e = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.b.invoke(Long.valueOf(this.c.a), Integer.valueOf(this.d));
        uhl uhlVar = this.e;
        uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
        return Unit.a;
    }
}

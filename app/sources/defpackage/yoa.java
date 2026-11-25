package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yoa extends unh implements Function1 {
    public final /* synthetic */ boolean h;
    public final /* synthetic */ Function0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yoa(boolean z, Function0 function0) {
        super(1);
        this.h = z;
        this.i = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((rdt) obj).f(!this.h && ((Boolean) this.i.invoke()).booleanValue());
        return Unit.a;
    }
}

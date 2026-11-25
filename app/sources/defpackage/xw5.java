package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xw5 implements Function1 {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ s5w c;

    public xw5(boolean z, s5w s5wVar) {
        this.b = z;
        this.c = s5wVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p7b p7bVar = (p7b) obj;
        p7bVar.getClass();
        p7bVar.f(this.b ? ai0.MapPoiFocus : qej.W(this.c.a()));
        return Unit.a;
    }
}

package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gbg implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ els c;

    public /* synthetic */ gbg(els elsVar, byte b) {
        this.b = b;
        this.c = elsVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        els elsVar = this.c;
        switch (b) {
            case 0:
                Object obj2 = elsVar.b;
                if (obj2 != null) {
                    ((au8) obj2).a.set(null);
                    return Unit.a;
                }
                Intrinsics.l("delegatingCallback");
                throw null;
            default:
                Object obj3 = elsVar.b;
                if (obj3 != null) {
                    ((uiq) obj3).d.set(true);
                    return Unit.a;
                }
                Intrinsics.l("listener");
                throw null;
        }
    }
}

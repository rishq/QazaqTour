package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ly9 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ ly9(Function0 function0, byte b) {
        this.b = b;
        this.c = function0;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        Function0 function0 = this.c;
        switch (b) {
            case 0:
                if (Intrinsics.f((oy9) obj, oy9.a)) {
                    function0.invoke();
                    return Unit.a;
                }
                k530.a();
                return null;
            case 1:
                ((Boolean) obj).booleanValue();
                function0.invoke();
                return Unit.a;
            case 2:
                ((Number) obj).floatValue();
                function0.invoke();
                return Unit.a;
            case 3:
                if (Intrinsics.f((irn) obj, irn.a)) {
                    function0.invoke();
                    return Unit.a;
                }
                k530.a();
                return null;
            case 4:
                ((Boolean) obj).booleanValue();
                function0.invoke();
                return Unit.a;
            default:
                if (Intrinsics.f((kol) obj, zu00.a)) {
                    function0.invoke();
                }
                return Unit.a;
        }
    }
}

package com.qazaqtour.qazaqtour.track.util;

import defpackage.add;
import defpackage.b4e;
import defpackage.i4e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
public final class SimpleRecorderContentUseCase$sam$kotlinx_coroutines_flow_FlowCollector$0 implements add, i4e {
    private final /* synthetic */ Function2 function;

    public SimpleRecorderContentUseCase$sam$kotlinx_coroutines_flow_FlowCollector$0(Function2 function2) {
        function2.getClass();
        this.function = function2;
    }

    @Override // defpackage.add
    public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return this.function.invoke(obj, continuation);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof add) && (obj instanceof i4e)) {
            return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}

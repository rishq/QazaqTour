package com.braze.ui.actions.brazeactions.steps;

import defpackage.unh;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
public final class StepData$secondArg$2 extends unh implements Function0<Object> {
    final /* synthetic */ StepData this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepData$secondArg$2(StepData stepData) {
        super(0);
        this.this$0 = stepData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.this$0.getArg$android_sdk_ui_release(1);
    }
}

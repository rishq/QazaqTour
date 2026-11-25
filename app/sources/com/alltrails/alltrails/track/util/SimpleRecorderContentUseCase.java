package com.alltrails.alltrails.track.util;

import defpackage.vo6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\u0007\u001a\u00020\b2\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nH\u0086B¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/alltrails/alltrails/track/util/SimpleRecorderContentUseCase;", "", "recorderContentManager", "Lcom/alltrails/alltrails/track/util/SimpleRecorderContentManager;", "<init>", "(Lcom/alltrails/alltrails/track/util/SimpleRecorderContentManager;)V", "Ljavax/inject/Inject;", "invoke", "", "collector", "Lkotlin/Function2;", "Lcom/alltrails/alltrails/track/util/SimpleRecorderContent;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SimpleRecorderContentUseCase {
    private final SimpleRecorderContentManager recorderContentManager;

    public SimpleRecorderContentUseCase(SimpleRecorderContentManager simpleRecorderContentManager) {
        simpleRecorderContentManager.getClass();
        this.recorderContentManager = simpleRecorderContentManager;
    }

    public final Object invoke(Function2<? super SimpleRecorderContent, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objCollect = this.recorderContentManager.getSimpleRecorderContentFlow().collect(new SimpleRecorderContentUseCase$sam$kotlinx_coroutines_flow_FlowCollector$0(function2), continuation);
        return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
    }
}

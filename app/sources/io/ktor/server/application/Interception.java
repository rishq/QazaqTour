package io.ktor.server.application;

import io.ktor.util.pipeline.Pipeline;
import io.ktor.util.pipeline.PipelinePhase;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR/\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\b0\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lio/ktor/server/application/Interception;", "", "T", "Lio/ktor/util/pipeline/PipelinePhase;", "phase", "Lkotlin/Function1;", "Lio/ktor/util/pipeline/Pipeline;", "Lio/ktor/server/application/PipelineCall;", "", "action", "<init>", "(Lio/ktor/util/pipeline/PipelinePhase;Lkotlin/jvm/functions/Function1;)V", "Lio/ktor/util/pipeline/PipelinePhase;", "getPhase", "()Lio/ktor/util/pipeline/PipelinePhase;", "Lkotlin/jvm/functions/Function1;", "getAction", "()Lkotlin/jvm/functions/Function1;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Interception<T> {
    private final Function1<Pipeline<T, PipelineCall>, Unit> action;
    private final PipelinePhase phase;

    /* JADX WARN: Multi-variable type inference failed */
    public Interception(PipelinePhase pipelinePhase, Function1<? super Pipeline<T, PipelineCall>, Unit> function1) {
        pipelinePhase.getClass();
        function1.getClass();
        this.phase = pipelinePhase;
        this.action = function1;
    }

    public final Function1<Pipeline<T, PipelineCall>, Unit> getAction() {
        return this.action;
    }

    public final PipelinePhase getPhase() {
        return this.phase;
    }
}

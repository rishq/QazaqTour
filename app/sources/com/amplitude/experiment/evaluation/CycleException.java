package com.amplitude.experiment.evaluation;

import java.util.LinkedHashSet;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lcom/amplitude/experiment/evaluation/CycleException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CycleException extends RuntimeException {
    public final LinkedHashSet b;

    public CycleException(LinkedHashSet linkedHashSet) {
        this.b = linkedHashSet;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Detected a cycle between flags " + this.b;
    }
}

package com.userleap;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/userleap/ReplaySessionRecordingFormat;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "SCREENSHOT", "WIREFRAME", "userleap_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum ReplaySessionRecordingFormat {
    SCREENSHOT(0),
    WIREFRAME(1);

    private final int value;

    ReplaySessionRecordingFormat(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}

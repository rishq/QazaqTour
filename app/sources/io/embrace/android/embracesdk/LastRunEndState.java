package io.embrace.android.embracesdk;

import defpackage.ln1;
import defpackage.wra;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lio/embrace/android/embracesdk/LastRunEndState;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "INVALID", "CRASH", "CLEAN_EXIT", "embrace-android-api"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum LastRunEndState {
    INVALID(0),
    CRASH(1),
    CLEAN_EXIT(2);

    private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
    private final int value;

    LastRunEndState(int i) {
        this.value = i;
    }

    public static wra getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}

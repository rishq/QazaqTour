package io.ktor.client.plugins.cache;

import defpackage.ln1;
import defpackage.wra;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lio/ktor/client/plugins/cache/ValidateStatus;", "", "<init>", "(Ljava/lang/String;I)V", "ShouldValidate", "ShouldNotValidate", "ShouldWarn", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ValidateStatus {
    ShouldValidate,
    ShouldNotValidate,
    ShouldWarn;

    private static final /* synthetic */ wra $ENTRIES = ln1.O(values());

    public static wra getEntries() {
        return $ENTRIES;
    }
}

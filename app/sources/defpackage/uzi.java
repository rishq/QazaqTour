package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uzi {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof uzi);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + d6e.a(0, d6e.a(Level.TRACE_INT, Integer.hashCode(0) * 31, 31), 31);
    }

    public final String toString() {
        return "LoadControlViewState(minBufferMs=0, maxBufferMs=5000, bufferForPlaybackMs=0, bufferForPlaybackAfterRebufferMs=0)";
    }
}

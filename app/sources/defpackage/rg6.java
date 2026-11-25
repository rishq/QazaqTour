package defpackage;

import java.time.Instant;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class rg6 {
    public final Instant a() {
        if (this instanceof ng6) {
            return ((ng6) this).c;
        }
        if (this instanceof mg6) {
            return ((mg6) this).c;
        }
        y.c("LoadConfig.List", "Unsupported ContentLoadResult type, please implement getItemUpdatedAt", true);
        return Instant.MIN;
    }
}

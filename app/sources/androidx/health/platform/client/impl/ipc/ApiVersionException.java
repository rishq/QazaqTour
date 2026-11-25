package androidx.health.platform.client.impl.ipc;

import defpackage.d6e;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class ApiVersionException extends ExecutionException {
    public ApiVersionException(int i, int i2) {
        super(d6e.l("Version requirements for calling the method was not met, remoteVersion: ", i, i2, ", minVersion: "));
    }
}

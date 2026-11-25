package defpackage;

import java.io.Closeable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l0b extends io6 implements Closeable, AutoCloseable {
    public static final k0b Key = new k0b(io6.Key, new j0b(0));

    public abstract Executor getExecutor();
}

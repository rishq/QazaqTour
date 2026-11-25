package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class dm30 {
    public static final m0b a;

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new s6c((byte) 3));
        executorServiceNewSingleThreadExecutor.getClass();
        a = new m0b(executorServiceNewSingleThreadExecutor);
    }
}

package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface d3s {
    void a(CancellationException cancellationException);

    Object d(lwx lwxVar);

    boolean isEmpty();

    lm3 iterator();

    m930 k();

    m930 l();

    Object n();

    Object receive(Continuation continuation);
}

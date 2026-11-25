package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.a;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e5n extends a implements m7h {
    public static final e5n b = new e5n(hct.j);

    @Override // defpackage.m7h
    public final Sequence c() {
        return iaa.a;
    }

    @Override // defpackage.m7h
    public final ij9 e(boolean z, boolean z2, Function1 function1) {
        return f5n.b;
    }

    @Override // defpackage.m7h
    public final CancellationException f() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.m7h
    public final boolean isActive() {
        return true;
    }

    @Override // defpackage.m7h
    public final boolean isCancelled() {
        return false;
    }

    @Override // defpackage.m7h
    public final boolean isCompleted() {
        return false;
    }

    @Override // defpackage.m7h
    public final ij9 m(Function1 function1) {
        return f5n.b;
    }

    @Override // defpackage.m7h
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.m7h
    public final Object w(Continuation continuation) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.m7h
    public final sk4 y(u7h u7hVar) {
        return f5n.b;
    }

    @Override // defpackage.m7h
    public final void a(CancellationException cancellationException) {
    }
}

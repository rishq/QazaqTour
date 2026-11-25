package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n0n {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ o0n c;

    public n0n(o0n o0nVar, ml8 ml8Var, Executor executor) {
        this.c = o0nVar;
        this.a = new WeakReference(ml8Var);
        this.b = executor;
    }
}

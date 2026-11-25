package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class lwx extends yk6 implements j4e {
    private final int arity;

    public lwx(int i, Continuation continuation) {
        super(continuation);
        this.arity = i;
    }

    @Override // defpackage.j4e
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.x23
    public String toString() {
        return getCompletion() == null ? tos.a.j(this) : super.toString();
    }
}

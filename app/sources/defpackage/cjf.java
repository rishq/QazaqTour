package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cjf extends yk6 {
    public bge h;
    public List i;
    public List j;
    public /* synthetic */ Object k;
    public final /* synthetic */ skd l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cjf(skd skdVar, Continuation continuation) {
        super(continuation);
        this.l = skdVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.t(null, this);
    }
}

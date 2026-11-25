package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t4b extends yk6 {
    public ArrayList h;
    public ArrayList i;
    public String j;
    public int k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ z8 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4b(z8 z8Var, Continuation continuation) {
        super(continuation);
        this.n = z8Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.d(null, this);
    }
}

package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mv extends yk6 {
    public ArrayList h;
    public pau i;
    public kbu j;
    public Object k;
    public Object l;
    public uv m;
    public e67 n;
    public h67 o;
    public /* synthetic */ Object p;
    public final /* synthetic */ uv q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mv(uv uvVar, yk6 yk6Var) {
        super(yk6Var);
        this.q = uvVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Level.ALL_INT;
        return this.q.a(null, null, null, this);
    }
}

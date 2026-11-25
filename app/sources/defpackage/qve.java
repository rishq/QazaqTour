package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qve extends yk6 {
    public List h;
    public ur7 i;
    public b1u j;
    public w0u k;
    public int l;
    public int m;
    public /* synthetic */ Object n;
    public final /* synthetic */ anc o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qve(anc ancVar, yk6 yk6Var) {
        super(yk6Var);
        this.o = ancVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.b(null, null, null, 0, 0, null, this);
    }
}

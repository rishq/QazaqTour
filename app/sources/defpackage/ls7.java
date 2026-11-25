package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ls7 extends yk6 {
    public fcv h;
    public br7 i;
    public List j;
    public int k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ at7 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls7(at7 at7Var, yk6 yk6Var) {
        super(yk6Var);
        this.n = at7Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.e(null, 0, null, null, this);
    }
}

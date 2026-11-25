package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x0c extends yk6 {
    public upb h;
    public wc5 i;
    public ArrayList j;
    public vrb k;
    public wrb l;
    public /* synthetic */ Object m;
    public final /* synthetic */ q3c n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0c(q3c q3cVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = q3cVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.J6(null, false, null, this);
    }
}

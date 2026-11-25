package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bf7 extends yk6 {
    public List h;
    public List i;
    public t1u j;
    public pau k;
    public e6x l;
    public Object m;
    public ArrayList n;
    public long o;
    public boolean p;
    public boolean q;
    public /* synthetic */ Object r;
    public final /* synthetic */ cf7 s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf7(cf7 cf7Var, yk6 yk6Var) {
        super(yk6Var);
        this.s = cf7Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.r = obj;
        this.t |= Level.ALL_INT;
        return this.s.m(null, null, null, null, 0L, false, this);
    }
}

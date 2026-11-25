package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rfc extends yk6 {
    public Function2 h;
    public Collection i;
    public Iterator j;
    public ko1 k;
    public Collection l;
    public Iterator m;
    public Collection n;
    public bpy o;
    public evg p;
    public boolean q;
    public /* synthetic */ Object r;
    public final /* synthetic */ evg s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rfc(evg evgVar, yk6 yk6Var) {
        super(yk6Var);
        this.s = evgVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.r = obj;
        this.t |= Level.ALL_INT;
        return this.s.K(false, null, this);
    }
}

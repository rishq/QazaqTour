package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vby extends yk6 {
    public hcy h;
    public List i;
    public List j;
    public h1r k;
    public x8g l;
    public bpy m;
    public gby n;
    public List o;
    public /* synthetic */ Object p;
    public final /* synthetic */ zxm q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vby(zxm zxmVar, yk6 yk6Var) {
        super(yk6Var);
        this.q = zxmVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Level.ALL_INT;
        return this.q.j(null, this);
    }
}

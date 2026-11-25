package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jlv extends yk6 {
    public nso h;
    public ArrayList i;
    public ArrayList j;
    public Object k;
    public Object l;
    public Object m;
    public Object n;
    public Object o;
    public ArrayList p;
    public boolean q;
    public int r;
    public int s;
    public int t;
    public /* synthetic */ Object u;
    public final /* synthetic */ llv v;
    public int w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jlv(llv llvVar, yk6 yk6Var) {
        super(yk6Var);
        this.v = llvVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.u = obj;
        this.w |= Level.ALL_INT;
        return this.v.b(null, this);
    }
}

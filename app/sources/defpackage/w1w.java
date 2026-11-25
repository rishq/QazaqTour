package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w1w extends yk6 {
    public b40 h;
    public ne1 i;
    public m27 j;
    public k84 k;
    public List l;
    public t4i m;
    public ArrayList n;
    public tfg o;
    public tfg p;
    public tfg q;
    public oyk r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public /* synthetic */ Object x;
    public final /* synthetic */ x1w y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1w(x1w x1wVar, yk6 yk6Var) {
        super(yk6Var);
        this.y = x1wVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.x = obj;
        this.z |= Level.ALL_INT;
        return this.y.a(null, null, null, null, false, false, null, null, null, this);
    }
}

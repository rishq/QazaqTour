package defpackage;

import android.app.Activity;
import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kgq extends yk6 {
    public String h;
    public y2r i;
    public cn40 j;
    public Activity k;
    public /* synthetic */ Object l;
    public final /* synthetic */ mgq m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kgq(mgq mgqVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = mgqVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.l(null, null, null, null, this);
    }
}

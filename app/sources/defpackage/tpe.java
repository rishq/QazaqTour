package defpackage;

import android.location.Location;
import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tpe extends yk6 {
    public double h;
    public Location i;
    public String j;
    public rje k;
    public /* synthetic */ Object l;
    public final /* synthetic */ rt60 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tpe(rt60 rt60Var, yk6 yk6Var) {
        super(yk6Var);
        this.m = rt60Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.s(0.0d, null, this);
    }
}

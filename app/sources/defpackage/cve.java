package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cve extends yk6 {
    public List h;
    public vr7 i;
    public int j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ mpd m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cve(mpd mpdVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = mpdVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.w(0, this, null, null);
    }
}

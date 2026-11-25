package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class szf extends yk6 {
    public String h;
    public yob i;
    public String j;
    public es0 k;
    public List l;
    public String m;
    public y3v n;
    public boolean o;
    public boolean p;
    public int q;
    public /* synthetic */ Object r;
    public final /* synthetic */ vzf s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public szf(vzf vzfVar, yk6 yk6Var) {
        super(yk6Var);
        this.s = vzfVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.r = obj;
        this.t |= Level.ALL_INT;
        return this.s.B6(null, null, false, null, 0, null, false, null, this);
    }
}

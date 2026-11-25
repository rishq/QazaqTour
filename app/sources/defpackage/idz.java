package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.track.util.SimpleRecorderContent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class idz extends yk6 {
    public SimpleRecorderContent h;
    public odz i;
    public /* synthetic */ Object j;
    public final /* synthetic */ odz k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public idz(odz odzVar, yk6 yk6Var) {
        super(yk6Var);
        this.k = odzVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Level.ALL_INT;
        return this.k.g(null, this);
    }
}

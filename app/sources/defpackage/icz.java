package defpackage;

import android.location.Location;
import ch.qos.logback.classic.Level;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class icz extends yk6 {
    public Location h;
    public Iterator i;
    public long j;
    public /* synthetic */ Object k;
    public final /* synthetic */ pcz l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public icz(pcz pczVar, Continuation continuation) {
        super(continuation);
        this.l = pczVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.v(null, this);
    }
}

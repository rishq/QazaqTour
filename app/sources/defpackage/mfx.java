package defpackage;

import ch.qos.logback.classic.Level;
import com.mapbox.maps.OfflineManager;
import com.mapbox.maps.StylePack;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mfx extends yk6 {
    public OfflineManager h;
    public Collection i;
    public Iterator j;
    public StylePack k;
    public Collection l;
    public int m;
    public /* synthetic */ Object n;
    public final /* synthetic */ igu o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mfx(igu iguVar, yk6 yk6Var) {
        super(yk6Var);
        this.o = iguVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.g(this);
    }
}

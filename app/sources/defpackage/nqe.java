package defpackage;

import ch.qos.logback.classic.Level;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapboxMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nqe extends yk6 {
    public List h;
    public CameraOptions i;
    public aaj j;
    public MapboxMap k;
    public /* synthetic */ Object l;
    public final /* synthetic */ oqe m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nqe(oqe oqeVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = oqeVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.a(null, null, null, this);
    }
}

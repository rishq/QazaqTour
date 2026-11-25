package defpackage;

import ch.qos.logback.classic.Level;
import com.mapbox.maps.MapView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vex extends yk6 {
    public MapView h;
    public String i;
    public List j;
    public ofy k;
    public /* synthetic */ Object l;
    public int m;

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.m |= Level.ALL_INT;
        return yex.b(null, null, null, null, this);
    }
}

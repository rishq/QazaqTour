package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yuj extends yk6 {
    public List h;
    public qlo i;
    public /* synthetic */ Object j;
    public final /* synthetic */ MapDisplayFragment k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yuj(MapDisplayFragment mapDisplayFragment, Continuation continuation) {
        super(continuation);
        this.k = mapDisplayFragment;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Level.ALL_INT;
        return this.k.getInitialExtrasOverlayTypes(this);
    }
}

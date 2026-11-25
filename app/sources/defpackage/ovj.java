package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ovj extends yk6 {
    public /* synthetic */ Object h;
    public final /* synthetic */ MapDisplayFragment i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ovj(MapDisplayFragment mapDisplayFragment, Continuation continuation) {
        super(continuation);
        this.i = mapDisplayFragment;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Level.ALL_INT;
        return this.i.waitForMapCameraIdle(this);
    }
}

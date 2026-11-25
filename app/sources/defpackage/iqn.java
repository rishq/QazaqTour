package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.observations.ui.workerscheduler.ObservationOfflineWorker;
import java.time.LocalDateTime;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class iqn extends yk6 {
    public LocalDateTime h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ObservationOfflineWorker j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iqn(ObservationOfflineWorker observationOfflineWorker, yk6 yk6Var) {
        super(yk6Var);
        this.j = observationOfflineWorker;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        return this.j.a(this);
    }
}

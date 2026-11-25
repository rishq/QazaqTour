package defpackage;

import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pbz implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pcz c;

    public /* synthetic */ pbz(pcz pczVar, byte b) {
        this.b = b;
        this.c = pczVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        pcz pczVar = this.c;
        switch (b) {
            case 0:
                return new ial(pczVar.k, pczVar.s, pczVar.b, pczVar.r, pczVar.t, pczVar.v);
            case 1:
                return new fcz(pczVar);
            default:
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = pczVar.Z.get();
                long j2 = jCurrentTimeMillis - j;
                v93 v93Var = pczVar.P;
                n2f n2fVar = (n2f) v93Var.s();
                tfj tfjVar = pczVar.t;
                StringBuilder sbP = fbu.p(jCurrentTimeMillis, "checkPointElapsedTime(): systemTime: ", ", lastPointReceivedTime: ");
                sbP.append(j);
                u.B(j2, ", elapsedMsSinceLastPoint: ", ", lastStatus: ", sbP);
                sbP.append(n2fVar);
                Continuation continuation = null;
                tfj.c(tfjVar, "TrackRecorder", sbP.toString(), null, 12);
                if (j > 0 && j2 > 90000 && n2fVar != n2f.WAITING) {
                    tfj.b(tfjVar, "TrackRecorder", d6e.j(j2, "Time since last point: ", " ms"), null, 12);
                    tcz tczVar = pczVar.x;
                    HashMap mapM = tczVar.d.m(pczVar.b);
                    LinkedHashMap linkedHashMapF = sjk.f(new Pair("since_last_point", String.valueOf(j2 / 1000)));
                    linkedHashMapF.putAll(mapM);
                    tczVar.c.a().l("TrackRecorderAnalyticsLogger", "Recorder_Point_Gap", linkedHashMapF, luv.b(pfj.a));
                    v93Var.g(n2f.NO_POINTS);
                    if (j2 > 600000) {
                        ln1.f0(pczVar.k, null, null, new wbz(pczVar, continuation, (byte) 0), 3);
                    }
                }
                if (pczVar.W.isActivelyRecording()) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    abz abzVar = pczVar.R;
                    if (abzVar != null && pczVar.l.updateTrackWithSystemTime(abzVar, jCurrentTimeMillis2)) {
                        pczVar.d();
                    }
                }
                return Unit.a;
        }
    }
}

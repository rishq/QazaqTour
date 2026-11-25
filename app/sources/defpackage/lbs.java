package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailFragment;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lbs implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecordingDetailFragment c;

    public /* synthetic */ lbs(RecordingDetailFragment recordingDetailFragment, byte b) {
        this.b = b;
        this.c = recordingDetailFragment;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(Pair pair, Continuation continuation) {
        obs obsVar;
        if (continuation instanceof obs) {
            obsVar = (obs) continuation;
            int i = obsVar.j;
            if ((i & Level.ALL_INT) != 0) {
                obsVar.j = i - Level.ALL_INT;
            } else {
                obsVar = new obs(this, continuation);
            }
        } else {
            obsVar = new obs(this, continuation);
        }
        Object obj = obsVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = obsVar.j;
        RecordingDetailFragment recordingDetailFragment = this.c;
        if (i2 == 0) {
            hzg.W(obj);
            boolean zBooleanValue = ((Boolean) pair.b).booleanValue();
            i1r i1rVar = (i1r) pair.c;
            e6x e6xVar = recordingDetailFragment.K;
            ibs ibsVar = new ibs(i1rVar, zBooleanValue);
            e6xVar.getClass();
            e6xVar.m(null, ibsVar);
            if (zBooleanValue) {
                long durationMillis = c39.LONG.getDurationMillis();
                obsVar.j = 1;
                if (cn1.I(durationMillis, obsVar) == vo6Var) {
                    return vo6Var;
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        cv5 cv5Var = RecordingDetailFragment.P;
        recordingDetailFragment.d0().B6();
        return Unit.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a0, code lost:
    
        if ((r12 instanceof defpackage.ycs) != false) goto L46;
     */
    @Override // defpackage.add
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lbs.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

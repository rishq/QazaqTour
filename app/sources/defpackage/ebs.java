package defpackage;

import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ebs implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecordingDetailFragment c;
    public final /* synthetic */ w5x d;

    public /* synthetic */ ebs(uhl uhlVar, RecordingDetailFragment recordingDetailFragment) {
        this.b = (byte) 3;
        this.d = uhlVar;
        this.c = recordingDetailFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        RecordingDetailFragment recordingDetailFragment = this.c;
        w5x w5xVar = this.d;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                cv5 cv5Var = RecordingDetailFragment.P;
                wce wceVar = (wce) rk5Var;
                if (!wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar.w0();
                } else if (((i8y) w5xVar.getValue()).d) {
                    wceVar.F0(1123312146);
                    boolean zJ = wceVar.j(recordingDetailFragment);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new bbs(recordingDetailFragment, (byte) 4);
                        wceVar.R0(objO0);
                    }
                    chj.w((Function0) objO0, wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1123490892);
                    wceVar.w(false);
                }
                break;
            case 1:
                cv5 cv5Var2 = RecordingDetailFragment.P;
                wce wceVar2 = (wce) rk5Var;
                if (!wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar2.w0();
                } else if (((w6y) w5xVar.getValue()).b()) {
                    wceVar2.F0(-1496664046);
                    w6y w6yVar = (w6y) w5xVar.getValue();
                    boolean zJ2 = wceVar2.j(recordingDetailFragment);
                    Object objO1 = wceVar2.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new bbs(recordingDetailFragment, (byte) 8);
                        wceVar2.R0(objO1);
                    }
                    Function0 function0 = (Function0) objO1;
                    boolean zJ3 = wceVar2.j(recordingDetailFragment) | wceVar2.h(w5xVar);
                    Object objO2 = wceVar2.o0();
                    if (zJ3 || objO2 == pk5Var) {
                        objO2 = new ngr(recordingDetailFragment, w5xVar, (byte) 3);
                        wceVar2.R0(objO2);
                    }
                    zfj.s(w6yVar, function0, (Function0) objO2, wceVar2, 0);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(-1496005203);
                    wceVar2.w(false);
                }
                break;
            case 2:
                cv5 cv5Var3 = RecordingDetailFragment.P;
                wce wceVar3 = (wce) rk5Var;
                if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean z = ((ecs) w5xVar.getValue()).C;
                    boolean z2 = ((ecs) w5xVar.getValue()).B;
                    boolean zJ4 = wceVar3.j(recordingDetailFragment);
                    Object objO3 = wceVar3.o0();
                    if (zJ4 || objO3 == pk5Var) {
                        objO3 = new bbs(recordingDetailFragment, (byte) 5);
                        wceVar3.R0(objO3);
                    }
                    Function0 function1 = (Function0) objO3;
                    boolean zJ5 = wceVar3.j(recordingDetailFragment);
                    Object objO4 = wceVar3.o0();
                    if (zJ5 || objO4 == pk5Var) {
                        objO4 = new bbs(recordingDetailFragment, (byte) 6);
                        wceVar3.R0(objO4);
                    }
                    qri.l(0, wceVar3, null, function1, (Function0) objO4, z, z2);
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                cv5 cv5Var4 = RecordingDetailFragment.P;
                wce wceVar4 = (wce) rk5Var;
                if (wceVar4.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    a0t a0tVar = a0t.o;
                    o7l o7lVarE = phw.e(l7l.b, 1.0f);
                    float f = ((ecs) w5xVar.getValue()).u;
                    boolean zH = wceVar4.h(w5xVar) | wceVar4.j(recordingDetailFragment);
                    Object objO5 = wceVar4.o0();
                    if (zH || objO5 == pk5Var) {
                        objO5 = new yyq(recordingDetailFragment, w5xVar, (byte) 17);
                        wceVar4.R0(objO5);
                    }
                    a0tVar.C(f, o7lVarE, (Function1) objO5, wceVar4, 48);
                } else {
                    wceVar4.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ebs(RecordingDetailFragment recordingDetailFragment, uhl uhlVar, byte b) {
        this.b = b;
        this.c = recordingDetailFragment;
        this.d = uhlVar;
    }
}

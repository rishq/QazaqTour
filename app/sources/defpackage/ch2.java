package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.feature.auth.domain.RestoreAuthBackupFailure;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ch2 {
    public final ofy a;
    public final n640 b;
    public final fh2 c;

    public ch2(ofy ofyVar, n640 n640Var, fh2 fh2Var) {
        ofyVar.getClass();
        this.a = ofyVar;
        this.b = n640Var;
        this.c = fh2Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(fr10 fr10Var, yk6 yk6Var) {
        bh2 bh2Var;
        if (yk6Var instanceof bh2) {
            bh2Var = (bh2) yk6Var;
            int i = bh2Var.j;
            if ((i & Level.ALL_INT) != 0) {
                bh2Var.j = i - Level.ALL_INT;
            } else {
                bh2Var = new bh2(this, yk6Var);
            }
        } else {
            bh2Var = new bh2(this, yk6Var);
        }
        Object obj = bh2Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bh2Var.j;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                ect ectVar = gct.c;
                int i3 = ah2.a[this.b.S(fr10Var, false).ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    tfj.h(this.a.a(), "AuthLoginFromRestoredBackupUseCase", "Couldn't read login tokens from authentication backup!", null, null, null, 28);
                    throw new RestoreAuthBackupFailure.InvalidBackupData();
                }
                fh2 fh2Var = this.c;
                o1 o1Var = new o1(this, fr10Var, (byte) 18);
                bh2Var.j = 1;
                if (fh2Var.a(fr10Var, null, o1Var, bh2Var) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            Unit unit = Unit.a;
            ect ectVar2 = gct.c;
            return unit;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            return new fct(th);
        }
    }
}

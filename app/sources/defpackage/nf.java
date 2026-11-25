package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nf implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qm c;

    public /* synthetic */ nf(qm qmVar, byte b) {
        this.b = b;
        this.c = qmVar;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0196  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:41:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00da  */
    /* JADX WARN: Code duplicated, block: B:73:0x0119  */
    /* JADX WARN: Code duplicated, block: B:89:0x0158  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        lf lfVar;
        mz mzVar;
        lm9 lm9Var;
        bzf bzfVar;
        jrh jrhVar;
        wem wemVar;
        lkz lkzVar;
        byte b = this.b;
        qm qmVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof lf) {
                    lfVar = (lf) continuation;
                    int i = lfVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        lfVar.i = i - Level.ALL_INT;
                    } else {
                        lfVar = new lf(this, continuation);
                    }
                } else {
                    lfVar = new lf(this, continuation);
                }
                Object obj = lfVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = lfVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    j0 j0Var = new j0(addVar, (byte) 2);
                    lfVar.i = 1;
                    if (qmVar.collect(j0Var, lfVar) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof mz) {
                    mzVar = (mz) continuation;
                    int i3 = mzVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        mzVar.i = i3 - Level.ALL_INT;
                    } else {
                        mzVar = new mz(this, continuation);
                    }
                } else {
                    mzVar = new mz(this, continuation);
                }
                Object obj2 = mzVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = mzVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    j0 j0Var2 = new j0(addVar, (byte) 6);
                    mzVar.i = 1;
                    if (qmVar.collect(j0Var2, mzVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            case 2:
                if (continuation instanceof lm9) {
                    lm9Var = (lm9) continuation;
                    int i5 = lm9Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        lm9Var.i = i5 - Level.ALL_INT;
                    } else {
                        lm9Var = new lm9(this, continuation);
                    }
                } else {
                    lm9Var = new lm9(this, continuation);
                }
                Object obj3 = lm9Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = lm9Var.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    cp7 cp7Var = new cp7(addVar, (byte) 22);
                    lm9Var.i = 1;
                    if (qmVar.collect(cp7Var, lm9Var) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            case 3:
                if (continuation instanceof bzf) {
                    bzfVar = (bzf) continuation;
                    int i7 = bzfVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        bzfVar.i = i7 - Level.ALL_INT;
                    } else {
                        bzfVar = new bzf(this, continuation);
                    }
                } else {
                    bzfVar = new bzf(this, continuation);
                }
                Object obj4 = bzfVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = bzfVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    bpd bpdVar = new bpd(addVar, (byte) 29);
                    bzfVar.i = 1;
                    if (qmVar.collect(bpdVar, bzfVar) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 4:
                if (continuation instanceof jrh) {
                    jrhVar = (jrh) continuation;
                    int i9 = jrhVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        jrhVar.i = i9 - Level.ALL_INT;
                    } else {
                        jrhVar = new jrh(this, continuation);
                    }
                } else {
                    jrhVar = new jrh(this, continuation);
                }
                Object obj5 = jrhVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = jrhVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    kgg kggVar = new kgg(addVar, (byte) 11);
                    jrhVar.i = 1;
                    if (qmVar.collect(kggVar, jrhVar) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (i10 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
            case 5:
                if (continuation instanceof wem) {
                    wemVar = (wem) continuation;
                    int i11 = wemVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        wemVar.i = i11 - Level.ALL_INT;
                    } else {
                        wemVar = new wem(this, continuation);
                    }
                } else {
                    wemVar = new wem(this, continuation);
                }
                Object obj6 = wemVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = wemVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    jcm jcmVar = new jcm(addVar, HttpConstants.CR);
                    wemVar.i = 1;
                    if (qmVar.collect(jcmVar, wemVar) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (i12 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
            default:
                if (continuation instanceof lkz) {
                    lkzVar = (lkz) continuation;
                    int i13 = lkzVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        lkzVar.i = i13 - Level.ALL_INT;
                    } else {
                        lkzVar = new lkz(this, continuation);
                    }
                } else {
                    lkzVar = new lkz(this, continuation);
                }
                Object obj7 = lkzVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = lkzVar.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    a9z a9zVar = new a9z(addVar, (byte) 5);
                    lkzVar.i = 1;
                    if (qmVar.collect(a9zVar, lkzVar) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (i14 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj7);
                }
                return Unit.a;
        }
    }
}

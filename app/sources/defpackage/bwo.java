package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bwo implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ oh4 c;
    public final /* synthetic */ gwo d;

    public /* synthetic */ bwo(oh4 oh4Var, gwo gwoVar, byte b) {
        this.b = b;
        this.c = oh4Var;
        this.d = gwoVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        zvo zvoVar;
        cwo cwoVar;
        byte b = this.b;
        gwo gwoVar = this.d;
        oh4 oh4Var = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof zvo) {
                    zvoVar = (zvo) continuation;
                    int i = zvoVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        zvoVar.i = i - Level.ALL_INT;
                    } else {
                        zvoVar = new zvo(this, continuation);
                    }
                } else {
                    zvoVar = new zvo(this, continuation);
                }
                Object obj = zvoVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = zvoVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    qoo qooVar = new qoo(addVar, gwoVar, (byte) 5);
                    zvoVar.i = 1;
                    if (oh4Var.collect(qooVar, zvoVar) == vo6Var) {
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
            default:
                if (continuation instanceof cwo) {
                    cwoVar = (cwo) continuation;
                    int i3 = cwoVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        cwoVar.i = i3 - Level.ALL_INT;
                    } else {
                        cwoVar = new cwo(this, continuation);
                    }
                } else {
                    cwoVar = new cwo(this, continuation);
                }
                Object obj2 = cwoVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = cwoVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    qoo qooVar2 = new qoo(addVar, gwoVar, (byte) 6);
                    cwoVar.i = 1;
                    if (oh4Var.collect(qooVar2, cwoVar) == vo6Var2) {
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
        }
    }
}

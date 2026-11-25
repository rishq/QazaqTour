package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nof implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ vof d;

    public /* synthetic */ nof(add addVar, vof vofVar, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = vofVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0082  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        mof mofVar;
        rof rofVar;
        byte b = this.b;
        vof vofVar = this.d;
        add addVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof mof) {
                    mofVar = (mof) continuation;
                    int i = mofVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        mofVar.i = i - Level.ALL_INT;
                    } else {
                        mofVar = new mof(this, continuation);
                    }
                } else {
                    mofVar = new mof(this, continuation);
                }
                Object obj2 = mofVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = mofVar.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    cof cofVar = new cof((t60) obj, vofVar.c);
                    mofVar.i = 1;
                    if (addVar.emit(cofVar, mofVar) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            default:
                if (continuation instanceof rof) {
                    rofVar = (rof) continuation;
                    int i3 = rofVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        rofVar.i = i3 - Level.ALL_INT;
                    } else {
                        rofVar = new rof(this, continuation);
                    }
                } else {
                    rofVar = new rof(this, continuation);
                }
                Object obj3 = rofVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = rofVar.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    tfj.h(vofVar.g.a(), "HeroImageCarouselViewModel", d6e.p("waitForGallerySectionsAvailability: filter ", zBooleanValue), null, null, luv.b(pfj.a), 12);
                    if (zBooleanValue) {
                        rofVar.i = 1;
                        if (addVar.emit(obj, rofVar) == vo6Var2) {
                            return vo6Var2;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
        }
    }
}

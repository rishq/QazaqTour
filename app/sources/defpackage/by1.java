package defpackage;

import ch.qos.logback.classic.Level;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class by1 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ ky1 d;

    public /* synthetic */ by1(add addVar, ky1 ky1Var, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = ky1Var;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        ay1 ay1Var;
        ey1 ey1Var;
        iy1 iy1Var;
        byte b = this.b;
        ky1 ky1Var = this.d;
        add addVar = this.c;
        int i = 1;
        switch (b) {
            case 0:
                if (continuation instanceof ay1) {
                    ay1Var = (ay1) continuation;
                    int i2 = ay1Var.i;
                    if ((i2 & Level.ALL_INT) != 0) {
                        ay1Var.i = i2 - Level.ALL_INT;
                    } else {
                        ay1Var = new ay1(this, continuation);
                    }
                } else {
                    ay1Var = new ay1(this, continuation);
                }
                Object obj2 = ay1Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i3 = ay1Var.i;
                if (i3 == 0) {
                    hzg.W(obj2);
                    float fFloatValue = ((Number) obj).floatValue();
                    qv3 qv3Var = ky1Var.d.b;
                    float f = -fFloatValue;
                    if (f < 0.0f) {
                        f += 360.0f;
                    }
                    float f2 = qv3Var.a;
                    float f3 = f2 % 360.0f;
                    if (f3 < 0.0f) {
                        f3 += 360.0f;
                    }
                    float f4 = f - f3;
                    if (f4 > 180.0f) {
                        f4 -= 360.0f;
                    } else if (f4 < -180.0f) {
                        f4 += 360.0f;
                    }
                    float f5 = f2 + f4;
                    qv3Var.a = f5;
                    qt8 qt8Var = new qt8(f5);
                    ay1Var.i = 1;
                    if (addVar.emit(qt8Var, ay1Var) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i3 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof ey1) {
                    ey1Var = (ey1) continuation;
                    int i4 = ey1Var.i;
                    if ((i4 & Level.ALL_INT) != 0) {
                        ey1Var.i = i4 - Level.ALL_INT;
                    } else {
                        ey1Var = new ey1(this, continuation);
                    }
                } else {
                    ey1Var = new ey1(this, continuation);
                }
                Object obj3 = ey1Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i5 = ey1Var.i;
                if (i5 == 0) {
                    hzg.W(obj3);
                    mbo mboVar = (mbo) obj;
                    ky1Var.d.getClass();
                    mboVar.getClass();
                    uw1 uw1Var = new uw1(mboVar);
                    ey1Var.i = 1;
                    if (addVar.emit(uw1Var, ey1Var) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i5 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            default:
                if (continuation instanceof iy1) {
                    iy1Var = (iy1) continuation;
                    int i6 = iy1Var.i;
                    if ((i6 & Level.ALL_INT) != 0) {
                        iy1Var.i = i6 - Level.ALL_INT;
                    } else {
                        iy1Var = new iy1(this, continuation);
                    }
                } else {
                    iy1Var = new iy1(this, continuation);
                }
                Object obj4 = iy1Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i7 = iy1Var.i;
                if (i7 == 0) {
                    hzg.W(obj4);
                    List<bxs> list = (List) obj;
                    int iA = rjk.a(jz4.q(10, list));
                    if (iA < 16) {
                        iA = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                    for (bxs bxsVar : list) {
                        gz1 gz1Var = new gz1(bxsVar.a.a);
                        ky1Var.d.getClass();
                        axs axsVar = bxsVar.c;
                        linkedHashMap.put(gz1Var, new zw1(axsVar.b, Math.toDegrees(Math.sin(axsVar.c / axsVar.a)), bxsVar.b));
                        i = 1;
                    }
                    iy1Var.i = i;
                    if (addVar.emit(linkedHashMap, iy1Var) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i7 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
        }
    }
}

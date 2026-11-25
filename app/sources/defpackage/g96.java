package defpackage;

import android.location.Location;
import ch.qos.logback.classic.Level;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g96 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;

    public /* synthetic */ g96(add addVar, byte b) {
        this.b = b;
        this.c = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(ycd ycdVar, Continuation continuation) {
        sed sedVar;
        if (continuation instanceof sed) {
            sedVar = (sed) continuation;
            int i = sedVar.j;
            if ((i & Level.ALL_INT) != 0) {
                sedVar.j = i - Level.ALL_INT;
            } else {
                sedVar = new sed(this, continuation);
            }
        } else {
            sedVar = new sed(this, continuation);
        }
        Object obj = sedVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = sedVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            sedVar.j = 1;
            if (uq50.B(this.c, ycdVar, sedVar) == vo6Var) {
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
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:140:0x021f  */
    /* JADX WARN: Code duplicated, block: B:156:0x026a  */
    /* JADX WARN: Code duplicated, block: B:174:0x02af  */
    /* JADX WARN: Code duplicated, block: B:193:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:211:0x0337  */
    /* JADX WARN: Code duplicated, block: B:227:0x0373  */
    /* JADX WARN: Code duplicated, block: B:243:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:261:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:281:0x043b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:301:0x0487  */
    /* JADX WARN: Code duplicated, block: B:319:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:78:0x0133  */
    /* JADX WARN: Code duplicated, block: B:94:0x0182  */
    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        f96 f96Var;
        fv6 fv6Var;
        v8b v8bVar;
        hfd hfdVar;
        pti ptiVar;
        rti rtiVar;
        tti ttiVar;
        vti vtiVar;
        bwj bwjVar;
        jwj jwjVar;
        mwj mwjVar;
        owj owjVar;
        fxj fxjVar;
        hek hekVar;
        dhk dhkVar;
        fhk fhkVar;
        rxx rxxVar;
        sr10 sr10Var;
        byte b = this.b;
        add addVar = this.c;
        Object dhwVar = null;
        switch (b) {
            case 0:
                if (continuation instanceof f96) {
                    f96Var = (f96) continuation;
                    int i = f96Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        f96Var.i = i - Level.ALL_INT;
                    } else {
                        f96Var = new f96(this, continuation);
                    }
                } else {
                    f96Var = new f96(this, continuation);
                }
                Object obj2 = f96Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = f96Var.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    long j = ((b96) obj).a;
                    b2s b2sVar = kb20.b;
                    ut3 cg9Var = dg9.c;
                    int i3 = (int) (3 & j);
                    int i4 = (((i3 & 2) >> 1) * 3) + ((i3 & 1) << 1);
                    if (!(((((1 << (18 - i4)) - 1) & ((int) (j >> (i4 + 46)))) - 1 == 0) | ((((int) (j >> 33)) & ((1 << (i4 + 13)) - 1)) - 1 == 0))) {
                        ut3 cg9Var2 = b96.d(j) ? new cg9(b96.h(j)) : cg9Var;
                        if (b96.c(j)) {
                            cg9Var = new cg9(b96.g(j));
                        }
                        dhwVar = new dhw(cg9Var2, cg9Var);
                    }
                    if (dhwVar != null) {
                        f96Var.i = 1;
                        if (addVar.emit(dhwVar, f96Var) == vo6Var) {
                            return vo6Var;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof fv6) {
                    fv6Var = (fv6) continuation;
                    int i5 = fv6Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        fv6Var.i = i5 - Level.ALL_INT;
                    } else {
                        fv6Var = new fv6(this, continuation);
                    }
                } else {
                    fv6Var = new fv6(this, continuation);
                }
                Object obj3 = fv6Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i6 = fv6Var.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    if (!Intrinsics.f((eek) obj, eek.e)) {
                        fv6Var.i = 1;
                        if (addVar.emit(obj, fv6Var) == vo6Var2) {
                            return vo6Var2;
                        }
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            case 2:
                if (continuation instanceof v8b) {
                    v8bVar = (v8b) continuation;
                    int i7 = v8bVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        v8bVar.i = i7 - Level.ALL_INT;
                    } else {
                        v8bVar = new v8b(this, continuation);
                    }
                } else {
                    v8bVar = new v8b(this, continuation);
                }
                Object obj4 = v8bVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i8 = v8bVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    y8b y8bVar = (y8b) obj;
                    if (y8bVar.a() != -1 && y8bVar.b() > -1) {
                        v8bVar.i = 1;
                        if (addVar.emit(obj, v8bVar) == vo6Var3) {
                            return vo6Var3;
                        }
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 3:
                return b((ycd) obj, continuation);
            case 4:
                if (continuation instanceof hfd) {
                    hfdVar = (hfd) continuation;
                    int i9 = hfdVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        hfdVar.i = i9 - Level.ALL_INT;
                    } else {
                        hfdVar = new hfd(this, continuation);
                    }
                } else {
                    hfdVar = new hfd(this, continuation);
                }
                Object obj5 = hfdVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i10 = hfdVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    if (obj != null) {
                        hfdVar.i = 1;
                        if (addVar.emit(obj, hfdVar) == vo6Var4) {
                            return vo6Var4;
                        }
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
                if (continuation instanceof pti) {
                    ptiVar = (pti) continuation;
                    int i11 = ptiVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        ptiVar.i = i11 - Level.ALL_INT;
                    } else {
                        ptiVar = new pti(this, continuation);
                    }
                } else {
                    ptiVar = new pti(this, continuation);
                }
                Object obj6 = ptiVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i12 = ptiVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    if (((Boolean) ((Pair) obj).c).booleanValue()) {
                        ptiVar.i = 1;
                        if (addVar.emit(obj, ptiVar) == vo6Var5) {
                            return vo6Var5;
                        }
                    }
                } else {
                    if (i12 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
            case 6:
                if (continuation instanceof rti) {
                    rtiVar = (rti) continuation;
                    int i13 = rtiVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        rtiVar.i = i13 - Level.ALL_INT;
                    } else {
                        rtiVar = new rti(this, continuation);
                    }
                } else {
                    rtiVar = new rti(this, continuation);
                }
                Object obj7 = rtiVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i14 = rtiVar.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    Boolean boolValueOf = Boolean.valueOf(((eez) obj).isRecording());
                    rtiVar.i = 1;
                    if (addVar.emit(boolValueOf, rtiVar) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (i14 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj7);
                }
                return Unit.a;
            case 7:
                if (continuation instanceof tti) {
                    ttiVar = (tti) continuation;
                    int i15 = ttiVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        ttiVar.i = i15 - Level.ALL_INT;
                    } else {
                        ttiVar = new tti(this, continuation);
                    }
                } else {
                    ttiVar = new tti(this, continuation);
                }
                Object obj8 = ttiVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i16 = ttiVar.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    Object obj9 = ((Pair) obj).b;
                    ttiVar.i = 1;
                    if (addVar.emit(obj9, ttiVar) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (i16 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj8);
                }
                return Unit.a;
            case 8:
                if (continuation instanceof vti) {
                    vtiVar = (vti) continuation;
                    int i17 = vtiVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        vtiVar.i = i17 - Level.ALL_INT;
                    } else {
                        vtiVar = new vti(this, continuation);
                    }
                } else {
                    vtiVar = new vti(this, continuation);
                }
                Object obj10 = vtiVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i18 = vtiVar.i;
                if (i18 == 0) {
                    hzg.W(obj10);
                    jri jriVar = (jri) obj;
                    if (jriVar != null) {
                        vtiVar.i = 1;
                        if (addVar.emit(jriVar, vtiVar) == vo6Var8) {
                            return vo6Var8;
                        }
                    }
                } else {
                    if (i18 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj10);
                }
                return Unit.a;
            case 9:
                if (continuation instanceof bwj) {
                    bwjVar = (bwj) continuation;
                    int i19 = bwjVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        bwjVar.i = i19 - Level.ALL_INT;
                    } else {
                        bwjVar = new bwj(this, continuation);
                    }
                } else {
                    bwjVar = new bwj(this, continuation);
                }
                Object obj11 = bwjVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i20 = bwjVar.i;
                if (i20 == 0) {
                    hzg.W(obj11);
                    hxj hxjVar = (hxj) obj;
                    hxjVar.getClass();
                    Boolean boolValueOf2 = Boolean.valueOf(hxjVar.c.compareTo(n4k.STARTED) >= 0);
                    bwjVar.i = 1;
                    if (addVar.emit(boolValueOf2, bwjVar) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (i20 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj11);
                }
                return Unit.a;
            case 10:
                if (continuation instanceof jwj) {
                    jwjVar = (jwj) continuation;
                    int i21 = jwjVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        jwjVar.i = i21 - Level.ALL_INT;
                    } else {
                        jwjVar = new jwj(this, continuation);
                    }
                } else {
                    jwjVar = new jwj(this, continuation);
                }
                Object obj12 = jwjVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i22 = jwjVar.i;
                if (i22 == 0) {
                    hzg.W(obj12);
                    if (((Number) obj).longValue() != 0) {
                        jwjVar.i = 1;
                        if (addVar.emit(obj, jwjVar) == vo6Var10) {
                            return vo6Var10;
                        }
                    }
                } else {
                    if (i22 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj12);
                }
                return Unit.a;
            case 11:
                if (continuation instanceof mwj) {
                    mwjVar = (mwj) continuation;
                    int i23 = mwjVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        mwjVar.i = i23 - Level.ALL_INT;
                    } else {
                        mwjVar = new mwj(this, continuation);
                    }
                } else {
                    mwjVar = new mwj(this, continuation);
                }
                Object obj13 = mwjVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i24 = mwjVar.i;
                if (i24 == 0) {
                    hzg.W(obj13);
                    hxj hxjVar2 = (hxj) obj;
                    Pair pair = new Pair(Boolean.valueOf(hxjVar2.g), Boolean.valueOf(hxjVar2.a));
                    mwjVar.i = 1;
                    if (addVar.emit(pair, mwjVar) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (i24 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj13);
                }
                return Unit.a;
            case 12:
                if (continuation instanceof owj) {
                    owjVar = (owj) continuation;
                    int i25 = owjVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        owjVar.i = i25 - Level.ALL_INT;
                    } else {
                        owjVar = new owj(this, continuation);
                    }
                } else {
                    owjVar = new owj(this, continuation);
                }
                Object obj14 = owjVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i26 = owjVar.i;
                if (i26 == 0) {
                    hzg.W(obj14);
                    i9d i9dVar = (i9d) obj;
                    if (i9dVar != null) {
                        if (!(i9dVar instanceof f9d) && !(i9dVar instanceof g9d)) {
                            if (i9dVar instanceof h9d) {
                                dhwVar = ((h9d) i9dVar).a();
                            }
                        }
                        owjVar.i = 1;
                        if (addVar.emit(dhwVar, owjVar) == vo6Var12) {
                            return vo6Var12;
                        }
                    }
                    k530.a();
                    return null;
                }
                if (i26 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj14);
                return Unit.a;
            case 13:
                if (continuation instanceof fxj) {
                    fxjVar = (fxj) continuation;
                    int i27 = fxjVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        fxjVar.i = i27 - Level.ALL_INT;
                    } else {
                        fxjVar = new fxj(this, continuation);
                    }
                } else {
                    fxjVar = new fxj(this, continuation);
                }
                Object obj15 = fxjVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i28 = fxjVar.i;
                if (i28 == 0) {
                    hzg.W(obj15);
                    if (!Intrinsics.f(((qvj) obj).a, lcw.Companion.getEMPTY())) {
                        fxjVar.i = 1;
                        if (addVar.emit(obj, fxjVar) == vo6Var13) {
                            return vo6Var13;
                        }
                    }
                } else {
                    if (i28 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj15);
                }
                return Unit.a;
            case 14:
                if (continuation instanceof hek) {
                    hekVar = (hek) continuation;
                    int i29 = hekVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        hekVar.i = i29 - Level.ALL_INT;
                    } else {
                        hekVar = new hek(this, continuation);
                    }
                } else {
                    hekVar = new hek(this, continuation);
                }
                Object obj16 = hekVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i30 = hekVar.i;
                if (i30 == 0) {
                    hzg.W(obj16);
                    fek fekVar = (fek) obj;
                    int i31 = fekVar.a;
                    eek eekVar = fekVar.b;
                    eek eekVar2 = new eek(eekVar.a + i31, eekVar.b + i31, eekVar.c + i31, eekVar.d + i31);
                    hekVar.i = 1;
                    if (addVar.emit(eekVar2, hekVar) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (i30 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj16);
                }
                return Unit.a;
            case 15:
                if (continuation instanceof dhk) {
                    dhkVar = (dhk) continuation;
                    int i32 = dhkVar.i;
                    if ((i32 & Level.ALL_INT) != 0) {
                        dhkVar.i = i32 - Level.ALL_INT;
                    } else {
                        dhkVar = new dhk(this, continuation);
                    }
                } else {
                    dhkVar = new dhk(this, continuation);
                }
                Object obj17 = dhkVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i33 = dhkVar.i;
                if (i33 == 0) {
                    hzg.W(obj17);
                    Double d = new Double(((Number) obj).floatValue());
                    dhkVar.i = 1;
                    if (addVar.emit(d, dhkVar) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (i33 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj17);
                }
                return Unit.a;
            case 16:
                if (continuation instanceof fhk) {
                    fhkVar = (fhk) continuation;
                    int i34 = fhkVar.i;
                    if ((i34 & Level.ALL_INT) != 0) {
                        fhkVar.i = i34 - Level.ALL_INT;
                    } else {
                        fhkVar = new fhk(this, continuation);
                    }
                } else {
                    fhkVar = new fhk(this, continuation);
                }
                Object obj18 = fhkVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i35 = fhkVar.i;
                if (i35 == 0) {
                    hzg.W(obj18);
                    Location location = (Location) obj;
                    location.getClass();
                    lcw lcwVar = new lcw(location.getLatitude(), location.getLongitude());
                    fhkVar.i = 1;
                    if (addVar.emit(lcwVar, fhkVar) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (i35 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj18);
                }
                return Unit.a;
            case 17:
                if (continuation instanceof rxx) {
                    rxxVar = (rxx) continuation;
                    int i36 = rxxVar.i;
                    if ((i36 & Level.ALL_INT) != 0) {
                        rxxVar.i = i36 - Level.ALL_INT;
                    } else {
                        rxxVar = new rxx(this, continuation);
                    }
                } else {
                    rxxVar = new rxx(this, continuation);
                }
                Object obj19 = rxxVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i37 = rxxVar.i;
                if (i37 == 0) {
                    hzg.W(obj19);
                    if (!((Map) obj).isEmpty()) {
                        rxxVar.i = 1;
                        if (addVar.emit(obj, rxxVar) == vo6Var17) {
                            return vo6Var17;
                        }
                    }
                } else {
                    if (i37 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj19);
                }
                return Unit.a;
            default:
                if (continuation instanceof sr10) {
                    sr10Var = (sr10) continuation;
                    int i38 = sr10Var.i;
                    if ((i38 & Level.ALL_INT) != 0) {
                        sr10Var.i = i38 - Level.ALL_INT;
                    } else {
                        sr10Var = new sr10(this, continuation);
                    }
                } else {
                    sr10Var = new sr10(this, continuation);
                }
                Object obj20 = sr10Var.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i39 = sr10Var.i;
                if (i39 == 0) {
                    hzg.W(obj20);
                    Boolean boolValueOf3 = Boolean.valueOf(((Number) obj).intValue() > 0);
                    sr10Var.i = 1;
                    if (addVar.emit(boolValueOf3, sr10Var) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (i39 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj20);
                }
                return Unit.a;
        }
    }
}

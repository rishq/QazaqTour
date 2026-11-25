package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.model.MapIdentifier;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a9z implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;

    public /* synthetic */ a9z(add addVar, byte b) {
        this.b = b;
        this.c = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:123:0x0200  */
    /* JADX WARN: Code duplicated, block: B:141:0x023c  */
    /* JADX WARN: Code duplicated, block: B:157:0x0280  */
    /* JADX WARN: Code duplicated, block: B:175:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:193:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:214:0x0349  */
    /* JADX WARN: Code duplicated, block: B:235:0x0397  */
    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:262:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:278:0x0431  */
    /* JADX WARN: Code duplicated, block: B:294:0x0475  */
    /* JADX WARN: Code duplicated, block: B:313:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:331:0x0505  */
    /* JADX WARN: Code duplicated, block: B:347:0x0546  */
    /* JADX WARN: Code duplicated, block: B:363:0x059e  */
    /* JADX WARN: Code duplicated, block: B:379:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:397:0x0619  */
    /* JADX WARN: Code duplicated, block: B:415:0x0658  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:431:0x0695  */
    /* JADX WARN: Code duplicated, block: B:450:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:468:0x0711  */
    /* JADX WARN: Code duplicated, block: B:484:0x0754  */
    /* JADX WARN: Code duplicated, block: B:510:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:526:0x07de  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:73:0x0140  */
    /* JADX WARN: Code duplicated, block: B:89:0x017d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        z8z z8zVar;
        g9z g9zVar;
        i9z i9zVar;
        fdz fdzVar;
        pez pezVar;
        mkz mkzVar;
        hmz hmzVar;
        gnz gnzVar;
        inz inzVar;
        lnz lnzVar;
        nnz nnzVar;
        pnz pnzVar;
        rnz rnzVar;
        zuz zuzVar;
        cvz cvzVar;
        evz evzVar;
        rxz rxzVar;
        vxz vxzVar;
        xxz xxzVar;
        hzz hzzVar;
        z300 z300Var;
        h400 h400Var;
        u400 u400Var;
        w400 w400Var;
        y400 y400Var;
        a500 a500Var;
        c500 c500Var;
        f500 f500Var;
        h500 h500Var;
        j500 j500Var;
        byte b = this.b;
        Object obj2 = gxz.a;
        add addVar = this.c;
        Boolean bool = null;
        switch (b) {
            case 0:
                if (continuation instanceof z8z) {
                    z8zVar = (z8z) continuation;
                    int i = z8zVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        z8zVar.i = i - Level.ALL_INT;
                    } else {
                        z8zVar = new z8z(this, continuation);
                    }
                } else {
                    z8zVar = new z8z(this, continuation);
                }
                Object obj3 = z8zVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = z8zVar.i;
                if (i2 == 0) {
                    hzg.W(obj3);
                    if (!(((s9z) obj) instanceof r9z)) {
                        z8zVar.i = 1;
                        if (addVar.emit(obj, z8zVar) == vo6Var) {
                            return vo6Var;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof g9z) {
                    g9zVar = (g9z) continuation;
                    int i3 = g9zVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        g9zVar.i = i3 - Level.ALL_INT;
                    } else {
                        g9zVar = new g9z(this, continuation);
                    }
                } else {
                    g9zVar = new g9z(this, continuation);
                }
                Object obj4 = g9zVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = g9zVar.i;
                if (i4 == 0) {
                    hzg.W(obj4);
                    i8e i8eVar = ((obe) obj).a;
                    g9zVar.i = 1;
                    if (addVar.emit(i8eVar, g9zVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 2:
                if (continuation instanceof i9z) {
                    i9zVar = (i9z) continuation;
                    int i5 = i9zVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        i9zVar.i = i5 - Level.ALL_INT;
                    } else {
                        i9zVar = new i9z(this, continuation);
                    }
                } else {
                    i9zVar = new i9z(this, continuation);
                }
                Object obj5 = i9zVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = i9zVar.i;
                if (i6 == 0) {
                    hzg.W(obj5);
                    kce kceVar = (kce) obj;
                    if (kceVar != null) {
                        if (kceVar instanceof jce) {
                            bool = Boolean.FALSE;
                        } else if (kceVar instanceof gce) {
                            bool = Boolean.TRUE;
                        }
                    }
                    if (bool != null) {
                        i9zVar.i = 1;
                        if (addVar.emit(bool, i9zVar) == vo6Var3) {
                            return vo6Var3;
                        }
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
            case 3:
                if (continuation instanceof fdz) {
                    fdzVar = (fdz) continuation;
                    int i7 = fdzVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        fdzVar.i = i7 - Level.ALL_INT;
                    } else {
                        fdzVar = new fdz(this, continuation);
                    }
                } else {
                    fdzVar = new fdz(this, continuation);
                }
                Object obj6 = fdzVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = fdzVar.i;
                if (i8 == 0) {
                    hzg.W(obj6);
                    Boolean boolValueOf = Boolean.valueOf(((eez) obj).isActivelyRecording());
                    fdzVar.i = 1;
                    if (addVar.emit(boolValueOf, fdzVar) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
            case 4:
                if (continuation instanceof pez) {
                    pezVar = (pez) continuation;
                    int i9 = pezVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        pezVar.i = i9 - Level.ALL_INT;
                    } else {
                        pezVar = new pez(this, continuation);
                    }
                } else {
                    pezVar = new pez(this, continuation);
                }
                Object obj7 = pezVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = pezVar.i;
                if (i10 == 0) {
                    hzg.W(obj7);
                    ggz ggzVar = (ggz) obj;
                    if (ggzVar != null) {
                        pezVar.i = 1;
                        if (addVar.emit(ggzVar, pezVar) == vo6Var5) {
                            return vo6Var5;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj7);
                }
                return Unit.a;
            case 5:
                if (continuation instanceof mkz) {
                    mkzVar = (mkz) continuation;
                    int i11 = mkzVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        mkzVar.i = i11 - Level.ALL_INT;
                    } else {
                        mkzVar = new mkz(this, continuation);
                    }
                } else {
                    mkzVar = new mkz(this, continuation);
                }
                Object obj8 = mkzVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = mkzVar.i;
                if (i12 == 0) {
                    hzg.W(obj8);
                    Object obj9 = (le8) obj;
                    if (obj9 == null) {
                        obj9 = ie8.a;
                    }
                    mkzVar.i = 1;
                    if (addVar.emit(obj9, mkzVar) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (i12 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj8);
                }
                return Unit.a;
            case 6:
                if (continuation instanceof hmz) {
                    hmzVar = (hmz) continuation;
                    int i13 = hmzVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        hmzVar.i = i13 - Level.ALL_INT;
                    } else {
                        hmzVar = new hmz(this, continuation);
                    }
                } else {
                    hmzVar = new hmz(this, continuation);
                }
                Object obj10 = hmzVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = hmzVar.i;
                if (i14 == 0) {
                    hzg.W(obj10);
                    List list = ((t60) obj).a;
                    hmzVar.i = 1;
                    if (addVar.emit(list, hmzVar) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (i14 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj10);
                }
                return Unit.a;
            case 7:
                if (continuation instanceof gnz) {
                    gnzVar = (gnz) continuation;
                    int i15 = gnzVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        gnzVar.i = i15 - Level.ALL_INT;
                    } else {
                        gnzVar = new gnz(this, continuation);
                    }
                } else {
                    gnzVar = new gnz(this, continuation);
                }
                Object obj11 = gnzVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = gnzVar.i;
                if (i16 == 0) {
                    hzg.W(obj11);
                    if (!(((vn9) obj) instanceof un9)) {
                        gnzVar.i = 1;
                        if (addVar.emit(obj, gnzVar) == vo6Var8) {
                            return vo6Var8;
                        }
                    }
                } else {
                    if (i16 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj11);
                }
                return Unit.a;
            case 8:
                if (continuation instanceof inz) {
                    inzVar = (inz) continuation;
                    int i17 = inzVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        inzVar.i = i17 - Level.ALL_INT;
                    } else {
                        inzVar = new inz(this, continuation);
                    }
                } else {
                    inzVar = new inz(this, continuation);
                }
                Object obj12 = inzVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = inzVar.i;
                if (i18 == 0) {
                    hzg.W(obj12);
                    if (obj instanceof unz) {
                        inzVar.i = 1;
                        if (addVar.emit(obj, inzVar) == vo6Var9) {
                            return vo6Var9;
                        }
                    }
                } else {
                    if (i18 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj12);
                }
                return Unit.a;
            case 9:
                if (continuation instanceof lnz) {
                    lnzVar = (lnz) continuation;
                    int i19 = lnzVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        lnzVar.i = i19 - Level.ALL_INT;
                    } else {
                        lnzVar = new lnz(this, continuation);
                    }
                } else {
                    lnzVar = new lnz(this, continuation);
                }
                Object obj13 = lnzVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = lnzVar.i;
                if (i20 == 0) {
                    hzg.W(obj13);
                    lxm lxmVar = ((unz) obj).a.d;
                    lnzVar.i = 1;
                    if (addVar.emit(lxmVar, lnzVar) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (i20 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj13);
                }
                return Unit.a;
            case 10:
                if (continuation instanceof nnz) {
                    nnzVar = (nnz) continuation;
                    int i21 = nnzVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        nnzVar.i = i21 - Level.ALL_INT;
                    } else {
                        nnzVar = new nnz(this, continuation);
                    }
                } else {
                    nnzVar = new nnz(this, continuation);
                }
                Object obj14 = nnzVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = nnzVar.i;
                if (i22 == 0) {
                    hzg.W(obj14);
                    t60 t60Var = (t60) obj;
                    MapIdentifier mapIdentifier = new MapIdentifier(new Long(t60Var.f.d), null, new Long(t60Var.f.b), null, 8, null);
                    nnzVar.i = 1;
                    if (addVar.emit(mapIdentifier, nnzVar) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (i22 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj14);
                }
                return Unit.a;
            case 11:
                if (continuation instanceof pnz) {
                    pnzVar = (pnz) continuation;
                    int i23 = pnzVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        pnzVar.i = i23 - Level.ALL_INT;
                    } else {
                        pnzVar = new pnz(this, continuation);
                    }
                } else {
                    pnzVar = new pnz(this, continuation);
                }
                Object obj15 = pnzVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = pnzVar.i;
                if (i24 == 0) {
                    hzg.W(obj15);
                    Boolean boolValueOf2 = Boolean.valueOf(((vn9) obj) instanceof pn9);
                    pnzVar.i = 1;
                    if (addVar.emit(boolValueOf2, pnzVar) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (i24 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj15);
                }
                return Unit.a;
            case 12:
                if (continuation instanceof rnz) {
                    rnzVar = (rnz) continuation;
                    int i25 = rnzVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        rnzVar.i = i25 - Level.ALL_INT;
                    } else {
                        rnzVar = new rnz(this, continuation);
                    }
                } else {
                    rnzVar = new rnz(this, continuation);
                }
                Object obj16 = rnzVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = rnzVar.i;
                if (i26 == 0) {
                    hzg.W(obj16);
                    Long mapRemoteId = ((MapIdentifier) obj).getMapRemoteId();
                    if (mapRemoteId != null) {
                        rnzVar.i = 1;
                        if (addVar.emit(mapRemoteId, rnzVar) == vo6Var13) {
                            return vo6Var13;
                        }
                    }
                } else {
                    if (i26 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj16);
                }
                return Unit.a;
            case 13:
                if (continuation instanceof zuz) {
                    zuzVar = (zuz) continuation;
                    int i27 = zuzVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        zuzVar.i = i27 - Level.ALL_INT;
                    } else {
                        zuzVar = new zuz(this, continuation);
                    }
                } else {
                    zuzVar = new zuz(this, continuation);
                }
                Object obj17 = zuzVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = zuzVar.i;
                if (i28 == 0) {
                    hzg.W(obj17);
                    tz00 tz00Var = (tz00) obj;
                    boolean zBooleanValue = ((Boolean) tz00Var.b).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) tz00Var.c).booleanValue();
                    if (zBooleanValue && zBooleanValue2) {
                        zuzVar.i = 1;
                        if (addVar.emit(obj, zuzVar) == vo6Var14) {
                            return vo6Var14;
                        }
                    }
                } else {
                    if (i28 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj17);
                }
                return Unit.a;
            case 14:
                if (continuation instanceof cvz) {
                    cvzVar = (cvz) continuation;
                    int i29 = cvzVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        cvzVar.i = i29 - Level.ALL_INT;
                    } else {
                        cvzVar = new cvz(this, continuation);
                    }
                } else {
                    cvzVar = new cvz(this, continuation);
                }
                Object obj18 = cvzVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = cvzVar.i;
                if (i30 == 0) {
                    hzg.W(obj18);
                    v30 v30Var = new v30(((t60) obj).f.b);
                    cvzVar.i = 1;
                    if (addVar.emit(v30Var, cvzVar) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (i30 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj18);
                }
                return Unit.a;
            case 15:
                if (continuation instanceof evz) {
                    evzVar = (evz) continuation;
                    int i31 = evzVar.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        evzVar.i = i31 - Level.ALL_INT;
                    } else {
                        evzVar = new evz(this, continuation);
                    }
                } else {
                    evzVar = new evz(this, continuation);
                }
                Object obj19 = evzVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = evzVar.i;
                if (i32 == 0) {
                    hzg.W(obj19);
                    v30 v30Var2 = (v30) ((tz00) obj).d;
                    long j = v30Var2.a;
                    evzVar.i = 1;
                    if (addVar.emit(v30Var2, evzVar) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (i32 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj19);
                }
                return Unit.a;
            case 16:
                if (continuation instanceof rxz) {
                    rxzVar = (rxz) continuation;
                    int i33 = rxzVar.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        rxzVar.i = i33 - Level.ALL_INT;
                    } else {
                        rxzVar = new rxz(this, continuation);
                    }
                } else {
                    rxzVar = new rxz(this, continuation);
                }
                Object obj20 = rxzVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = rxzVar.i;
                if (i34 == 0) {
                    hzg.W(obj20);
                    int i35 = pxz.b[((bfy) obj).ordinal()];
                    if (i35 != 1) {
                        if (i35 == 2) {
                            obj2 = lxz.a;
                        } else if (i35 == 3) {
                            obj2 = mxz.a;
                        } else {
                            if (i35 != 4) {
                                k530.a();
                                return null;
                            }
                            obj2 = kxz.a;
                        }
                    }
                    rxzVar.i = 1;
                    if (addVar.emit(obj2, rxzVar) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (i34 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj20);
                }
                return Unit.a;
            case 17:
                if (continuation instanceof vxz) {
                    vxzVar = (vxz) continuation;
                    int i36 = vxzVar.i;
                    if ((i36 & Level.ALL_INT) != 0) {
                        vxzVar.i = i36 - Level.ALL_INT;
                    } else {
                        vxzVar = new vxz(this, continuation);
                    }
                } else {
                    vxzVar = new vxz(this, continuation);
                }
                Object obj21 = vxzVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i37 = vxzVar.i;
                if (i37 == 0) {
                    hzg.W(obj21);
                    int i38 = pxz.c[((gfy) obj).ordinal()];
                    if (i38 != 1) {
                        if (i38 != 2) {
                            k530.a();
                            return null;
                        }
                        obj2 = hxz.a;
                    }
                    vxzVar.i = 1;
                    if (addVar.emit(obj2, vxzVar) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (i37 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj21);
                }
                return Unit.a;
            case 18:
                if (continuation instanceof xxz) {
                    xxzVar = (xxz) continuation;
                    int i39 = xxzVar.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        xxzVar.i = i39 - Level.ALL_INT;
                    } else {
                        xxzVar = new xxz(this, continuation);
                    }
                } else {
                    xxzVar = new xxz(this, continuation);
                }
                Object obj22 = xxzVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i40 = xxzVar.i;
                if (i40 == 0) {
                    hzg.W(obj22);
                    int i41 = pxz.c[((gfy) obj).ordinal()];
                    if (i41 != 1) {
                        if (i41 != 2) {
                            k530.a();
                            return null;
                        }
                        obj2 = ixz.a;
                    }
                    xxzVar.i = 1;
                    if (addVar.emit(obj2, xxzVar) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (i40 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj22);
                }
                return Unit.a;
            case 19:
                if (continuation instanceof hzz) {
                    hzzVar = (hzz) continuation;
                    int i42 = hzzVar.i;
                    if ((i42 & Level.ALL_INT) != 0) {
                        hzzVar.i = i42 - Level.ALL_INT;
                    } else {
                        hzzVar = new hzz(this, continuation);
                    }
                } else {
                    hzzVar = new hzz(this, continuation);
                }
                Object obj23 = hzzVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i43 = hzzVar.i;
                if (i43 == 0) {
                    hzg.W(obj23);
                    if (!(((d4y) obj) instanceof c4y)) {
                        hzzVar.i = 1;
                        if (addVar.emit(obj, hzzVar) == vo6Var20) {
                            return vo6Var20;
                        }
                    }
                } else {
                    if (i43 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj23);
                }
                return Unit.a;
            case 20:
                if (continuation instanceof z300) {
                    z300Var = (z300) continuation;
                    int i44 = z300Var.i;
                    if ((i44 & Level.ALL_INT) != 0) {
                        z300Var.i = i44 - Level.ALL_INT;
                    } else {
                        z300Var = new z300(this, continuation);
                    }
                } else {
                    z300Var = new z300(this, continuation);
                }
                Object obj24 = z300Var.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i45 = z300Var.i;
                if (i45 == 0) {
                    hzg.W(obj24);
                    if (obj instanceof eb00) {
                        z300Var.i = 1;
                        if (addVar.emit(obj, z300Var) == vo6Var21) {
                            return vo6Var21;
                        }
                    }
                } else {
                    if (i45 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj24);
                }
                return Unit.a;
            case 21:
                if (continuation instanceof h400) {
                    h400Var = (h400) continuation;
                    int i46 = h400Var.i;
                    if ((i46 & Level.ALL_INT) != 0) {
                        h400Var.i = i46 - Level.ALL_INT;
                    } else {
                        h400Var = new h400(this, continuation);
                    }
                } else {
                    h400Var = new h400(this, continuation);
                }
                Object obj25 = h400Var.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i47 = h400Var.i;
                if (i47 == 0) {
                    hzg.W(obj25);
                    v30 v30Var3 = new v30(((t60) obj).f.b);
                    h400Var.i = 1;
                    if (addVar.emit(v30Var3, h400Var) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (i47 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj25);
                }
                return Unit.a;
            case 22:
                if (continuation instanceof u400) {
                    u400Var = (u400) continuation;
                    int i48 = u400Var.i;
                    if ((i48 & Level.ALL_INT) != 0) {
                        u400Var.i = i48 - Level.ALL_INT;
                    } else {
                        u400Var = new u400(this, continuation);
                    }
                } else {
                    u400Var = new u400(this, continuation);
                }
                Object obj26 = u400Var.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i49 = u400Var.i;
                if (i49 == 0) {
                    hzg.W(obj26);
                    if (obj instanceof eb00) {
                        u400Var.i = 1;
                        if (addVar.emit(obj, u400Var) == vo6Var23) {
                            return vo6Var23;
                        }
                    }
                } else {
                    if (i49 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj26);
                }
                return Unit.a;
            case 23:
                if (continuation instanceof w400) {
                    w400Var = (w400) continuation;
                    int i50 = w400Var.i;
                    if ((i50 & Level.ALL_INT) != 0) {
                        w400Var.i = i50 - Level.ALL_INT;
                    } else {
                        w400Var = new w400(this, continuation);
                    }
                } else {
                    w400Var = new w400(this, continuation);
                }
                Object obj27 = w400Var.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i51 = w400Var.i;
                if (i51 == 0) {
                    hzg.W(obj27);
                    if (obj instanceof eb00) {
                        w400Var.i = 1;
                        if (addVar.emit(obj, w400Var) == vo6Var24) {
                            return vo6Var24;
                        }
                    }
                } else {
                    if (i51 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj27);
                }
                return Unit.a;
            case 24:
                if (continuation instanceof y400) {
                    y400Var = (y400) continuation;
                    int i52 = y400Var.i;
                    if ((i52 & Level.ALL_INT) != 0) {
                        y400Var.i = i52 - Level.ALL_INT;
                    } else {
                        y400Var = new y400(this, continuation);
                    }
                } else {
                    y400Var = new y400(this, continuation);
                }
                Object obj28 = y400Var.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i53 = y400Var.i;
                if (i53 == 0) {
                    hzg.W(obj28);
                    Boolean boolValueOf3 = Boolean.valueOf(szi.X(((o500) obj).c).d);
                    y400Var.i = 1;
                    if (addVar.emit(boolValueOf3, y400Var) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (i53 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj28);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (continuation instanceof a500) {
                    a500Var = (a500) continuation;
                    int i54 = a500Var.i;
                    if ((i54 & Level.ALL_INT) != 0) {
                        a500Var.i = i54 - Level.ALL_INT;
                    } else {
                        a500Var = new a500(this, continuation);
                    }
                } else {
                    a500Var = new a500(this, continuation);
                }
                Object obj29 = a500Var.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i55 = a500Var.i;
                if (i55 == 0) {
                    hzg.W(obj29);
                    t60 t60Var2 = ((eb00) obj).a;
                    a500Var.i = 1;
                    if (addVar.emit(t60Var2, a500Var) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (i55 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj29);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof c500) {
                    c500Var = (c500) continuation;
                    int i56 = c500Var.i;
                    if ((i56 & Level.ALL_INT) != 0) {
                        c500Var.i = i56 - Level.ALL_INT;
                    } else {
                        c500Var = new c500(this, continuation);
                    }
                } else {
                    c500Var = new c500(this, continuation);
                }
                Object obj30 = c500Var.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i57 = c500Var.i;
                if (i57 == 0) {
                    hzg.W(obj30);
                    v30 v30Var4 = new v30(((t60) obj).f.b);
                    c500Var.i = 1;
                    if (addVar.emit(v30Var4, c500Var) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (i57 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj30);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (continuation instanceof f500) {
                    f500Var = (f500) continuation;
                    int i58 = f500Var.i;
                    if ((i58 & Level.ALL_INT) != 0) {
                        f500Var.i = i58 - Level.ALL_INT;
                    } else {
                        f500Var = new f500(this, continuation);
                    }
                } else {
                    f500Var = new f500(this, continuation);
                }
                Object obj31 = f500Var.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i59 = f500Var.i;
                if (i59 == 0) {
                    hzg.W(obj31);
                    Boolean boolValueOf4 = Boolean.valueOf(((fb00) obj) instanceof db00);
                    f500Var.i = 1;
                    if (addVar.emit(boolValueOf4, f500Var) == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (i59 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj31);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (continuation instanceof h500) {
                    h500Var = (h500) continuation;
                    int i60 = h500Var.i;
                    if ((i60 & Level.ALL_INT) != 0) {
                        h500Var.i = i60 - Level.ALL_INT;
                    } else {
                        h500Var = new h500(this, continuation);
                    }
                } else {
                    h500Var = new h500(this, continuation);
                }
                Object obj32 = h500Var.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i61 = h500Var.i;
                if (i61 == 0) {
                    hzg.W(obj32);
                    t60 t60Var3 = ((eb00) obj).a;
                    i400 i400Var = new i400(t60Var3.f.a, t60Var3.l.b.a, t60Var3.k.b);
                    h500Var.i = 1;
                    if (addVar.emit(i400Var, h500Var) == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (i61 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj32);
                }
                return Unit.a;
            default:
                if (continuation instanceof j500) {
                    j500Var = (j500) continuation;
                    int i62 = j500Var.i;
                    if ((i62 & Level.ALL_INT) != 0) {
                        j500Var.i = i62 - Level.ALL_INT;
                    } else {
                        j500Var = new j500(this, continuation);
                    }
                } else {
                    j500Var = new j500(this, continuation);
                }
                Object obj33 = j500Var.h;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                int i63 = j500Var.i;
                if (i63 == 0) {
                    hzg.W(obj33);
                    v30 v30Var5 = new v30(((t60) obj).f.b);
                    j500Var.i = 1;
                    if (addVar.emit(v30Var5, j500Var) == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (i63 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj33);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ a9z(add addVar, zxm zxmVar, byte b) {
        this.b = b;
        this.c = addVar;
    }
}

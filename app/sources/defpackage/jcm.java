package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jcm implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;

    public jcm(add addVar, qnm qnmVar) {
        this.b = (byte) 29;
        this.c = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0213  */
    /* JADX WARN: Code duplicated, block: B:128:0x025a  */
    /* JADX WARN: Code duplicated, block: B:146:0x029f  */
    /* JADX WARN: Code duplicated, block: B:162:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:178:0x0325  */
    /* JADX WARN: Code duplicated, block: B:194:0x036f  */
    /* JADX WARN: Code duplicated, block: B:210:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:226:0x0400  */
    /* JADX WARN: Code duplicated, block: B:244:0x0448  */
    /* JADX WARN: Code duplicated, block: B:266:0x048e  */
    /* JADX WARN: Code duplicated, block: B:277:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:293:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:309:0x0541  */
    /* JADX WARN: Code duplicated, block: B:325:0x058a  */
    /* JADX WARN: Code duplicated, block: B:341:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:357:0x0614  */
    /* JADX WARN: Code duplicated, block: B:373:0x065d  */
    /* JADX WARN: Code duplicated, block: B:392:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:414:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:436:0x0745  */
    /* JADX WARN: Code duplicated, block: B:454:0x078c  */
    /* JADX WARN: Code duplicated, block: B:475:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:496:0x0824  */
    /* JADX WARN: Code duplicated, block: B:512:0x0867  */
    /* JADX WARN: Code duplicated, block: B:528:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:544:0x08f5  */
    /* JADX WARN: Code duplicated, block: B:560:0x093b  */
    /* JADX WARN: Code duplicated, block: B:576:0x097e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0168  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        icm icmVar;
        lcm lcmVar;
        ncm ncmVar;
        pcm pcmVar;
        udm udmVar;
        wdm wdmVar;
        fem femVar;
        jem jemVar;
        nem nemVar;
        pem pemVar;
        rem remVar;
        tem temVar;
        vem vemVar;
        xem xemVar;
        zem zemVar;
        bfm bfmVar;
        dfm dfmVar;
        ffm ffmVar;
        oim oimVar;
        mim mimVar;
        hjm hjmVar;
        ckm ckmVar;
        gkm gkmVar;
        kkm kkmVar;
        llm llmVar;
        nlm nlmVar;
        ylm ylmVar;
        dmm dmmVar;
        imm immVar;
        nnm nnmVar;
        int i;
        eez eezVar;
        pnm pnmVar;
        ArrayList arrayList;
        add addVar;
        int i2;
        gnm gnmVar;
        cuq cuqVar;
        gnm gnmVar2;
        byte b = this.b;
        add addVar2 = this.c;
        int i3 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof icm) {
                    icmVar = (icm) continuation;
                    int i4 = icmVar.i;
                    if ((i4 & Level.ALL_INT) != 0) {
                        icmVar.i = i4 - Level.ALL_INT;
                    } else {
                        icmVar = new icm(this, continuation);
                    }
                } else {
                    icmVar = new icm(this, continuation);
                }
                Object obj2 = icmVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i5 = icmVar.i;
                if (i5 == 0) {
                    hzg.W(obj2);
                    Unit unit = Unit.a;
                    icmVar.i = 1;
                    if (addVar2.emit(unit, icmVar) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i5 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof lcm) {
                    lcmVar = (lcm) continuation;
                    int i6 = lcmVar.i;
                    if ((i6 & Level.ALL_INT) != 0) {
                        lcmVar.i = i6 - Level.ALL_INT;
                    } else {
                        lcmVar = new lcm(this, continuation);
                    }
                } else {
                    lcmVar = new lcm(this, continuation);
                }
                Object obj3 = lcmVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i7 = lcmVar.i;
                if (i7 == 0) {
                    hzg.W(obj3);
                    Unit unit2 = Unit.a;
                    lcmVar.i = 1;
                    if (addVar2.emit(unit2, lcmVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i7 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            case 2:
                if (continuation instanceof ncm) {
                    ncmVar = (ncm) continuation;
                    int i8 = ncmVar.i;
                    if ((i8 & Level.ALL_INT) != 0) {
                        ncmVar.i = i8 - Level.ALL_INT;
                    } else {
                        ncmVar = new ncm(this, continuation);
                    }
                } else {
                    ncmVar = new ncm(this, continuation);
                }
                Object obj4 = ncmVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i9 = ncmVar.i;
                if (i9 == 0) {
                    hzg.W(obj4);
                    ((Boolean) obj).getClass();
                    Unit unit3 = Unit.a;
                    ncmVar.i = 1;
                    if (addVar2.emit(unit3, ncmVar) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i9 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 3:
                if (continuation instanceof pcm) {
                    pcmVar = (pcm) continuation;
                    int i10 = pcmVar.i;
                    if ((i10 & Level.ALL_INT) != 0) {
                        pcmVar.i = i10 - Level.ALL_INT;
                    } else {
                        pcmVar = new pcm(this, continuation);
                    }
                } else {
                    pcmVar = new pcm(this, continuation);
                }
                Object obj5 = pcmVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i11 = pcmVar.i;
                if (i11 == 0) {
                    hzg.W(obj5);
                    Unit unit4 = Unit.a;
                    pcmVar.i = 1;
                    if (addVar2.emit(unit4, pcmVar) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (i11 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
            case 4:
                if (continuation instanceof udm) {
                    udmVar = (udm) continuation;
                    int i12 = udmVar.i;
                    if ((i12 & Level.ALL_INT) != 0) {
                        udmVar.i = i12 - Level.ALL_INT;
                    } else {
                        udmVar = new udm(this, continuation);
                    }
                } else {
                    udmVar = new udm(this, continuation);
                }
                Object obj6 = udmVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i13 = udmVar.i;
                if (i13 == 0) {
                    hzg.W(obj6);
                    Boolean boolValueOf = Boolean.valueOf(((Set) obj).contains(qlo.YourWaypointsOverlay));
                    udmVar.i = 1;
                    if (addVar2.emit(boolValueOf, udmVar) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (i13 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
            case 5:
                if (continuation instanceof wdm) {
                    wdmVar = (wdm) continuation;
                    int i14 = wdmVar.i;
                    if ((i14 & Level.ALL_INT) != 0) {
                        wdmVar.i = i14 - Level.ALL_INT;
                    } else {
                        wdmVar = new wdm(this, continuation);
                    }
                } else {
                    wdmVar = new wdm(this, continuation);
                }
                Object obj7 = wdmVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i15 = wdmVar.i;
                if (i15 == 0) {
                    hzg.W(obj7);
                    n2f n2fVar = ((ypm) obj).d;
                    wdmVar.i = 1;
                    if (addVar2.emit(n2fVar, wdmVar) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (i15 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj7);
                }
                return Unit.a;
            case 6:
                if (continuation instanceof fem) {
                    femVar = (fem) continuation;
                    int i16 = femVar.i;
                    if ((i16 & Level.ALL_INT) != 0) {
                        femVar.i = i16 - Level.ALL_INT;
                    } else {
                        femVar = new fem(this, continuation);
                    }
                } else {
                    femVar = new fem(this, continuation);
                }
                Object obj8 = femVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i17 = femVar.i;
                if (i17 == 0) {
                    hzg.W(obj8);
                    sm2 sm2Var = (sm2) obj;
                    if (sm2Var.c && sm2Var.a != 0) {
                        femVar.i = 1;
                        if (addVar2.emit(obj, femVar) == vo6Var7) {
                            return vo6Var7;
                        }
                    }
                } else {
                    if (i17 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj8);
                }
                return Unit.a;
            case 7:
                if (continuation instanceof jem) {
                    jemVar = (jem) continuation;
                    int i18 = jemVar.i;
                    if ((i18 & Level.ALL_INT) != 0) {
                        jemVar.i = i18 - Level.ALL_INT;
                    } else {
                        jemVar = new jem(this, continuation);
                    }
                } else {
                    jemVar = new jem(this, continuation);
                }
                Object obj9 = jemVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i19 = jemVar.i;
                if (i19 == 0) {
                    hzg.W(obj9);
                    sm2 sm2Var2 = (sm2) obj;
                    if (sm2Var2.c && sm2Var2.a != 0) {
                        jemVar.i = 1;
                        if (addVar2.emit(obj, jemVar) == vo6Var8) {
                            return vo6Var8;
                        }
                    }
                } else {
                    if (i19 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj9);
                }
                return Unit.a;
            case 8:
                if (continuation instanceof nem) {
                    nemVar = (nem) continuation;
                    int i20 = nemVar.i;
                    if ((i20 & Level.ALL_INT) != 0) {
                        nemVar.i = i20 - Level.ALL_INT;
                    } else {
                        nemVar = new nem(this, continuation);
                    }
                } else {
                    nemVar = new nem(this, continuation);
                }
                Object obj10 = nemVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i21 = nemVar.i;
                if (i21 == 0) {
                    hzg.W(obj10);
                    if (((Boolean) obj).booleanValue()) {
                        nemVar.i = 1;
                        if (addVar2.emit(obj, nemVar) == vo6Var9) {
                            return vo6Var9;
                        }
                    }
                } else {
                    if (i21 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj10);
                }
                return Unit.a;
            case 9:
                if (continuation instanceof pem) {
                    pemVar = (pem) continuation;
                    int i22 = pemVar.i;
                    if ((i22 & Level.ALL_INT) != 0) {
                        pemVar.i = i22 - Level.ALL_INT;
                    } else {
                        pemVar = new pem(this, continuation);
                    }
                } else {
                    pemVar = new pem(this, continuation);
                }
                Object obj11 = pemVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i23 = pemVar.i;
                if (i23 == 0) {
                    hzg.W(obj11);
                    t60 t60Var = (t60) obj;
                    v30 v30Var = t60Var != null ? new v30(t60Var.f.b) : null;
                    pemVar.i = 1;
                    if (addVar2.emit(v30Var, pemVar) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (i23 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj11);
                }
                return Unit.a;
            case 10:
                if (continuation instanceof rem) {
                    remVar = (rem) continuation;
                    int i24 = remVar.i;
                    if ((i24 & Level.ALL_INT) != 0) {
                        remVar.i = i24 - Level.ALL_INT;
                    } else {
                        remVar = new rem(this, continuation);
                    }
                } else {
                    remVar = new rem(this, continuation);
                }
                Object obj12 = remVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i25 = remVar.i;
                if (i25 == 0) {
                    hzg.W(obj12);
                    h40 h40Var = (h40) obj;
                    f40 f40Var = h40Var != null ? new f40(h40Var.b) : null;
                    remVar.i = 1;
                    if (addVar2.emit(f40Var, remVar) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (i25 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj12);
                }
                return Unit.a;
            case 11:
                if (continuation instanceof tem) {
                    temVar = (tem) continuation;
                    int i26 = temVar.i;
                    if ((i26 & Level.ALL_INT) != 0) {
                        temVar.i = i26 - Level.ALL_INT;
                    } else {
                        temVar = new tem(this, continuation);
                    }
                } else {
                    temVar = new tem(this, continuation);
                }
                Object obj13 = temVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i27 = temVar.i;
                if (i27 == 0) {
                    hzg.W(obj13);
                    Boolean boolValueOf2 = Boolean.valueOf(((b40.a) obj) != null);
                    temVar.i = 1;
                    if (addVar2.emit(boolValueOf2, temVar) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (i27 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj13);
                }
                return Unit.a;
            case 12:
                if (continuation instanceof vem) {
                    vemVar = (vem) continuation;
                    int i28 = vemVar.i;
                    if ((i28 & Level.ALL_INT) != 0) {
                        vemVar.i = i28 - Level.ALL_INT;
                    } else {
                        vemVar = new vem(this, continuation);
                    }
                } else {
                    vemVar = new vem(this, continuation);
                }
                Object obj14 = vemVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i29 = vemVar.i;
                if (i29 == 0) {
                    hzg.W(obj14);
                    lvp lvpVar = (lvp) obj;
                    lvpVar.getClass();
                    Object objI0 = yg8.i0(lvpVar);
                    vemVar.i = 1;
                    if (addVar2.emit(objI0, vemVar) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (i29 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj14);
                }
                return Unit.a;
            case 13:
                if (continuation instanceof xem) {
                    xemVar = (xem) continuation;
                    int i30 = xemVar.i;
                    if ((i30 & Level.ALL_INT) != 0) {
                        xemVar.i = i30 - Level.ALL_INT;
                    } else {
                        xemVar = new xem(this, continuation);
                    }
                } else {
                    xemVar = new xem(this, continuation);
                }
                Object obj15 = xemVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i31 = xemVar.i;
                if (i31 == 0) {
                    hzg.W(obj15);
                    Object obj16 = ((Pair) obj).c;
                    xemVar.i = 1;
                    if (addVar2.emit(obj16, xemVar) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (i31 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj15);
                }
                return Unit.a;
            case 14:
                if (continuation instanceof zem) {
                    zemVar = (zem) continuation;
                    int i32 = zemVar.i;
                    if ((i32 & Level.ALL_INT) != 0) {
                        zemVar.i = i32 - Level.ALL_INT;
                    } else {
                        zemVar = new zem(this, continuation);
                    }
                } else {
                    zemVar = new zem(this, continuation);
                }
                Object obj17 = zemVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i33 = zemVar.i;
                if (i33 == 0) {
                    hzg.W(obj17);
                    Boolean boolValueOf3 = Boolean.valueOf(((ypm) obj).m);
                    zemVar.i = 1;
                    if (addVar2.emit(boolValueOf3, zemVar) == vo6Var15) {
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
            case 15:
                if (continuation instanceof bfm) {
                    bfmVar = (bfm) continuation;
                    int i34 = bfmVar.i;
                    if ((i34 & Level.ALL_INT) != 0) {
                        bfmVar.i = i34 - Level.ALL_INT;
                    } else {
                        bfmVar = new bfm(this, continuation);
                    }
                } else {
                    bfmVar = new bfm(this, continuation);
                }
                Object obj18 = bfmVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i35 = bfmVar.i;
                if (i35 == 0) {
                    hzg.W(obj18);
                    Boolean boolValueOf4 = Boolean.valueOf(((eez) obj).isRecording());
                    bfmVar.i = 1;
                    if (addVar2.emit(boolValueOf4, bfmVar) == vo6Var16) {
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
            case 16:
                if (continuation instanceof dfm) {
                    dfmVar = (dfm) continuation;
                    int i36 = dfmVar.i;
                    if ((i36 & Level.ALL_INT) != 0) {
                        dfmVar.i = i36 - Level.ALL_INT;
                    } else {
                        dfmVar = new dfm(this, continuation);
                    }
                } else {
                    dfmVar = new dfm(this, continuation);
                }
                Object obj19 = dfmVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i37 = dfmVar.i;
                if (i37 == 0) {
                    hzg.W(obj19);
                    Boolean boolValueOf5 = Boolean.valueOf(((eez) obj).isRecording());
                    dfmVar.i = 1;
                    if (addVar2.emit(boolValueOf5, dfmVar) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (i37 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj19);
                }
                return Unit.a;
            case 17:
                if (continuation instanceof ffm) {
                    ffmVar = (ffm) continuation;
                    int i38 = ffmVar.i;
                    if ((i38 & Level.ALL_INT) != 0) {
                        ffmVar.i = i38 - Level.ALL_INT;
                    } else {
                        ffmVar = new ffm(this, continuation);
                    }
                } else {
                    ffmVar = new ffm(this, continuation);
                }
                Object obj20 = ffmVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i39 = ffmVar.i;
                if (i39 == 0) {
                    hzg.W(obj20);
                    ((Boolean) obj).getClass();
                    Unit unit5 = Unit.a;
                    ffmVar.i = 1;
                    if (addVar2.emit(unit5, ffmVar) == vo6Var18) {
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
            case 18:
                if (continuation instanceof oim) {
                    oimVar = (oim) continuation;
                    int i40 = oimVar.i;
                    if ((i40 & Level.ALL_INT) != 0) {
                        oimVar.i = i40 - Level.ALL_INT;
                    } else {
                        oimVar = new oim(this, continuation);
                    }
                } else {
                    oimVar = new oim(this, continuation);
                }
                Object obj21 = oimVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i41 = oimVar.i;
                if (i41 == 0) {
                    hzg.W(obj21);
                    w7s w7sVar = (w7s) obj;
                    u7s u7sVar = w7sVar instanceof u7s ? (u7s) w7sVar : null;
                    if (u7sVar == null) {
                        mimVar = null;
                    } else {
                        if (!u7sVar.e.isActivelyRecording()) {
                            u7sVar = null;
                        }
                        if (u7sVar != null) {
                            mimVar = new mim(u7sVar.j, u7sVar.m != null);
                        } else {
                            mimVar = null;
                        }
                    }
                    oimVar.i = 1;
                    if (addVar2.emit(mimVar, oimVar) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (i41 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj21);
                }
                return Unit.a;
            case 19:
                if (continuation instanceof hjm) {
                    hjmVar = (hjm) continuation;
                    int i42 = hjmVar.i;
                    if ((i42 & Level.ALL_INT) != 0) {
                        hjmVar.i = i42 - Level.ALL_INT;
                    } else {
                        hjmVar = new hjm(this, continuation);
                    }
                } else {
                    hjmVar = new hjm(this, continuation);
                }
                Object obj22 = hjmVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i43 = hjmVar.i;
                if (i43 == 0) {
                    hzg.W(obj22);
                    if (((Boolean) obj).booleanValue()) {
                        hjmVar.i = 1;
                        if (addVar2.emit(obj, hjmVar) == vo6Var20) {
                            return vo6Var20;
                        }
                    }
                } else {
                    if (i43 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj22);
                }
                return Unit.a;
            case 20:
                if (continuation instanceof ckm) {
                    ckmVar = (ckm) continuation;
                    int i44 = ckmVar.i;
                    if ((i44 & Level.ALL_INT) != 0) {
                        ckmVar.i = i44 - Level.ALL_INT;
                    } else {
                        ckmVar = new ckm(this, continuation);
                    }
                } else {
                    ckmVar = new ckm(this, continuation);
                }
                Object obj23 = ckmVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i45 = ckmVar.i;
                if (i45 == 0) {
                    hzg.W(obj23);
                    Boolean boolValueOf6 = Boolean.valueOf(((eez) obj).isRecording());
                    ckmVar.i = 1;
                    if (addVar2.emit(boolValueOf6, ckmVar) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (i45 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj23);
                }
                return Unit.a;
            case 21:
                if (continuation instanceof gkm) {
                    gkmVar = (gkm) continuation;
                    int i46 = gkmVar.i;
                    if ((i46 & Level.ALL_INT) != 0) {
                        gkmVar.i = i46 - Level.ALL_INT;
                    } else {
                        gkmVar = new gkm(this, continuation);
                    }
                } else {
                    gkmVar = new gkm(this, continuation);
                }
                Object obj24 = gkmVar.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i47 = gkmVar.i;
                if (i47 == 0) {
                    hzg.W(obj24);
                    Long l = new Long(((zjm) obj).a);
                    gkmVar.i = 1;
                    if (addVar2.emit(l, gkmVar) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (i47 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj24);
                }
                return Unit.a;
            case 22:
                if (continuation instanceof kkm) {
                    kkmVar = (kkm) continuation;
                    int i48 = kkmVar.i;
                    if ((i48 & Level.ALL_INT) != 0) {
                        kkmVar.i = i48 - Level.ALL_INT;
                    } else {
                        kkmVar = new kkm(this, continuation);
                    }
                } else {
                    kkmVar = new kkm(this, continuation);
                }
                Object obj25 = kkmVar.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i49 = kkmVar.i;
                if (i49 == 0) {
                    hzg.W(obj25);
                    Boolean boolValueOf7 = Boolean.valueOf(!((Boolean) obj).booleanValue());
                    kkmVar.i = 1;
                    if (addVar2.emit(boolValueOf7, kkmVar) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (i49 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj25);
                }
                return Unit.a;
            case 23:
                if (continuation instanceof llm) {
                    llmVar = (llm) continuation;
                    int i50 = llmVar.i;
                    if ((i50 & Level.ALL_INT) != 0) {
                        llmVar.i = i50 - Level.ALL_INT;
                    } else {
                        llmVar = new llm(this, continuation);
                    }
                } else {
                    llmVar = new llm(this, continuation);
                }
                Object obj26 = llmVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i51 = llmVar.i;
                if (i51 == 0) {
                    hzg.W(obj26);
                    i43 i43Var = ((qlm) obj).i;
                    llmVar.i = 1;
                    if (addVar2.emit(i43Var, llmVar) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (i51 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj26);
                }
                return Unit.a;
            case 24:
                if (continuation instanceof nlm) {
                    nlmVar = (nlm) continuation;
                    int i52 = nlmVar.i;
                    if ((i52 & Level.ALL_INT) != 0) {
                        nlmVar.i = i52 - Level.ALL_INT;
                    } else {
                        nlmVar = new nlm(this, continuation);
                    }
                } else {
                    nlmVar = new nlm(this, continuation);
                }
                Object obj27 = nlmVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i53 = nlmVar.i;
                if (i53 == 0) {
                    hzg.W(obj27);
                    Set set = ((qlm) obj).j;
                    nlmVar.i = 1;
                    if (addVar2.emit(set, nlmVar) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (i53 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj27);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (continuation instanceof ylm) {
                    ylmVar = (ylm) continuation;
                    int i54 = ylmVar.i;
                    if ((i54 & Level.ALL_INT) != 0) {
                        ylmVar.i = i54 - Level.ALL_INT;
                    } else {
                        ylmVar = new ylm(this, continuation);
                    }
                } else {
                    ylmVar = new ylm(this, continuation);
                }
                Object obj28 = ylmVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i55 = ylmVar.i;
                if (i55 == 0) {
                    hzg.W(obj28);
                    if (((f7w) obj) != f7w.Hidden) {
                        ylmVar.i = 1;
                        if (addVar2.emit(obj, ylmVar) == vo6Var26) {
                            return vo6Var26;
                        }
                    }
                } else {
                    if (i55 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj28);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof dmm) {
                    dmmVar = (dmm) continuation;
                    int i56 = dmmVar.i;
                    if ((i56 & Level.ALL_INT) != 0) {
                        dmmVar.i = i56 - Level.ALL_INT;
                    } else {
                        dmmVar = new dmm(this, continuation);
                    }
                } else {
                    dmmVar = new dmm(this, continuation);
                }
                Object obj29 = dmmVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i57 = dmmVar.i;
                if (i57 == 0) {
                    hzg.W(obj29);
                    if (((Boolean) obj).booleanValue()) {
                        dmmVar.i = 1;
                        if (addVar2.emit(obj, dmmVar) == vo6Var27) {
                            return vo6Var27;
                        }
                    }
                } else {
                    if (i57 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj29);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (continuation instanceof imm) {
                    immVar = (imm) continuation;
                    int i58 = immVar.i;
                    if ((i58 & Level.ALL_INT) != 0) {
                        immVar.i = i58 - Level.ALL_INT;
                    } else {
                        immVar = new imm(this, continuation);
                    }
                } else {
                    immVar = new imm(this, continuation);
                }
                Object obj30 = immVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i59 = immVar.i;
                if (i59 == 0) {
                    hzg.W(obj30);
                    Pair pair = (Pair) obj;
                    if (((f7w) pair.b) != ((f7w) pair.c)) {
                        immVar.i = 1;
                        if (addVar2.emit(obj, immVar) == vo6Var28) {
                            return vo6Var28;
                        }
                    }
                } else {
                    if (i59 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj30);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                boolean z = false;
                if (continuation instanceof nnm) {
                    nnmVar = (nnm) continuation;
                    int i60 = nnmVar.i;
                    if ((i60 & Level.ALL_INT) != 0) {
                        nnmVar.i = i60 - Level.ALL_INT;
                    } else {
                        nnmVar = new nnm(this, continuation);
                    }
                } else {
                    nnmVar = new nnm(this, continuation);
                }
                Object obj31 = nnmVar.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i61 = nnmVar.i;
                if (i61 == 0) {
                    hzg.W(obj31);
                    w7s w7sVar2 = (w7s) obj;
                    u7s u7sVar2 = w7sVar2 instanceof u7s ? (u7s) w7sVar2 : null;
                    if (u7sVar2 == null || (eezVar = u7sVar2.e) == null) {
                        i = 1;
                    } else {
                        i = 1;
                        if (eezVar.isRecording()) {
                            z = true;
                        }
                    }
                    Boolean boolValueOf8 = Boolean.valueOf(z);
                    nnmVar.i = i;
                    if (addVar2.emit(boolValueOf8, nnmVar) == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (i61 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj31);
                }
                return Unit.a;
            default:
                if (continuation instanceof pnm) {
                    pnmVar = (pnm) continuation;
                    int i62 = pnmVar.i;
                    if ((i62 & Level.ALL_INT) != 0) {
                        pnmVar.i = i62 - Level.ALL_INT;
                    } else {
                        pnmVar = new pnm(this, continuation);
                    }
                } else {
                    pnmVar = new pnm(this, continuation);
                }
                Object obj32 = pnmVar.h;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                int i63 = pnmVar.i;
                if (i63 == 0) {
                    hzg.W(obj32);
                    b1l b1lVar = (b1l) obj;
                    if (b1lVar != null) {
                        List list = b1lVar.c;
                        ArrayList arrayList2 = new ArrayList();
                        int i64 = 0;
                        for (Object obj33 : list) {
                            int i65 = i64 + 1;
                            if (i64 < 0) {
                                iz4.p();
                                throw null;
                            }
                            z0l z0lVar = (z0l) obj33;
                            List list2 = z0lVar.a;
                            if (list2.isEmpty()) {
                                list2 = null;
                            }
                            if (list2 != null) {
                                List list3 = list2;
                                ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
                                Iterator it = list3.iterator();
                                while (it.hasNext()) {
                                    vie vieVar = ((y0l) it.next()).a;
                                    int i66 = i3;
                                    double d = vieVar.b;
                                    double d2 = vieVar.c;
                                    double[] dArr = new double[2];
                                    dArr[0] = d;
                                    dArr[i66] = d2;
                                    arrayList3.add(dArr);
                                    i3 = i66;
                                    addVar2 = addVar2;
                                }
                                addVar = addVar2;
                                i2 = i3;
                                gnmVar = null;
                                double[][] dArr2 = (double[][]) arrayList3.toArray(new double[0][]);
                                List listJ = iz4.j(fg9.LATITUDE, fg9.LONGITUDE);
                                Double dValueOf = Double.valueOf(100000.0d);
                                cuqVar = new cuq(dArr2, new guq(listJ, iz4.j(dValueOf, dValueOf)));
                            } else {
                                addVar = addVar2;
                                i2 = i3;
                                gnmVar = null;
                                cuqVar = null;
                            }
                            if (cuqVar != null) {
                                wbv wbvVar = z0lVar.b;
                                List list4 = z0lVar.a;
                                ArrayList arrayList4 = new ArrayList(jz4.q(10, list4));
                                Iterator it2 = list4.iterator();
                                while (it2.hasNext()) {
                                    arrayList4.add(((y0l) it2.next()).a);
                                }
                                rie rieVarV = wgj.V(arrayList4);
                                gnmVar2 = new gnm(i64, wbvVar, cuqVar, rieVarV != null ? rbw.toSimpleBounds(rieVarV) : gnmVar);
                            } else {
                                gnmVar2 = gnmVar;
                            }
                            if (gnmVar2 != null) {
                                arrayList2.add(gnmVar2);
                            }
                            i64 = i65;
                            i3 = i2;
                            addVar2 = addVar;
                        }
                        arrayList = arrayList2;
                    } else {
                        arrayList = null;
                    }
                    add addVar3 = addVar2;
                    pnmVar.i = i3;
                    if (addVar3.emit(arrayList, pnmVar) == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (i63 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj32);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ jcm(add addVar, byte b) {
        this.b = b;
        this.c = addVar;
    }
}

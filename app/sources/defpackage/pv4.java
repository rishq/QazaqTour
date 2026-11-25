package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.a;
import com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig$PrivacyCheck$Share;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pv4 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public bw4 i;
    public du4 j;
    public Object k;
    public byte l;
    public final /* synthetic */ bw4 m;
    public final /* synthetic */ bw4 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pv4(bw4 bw4Var, Continuation continuation, bw4 bw4Var2, byte b) {
        super(2, continuation);
        this.h = b;
        this.m = bw4Var;
        this.n = bw4Var2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        bw4 bw4Var = this.n;
        bw4 bw4Var2 = this.m;
        switch (b) {
            case 0:
                return new pv4(bw4Var2, continuation, bw4Var, (byte) 0);
            case 1:
                return new pv4(bw4Var2, continuation, bw4Var, (byte) 1);
            case 2:
                return new pv4(bw4Var2, continuation, bw4Var, (byte) 2);
            case 3:
                return new pv4(bw4Var2, continuation, bw4Var, (byte) 3);
            case 4:
                return new pv4(bw4Var2, continuation, bw4Var, (byte) 4);
            case 5:
                return new pv4(bw4Var2, continuation, bw4Var, (byte) 5);
            case 6:
                return new pv4(bw4Var2, continuation, bw4Var, (byte) 6);
            default:
                return new pv4(bw4Var2, continuation, bw4Var, (byte) 7);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
        }
        return ((pv4) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:132:0x0284  */
    /* JADX WARN: Code duplicated, block: B:133:0x0295  */
    /* JADX WARN: Code duplicated, block: B:163:0x0330  */
    /* JADX WARN: Code duplicated, block: B:165:0x0347  */
    /* JADX WARN: Code duplicated, block: B:167:0x0359  */
    /* JADX WARN: Code duplicated, block: B:169:0x035f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0371  */
    /* JADX WARN: Code duplicated, block: B:173:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:233:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:264:0x0563  */
    /* JADX WARN: Code duplicated, block: B:265:0x057a  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d6  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        du4 du4Var;
        Object objO;
        Object objO2;
        j020 j020Var;
        g220 g220Var;
        boolean zF;
        bw4 bw4Var;
        du4 du4Var2;
        Object objO3;
        Object objO4;
        j020 j020Var2;
        g220 g220Var2;
        av4 av4Var;
        qxa qxaVar;
        du4 du4Var3;
        Object objO5;
        Object objO6;
        j020 j020Var3;
        g220 g220Var3;
        du4 du4Var4;
        Object objO7;
        Object objO8;
        j020 j020Var4;
        g220 g220Var4;
        List list;
        ex4 ex4Var;
        long j;
        qxa qxaVar2;
        fv4 fv4Var;
        bv4 bv4Var;
        qxa qxaVar3;
        du4 du4Var5;
        Object objO9;
        Object objO10;
        j020 j020Var5;
        g220 g220Var5;
        du4 du4Var6;
        Object objO11;
        Object objO12;
        j020 j020Var6;
        g220 g220Var6;
        qu4 qu4Var;
        qu4 qu4Var2;
        gv4 gv4Var;
        qxa qxaVar4;
        du4 du4Var7;
        Object objO13;
        Object objO14;
        j020 j020Var7;
        g220 g220Var7;
        du4 du4Var8;
        Object objO15;
        Object objO16;
        j020 j020Var8;
        g220 g220Var8;
        dv4 dv4Var;
        boolean z;
        qxa qxaVar5;
        byte b = this.h;
        byte b2 = 12;
        byte b3 = 0;
        byte b4 = 29;
        bw4 bw4Var2 = this.n;
        bw4 bw4Var3 = this.m;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                byte b5 = this.l;
                Continuation continuation2 = null;
                if (b5 == 0) {
                    hzg.W(obj);
                    Object value = bw4Var3.w.getValue();
                    du4Var = value instanceof du4 ? (du4) value : null;
                    if (du4Var != null) {
                        a90 a90Var = bw4Var3.F;
                        this.i = bw4Var3;
                        this.j = null;
                        this.k = du4Var;
                        this.l = (byte) 1;
                        objO = cn3.O(a90Var, this);
                        if (objO != vo6Var) {
                        }
                        return vo6Var;
                    }
                    return Unit.a;
                }
                if (b5 == 1) {
                    du4Var = (du4) this.k;
                    bw4Var3 = this.i;
                    hzg.W(obj);
                    objO = obj;
                } else {
                    if (b5 != 2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j020Var = (j020) this.k;
                    hzg.W(obj);
                    objO2 = obj;
                }
                g220Var = (g220) objO2;
                if (g220Var != null && (g220Var instanceof f220)) {
                    zF = Intrinsics.f(j020Var.f(), a.Companion.getONLY_ME());
                    bw4Var = this.n;
                    if (zF) {
                        bw4Var.E = mv4.Share;
                        bw4Var.K6(new CollaboratorActionModalDialogConfig$PrivacyCheck$Share(j020Var.b()));
                    } else {
                        ln1.f0(a930.G(bw4Var), null, null, new qv4(bw4Var, j020Var.b(), continuation2, (byte) 1), 3);
                    }
                }
                return Unit.a;
                j020 j020Var9 = (j020) objO;
                if (j020Var9 != null) {
                    e1s e1sVar = bw4Var3.G;
                    this.i = null;
                    this.j = du4Var;
                    this.k = j020Var9;
                    this.l = (byte) 2;
                    objO2 = cn3.O(e1sVar, this);
                    if (objO2 != vo6Var) {
                        j020Var = j020Var9;
                        g220Var = (g220) objO2;
                        if (g220Var != null) {
                            zF = Intrinsics.f(j020Var.f(), a.Companion.getONLY_ME());
                            bw4Var = this.n;
                            if (zF) {
                                ln1.f0(a930.G(bw4Var), null, null, new qv4(bw4Var, j020Var.b(), continuation2, (byte) 1), 3);
                            } else {
                                bw4Var.E = mv4.Share;
                                bw4Var.K6(new CollaboratorActionModalDialogConfig$PrivacyCheck$Share(j020Var.b()));
                            }
                        }
                    }
                    return vo6Var;
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                byte b6 = this.l;
                if (b6 == 0) {
                    hzg.W(obj);
                    Object value2 = bw4Var3.w.getValue();
                    du4Var2 = value2 instanceof du4 ? (du4) value2 : null;
                    if (du4Var2 != null) {
                        a90 a90Var2 = bw4Var3.F;
                        this.i = bw4Var3;
                        this.j = null;
                        this.k = du4Var2;
                        this.l = (byte) 1;
                        objO3 = cn3.O(a90Var2, this);
                        if (objO3 != vo6Var2) {
                        }
                        return vo6Var2;
                    }
                    return Unit.a;
                }
                if (b6 == 1) {
                    du4Var2 = (du4) this.k;
                    bw4Var3 = this.i;
                    hzg.W(obj);
                    objO3 = obj;
                } else {
                    if (b6 != 2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j020Var2 = (j020) this.k;
                    hzg.W(obj);
                    objO4 = obj;
                }
                g220Var2 = (g220) objO4;
                if (g220Var2 != null && (g220Var2 instanceof f220)) {
                    dl20 dl20Var = bw4Var2.c;
                    dl20Var.getClass();
                    av4Var = new av4(j020Var2.b(), j020Var2.e(), false);
                    qxaVar = dl20Var.c;
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(av4Var);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, av4Var, continuation, b4), 3);
                }
                return Unit.a;
                j020 j020Var10 = (j020) objO3;
                if (j020Var10 != null) {
                    e1s e1sVar2 = bw4Var3.G;
                    this.i = null;
                    this.j = du4Var2;
                    this.k = j020Var10;
                    this.l = (byte) 2;
                    objO4 = cn3.O(e1sVar2, this);
                    if (objO4 != vo6Var2) {
                        j020Var2 = j020Var10;
                        g220Var2 = (g220) objO4;
                        if (g220Var2 != null) {
                            dl20 dl20Var2 = bw4Var2.c;
                            dl20Var2.getClass();
                            av4Var = new av4(j020Var2.b(), j020Var2.e(), false);
                            qxaVar = dl20Var2.c;
                            if (qxaVar != null) {
                                ((p8b) qxaVar).b(av4Var);
                            }
                            ln1.f0(a930.G(dl20Var2), null, null, new qs00(dl20Var2, av4Var, continuation, b4), 3);
                        }
                    }
                    return vo6Var2;
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                byte b7 = this.l;
                if (b7 == 0) {
                    hzg.W(obj);
                    Object value3 = bw4Var3.w.getValue();
                    du4Var3 = value3 instanceof du4 ? (du4) value3 : null;
                    if (du4Var3 != null) {
                        a90 a90Var3 = bw4Var3.F;
                        this.i = bw4Var3;
                        this.j = null;
                        this.k = du4Var3;
                        this.l = (byte) 1;
                        objO5 = cn3.O(a90Var3, this);
                        if (objO5 != vo6Var3) {
                        }
                        return vo6Var3;
                    }
                    return Unit.a;
                }
                if (b7 == 1) {
                    du4Var3 = (du4) this.k;
                    bw4Var3 = this.i;
                    hzg.W(obj);
                    objO5 = obj;
                } else {
                    if (b7 != 2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j020Var3 = (j020) this.k;
                    hzg.W(obj);
                    objO6 = obj;
                }
                g220Var3 = (g220) objO6;
                if (g220Var3 != null && (g220Var3 instanceof f220) && bw4Var2.t.isConnected()) {
                    bw4Var2.q.b(new ou4(String.valueOf(j020Var3.b()), bw4Var2.e.k.r(j020Var3.c())));
                    bw4Var2.B6();
                }
                return Unit.a;
                j020 j020Var11 = (j020) objO5;
                if (j020Var11 != null) {
                    e1s e1sVar3 = bw4Var3.G;
                    this.i = null;
                    this.j = du4Var3;
                    this.k = j020Var11;
                    this.l = (byte) 2;
                    objO6 = cn3.O(e1sVar3, this);
                    if (objO6 != vo6Var3) {
                        j020Var3 = j020Var11;
                        g220Var3 = (g220) objO6;
                        if (g220Var3 != null) {
                            bw4Var2.q.b(new ou4(String.valueOf(j020Var3.b()), bw4Var2.e.k.r(j020Var3.c())));
                            bw4Var2.B6();
                        }
                    }
                    return vo6Var3;
                }
                return Unit.a;
            case 3:
                dl20 dl20Var3 = bw4Var2.c;
                ofy ofyVar = bw4Var2.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                byte b8 = this.l;
                if (b8 == 0) {
                    hzg.W(obj);
                    Object value4 = bw4Var3.w.getValue();
                    du4Var4 = value4 instanceof du4 ? (du4) value4 : null;
                    if (du4Var4 != null) {
                        a90 a90Var4 = bw4Var3.F;
                        this.i = bw4Var3;
                        this.j = null;
                        this.k = du4Var4;
                        this.l = (byte) 1;
                        objO7 = cn3.O(a90Var4, this);
                        if (objO7 != vo6Var4) {
                        }
                        return vo6Var4;
                    }
                    return Unit.a;
                }
                if (b8 == 1) {
                    du4 du4Var9 = (du4) this.k;
                    bw4 bw4Var4 = this.i;
                    hzg.W(obj);
                    du4Var4 = du4Var9;
                    bw4Var3 = bw4Var4;
                    objO7 = obj;
                } else {
                    if (b8 != 2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j020Var4 = (j020) this.k;
                    du4Var4 = this.j;
                    hzg.W(obj);
                    objO8 = obj;
                }
                g220Var4 = (g220) objO8;
                if (g220Var4 != null && (g220Var4 instanceof f220)) {
                    tfg tfgVar = du4Var4.a;
                    list = tfgVar.b;
                    ex4Var = (ex4) CollectionsKt.U(tfgVar);
                    j = ex4Var.d;
                    if (!du4Var4.b) {
                        tfj.i(ofyVar.a(), "CollabListViewModel", "onCollaboratorBubbleStackClick: Current user is not a collaborator on this list, navigating to list owner profile", null, 12);
                        dl20Var3.getClass();
                        bv4Var = new bv4(j, ex4Var.g);
                        qxaVar3 = dl20Var3.c;
                        if (qxaVar3 != null) {
                            ((p8b) qxaVar3).b(bv4Var);
                        }
                        ln1.f0(a930.G(dl20Var3), null, null, new qs00(dl20Var3, bv4Var, continuation, b4), 3);
                    } else if (list.size() > 1) {
                        tfj.i(ofyVar.a(), "CollabListViewModel", "onCollaboratorBubbleStackClick: Current user is a collaborator with other collaborators on this list, showing the collaborators drawer", null, 12);
                        dl20Var3.getClass();
                        qxaVar2 = dl20Var3.c;
                        fv4Var = fv4.a;
                        if (qxaVar2 != null) {
                            ((p8b) qxaVar2).b(fv4Var);
                        }
                        ln1.f0(a930.G(dl20Var3), null, null, new qs00(dl20Var3, fv4Var, continuation, b4), 3);
                        bw4Var2.q.b(new fu4(String.valueOf(j020Var4.b()), list.size(), bw4Var2.e.k.r(j)));
                    } else {
                        bw4Var2.B6();
                    }
                }
                return Unit.a;
                j020 j020Var12 = (j020) objO7;
                if (j020Var12 != null) {
                    e1s e1sVar4 = bw4Var3.G;
                    this.i = null;
                    this.j = du4Var4;
                    this.k = j020Var12;
                    this.l = (byte) 2;
                    objO8 = cn3.O(e1sVar4, this);
                    if (objO8 != vo6Var4) {
                        j020Var4 = j020Var12;
                        g220Var4 = (g220) objO8;
                        if (g220Var4 != null) {
                            tfg tfgVar2 = du4Var4.a;
                            list = tfgVar2.b;
                            ex4Var = (ex4) CollectionsKt.U(tfgVar2);
                            j = ex4Var.d;
                            if (!du4Var4.b) {
                                tfj.i(ofyVar.a(), "CollabListViewModel", "onCollaboratorBubbleStackClick: Current user is not a collaborator on this list, navigating to list owner profile", null, 12);
                                dl20Var3.getClass();
                                bv4Var = new bv4(j, ex4Var.g);
                                qxaVar3 = dl20Var3.c;
                                if (qxaVar3 != null) {
                                    ((p8b) qxaVar3).b(bv4Var);
                                }
                                ln1.f0(a930.G(dl20Var3), null, null, new qs00(dl20Var3, bv4Var, continuation, b4), 3);
                            } else if (list.size() > 1) {
                                tfj.i(ofyVar.a(), "CollabListViewModel", "onCollaboratorBubbleStackClick: Current user is a collaborator with other collaborators on this list, showing the collaborators drawer", null, 12);
                                dl20Var3.getClass();
                                qxaVar2 = dl20Var3.c;
                                fv4Var = fv4.a;
                                if (qxaVar2 != null) {
                                    ((p8b) qxaVar2).b(fv4Var);
                                }
                                ln1.f0(a930.G(dl20Var3), null, null, new qs00(dl20Var3, fv4Var, continuation, b4), 3);
                                bw4Var2.q.b(new fu4(String.valueOf(j020Var4.b()), list.size(), bw4Var2.e.k.r(j)));
                            } else {
                                bw4Var2.B6();
                            }
                        }
                    }
                    return vo6Var4;
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                byte b9 = this.l;
                if (b9 == 0) {
                    hzg.W(obj);
                    Object value5 = bw4Var3.w.getValue();
                    du4Var5 = value5 instanceof du4 ? (du4) value5 : null;
                    if (du4Var5 != null) {
                        a90 a90Var5 = bw4Var3.F;
                        this.i = bw4Var3;
                        this.j = null;
                        this.k = du4Var5;
                        this.l = (byte) 1;
                        objO9 = cn3.O(a90Var5, this);
                        if (objO9 != vo6Var5) {
                        }
                        return vo6Var5;
                    }
                    return Unit.a;
                }
                if (b9 == 1) {
                    du4Var5 = (du4) this.k;
                    bw4Var3 = this.i;
                    hzg.W(obj);
                    objO9 = obj;
                } else {
                    if (b9 != 2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j020Var5 = (j020) this.k;
                    hzg.W(obj);
                    objO10 = obj;
                }
                g220Var5 = (g220) objO10;
                if (g220Var5 != null && (g220Var5 instanceof f220)) {
                    if (Intrinsics.f(j020Var5.f(), a.Companion.getONLY_ME())) {
                        bw4Var2.E = mv4.Share;
                        bw4Var2.K6(new CollaboratorActionModalDialogConfig$PrivacyCheck$Share(j020Var5.b()));
                    } else {
                        ln1.f0(a930.G(bw4Var2), null, null, new pv4(bw4Var2, continuation, bw4Var2, b3), 3);
                    }
                }
                return Unit.a;
                j020 j020Var13 = (j020) objO9;
                if (j020Var13 != null) {
                    e1s e1sVar5 = bw4Var3.G;
                    this.i = null;
                    this.j = du4Var5;
                    this.k = j020Var13;
                    this.l = (byte) 2;
                    objO10 = cn3.O(e1sVar5, this);
                    if (objO10 != vo6Var5) {
                        j020Var5 = j020Var13;
                        g220Var5 = (g220) objO10;
                        if (g220Var5 != null) {
                            if (Intrinsics.f(j020Var5.f(), a.Companion.getONLY_ME())) {
                                bw4Var2.E = mv4.Share;
                                bw4Var2.K6(new CollaboratorActionModalDialogConfig$PrivacyCheck$Share(j020Var5.b()));
                            } else {
                                ln1.f0(a930.G(bw4Var2), null, null, new pv4(bw4Var2, continuation, bw4Var2, b3), 3);
                            }
                        }
                    }
                    return vo6Var5;
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                byte b10 = this.l;
                if (b10 == 0) {
                    hzg.W(obj);
                    Object value6 = bw4Var3.w.getValue();
                    du4Var6 = value6 instanceof du4 ? (du4) value6 : null;
                    if (du4Var6 != null) {
                        a90 a90Var6 = bw4Var3.F;
                        this.i = bw4Var3;
                        this.j = null;
                        this.k = du4Var6;
                        this.l = (byte) 1;
                        objO11 = cn3.O(a90Var6, this);
                        if (objO11 != vo6Var6) {
                        }
                        return vo6Var6;
                    }
                    return Unit.a;
                }
                if (b10 == 1) {
                    du4Var6 = (du4) this.k;
                    bw4Var3 = this.i;
                    hzg.W(obj);
                    objO11 = obj;
                } else {
                    if (b10 != 2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j020Var6 = (j020) this.k;
                    hzg.W(obj);
                    objO12 = obj;
                }
                g220Var6 = (g220) objO12;
                if (g220Var6 != null && (g220Var6 instanceof f220)) {
                    ru4 ru4Var = bw4Var2.g;
                    long jB = j020Var6.b();
                    HashMap map = ru4Var.a;
                    l220 l220Var = new l220(jB);
                    qu4Var = (qu4) map.get(new l220(jB));
                    if (qu4Var != null) {
                        qu4Var2 = new qu4(true, qu4Var.b);
                    } else {
                        qu4Var2 = new qu4(2);
                    }
                    map.put(l220Var, qu4Var2);
                    dl20 dl20Var4 = bw4Var2.c;
                    dl20Var4.getClass();
                    gv4Var = new gv4(j020Var6.b());
                    qxaVar4 = dl20Var4.c;
                    if (qxaVar4 != null) {
                        ((p8b) qxaVar4).b(gv4Var);
                    }
                    ln1.f0(a930.G(dl20Var4), null, null, new qs00(dl20Var4, gv4Var, continuation, b4), 3);
                }
                return Unit.a;
                j020 j020Var14 = (j020) objO11;
                if (j020Var14 != null) {
                    e1s e1sVar6 = bw4Var3.G;
                    this.i = null;
                    this.j = du4Var6;
                    this.k = j020Var14;
                    this.l = (byte) 2;
                    objO12 = cn3.O(e1sVar6, this);
                    if (objO12 != vo6Var6) {
                        j020Var6 = j020Var14;
                        g220Var6 = (g220) objO12;
                        if (g220Var6 != null) {
                            ru4 ru4Var2 = bw4Var2.g;
                            long jB2 = j020Var6.b();
                            HashMap map2 = ru4Var2.a;
                            l220 l220Var2 = new l220(jB2);
                            qu4Var = (qu4) map2.get(new l220(jB2));
                            if (qu4Var != null) {
                                qu4Var2 = new qu4(true, qu4Var.b);
                            } else {
                                qu4Var2 = new qu4(2);
                            }
                            map2.put(l220Var2, qu4Var2);
                            dl20 dl20Var5 = bw4Var2.c;
                            dl20Var5.getClass();
                            gv4Var = new gv4(j020Var6.b());
                            qxaVar4 = dl20Var5.c;
                            if (qxaVar4 != null) {
                                ((p8b) qxaVar4).b(gv4Var);
                            }
                            ln1.f0(a930.G(dl20Var5), null, null, new qs00(dl20Var5, gv4Var, continuation, b4), 3);
                        }
                    }
                    return vo6Var6;
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                byte b11 = this.l;
                if (b11 == 0) {
                    hzg.W(obj);
                    Object value7 = bw4Var3.w.getValue();
                    du4Var7 = value7 instanceof du4 ? (du4) value7 : null;
                    if (du4Var7 != null) {
                        a90 a90Var7 = bw4Var3.F;
                        this.i = bw4Var3;
                        this.j = null;
                        this.k = du4Var7;
                        this.l = (byte) 1;
                        objO13 = cn3.O(a90Var7, this);
                        if (objO13 != vo6Var7) {
                        }
                        return vo6Var7;
                    }
                    return Unit.a;
                }
                if (b11 == 1) {
                    du4Var7 = (du4) this.k;
                    bw4Var3 = this.i;
                    hzg.W(obj);
                    objO13 = obj;
                } else {
                    if (b11 != 2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j020Var7 = (j020) this.k;
                    hzg.W(obj);
                    objO14 = obj;
                }
                g220Var7 = (g220) objO14;
                if (g220Var7 != null && (g220Var7 instanceof f220)) {
                    ln1.f0(a930.G(bw4Var2), null, null, new le3(bw4Var2, j020Var7, continuation, b2), 3);
                }
                return Unit.a;
                j020 j020Var15 = (j020) objO13;
                if (j020Var15 != null) {
                    e1s e1sVar7 = bw4Var3.G;
                    this.i = null;
                    this.j = du4Var7;
                    this.k = j020Var15;
                    this.l = (byte) 2;
                    objO14 = cn3.O(e1sVar7, this);
                    if (objO14 != vo6Var7) {
                        j020Var7 = j020Var15;
                        g220Var7 = (g220) objO14;
                        if (g220Var7 != null) {
                            ln1.f0(a930.G(bw4Var2), null, null, new le3(bw4Var2, j020Var7, continuation, b2), 3);
                        }
                    }
                    return vo6Var7;
                }
                return Unit.a;
            default:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                byte b12 = this.l;
                if (b12 == 0) {
                    hzg.W(obj);
                    Object value8 = bw4Var3.w.getValue();
                    du4Var8 = value8 instanceof du4 ? (du4) value8 : null;
                    if (du4Var8 != null) {
                        a90 a90Var8 = bw4Var3.F;
                        this.i = bw4Var3;
                        this.j = null;
                        this.k = du4Var8;
                        this.l = (byte) 1;
                        objO15 = cn3.O(a90Var8, this);
                        if (objO15 != vo6Var8) {
                        }
                        return vo6Var8;
                    }
                    return Unit.a;
                }
                if (b12 == 1) {
                    du4Var8 = (du4) this.k;
                    bw4Var3 = this.i;
                    hzg.W(obj);
                    objO15 = obj;
                } else {
                    if (b12 != 2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j020Var8 = (j020) this.k;
                    hzg.W(obj);
                    objO16 = obj;
                }
                g220Var8 = (g220) objO16;
                if (g220Var8 != null && (g220Var8 instanceof f220)) {
                    dl20 dl20Var6 = bw4Var2.c;
                    dl20Var6.getClass();
                    long jB3 = j020Var8.b();
                    long jE = j020Var8.e();
                    a aVarF = j020Var8.f();
                    if (!j020Var8.g() || bw4Var2.E == mv4.Invite) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dv4Var = new dv4(jB3, jE, aVarF, z);
                    qxaVar5 = dl20Var6.c;
                    if (qxaVar5 != null) {
                        ((p8b) qxaVar5).b(dv4Var);
                    }
                    ln1.f0(a930.G(dl20Var6), null, null, new qs00(dl20Var6, dv4Var, continuation, b4), 3);
                }
                return Unit.a;
                j020 j020Var16 = (j020) objO15;
                if (j020Var16 != null) {
                    e1s e1sVar8 = bw4Var3.G;
                    this.i = null;
                    this.j = du4Var8;
                    this.k = j020Var16;
                    this.l = (byte) 2;
                    objO16 = cn3.O(e1sVar8, this);
                    if (objO16 != vo6Var8) {
                        j020Var8 = j020Var16;
                        g220Var8 = (g220) objO16;
                        if (g220Var8 != null) {
                            dl20 dl20Var7 = bw4Var2.c;
                            dl20Var7.getClass();
                            long jB4 = j020Var8.b();
                            long jE2 = j020Var8.e();
                            a aVarF2 = j020Var8.f();
                            if (j020Var8.g()) {
                                z = true;
                            } else {
                                z = true;
                            }
                            dv4Var = new dv4(jB4, jE2, aVarF2, z);
                            qxaVar5 = dl20Var7.c;
                            if (qxaVar5 != null) {
                                ((p8b) qxaVar5).b(dv4Var);
                            }
                            ln1.f0(a930.G(dl20Var7), null, null, new qs00(dl20Var7, dv4Var, continuation, b4), 3);
                        }
                    }
                    return vo6Var8;
                }
                return Unit.a;
        }
    }
}

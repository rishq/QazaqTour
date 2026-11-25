package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import java.io.Serializable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w2h {
    public final qle a;

    public w2h(qle qleVar) {
        qleVar.getClass();
        this.a = qleVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0077  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:32:0x0073, B:59:0x00c0, B:45:0x008b, B:46:0x0092, B:52:0x00a9, B:53:0x00ae, B:54:0x00af, B:56:0x00b7, B:35:0x0079, B:38:0x007f, B:20:0x003f, B:26:0x0057, B:28:0x005b, B:23:0x0046), top: B:70:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x007f A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:32:0x0073, B:59:0x00c0, B:45:0x008b, B:46:0x0092, B:52:0x00a9, B:53:0x00ae, B:54:0x00af, B:56:0x00b7, B:35:0x0079, B:38:0x007f, B:20:0x003f, B:26:0x0057, B:28:0x005b, B:23:0x0046), top: B:70:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:41:0x0085  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x008a  */
    /* JADX WARN: Code duplicated, block: B:45:0x008b A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:32:0x0073, B:59:0x00c0, B:45:0x008b, B:46:0x0092, B:52:0x00a9, B:53:0x00ae, B:54:0x00af, B:56:0x00b7, B:35:0x0079, B:38:0x007f, B:20:0x003f, B:26:0x0057, B:28:0x005b, B:23:0x0046), top: B:70:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0092 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:32:0x0073, B:59:0x00c0, B:45:0x008b, B:46:0x0092, B:52:0x00a9, B:53:0x00ae, B:54:0x00af, B:56:0x00b7, B:35:0x0079, B:38:0x007f, B:20:0x003f, B:26:0x0057, B:28:0x005b, B:23:0x0046), top: B:70:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00af A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:32:0x0073, B:59:0x00c0, B:45:0x008b, B:46:0x0092, B:52:0x00a9, B:53:0x00ae, B:54:0x00af, B:56:0x00b7, B:35:0x0079, B:38:0x007f, B:20:0x003f, B:26:0x0057, B:28:0x005b, B:23:0x0046), top: B:70:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b7 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:32:0x0073, B:59:0x00c0, B:45:0x008b, B:46:0x0092, B:52:0x00a9, B:53:0x00ae, B:54:0x00af, B:56:0x00b7, B:35:0x0079, B:38:0x007f, B:20:0x003f, B:26:0x0057, B:28:0x005b, B:23:0x0046), top: B:70:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x00d5, please report this as an issue */
    public final Serializable a(vpn vpnVar, vyv vyvVar, yk6 yk6Var) {
        v2h v2hVar;
        Serializable fctVar;
        ycd ycdVar;
        Throwable thB;
        ycd ycdVar2;
        vyv vyvVar2;
        ycd ycdVar3;
        ycd ycdVar4;
        a aVar;
        byte b;
        int i;
        if (yk6Var instanceof v2h) {
            v2hVar = (v2h) yk6Var;
            int i2 = v2hVar.m;
            if ((i2 & Level.ALL_INT) != 0) {
                v2hVar.m = i2 - Level.ALL_INT;
            } else {
                v2hVar = new v2h(this, yk6Var);
            }
        } else {
            v2hVar = new v2h(this, yk6Var);
        }
        Object objO = v2hVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = v2hVar.m;
        boolean value = false;
        try {
            if (i3 == 0) {
                hzg.W(objO);
                ect ectVar = gct.c;
                v2hVar.h = vpnVar;
                v2hVar.i = vyvVar;
                v2hVar.j = this;
                v2hVar.m = 1;
                objO = cn3.O(vpnVar, v2hVar);
                ycdVar2 = vpnVar;
                if (objO == vo6Var) {
                }
                return vo6Var;
            }
            if (i3 == 1) {
                this = v2hVar.j;
                vyvVar = v2hVar.i;
                ycd ycdVar5 = v2hVar.h;
                hzg.W(objO);
                ycdVar2 = ycdVar5;
            } else {
                if (i3 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                vyvVar2 = v2hVar.i;
                ycd ycdVar6 = v2hVar.h;
                hzg.W(objO);
                ycdVar4 = ycdVar6;
            }
            aVar = (a) objO;
            if (aVar == null) {
                b = -1;
            } else if (aVar instanceof a.c) {
                b = 0;
            } else if (aVar instanceof a.C0032a) {
                b = 1;
            } else {
                b = -2;
            }
            if (b != 0) {
                i = u2h.a[((a.c) aVar).getLevel().ordinal()];
                if (i != 1 || i == 2) {
                    if (Intrinsics.f(vyvVar2, pyv.e)) {
                        ycdVar3 = ycdVar4;
                        if (Intrinsics.f(vyvVar2, ryv.e)) {
                        }
                    }
                } else if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                value = true;
                ycdVar3 = ycdVar4;
            } else if (b != 1) {
                ycdVar3 = ycdVar4;
            } else {
                value = ((a.C0032a) aVar).getValue();
                ycdVar3 = ycdVar4;
            }
            fctVar = Boolean.valueOf(value);
            ect ectVar2 = gct.c;
            ycdVar = ycdVar3;
            thB = gct.b(fctVar);
            if (thB != null) {
                y.b("IsShareableMapUseCase", "Failed to get privacy preference for map " + ycdVar, thB);
            }
            if (gct.b(fctVar) == null) {
                return fctVar;
            }
            return Boolean.FALSE;
            b40 b40Var = (b40) objO;
            ycdVar3 = ycdVar2;
            if (b40Var != null) {
                qle qleVar = this.a;
                long localId = b40Var.getLocalId();
                v2hVar.h = ycdVar2;
                v2hVar.i = vyvVar;
                v2hVar.j = null;
                v2hVar.m = 2;
                objO = ((k8r) qleVar).g(localId, v2hVar);
                if (objO != vo6Var) {
                    vyvVar2 = vyvVar;
                    ycdVar4 = ycdVar2;
                    aVar = (a) objO;
                    if (aVar == null) {
                        b = -1;
                    } else if (aVar instanceof a.c) {
                        b = 0;
                    } else if (aVar instanceof a.C0032a) {
                        b = 1;
                    } else {
                        b = -2;
                    }
                    if (b != 0) {
                        i = u2h.a[((a.c) aVar).getLevel().ordinal()];
                        if (i != 1) {
                            if (Intrinsics.f(vyvVar2, pyv.e)) {
                                value = true;
                                ycdVar3 = ycdVar4;
                            } else {
                                ycdVar3 = ycdVar4;
                                if (Intrinsics.f(vyvVar2, ryv.e)) {
                                    value = true;
                                    ycdVar3 = ycdVar4;
                                }
                            }
                        } else if (Intrinsics.f(vyvVar2, pyv.e)) {
                            ycdVar3 = ycdVar4;
                            if (Intrinsics.f(vyvVar2, ryv.e)) {
                                value = true;
                                ycdVar3 = ycdVar4;
                            }
                        } else {
                            value = true;
                            ycdVar3 = ycdVar4;
                        }
                    } else if (b != 1) {
                        ycdVar3 = ycdVar4;
                    } else {
                        value = ((a.C0032a) aVar).getValue();
                        ycdVar3 = ycdVar4;
                    }
                }
                return vo6Var;
            }
            fctVar = Boolean.valueOf(value);
            ect ectVar3 = gct.c;
            ycdVar = ycdVar3;
        } catch (Throwable th) {
            ect ectVar4 = gct.c;
            fctVar = new fct(th);
            ycdVar = vpnVar;
        }
        thB = gct.b(fctVar);
        if (thB != null) {
            y.b("IsShareableMapUseCase", "Failed to get privacy preference for map " + ycdVar, thB);
        }
        if (gct.b(fctVar) == null) {
            return fctVar;
        }
        return Boolean.FALSE;
    }
}

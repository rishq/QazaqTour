package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.cmty.saving.ui.SaveToListItem;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w9t {
    public final vkq a;
    public final xkq b;
    public final swf c;

    public w9t(vkq vkqVar, xkq xkqVar, swf swfVar) {
        this.a = vkqVar;
        this.b = xkqVar;
        this.c = swfVar;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0089  */
    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0099  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum a(SaveToListItem saveToListItem, yk6 yk6Var) {
        v9t v9tVar;
        long j;
        boolean z;
        long j2;
        u1h u1hVar;
        Object objA;
        boolean z2;
        if (yk6Var instanceof v9t) {
            v9tVar = (v9t) yk6Var;
            int i = v9tVar.l;
            if ((i & Level.ALL_INT) != 0) {
                v9tVar.l = i - Level.ALL_INT;
            } else {
                v9tVar = new v9t(this, yk6Var);
            }
        } else {
            v9tVar = new v9t(this, yk6Var);
        }
        Object objA2 = v9tVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = v9tVar.l;
        if (i2 == 0) {
            hzg.W(objA2);
            if (saveToListItem.c == x120.Trail) {
                j = saveToListItem.b;
                z = saveToListItem.e;
                v9tVar.h = j;
                v9tVar.i = z;
                v9tVar.l = 1;
                objA2 = this.a.a.a(UpsellTrigger.Behavioral.BackpackingTrailSaved, v9tVar);
                if (objA2 != vo6Var) {
                }
                return vo6Var;
            }
            return null;
        }
        if (i2 == 1) {
            z = v9tVar.i;
            j = v9tVar.h;
            hzg.W(objA2);
        } else {
            if (i2 == 2) {
                z = v9tVar.i;
                j2 = v9tVar.h;
                hzg.W(objA2);
                if (((Boolean) objA2).booleanValue()) {
                    return UpsellTrigger.Behavioral.BackpackingTrailSaved;
                }
                j = j2;
                v9tVar.h = j;
                v9tVar.i = z;
                v9tVar.l = 3;
                u1hVar = this.b.a;
                if (z) {
                    objA = u1hVar.a(UpsellTrigger.Behavioral.TrailAddedToSavedTDP, v9tVar);
                } else {
                    objA = u1hVar.a(UpsellTrigger.Behavioral.TrailAddedToSaved, v9tVar);
                }
                objA2 = objA;
                if (objA2 != vo6Var) {
                    z2 = z;
                }
                return vo6Var;
            }
            if (i2 != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = v9tVar.i;
            hzg.W(objA2);
        }
        if (((Boolean) objA2).booleanValue()) {
            return z2 ? UpsellTrigger.Behavioral.TrailAddedToSavedTDP : UpsellTrigger.Behavioral.TrailAddedToSaved;
        }
        return null;
        if (((Boolean) objA2).booleanValue()) {
            v9tVar.h = j;
            v9tVar.i = z;
            v9tVar.l = 2;
            objA2 = this.c.D(j, v9tVar);
            if (objA2 != vo6Var) {
                j2 = j;
                if (((Boolean) objA2).booleanValue()) {
                    return UpsellTrigger.Behavioral.BackpackingTrailSaved;
                }
                j = j2;
                v9tVar.h = j;
                v9tVar.i = z;
                v9tVar.l = 3;
                u1hVar = this.b.a;
                if (z) {
                    objA = u1hVar.a(UpsellTrigger.Behavioral.TrailAddedToSavedTDP, v9tVar);
                } else {
                    objA = u1hVar.a(UpsellTrigger.Behavioral.TrailAddedToSaved, v9tVar);
                }
                objA2 = objA;
                if (objA2 != vo6Var) {
                    z2 = z;
                    if (((Boolean) objA2).booleanValue()) {
                        if (z2) {
                        }
                    }
                    return null;
                }
            }
        } else {
            v9tVar.h = j;
            v9tVar.i = z;
            v9tVar.l = 3;
            u1hVar = this.b.a;
            if (z) {
                objA = u1hVar.a(UpsellTrigger.Behavioral.TrailAddedToSavedTDP, v9tVar);
            } else {
                objA = u1hVar.a(UpsellTrigger.Behavioral.TrailAddedToSaved, v9tVar);
            }
            objA2 = objA;
            if (objA2 != vo6Var) {
                z2 = z;
                if (((Boolean) objA2).booleanValue()) {
                    if (z2) {
                    }
                }
                return null;
            }
        }
        return vo6Var;
    }
}

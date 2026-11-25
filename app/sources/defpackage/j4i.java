package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j4i {
    public final yif a;
    public final kpe b;

    public j4i(yif yifVar, kpe kpeVar) {
        yifVar.getClass();
        kpeVar.getClass();
        this.a = yifVar;
        this.b = kpeVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        i4i i4iVar;
        boolean z;
        if (yk6Var instanceof i4i) {
            i4iVar = (i4i) yk6Var;
            int i = i4iVar.k;
            if ((i & Level.ALL_INT) != 0) {
                i4iVar.k = i - Level.ALL_INT;
            } else {
                i4iVar = new i4i(this, yk6Var);
            }
        } else {
            i4iVar = new i4i(this, yk6Var);
        }
        Object objB = i4iVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = i4iVar.k;
        if (i2 == 0) {
            hzg.W(objB);
            afe afeVar = afe.b;
            i4iVar.k = 1;
            objB = ((zif) this.a).b(afeVar, i4iVar);
            if (objB != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            hzg.W(objB);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z2 = i4iVar.h;
            hzg.W(objB);
            z = z2;
        }
        return new q4i(z, (i1r) objB, new bpy(R.string.saved_downloaded_maps_free_trial_title), new bpy(R.string.saved_downloaded_maps_null_free_message), new bpy(R.string.null_state_free_trial_button));
        boolean zBooleanValue = ((Boolean) objB).booleanValue();
        afe afeVar2 = afe.b;
        i4iVar.h = zBooleanValue;
        i4iVar.k = 2;
        Enum enumA = this.b.a(afeVar2, i4iVar);
        if (enumA != vo6Var) {
            z = zBooleanValue;
            objB = enumA;
            return new q4i(z, (i1r) objB, new bpy(R.string.saved_downloaded_maps_free_trial_title), new bpy(R.string.saved_downloaded_maps_null_free_message), new bpy(R.string.null_state_free_trial_button));
        }
        return vo6Var;
    }
}

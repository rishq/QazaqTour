package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e4i {
    public final kpe a;

    public e4i(kpe kpeVar) {
        kpeVar.getClass();
        this.a = kpeVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        d4i d4iVar;
        if (yk6Var instanceof d4i) {
            d4iVar = (d4i) yk6Var;
            int i = d4iVar.j;
            if ((i & Level.ALL_INT) != 0) {
                d4iVar.j = i - Level.ALL_INT;
            } else {
                d4iVar = new d4i(this, yk6Var);
            }
        } else {
            d4iVar = new d4i(this, yk6Var);
        }
        Object objA = d4iVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = d4iVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            tee teeVar = tee.b;
            d4iVar.j = 1;
            objA = this.a.a(teeVar, d4iVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        bpy bpyVar = new bpy(R.string.custom_routes_preview_intro_title);
        bpy bpyVar2 = new bpy(R.string.custom_routes_preview_intro_message);
        bpy bpyVar3 = new bpy(R.string.custom_routes_preview_intro_try_it_cta);
        mx8 mx8Var = mx8.a;
        return new b4i((i1r) objA, bpyVar, bpyVar2, bpyVar3, new bpy(R.string.custom_routes_preview_intro_get_plus_cta));
    }
}

package defpackage;

import ch.qos.logback.classic.Level;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v9d {
    public final e6x a;

    /* JADX WARN: Multi-variable type inference failed */
    public v9d() {
        this.a = al6.O(new mek(null, 0 == true ? 1 : 0, ModuleDescriptor.MODULE_VERSION));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public vo6 a(hs00 hs00Var, yk6 yk6Var) {
        lzn lznVar;
        if (yk6Var instanceof lzn) {
            lznVar = (lzn) yk6Var;
            int i = lznVar.j;
            if ((i & Level.ALL_INT) != 0) {
                lznVar.j = i - Level.ALL_INT;
            } else {
                lznVar = new lzn(this, yk6Var);
            }
        } else {
            lznVar = new lzn(this, yk6Var);
        }
        Object obj = lznVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = lznVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            lznVar.j = 1;
            if (this.a.collect(hs00Var, lznVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        lr6.f();
        return null;
    }

    public v9d(int i) {
        this.a = al6.O(new int[i]);
    }
}

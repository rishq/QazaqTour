package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class grf {
    public final /* synthetic */ byte a;
    public final hgc b;

    public grf(hgc hgcVar, byte b) {
        this.a = b;
        hgcVar.getClass();
        switch (b) {
            case 1:
                this.b = hgcVar;
                break;
            case 2:
                this.b = hgcVar;
                break;
            case 3:
                this.b = hgcVar;
                break;
            case 4:
                this.b = hgcVar;
                break;
            case 5:
                this.b = hgcVar;
                break;
            case 6:
                this.b = hgcVar;
                break;
            default:
                this.b = hgcVar;
                break;
        }
    }

    public ycd a() {
        switch (this.a) {
            case 4:
                return this.b.a(ggc.SearchCategoryFilters);
            default:
                return this.b.a(ggc.SyncMeTaskRewrite);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(yk6 yk6Var) {
        dfl dflVar;
        if (yk6Var instanceof dfl) {
            dflVar = (dfl) yk6Var;
            int i = dflVar.j;
            if ((i & Level.ALL_INT) != 0) {
                dflVar.j = i - Level.ALL_INT;
            } else {
                dflVar = new dfl(this, yk6Var);
            }
        } else {
            dflVar = new dfl(this, yk6Var);
        }
        Object objB = dflVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = dflVar.j;
        hgc hgcVar = this.b;
        if (i2 == 0) {
            hzg.W(objB);
            ggc ggcVar = ggc.LayerMenuRedesign;
            dflVar.j = 1;
            objB = hgcVar.b(ggcVar, dflVar);
            if (objB != vo6Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(objB);
                return objB;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objB);
        if (!((Boolean) objB).booleanValue()) {
            return Boolean.FALSE;
        }
        ggc ggcVar2 = ggc.MultiSelectOverlays;
        dflVar.j = 2;
        Object objB2 = hgcVar.b(ggcVar2, dflVar);
        return objB2 == vo6Var ? vo6Var : objB2;
    }
}

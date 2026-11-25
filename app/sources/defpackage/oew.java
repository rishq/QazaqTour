package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.invalid.localmunity.service.feed.models.a;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oew extends bl20 implements hxa {
    public final /* synthetic */ dl20 c;
    public final ov9 d;
    public final tnt e;
    public final hm2 f;
    public final c06 g;
    public final u8h h;
    public final spu i;
    public final e6x j;
    public final g1s k;

    public oew(knc kncVar, ov9 ov9Var, tnt tntVar, hm2 hm2Var, c06 c06Var, u8h u8hVar, spu spuVar) {
        kncVar.getClass();
        hm2Var.getClass();
        u8hVar.getClass();
        this.c = new dl20(null, 3);
        this.d = ov9Var;
        this.e = tntVar;
        this.f = hm2Var;
        this.g = c06Var;
        this.h = u8hVar;
        this.i = spuVar;
        e6x e6xVarO = al6.O(new pew());
        this.j = e6xVarO;
        this.k = oo3.s(e6xVarO);
        uq50.O(new ced(cn1.i(new nhn(kncVar.a, (byte) 1)), new sno(this, null, (byte) 22), (byte) 2), a930.G(this));
        B6();
    }

    public final void B6() {
        ln1.f0(a930.G(this), null, null, new mtv(this, null, (byte) 9), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C6(hnc hncVar, yk6 yk6Var) {
        Cnew cnew;
        if (yk6Var instanceof Cnew) {
            cnew = (Cnew) yk6Var;
            int i = cnew.j;
            if ((i & Level.ALL_INT) != 0) {
                cnew.j = i - Level.ALL_INT;
            } else {
                cnew = new Cnew(this, yk6Var);
            }
        } else {
            cnew = new Cnew(this, yk6Var);
        }
        Object objP = cnew.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cnew.j;
        if (i2 == 0) {
            hzg.W(objP);
            String str = hncVar.b;
            String str2 = (String) CollectionsKt.firstOrNull(hncVar.c);
            cnew.j = 1;
            objP = this.e.p(str, str2, cnew);
            if (objP == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objP);
        }
        yew yewVar = (yew) objP;
        if (yewVar != null) {
            if (yewVar instanceof xew) {
                return ((xew) yewVar).a;
            }
            if (yewVar instanceof wew) {
                return null;
            }
        }
        k530.a();
        return null;
    }

    public final Object D6(mtv mtvVar) {
        Object objC6;
        spu spuVar = this.i;
        spuVar.getClass();
        zt9 zt9Var = spuVar.b;
        boolean zContainsKey = ((LinkedHashMap) zt9Var.c).containsKey("post_url");
        ov9 ov9Var = this.d;
        if (zContainsKey) {
            String str = (String) zt9Var.h("post_url");
            if (str != null) {
                Object objM = ov9Var.M(str, mtvVar);
                return objM == vo6.COROUTINE_SUSPENDED ? objM : (a) objM;
            }
        } else {
            String str2 = (String) zt9Var.h("launch_config");
            if (str2 != null) {
                u8h u8hVar = this.h;
                dew dewVar = (dew) u8hVar.b(jq6.i0(u8hVar.b, tos.b(dew.class)), str2);
                if (dewVar != null) {
                    if (dewVar instanceof ydw) {
                        objC6 = ov9Var.M(((ydw) dewVar).e, mtvVar);
                    } else if (dewVar instanceof cew) {
                        objC6 = C6(((cew) dewVar).b, mtvVar);
                    } else {
                        k530.a();
                    }
                    return objC6 == vo6.COROUTINE_SUSPENDED ? objC6 : (a) objC6;
                }
            }
        }
        return null;
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.c.K2(function0);
    }
}

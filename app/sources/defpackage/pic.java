package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.gallery.GalleryPagerActivity;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pic {
    public final lnc a;
    public final knc b;
    public final hys c;

    public pic(lnc lncVar, knc kncVar, hys hysVar) {
        lncVar.getClass();
        kncVar.getClass();
        this.a = lncVar;
        this.b = kncVar;
        this.c = hysVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i, ArrayList arrayList, yk6 yk6Var) {
        oic oicVar;
        if (yk6Var instanceof oic) {
            oicVar = (oic) yk6Var;
            int i2 = oicVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                oicVar.k = i2 - Level.ALL_INT;
            } else {
                oicVar = new oic(this, yk6Var);
            }
        } else {
            oicVar = new oic(this, yk6Var);
        }
        Object objK0 = oicVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = oicVar.k;
        Continuation continuation = null;
        if (i3 == 0) {
            hzg.W(objK0);
            oicVar.h = i;
            oicVar.k = 1;
            hys hysVar = this.c;
            objK0 = ln1.K0((io6) hysVar.d, new g5t(hysVar, arrayList, continuation, HttpConstants.CR), oicVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = oicVar.h;
            hzg.W(objK0);
        }
        List list = (List) objK0;
        if (list.isEmpty()) {
            return Unit.a;
        }
        pd00 pd00Var = (pd00) list.get(i);
        b55 b55Var = (b55) this.a;
        b55Var.getClass();
        pd00Var.getClass();
        z13 z13Var = b55Var.a;
        a8e a8eVar = b55Var.c;
        z13Var.getClass();
        a8eVar.getClass();
        int i4 = GalleryPagerActivity.r;
        z13Var.startActivity(us5.j(z13Var, a8eVar, new p8e(pd00Var, list)));
        return Unit.a;
    }
}

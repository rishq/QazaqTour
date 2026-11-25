package defpackage;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class hnt extends bl20 implements a6x, skt, qnt {
    public final /* synthetic */ b6x c;
    public final /* synthetic */ d0e d;
    public final vs5 e;
    public final tr10 f;
    public final hys g;
    public final s0o h;
    public final hm2 i;
    public final ast j;
    public final vyx k;
    public final hz0 l;
    public final c06 m;
    public final ta2 n;
    public final io6 o;
    public final v2y p;
    public final e6x q;
    public final g1s r;

    public hnt(uqt uqtVar, vs5 vs5Var, tr10 tr10Var, hys hysVar, s0o s0oVar, hm2 hm2Var, ast astVar, tgt tgtVar, vyx vyxVar, hz0 hz0Var, c06 c06Var, ta2 ta2Var, io6 io6Var) {
        tr10Var.getClass();
        s0oVar.getClass();
        hm2Var.getClass();
        astVar.getClass();
        tgtVar.getClass();
        vyxVar.getClass();
        hz0Var.getClass();
        ta2Var.getClass();
        io6Var.getClass();
        this.c = new b6x(new jnt(new LinkedHashMap()));
        this.d = new d0e(uqtVar);
        this.e = vs5Var;
        this.f = tr10Var;
        this.g = hysVar;
        this.h = s0oVar;
        this.i = hm2Var;
        this.j = astVar;
        this.k = vyxVar;
        this.l = hz0Var;
        this.m = c06Var;
        this.n = ta2Var;
        this.o = io6Var;
        this.p = myh.b(new w8r(this, (byte) 24));
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        e6x e6xVarO = al6.O(aaaVar);
        this.q = e6xVarO;
        this.r = oo3.s(e6xVarO);
        uq50.O(new ced(tr10Var.d, new y61(2, this, hnt.class, "updateFromStatusCache", "updateFromStatusCache(Lcom/qazaqtour/qazaqtour/community/data/cache/connections/UserConnectionsMap;)V", 4, (byte) 17), (byte) 2), a930.G(this));
    }

    @Override // defpackage.qnt
    public final void B1(long j, long j2, long j3, pjt pjtVar) {
        pjtVar.getClass();
        d0e d0eVar = this.d;
        d0eVar.getClass();
        cl20 cl20Var = d0eVar.d;
        ((uqt) d0eVar.c).getClass();
        cl20Var.b(new wqt(j, j2, j3, pjtVar));
    }

    public final void B6(List list, omt omtVar, Context context) {
        omtVar.getClass();
        context.getClass();
        y.e("ReviewListViewModel", "Submitting reviewList: " + list);
        ln1.f0(a930.G(this), null, null, new x61((Object) this, (Object) omtVar, (Object) list, (Object) context, (Continuation) null, (byte) 11), 3);
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: C6, reason: merged with bridge method [inline-methods] */
    public final jnt U4() {
        return (jnt) this.c.U4();
    }

    public final void D6(dnt dntVar) {
        e6x e6xVar = this.q;
        LinkedHashMap linkedHashMapN = sjk.n((Map) e6xVar.getValue());
        linkedHashMapN.put(Long.valueOf(dntVar.a()), dntVar);
        e6xVar.getClass();
        e6xVar.m(null, linkedHashMapN);
    }

    @Override // defpackage.skt
    public final void E4(long j) {
        emt emtVar = (emt) U4().b.get(Long.valueOf(j));
        Continuation continuation = null;
        vkt vktVar = emtVar != null ? emtVar.n : null;
        ax0 ax0Var = ax0.Review;
        Locale locale = Locale.getDefault();
        locale.getClass();
        String language = locale.getLanguage();
        language.getClass();
        byte b = 0;
        this.l.b(new j710(ax0Var, language, (vktVar != null ? vktVar.f : null) != b610.DisplayOriginalText));
        if ((vktVar != null ? vktVar.b : null) == null) {
            ln1.f0(a930.G(this), null, null, new z32(j, (Object) this, continuation, (byte) 8), 3);
        } else {
            this.c.I4(new zmt(this, j, b));
            D6(new ant(j, f9j.J(vktVar.f)));
        }
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    @Override // defpackage.skt
    public final void d0(long j) {
        d0e d0eVar = this.d;
        d0eVar.getClass();
        cl20 cl20Var = d0eVar.d;
        ((uqt) d0eVar.c).getClass();
        cl20Var.b(new xx5(j, (byte) 2));
    }

    @Override // defpackage.skt
    public final void g3(long j, long j2, cr0 cr0Var) {
        cr0Var.getClass();
        c06.b(this.m, j2, null, 6);
        this.l.b(new xh6(String.valueOf(j), ar0.Review, String.valueOf(j2), cr0Var));
        d0e d0eVar = this.d;
        d0eVar.getClass();
        cl20 cl20Var = d0eVar.d;
        ((uqt) d0eVar.c).getClass();
        cl20Var.b(xqt.a);
    }

    @Override // defpackage.skt
    public final void w2(long j) {
        d0e d0eVar = this.d;
        d0eVar.getClass();
        cl20 cl20Var = d0eVar.d;
        ((uqt) d0eVar.c).getClass();
        cl20Var.b(new xx5(j, (byte) 1));
    }

    @Override // defpackage.qnt
    public final void w3(cot cotVar) {
        cotVar.getClass();
        d0e d0eVar = this.d;
        d0eVar.getClass();
        cl20 cl20Var = d0eVar.d;
        ((uqt) d0eVar.c).getClass();
        cl20Var.b(new vqt(new ngr(this, cotVar, (byte) 15), (byte) 0));
    }
}

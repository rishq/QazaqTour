package defpackage;

import android.app.Application;
import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lvof;", "Lbl20;", "cof", "dof", "bof", "trails-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class vof extends bl20 {
    public final Application c;
    public final spu d;
    public final lmz e;
    public final ze00 f;
    public final ofy g;
    public final ene h;
    public final r53 i;
    public final e6x j;
    public final e6x k;
    public final g1s l;
    public final LinkedHashSet m;

    public vof(cl00 cl00Var, Application application, spu spuVar, lmz lmzVar, ze00 ze00Var, ebe ebeVar, ofy ofyVar, ene eneVar, r53 r53Var, z8w z8wVar) {
        cl00Var.getClass();
        spuVar.getClass();
        lmzVar.getClass();
        ze00Var.getClass();
        ebeVar.getClass();
        ofyVar.getClass();
        eneVar.getClass();
        z8wVar.getClass();
        this.c = application;
        this.d = spuVar;
        this.e = lmzVar;
        this.f = ze00Var;
        this.g = ofyVar;
        this.h = eneVar;
        this.i = r53Var;
        Continuation continuation = null;
        e6x e6xVarO = al6.O(null);
        this.j = e6xVarO;
        e6x e6xVarO2 = al6.O(znf.a);
        this.k = e6xVarO2;
        byte b = 0;
        byte b2 = 8;
        ced cedVar = new ced(j740.v(new w8w(z8wVar.a.a(), z8wVar, (byte) 0)), new cb9(2, continuation, b2));
        byte b3 = 3;
        nfd nfdVar = new nfd(r53Var.a.g(hfy.h), cedVar, new v61(b3, continuation, b2));
        w8b w8bVar = new w8b(e6xVarO, b3);
        Long l = (Long) spuVar.b.h("KEY_TRAIL_REMOTE_ID");
        if (l == null) {
            k530.f("Trail remote ID not found");
            throw null;
        }
        ucb ucbVar = new ucb(new uof(ebeVar.b(l.longValue()), (byte) 0), this, (byte) 23);
        vu9 vu9Var = wu9.c;
        byte b4 = 1;
        g1s g1sVarU = oo3.U(ut3.e0(w8bVar, e6xVarO2, new xdd(new w8b(new gv6(new udd(bb20.G0(1000, cv9.MILLISECONDS), ucbVar, null), b4), b4), new a21((Object) this, continuation, (byte) 7), b4), oo3.s(eneVar.c), nfdVar, new pof(this, null)), a930.G(this), new t4x(5000L, Long.MAX_VALUE), cpf.a);
        this.l = g1sVarU;
        this.m = new LinkedHashSet();
        uq50.O(new ced(new ced(new w8b(new gvb(g1sVarU, (byte) 27), b4), new wnf(this, continuation, b), (byte) 2), new wnf(this, continuation, b4)), a930.G(this));
        uq50.O(new ced(new w8b(new k85(new nfd(new gvb(g1sVarU, (byte) 26), cedVar, new xnf(3, null)), b4), b4), new h2f(this, continuation, (byte) 5), (byte) 2), a930.G(this));
        uq50.O(new ced(j740.v(new ucb(new vpn(new jnu(cl00Var.g, HttpConstants.CR), (byte) 21), this, (byte) 22)), new hkd((Object) this, continuation, (byte) 28), (byte) 2), a930.G(this));
        uq50.O(new ced(new w8b(e6xVarO, (byte) 3), new jv1(2, this, vof.class, "fetchPhotos", "fetchPhotos(Lcom/alltrails/trails/ui/heroimagecarousel/HeroImageCarouselViewModel$HeroImageCarouselWrapper;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 29), (byte) 2), a930.G(this));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0120, code lost:
    
        if (D6(r0, r7) == r8) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0132, code lost:
    
        if (D6(r3, r7) == r8) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x014f, code lost:
    
        if (D6(r3, r7) == r8) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B6(defpackage.cof r17, kotlin.coroutines.Continuation r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vof.B6(cof, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void C6(long j) {
        kw0 kw0Var;
        LinkedHashSet linkedHashSet = this.m;
        int size = linkedHashSet.size();
        if (size > 0) {
            linkedHashSet.clear();
            xbq xbqVar = xbq.HeroImageCarousel;
            lmz lmzVar = this.e;
            lmzVar.getClass();
            xbqVar.getClass();
            hz0 hz0Var = lmzVar.a;
            long j2 = size;
            int i = kmz.f[xbqVar.ordinal()];
            if (i == 1) {
                kw0Var = kw0.PhotosGallery;
            } else {
                if (i != 2) {
                    k530.a();
                    return;
                }
                kw0Var = kw0.HeroCarousel;
            }
            hz0Var.b(new gpz(j2, null, null, null, kw0Var, j, 78));
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object D6(bof bofVar, yk6 yk6Var) {
        oof oofVar;
        Object objG;
        if (yk6Var instanceof oof) {
            oofVar = (oof) yk6Var;
            int i = oofVar.k;
            if ((i & Level.ALL_INT) != 0) {
                oofVar.k = i - Level.ALL_INT;
            } else {
                oofVar = new oof(this, yk6Var);
            }
        } else {
            oofVar = new oof(this, yk6Var);
        }
        oof oofVar2 = oofVar;
        Object obj = oofVar2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = oofVar2.k;
        if (i2 == 0) {
            hzg.W(obj);
            aof aofVar = bofVar instanceof aof ? (aof) bofVar : null;
            if (aofVar != null) {
                spu spuVar = this.d;
                spuVar.getClass();
                Long l = (Long) spuVar.b.h("KEY_TRAIL_REMOTE_ID");
                if (l == null) {
                    k530.f("Trail remote ID not found");
                    return null;
                }
                long jLongValue = l.longValue();
                List list = aofVar.a;
                oofVar2.h = bofVar;
                oofVar2.k = 1;
                dof dofVar = (dof) CollectionsKt.firstOrNull(list);
                if (dofVar == null || (objG = this.f.g(jLongValue, dofVar.a, oofVar2)) != vo6Var) {
                    objG = Unit.a;
                }
                if (objG == vo6Var) {
                    return vo6Var;
                }
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bofVar = oofVar2.h;
            hzg.W(obj);
        }
        this.k.l(bofVar);
        return Unit.a;
    }
}

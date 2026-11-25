package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w0j extends lwx implements Function2 {
    public skd h;
    public long i;
    public boolean j;
    public /* synthetic */ Object k;
    public final /* synthetic */ skd l;
    public final /* synthetic */ long m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0j(skd skdVar, long j, Continuation continuation) {
        super(2, continuation);
        this.l = skdVar;
        this.m = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        w0j w0jVar = new w0j(this.l, this.m, continuation);
        w0jVar.k = obj;
        return w0jVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((w0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a8 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:6:0x0014, B:17:0x0043, B:19:0x004e, B:20:0x0054, B:22:0x005a, B:26:0x006b, B:28:0x006f, B:30:0x0085, B:32:0x0093, B:34:0x0097, B:45:0x00c9, B:47:0x00d1, B:49:0x00d7, B:51:0x00dd, B:53:0x00e3, B:56:0x00ef, B:57:0x00f7, B:58:0x00fe, B:59:0x00ff, B:60:0x0106, B:61:0x0107, B:62:0x010e, B:63:0x010f, B:64:0x0116, B:37:0x00a8, B:39:0x00ae, B:41:0x00b4, B:43:0x00ba, B:65:0x0117, B:66:0x011e, B:13:0x002c), top: B:73:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c8  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        Object objF;
        skd skdVar;
        long j;
        Object next;
        nfp.a metadata;
        xty xtyVar;
        nfp.b parkDownloadInfo;
        Long boundaryLastUpdatedTimestamp;
        nfp.b parkDownloadInfo2;
        Integer downloadTrailsCount;
        Long l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.j;
        skd skdVar2 = this.l;
        try {
            if (!z) {
                hzg.W(obj);
                long j2 = this.m;
                ect ectVar = gct.c;
                tuc tucVar = (tuc) skdVar2.b;
                this.k = null;
                this.h = skdVar2;
                this.i = j2;
                this.j = true;
                objF = tucVar.F(j2, this);
                if (objF == vo6Var) {
                    return vo6Var;
                }
                skdVar = skdVar2;
                j = j2;
            } else {
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                long j3 = this.i;
                skdVar = this.h;
                hzg.W(obj);
                objF = ((gct) obj).b;
                j = j3;
            }
            hzg.W(objF);
            nfp nfpVar = (nfp) objF;
            List sections = nfpVar.getSections();
            if (sections != null) {
                Iterator it = sections.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((nfp.c) next).getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String() != nfp.c.f.Title);
                nfp.c cVar = (nfp.c) next;
                if (cVar != null) {
                    Long l2 = (Long) khg.x0(((dc8) skdVar.c).a, true, false, new ub8(j, HttpConstants.CR));
                    if (l2 != null) {
                        na8 na8VarH = ((dc8) skdVar.c).H(l2.longValue());
                        xtyVar = (na8VarH == null || (l = na8VarH.b) == null) ? null : new xty(aij.D(l.longValue()));
                        if (xtyVar == null) {
                            metadata = nfpVar.getMetadata();
                            if (metadata != null || (parkDownloadInfo = metadata.getParkDownloadInfo()) == null || (boundaryLastUpdatedTimestamp = parkDownloadInfo.getBoundaryLastUpdatedTimestamp()) == null) {
                                xtyVar = null;
                            } else {
                                xtyVar = new xty(aij.D(boundaryLastUpdatedTimestamp.longValue()));
                            }
                        }
                    } else {
                        metadata = nfpVar.getMetadata();
                        if (metadata != null) {
                            xtyVar = null;
                        } else {
                            xtyVar = null;
                        }
                    }
                    String name = cVar.getName();
                    if (name == null) {
                        throw new IllegalStateException("No park name found");
                    }
                    nfp.a metadata2 = nfpVar.getMetadata();
                    if (metadata2 == null || (parkDownloadInfo2 = metadata2.getParkDownloadInfo()) == null || (downloadTrailsCount = parkDownloadInfo2.getDownloadTrailsCount()) == null) {
                        throw new IllegalStateException("Trail count not found");
                    }
                    int iIntValue = downloadTrailsCount.intValue();
                    String location = cVar.getLocation();
                    if (location == null) {
                        throw new IllegalStateException("No location text found");
                    }
                    if (xtyVar == null) {
                        throw new IllegalStateException("Update time not found");
                    }
                    fctVar = new d00(name, j, xtyVar.a, location, iIntValue);
                    ect ectVar2 = gct.c;
                    Throwable thB = gct.b(fctVar);
                    if (thB == null) {
                        return (d00) fctVar;
                    }
                    tfj.k(((ofy) skdVar2.e).a(), "LoadParkSummaryFromDatabaseUseCase", "Problem loading park page from database", thB, null, null, 24);
                    return null;
                }
            }
            throw new IllegalStateException("No park title section found");
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
    }
}

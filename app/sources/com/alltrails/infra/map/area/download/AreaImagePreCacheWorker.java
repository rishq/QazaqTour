package com.alltrails.infra.map.area.download;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import defpackage.c0f;
import defpackage.d6e;
import defpackage.fn3;
import defpackage.gn1;
import defpackage.hzg;
import defpackage.io6;
import defpackage.iz4;
import defpackage.jz4;
import defpackage.k530;
import defpackage.ln1;
import defpackage.nme;
import defpackage.nt3;
import defpackage.ofy;
import defpackage.ppi;
import defpackage.rdg;
import defpackage.ri1;
import defpackage.siv;
import defpackage.tfj;
import defpackage.tiv;
import defpackage.to6;
import defpackage.v30;
import defpackage.vo6;
import defpackage.w12;
import defpackage.w52;
import defpackage.x12;
import defpackage.x61;
import defpackage.y9a;
import defpackage.ydg;
import defpackage.yk6;
import defpackage.z58;
import defpackage.z7v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0012\u0013BE\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/alltrails/infra/map/area/download/AreaImagePreCacheWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroidx/work/WorkerParameters;", "workerParams", "Lofy;", "telemetry", "Lnme;", "getAreaTrailPhotoUrlsUseCase", "Lio6;", "ioDispatcher", "Lto6;", "coroutineScope", "Lnt3;", "cacheImageUseCase", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lofy;Lnme;Lio6;Lto6;Lnt3;)V", "n0", "w12", "infra-map-area-download"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AreaImagePreCacheWorker extends CoroutineWorker {
    public final ofy i;
    public final nme j;
    public final io6 k;
    public final to6 l;
    public final nt3 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AreaImagePreCacheWorker(Context context, WorkerParameters workerParameters, ofy ofyVar, nme nmeVar, io6 io6Var, to6 to6Var, nt3 nt3Var) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        ofyVar.getClass();
        nmeVar.getClass();
        io6Var.getClass();
        to6Var.getClass();
        nt3Var.getClass();
        this.i = ofyVar;
        this.j = nmeVar;
        this.k = io6Var;
        this.l = to6Var;
        this.m = nt3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(Continuation continuation) {
        x12 x12Var;
        long[] jArr;
        List listW;
        w12 w12Var;
        if (continuation instanceof x12) {
            x12Var = (x12) continuation;
            int i = x12Var.k;
            if ((i & Level.ALL_INT) != 0) {
                x12Var.k = i - Level.ALL_INT;
            } else {
                x12Var = new x12(this, (yk6) continuation);
            }
        } else {
            x12Var = new x12(this, (yk6) continuation);
        }
        Object obj = x12Var.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = x12Var.k;
        ofy ofyVar = this.i;
        if (i2 == 0) {
            hzg.W(obj);
            z58 inputData = getInputData();
            inputData.getClass();
            long jC = inputData.c("Keys.AreaImagePreCacheWorker.AreaId", -1L);
            String strD = inputData.d("Keys.AreaImagePreCacheWorker.AreaName");
            if (strD == null) {
                strD = "";
            }
            Object obj3 = inputData.a.get("Keys.AreaImagePreCacheWorker.AreaTrailIds");
            if (obj3 instanceof Long[]) {
                Long[] lArr = (Long[]) obj3;
                jArr = new long[lArr.length];
                for (int i3 = 0; i3 < lArr.length; i3++) {
                    jArr[i3] = lArr[i3].longValue();
                }
            } else {
                jArr = null;
            }
            if (jArr == null || (listW = w52.W(jArr)) == null) {
                listW = y9a.b;
            }
            w12 w12Var2 = new w12(strD, listW, jC);
            tfj.i(ofyVar.a(), "AreaImagePreCacheWorker", d6e.B("Pre-caching images for area ", w12Var2.d, " started"), null, 12);
            List list = listW;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new v30(((Number) it.next()).longValue()));
            }
            nme nmeVar = this.j;
            nmeVar.getClass();
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            for (Iterator it2 = arrayList.iterator(); it2.hasNext(); it2 = it2) {
                arrayList2.add(nmeVar.a.d(((v30) it2.next()).a));
            }
            ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                long j = ((v30) it3.next()).a;
                fn3 fn3Var = nmeVar.b;
                ydg ydgVar = rdg.a;
                ri1 ri1Var = ri1.a;
                Context context = fn3Var.b;
                ri1Var.getClass();
                arrayList3.add(c0f.C(j, rdg.a, ri1.a(context), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=")));
            }
            ArrayList arrayListR = jz4.r(iz4.j(arrayList2, arrayList3));
            x12Var.h = w12Var2;
            x12Var.k = 1;
            siv sivVarA = tiv.a(4);
            ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayListR));
            Iterator it4 = arrayListR.iterator();
            while (it4.hasNext()) {
                arrayList4.add(ln1.f0(this.l, this.k, null, new x61(sivVarA, this, (String) it4.next(), (Continuation) null), 2));
            }
            Object objK = gn1.K(arrayList4, x12Var);
            if (objK != vo6.COROUTINE_SUSPENDED) {
                objK = Unit.a;
            }
            if (objK == obj2) {
                return obj2;
            }
            w12Var = w12Var2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w12Var = x12Var.h;
            hzg.W(obj);
        }
        tfj.i(ofyVar.a(), "AreaImagePreCacheWorker", d6e.B("doWork Pre-caching images for area ", w12Var.d, " completed"), null, 12);
        return ppi.a();
    }
}

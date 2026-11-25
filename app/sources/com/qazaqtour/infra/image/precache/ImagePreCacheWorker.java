package com.qazaqtour.infra.image.precache;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import defpackage.a52;
import defpackage.d6e;
import defpackage.ecg;
import defpackage.es3;
import defpackage.fcg;
import defpackage.gn1;
import defpackage.hzg;
import defpackage.io6;
import defpackage.jaa;
import defpackage.jz4;
import defpackage.k530;
import defpackage.ln1;
import defpackage.mt3;
import defpackage.ofy;
import defpackage.ppi;
import defpackage.siv;
import defpackage.tfj;
import defpackage.tiv;
import defpackage.to6;
import defpackage.u8h;
import defpackage.vc1;
import defpackage.vo6;
import defpackage.yag;
import defpackage.yk6;
import defpackage.z58;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0012BE\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/qazaqtour/infra/image/precache/ImagePreCacheWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroidx/work/WorkerParameters;", "workerParams", "Lofy;", "telemetry", "Lto6;", "coroutineScope", "Lio6;", "ioDispatcher", "Lmt3;", "cacheImageOnDiskUseCase", "Lu8h;", "json", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lofy;Lto6;Lio6;Lmt3;Lu8h;)V", "n0", "infra-image-precache"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ImagePreCacheWorker extends CoroutineWorker {
    public final ofy i;
    public final to6 j;
    public final io6 k;
    public final mt3 l;
    public final u8h m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePreCacheWorker(Context context, WorkerParameters workerParameters, ofy ofyVar, to6 to6Var, io6 io6Var, mt3 mt3Var, u8h u8hVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        ofyVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        mt3Var.getClass();
        u8hVar.getClass();
        this.i = ofyVar;
        this.j = to6Var;
        this.k = io6Var;
        this.l = mt3Var;
        this.m = u8hVar;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(Continuation continuation) {
        ecg ecgVar;
        Set set;
        String str;
        if (continuation instanceof ecg) {
            ecgVar = (ecg) continuation;
            int i = ecgVar.k;
            if ((i & Level.ALL_INT) != 0) {
                ecgVar.k = i - Level.ALL_INT;
            } else {
                ecgVar = new ecg(this, (yk6) continuation);
            }
        } else {
            ecgVar = new ecg(this, (yk6) continuation);
        }
        Object obj = ecgVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = ecgVar.k;
        ofy ofyVar = this.i;
        if (i2 == 0) {
            hzg.W(obj);
            z58 inputData = getInputData();
            inputData.getClass();
            long jC = inputData.c("Keys.ImagePreCacheWorker.CanonicalId", 0L);
            String strD = inputData.d("Keys.ImagePreCacheWorker.Images");
            if (strD != null) {
                u8h u8hVar = this.m;
                u8hVar.getClass();
                set = (Set) u8hVar.b(new a52(yag.Companion.serializer(), (byte) 1), strD);
                if (set == null) {
                    set = jaa.b;
                }
            } else {
                set = jaa.b;
            }
            set.getClass();
            String str2 = "{ CanonicalId: " + jC + " }";
            tfj.i(ofyVar.a(), "ImagePreCacheWorker", d6e.B("doWork Pre-caching images for item ", str2, " started"), null, 12);
            tfj.i(ofyVar.a(), "ImagePreCacheWorker", d6e.h(set.size(), "doWork Pre-caching images for ", " images"), null, 12);
            ecgVar.h = str2;
            ecgVar.k = 1;
            if (b(set, ecgVar) == obj2) {
                return obj2;
            }
            str = str2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = ecgVar.h;
            hzg.W(obj);
        }
        tfj.i(ofyVar.a(), "ImagePreCacheWorker", d6e.B("doWork Pre-caching images for item ", str, " completed"), null, 12);
        return ppi.a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Set set, yk6 yk6Var) {
        fcg fcgVar;
        AtomicInteger atomicInteger;
        if (yk6Var instanceof fcg) {
            fcgVar = (fcg) yk6Var;
            int i = fcgVar.k;
            if ((i & Level.ALL_INT) != 0) {
                fcgVar.k = i - Level.ALL_INT;
            } else {
                fcgVar = new fcg(this, yk6Var);
            }
        } else {
            fcgVar = new fcg(this, yk6Var);
        }
        Object obj = fcgVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = fcgVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            AtomicInteger atomicInteger2 = new AtomicInteger(0);
            siv sivVarA = tiv.a(4);
            Set set2 = set;
            ArrayList arrayList = new ArrayList(jz4.q(10, set2));
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                ImagePreCacheWorker imagePreCacheWorker = this;
                arrayList.add(ln1.f0(imagePreCacheWorker.j, imagePreCacheWorker.k, null, new vc1((Object) sivVarA, (Object) imagePreCacheWorker, it.next(), (Serializable) atomicInteger2, (Continuation) null, (byte) 4), 2));
                this = imagePreCacheWorker;
            }
            fcgVar.h = atomicInteger2;
            fcgVar.k = 1;
            if (gn1.K(arrayList, fcgVar) == vo6Var) {
                return vo6Var;
            }
            atomicInteger = atomicInteger2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            atomicInteger = fcgVar.h;
            hzg.W(obj);
        }
        return new es3(atomicInteger.doubleValue());
    }
}

package com.qazaqtour.infra.parks.downloads.worker;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.system.ErrnoException;
import android.system.OsConstants;
import androidx.core.graphics.drawable.IconCompat;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.parks.ParkActivity;
import com.qazaqtour.qazaqtour.ui.parks.a;
import com.qazaqtour.qazaqtour.ui.saved.SavedActivity;
import com.qazaqtour.parks.download.alert.ParkDownloadUiAlertParameters;
import com.qazaqtour.parks.download.alert.b;
import com.qazaqtour.parks.ui.deeplink.android.ParkScreenDeepLink$ParkDownloadError$GeneralErrorSnackbar;
import defpackage.a810;
import defpackage.aaa;
import defpackage.abp;
import defpackage.an1;
import defpackage.au3;
import defpackage.b810;
import defpackage.b9n;
import defpackage.bmg;
import defpackage.bx8;
import defpackage.c6t;
import defpackage.cap;
import defpackage.cv9;
import defpackage.d6e;
import defpackage.d8n;
import defpackage.duy;
import defpackage.dvp;
import defpackage.e5n;
import defpackage.ebp;
import defpackage.ect;
import defpackage.fbp;
import defpackage.fbu;
import defpackage.fct;
import defpackage.g4y;
import defpackage.gbp;
import defpackage.gct;
import defpackage.h4x;
import defpackage.hbp;
import defpackage.hzg;
import defpackage.iaj;
import defpackage.ibp;
import defpackage.io6;
import defpackage.itl;
import defpackage.j64;
import defpackage.jcp;
import defpackage.k530;
import defpackage.l700;
import defpackage.lcp;
import defpackage.ln1;
import defpackage.luv;
import defpackage.m9p;
import defpackage.mcp;
import defpackage.mgm;
import defpackage.mpi;
import defpackage.mx8;
import defpackage.nh60;
import defpackage.nv8;
import defpackage.ocp;
import defpackage.ofy;
import defpackage.p9p;
import defpackage.pfj;
import defpackage.php;
import defpackage.ppi;
import defpackage.q6p;
import defpackage.qnl;
import defpackage.r9p;
import defpackage.rjk;
import defpackage.s9p;
import defpackage.sju;
import defpackage.swf;
import defpackage.sxn;
import defpackage.tcp;
import defpackage.tfj;
import defpackage.to6;
import defpackage.u8h;
import defpackage.vo6;
import defpackage.vzd;
import defpackage.w9p;
import defpackage.wpq;
import defpackage.ws00;
import defpackage.wu9;
import defpackage.x9p;
import defpackage.xm9;
import defpackage.xty;
import defpackage.y830;
import defpackage.yk6;
import defpackage.yo6;
import defpackage.z32;
import defpackage.z58;
import defpackage.zap;
import defpackage.zfx;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/infra/parks/downloads/worker/ParkDownloadContentWorker;", "Landroidx/work/CoroutineWorker;", "r9p", "q9p", "s9p", "infra-parks-downloads"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ParkDownloadContentWorker extends CoroutineWorker {
    public final au3 i;
    public final h4x j;
    public final j64 k;
    public final nv8 l;
    public final bmg m;
    public final c6t n;
    public final ws00 o;
    public final l700 p;
    public final ebp q;
    public final ofy r;
    public final to6 s;
    public final io6 t;
    public final g4y u;
    public final m9p v;
    public final wpq w;
    public final zap x;
    public final mgm y;
    public final cap z;

    public ParkDownloadContentWorker(Context context, WorkerParameters workerParameters, au3 au3Var, h4x h4xVar, j64 j64Var, nv8 nv8Var, bmg bmgVar, c6t c6tVar, ws00 ws00Var, l700 l700Var, ebp ebpVar, ofy ofyVar, to6 to6Var, io6 io6Var, g4y g4yVar, m9p m9pVar, wpq wpqVar, zap zapVar, mgm mgmVar, DefaultConstructorMarker defaultConstructorMarker) {
        super(context, workerParameters);
        this.i = au3Var;
        this.j = h4xVar;
        this.k = j64Var;
        this.l = nv8Var;
        this.m = bmgVar;
        this.n = c6tVar;
        this.o = ws00Var;
        this.p = l700Var;
        this.q = ebpVar;
        this.r = ofyVar;
        this.s = to6Var;
        this.t = io6Var;
        this.u = g4yVar;
        this.v = m9pVar;
        this.w = wpqVar;
        this.x = zapVar;
        this.y = mgmVar;
        z58 inputData = getInputData();
        inputData.getClass();
        this.z = new cap(vzd.y(inputData).a, ofyVar, new sxn(1, this, ParkDownloadContentWorker.class, "updateWorkerProgress", "updateWorkerProgress(Lcom/qazaqtour/infra/parks/downloads/worker/ParkDownloadProgress;)V", 0, HttpConstants.CR));
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:121:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:123:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:124:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:126:0x0302  */
    /* JADX WARN: Code duplicated, block: B:128:0x0310  */
    /* JADX WARN: Code duplicated, block: B:129:0x0313  */
    /* JADX WARN: Code duplicated, block: B:131:0x0316  */
    /* JADX WARN: Code duplicated, block: B:132:0x031d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0325  */
    /* JADX WARN: Code duplicated, block: B:139:0x035b  */
    /* JADX WARN: Code duplicated, block: B:141:0x0386  */
    /* JADX WARN: Code duplicated, block: B:143:0x038a  */
    /* JADX WARN: Code duplicated, block: B:144:0x039f  */
    /* JADX WARN: Code duplicated, block: B:147:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x014d  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a7 A[Catch: all -> 0x01fb, TryCatch #19 {all -> 0x01fb, blocks: (B:73:0x01ad, B:67:0x01a0, B:70:0x01a7), top: B:190:0x01a0 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.work.CoroutineWorker
    public final Object a(Continuation continuation) {
        w9p w9pVar;
        String str;
        long jA;
        String str2;
        Continuation continuation2;
        ofy ofyVar;
        String str3;
        s9p s9pVar;
        long j;
        ParkDownloadContentWorker parkDownloadContentWorker;
        s9p s9pVar2;
        long jA2;
        m9p m9pVar;
        long j2;
        ParkDownloadContentWorker parkDownloadContentWorker2;
        double d;
        ParkDownloadContentWorker parkDownloadContentWorker3;
        long j3;
        Object objK0;
        Object fctVar;
        Throwable thB;
        boolean z;
        ParkDownloadContentWorker parkDownloadContentWorker4;
        IOException iOException;
        php phpVar;
        Throwable cause;
        ErrnoException errnoException;
        Integer numValueOf;
        zap zapVar;
        double dP;
        long j4;
        if (continuation instanceof w9p) {
            w9pVar = (w9p) continuation;
            int i = w9pVar.o;
            if ((i & Level.ALL_INT) != 0) {
                w9pVar.o = i - Level.ALL_INT;
            } else {
                w9pVar = new w9p(this, (yk6) continuation);
            }
        } else {
            w9pVar = new w9p(this, (yk6) continuation);
        }
        w9p w9pVar2 = w9pVar;
        Object obj = w9pVar2.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = w9pVar2.o;
        ws00 ws00Var = this.o;
        g4y g4yVar = this.u;
        ofy ofyVar2 = this.r;
        if (i2 != 0) {
            if (i2 == 1) {
                str = "ParkDownloadContentWorker";
                jA = w9pVar2.h;
                ParkDownloadContentWorker parkDownloadContentWorker5 = w9pVar2.k;
                s9p s9pVar3 = w9pVar2.j;
                try {
                    hzg.W(obj);
                    parkDownloadContentWorker = parkDownloadContentWorker5;
                    s9pVar2 = s9pVar3;
                    continuation2 = null;
                    try {
                        try {
                            jA2 = ((duy) parkDownloadContentWorker.u).a();
                            try {
                                int i3 = xty.b;
                                try {
                                    try {
                                        double dP2 = wu9.p(wu9.m(jA2, jA), cv9.SECONDS);
                                        m9pVar = parkDownloadContentWorker.v;
                                        try {
                                            j2 = s9pVar2.b;
                                            w9pVar2.j = s9pVar2;
                                            w9pVar2.k = parkDownloadContentWorker;
                                            w9pVar2.h = jA;
                                            w9pVar2.i = jA2;
                                            w9pVar2.l = dP2;
                                            parkDownloadContentWorker2 = parkDownloadContentWorker;
                                            w9pVar2.o = 2;
                                            try {
                                                d = dP2;
                                                ofyVar = ofyVar2;
                                                jA = jA;
                                                str3 = "Park download for ";
                                                try {
                                                    if (((p9p) m9pVar).b(j2, d, w9pVar2) != vo6Var) {
                                                        s9pVar = s9pVar2;
                                                        j = jA;
                                                        parkDownloadContentWorker3 = parkDownloadContentWorker2;
                                                        j3 = jA2;
                                                        ofyVar2 = ofyVar;
                                                        ws00Var = ws00Var;
                                                        String str4 = str;
                                                        g4yVar = g4yVar;
                                                        str2 = str4;
                                                        tfj.i(parkDownloadContentWorker3.r.a(), str2, str3 + s9pVar.d + " succeeded", null, 12);
                                                        c6t c6tVar = parkDownloadContentWorker3.n;
                                                        vo6Var = vo6Var;
                                                        long j5 = s9pVar.b;
                                                        w9pVar2.j = s9pVar;
                                                        w9pVar2.k = parkDownloadContentWorker3;
                                                        w9pVar2.h = j;
                                                        w9pVar2.i = j3;
                                                        w9pVar2.l = d;
                                                        w9pVar2.o = 3;
                                                        continuation2 = null;
                                                        objK0 = ln1.K0(c6tVar.e, new z32((Object) c6tVar, j5, (Continuation) null, (byte) 7), w9pVar2);
                                                        if (objK0 != vo6Var) {
                                                            objK0 = Unit.a;
                                                        }
                                                        if (objK0 == vo6Var) {
                                                            return vo6Var;
                                                        }
                                                        bmg bmgVar = parkDownloadContentWorker3.m;
                                                        ofy ofyVar3 = parkDownloadContentWorker3.r;
                                                        php phpVar2 = s9pVar.a;
                                                        bmgVar.getClass();
                                                        Object obj2 = bmgVar.a.get();
                                                        obj2.getClass();
                                                        iaj.d0((y830) obj2, phpVar2);
                                                        ((b) parkDownloadContentWorker3.o).b(phpVar2);
                                                        parkDownloadContentWorker3.g(new fbp(phpVar2));
                                                        lcp lcpVar = mcp.Companion;
                                                        long j6 = s9pVar.b;
                                                        mcp mcpVar = mcp.ParkDownload;
                                                        lcpVar.getClass();
                                                        ofyVar3.getClass();
                                                        mcpVar.getClass();
                                                        ofyVar3.m(new dvp(mcp.ParkIdAttributeKey, Long.valueOf(j6)), mcpVar);
                                                        ofyVar3.c(mcpVar);
                                                        fctVar = Unit.a;
                                                        ect ectVar = gct.c;
                                                        ofyVar = ofyVar2;
                                                        thB = gct.b(fctVar);
                                                        if (thB == null) {
                                                            return ppi.a();
                                                        }
                                                        ofyVar.e(mcp.ParkDownload);
                                                        z = thB instanceof CancellationException;
                                                        if (z) {
                                                            tfj tfjVarA = ofyVar.a();
                                                            String str5 = s9pVar.d;
                                                            php phpVar3 = s9pVar.a;
                                                            tfj.h(tfjVarA, "ParkDownloadContentWorker", d6e.B(str3, str5, " cancelled"), thB, null, null, 24);
                                                            ((b) ws00Var).a(phpVar3);
                                                            parkDownloadContentWorker4 = this;
                                                            ebp ebpVar = parkDownloadContentWorker4.q;
                                                            ebpVar.getClass();
                                                            ebpVar.b.d((int) phpVar3.a);
                                                        } else {
                                                            parkDownloadContentWorker4 = this;
                                                            if (thB instanceof IOException) {
                                                                iOException = (IOException) thB;
                                                                phpVar = s9pVar.a;
                                                                cause = iOException.getCause();
                                                                if (cause instanceof ErrnoException) {
                                                                    errnoException = (ErrnoException) cause;
                                                                } else {
                                                                    errnoException = continuation2;
                                                                }
                                                                if (errnoException != 0) {
                                                                    numValueOf = Integer.valueOf(errnoException.errno);
                                                                } else {
                                                                    numValueOf = continuation2;
                                                                }
                                                                int i4 = OsConstants.ENOSPC;
                                                                zapVar = parkDownloadContentWorker4.x;
                                                                if (numValueOf == 0) {
                                                                    tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to IO exception", iOException, null, null, 24);
                                                                    long j7 = phpVar.a;
                                                                    aaa aaaVar = aaa.b;
                                                                    aaaVar.getClass();
                                                                    ((swf) zapVar).F("ParkDownloadContentWorker", j7, iOException, aaaVar);
                                                                    parkDownloadContentWorker4.e(iOException, phpVar);
                                                                } else {
                                                                    tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to insufficient storage", iOException, null, null, 24);
                                                                    ((swf) zapVar).F("ParkDownloadContentWorker", phpVar.a, iOException, rjk.b(new Pair("error_type", abp.INSUFFICIENT_DEVICE_STORAGE)));
                                                                    parkDownloadContentWorker4.f(phpVar);
                                                                }
                                                                continuation2 = null;
                                                            } else if (thB instanceof r9p) {
                                                                continuation2 = null;
                                                                tfj.i(ofyVar.a(), str2, d6e.B("Park download failure for ", s9pVar.d, " marked handled"), null, 12);
                                                            } else {
                                                                continuation2 = null;
                                                                parkDownloadContentWorker4.e(thB, s9pVar.a);
                                                            }
                                                        }
                                                        e5n e5nVar = e5n.b;
                                                        x9p x9pVar = new x9p(parkDownloadContentWorker4, continuation2, (byte) 1);
                                                        yo6 yo6Var = yo6.DEFAULT;
                                                        e5nVar.getClass();
                                                        ln1.e0(parkDownloadContentWorker4.s, e5nVar, yo6Var, x9pVar);
                                                        if (!z) {
                                                            tfj tfjVarA2 = ofyVar.a();
                                                            aaa aaaVar2 = aaa.b;
                                                            aaaVar2.getClass();
                                                            tfjVarA2.f("ParkDownloadContentWorker", "Park download failed", thB, aaaVar2, luv.b(pfj.a));
                                                            long jA3 = ((duy) g4yVar).a();
                                                            int i5 = xty.b;
                                                            dP = wu9.p(wu9.m(jA3, j), cv9.SECONDS);
                                                            j4 = s9pVar.b;
                                                            w9pVar2.j = null;
                                                            w9pVar2.k = null;
                                                            w9pVar2.h = j;
                                                            w9pVar2.l = dP;
                                                            w9pVar2.o = 4;
                                                            if (((p9p) parkDownloadContentWorker4.v).a(j4, dP, thB, w9pVar2) == vo6Var) {
                                                                return vo6Var;
                                                            }
                                                        }
                                                    }
                                                    return vo6Var;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    ofyVar2 = ofyVar;
                                                    String str6 = str;
                                                    g4yVar = g4yVar;
                                                    str2 = str6;
                                                    ws00Var = ws00Var;
                                                    continuation2 = null;
                                                    s9pVar = s9pVar2;
                                                    j = jA;
                                                    ofyVar = ofyVar2;
                                                    ect ectVar2 = gct.c;
                                                    fctVar = new fct(th);
                                                    thB = gct.b(fctVar);
                                                    if (thB == null) {
                                                        return ppi.a();
                                                    }
                                                    ofyVar.e(mcp.ParkDownload);
                                                    z = thB instanceof CancellationException;
                                                    if (z) {
                                                        tfj tfjVarA3 = ofyVar.a();
                                                        String str7 = s9pVar.d;
                                                        php phpVar4 = s9pVar.a;
                                                        tfj.h(tfjVarA3, "ParkDownloadContentWorker", d6e.B(str3, str7, " cancelled"), thB, null, null, 24);
                                                        ((b) ws00Var).a(phpVar4);
                                                        parkDownloadContentWorker4 = this;
                                                        ebp ebpVar2 = parkDownloadContentWorker4.q;
                                                        ebpVar2.getClass();
                                                        ebpVar2.b.d((int) phpVar4.a);
                                                    } else {
                                                        parkDownloadContentWorker4 = this;
                                                        if (thB instanceof IOException) {
                                                            iOException = (IOException) thB;
                                                            phpVar = s9pVar.a;
                                                            cause = iOException.getCause();
                                                            if (cause instanceof ErrnoException) {
                                                                errnoException = (ErrnoException) cause;
                                                            } else {
                                                                errnoException = continuation2;
                                                            }
                                                            if (errnoException != 0) {
                                                                numValueOf = Integer.valueOf(errnoException.errno);
                                                            } else {
                                                                numValueOf = continuation2;
                                                            }
                                                            int i6 = OsConstants.ENOSPC;
                                                            zapVar = parkDownloadContentWorker4.x;
                                                            if (numValueOf == 0) {
                                                                tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to IO exception", iOException, null, null, 24);
                                                                long j8 = phpVar.a;
                                                                aaa aaaVar3 = aaa.b;
                                                                aaaVar3.getClass();
                                                                ((swf) zapVar).F("ParkDownloadContentWorker", j8, iOException, aaaVar3);
                                                                parkDownloadContentWorker4.e(iOException, phpVar);
                                                            } else {
                                                                tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to insufficient storage", iOException, null, null, 24);
                                                                ((swf) zapVar).F("ParkDownloadContentWorker", phpVar.a, iOException, rjk.b(new Pair("error_type", abp.INSUFFICIENT_DEVICE_STORAGE)));
                                                                parkDownloadContentWorker4.f(phpVar);
                                                            }
                                                            continuation2 = null;
                                                        } else if (thB instanceof r9p) {
                                                            continuation2 = null;
                                                            tfj.i(ofyVar.a(), str2, d6e.B("Park download failure for ", s9pVar.d, " marked handled"), null, 12);
                                                        } else {
                                                            continuation2 = null;
                                                            parkDownloadContentWorker4.e(thB, s9pVar.a);
                                                        }
                                                    }
                                                    e5n e5nVar2 = e5n.b;
                                                    x9p x9pVar2 = new x9p(parkDownloadContentWorker4, continuation2, (byte) 1);
                                                    yo6 yo6Var2 = yo6.DEFAULT;
                                                    e5nVar2.getClass();
                                                    ln1.e0(parkDownloadContentWorker4.s, e5nVar2, yo6Var2, x9pVar2);
                                                    if (!z) {
                                                        tfj tfjVarA4 = ofyVar.a();
                                                        aaa aaaVar4 = aaa.b;
                                                        aaaVar4.getClass();
                                                        tfjVarA4.f("ParkDownloadContentWorker", "Park download failed", thB, aaaVar4, luv.b(pfj.a));
                                                        long jA4 = ((duy) g4yVar).a();
                                                        int i7 = xty.b;
                                                        dP = wu9.p(wu9.m(jA4, j), cv9.SECONDS);
                                                        j4 = s9pVar.b;
                                                        w9pVar2.j = null;
                                                        w9pVar2.k = null;
                                                        w9pVar2.h = j;
                                                        w9pVar2.l = dP;
                                                        w9pVar2.o = 4;
                                                        if (((p9p) parkDownloadContentWorker4.v).a(j4, dP, thB, w9pVar2) == vo6Var) {
                                                            return vo6Var;
                                                        }
                                                    }
                                                    return new mpi();
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                ofyVar2 = ofyVar2;
                                                jA = jA;
                                                str3 = "Park download for ";
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            String str8 = str;
                                            g4yVar = g4yVar;
                                            str2 = str8;
                                            ws00Var = ws00Var;
                                            ofyVar2 = ofyVar2;
                                            continuation2 = null;
                                            jA = jA;
                                            str3 = "Park download for ";
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        String str9 = str;
                                        g4yVar = g4yVar;
                                        str2 = str9;
                                        continuation2 = null;
                                        str3 = "Park download for ";
                                        s9pVar = s9pVar2;
                                        j = jA;
                                        ofyVar = ofyVar2;
                                        ect ectVar3 = gct.c;
                                        fctVar = new fct(th);
                                        thB = gct.b(fctVar);
                                        if (thB == null) {
                                            return ppi.a();
                                        }
                                        ofyVar.e(mcp.ParkDownload);
                                        z = thB instanceof CancellationException;
                                        if (z) {
                                            tfj tfjVarA5 = ofyVar.a();
                                            String str10 = s9pVar.d;
                                            php phpVar5 = s9pVar.a;
                                            tfj.h(tfjVarA5, "ParkDownloadContentWorker", d6e.B(str3, str10, " cancelled"), thB, null, null, 24);
                                            ((b) ws00Var).a(phpVar5);
                                            parkDownloadContentWorker4 = this;
                                            ebp ebpVar3 = parkDownloadContentWorker4.q;
                                            ebpVar3.getClass();
                                            ebpVar3.b.d((int) phpVar5.a);
                                        } else {
                                            parkDownloadContentWorker4 = this;
                                            if (thB instanceof IOException) {
                                                iOException = (IOException) thB;
                                                phpVar = s9pVar.a;
                                                cause = iOException.getCause();
                                                if (cause instanceof ErrnoException) {
                                                    errnoException = (ErrnoException) cause;
                                                } else {
                                                    errnoException = continuation2;
                                                }
                                                if (errnoException != 0) {
                                                    numValueOf = Integer.valueOf(errnoException.errno);
                                                } else {
                                                    numValueOf = continuation2;
                                                }
                                                int i8 = OsConstants.ENOSPC;
                                                zapVar = parkDownloadContentWorker4.x;
                                                if (numValueOf == 0) {
                                                    tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to IO exception", iOException, null, null, 24);
                                                    long j9 = phpVar.a;
                                                    aaa aaaVar5 = aaa.b;
                                                    aaaVar5.getClass();
                                                    ((swf) zapVar).F("ParkDownloadContentWorker", j9, iOException, aaaVar5);
                                                    parkDownloadContentWorker4.e(iOException, phpVar);
                                                } else {
                                                    tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to insufficient storage", iOException, null, null, 24);
                                                    ((swf) zapVar).F("ParkDownloadContentWorker", phpVar.a, iOException, rjk.b(new Pair("error_type", abp.INSUFFICIENT_DEVICE_STORAGE)));
                                                    parkDownloadContentWorker4.f(phpVar);
                                                }
                                                continuation2 = null;
                                            } else if (thB instanceof r9p) {
                                                continuation2 = null;
                                                tfj.i(ofyVar.a(), str2, d6e.B("Park download failure for ", s9pVar.d, " marked handled"), null, 12);
                                            } else {
                                                continuation2 = null;
                                                parkDownloadContentWorker4.e(thB, s9pVar.a);
                                            }
                                        }
                                        e5n e5nVar3 = e5n.b;
                                        x9p x9pVar3 = new x9p(parkDownloadContentWorker4, continuation2, (byte) 1);
                                        yo6 yo6Var3 = yo6.DEFAULT;
                                        e5nVar3.getClass();
                                        ln1.e0(parkDownloadContentWorker4.s, e5nVar3, yo6Var3, x9pVar3);
                                        if (!z) {
                                            tfj tfjVarA6 = ofyVar.a();
                                            aaa aaaVar6 = aaa.b;
                                            aaaVar6.getClass();
                                            tfjVarA6.f("ParkDownloadContentWorker", "Park download failed", thB, aaaVar6, luv.b(pfj.a));
                                            long jA5 = ((duy) g4yVar).a();
                                            int i9 = xty.b;
                                            dP = wu9.p(wu9.m(jA5, j), cv9.SECONDS);
                                            j4 = s9pVar.b;
                                            w9pVar2.j = null;
                                            w9pVar2.k = null;
                                            w9pVar2.h = j;
                                            w9pVar2.l = dP;
                                            w9pVar2.o = 4;
                                            if (((p9p) parkDownloadContentWorker4.v).a(j4, dP, thB, w9pVar2) == vo6Var) {
                                                return vo6Var;
                                            }
                                        }
                                        return new mpi();
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    str2 = str;
                                    continuation2 = null;
                                    str3 = "Park download for ";
                                    s9pVar = s9pVar2;
                                    j = jA;
                                    ofyVar = ofyVar2;
                                    ect ectVar4 = gct.c;
                                    fctVar = new fct(th);
                                    thB = gct.b(fctVar);
                                    if (thB == null) {
                                        return ppi.a();
                                    }
                                    ofyVar.e(mcp.ParkDownload);
                                    z = thB instanceof CancellationException;
                                    if (z) {
                                        tfj tfjVarA7 = ofyVar.a();
                                        String str11 = s9pVar.d;
                                        php phpVar6 = s9pVar.a;
                                        tfj.h(tfjVarA7, "ParkDownloadContentWorker", d6e.B(str3, str11, " cancelled"), thB, null, null, 24);
                                        ((b) ws00Var).a(phpVar6);
                                        parkDownloadContentWorker4 = this;
                                        ebp ebpVar4 = parkDownloadContentWorker4.q;
                                        ebpVar4.getClass();
                                        ebpVar4.b.d((int) phpVar6.a);
                                    } else {
                                        parkDownloadContentWorker4 = this;
                                        if (thB instanceof IOException) {
                                            iOException = (IOException) thB;
                                            phpVar = s9pVar.a;
                                            cause = iOException.getCause();
                                            if (cause instanceof ErrnoException) {
                                                errnoException = (ErrnoException) cause;
                                            } else {
                                                errnoException = continuation2;
                                            }
                                            if (errnoException != 0) {
                                                numValueOf = Integer.valueOf(errnoException.errno);
                                            } else {
                                                numValueOf = continuation2;
                                            }
                                            int i10 = OsConstants.ENOSPC;
                                            zapVar = parkDownloadContentWorker4.x;
                                            if (numValueOf == 0) {
                                                tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to IO exception", iOException, null, null, 24);
                                                long j10 = phpVar.a;
                                                aaa aaaVar7 = aaa.b;
                                                aaaVar7.getClass();
                                                ((swf) zapVar).F("ParkDownloadContentWorker", j10, iOException, aaaVar7);
                                                parkDownloadContentWorker4.e(iOException, phpVar);
                                            } else {
                                                tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to insufficient storage", iOException, null, null, 24);
                                                ((swf) zapVar).F("ParkDownloadContentWorker", phpVar.a, iOException, rjk.b(new Pair("error_type", abp.INSUFFICIENT_DEVICE_STORAGE)));
                                                parkDownloadContentWorker4.f(phpVar);
                                            }
                                            continuation2 = null;
                                        } else if (thB instanceof r9p) {
                                            continuation2 = null;
                                            tfj.i(ofyVar.a(), str2, d6e.B("Park download failure for ", s9pVar.d, " marked handled"), null, 12);
                                        } else {
                                            continuation2 = null;
                                            parkDownloadContentWorker4.e(thB, s9pVar.a);
                                        }
                                    }
                                    e5n e5nVar4 = e5n.b;
                                    x9p x9pVar4 = new x9p(parkDownloadContentWorker4, continuation2, (byte) 1);
                                    yo6 yo6Var4 = yo6.DEFAULT;
                                    e5nVar4.getClass();
                                    ln1.e0(parkDownloadContentWorker4.s, e5nVar4, yo6Var4, x9pVar4);
                                    if (!z) {
                                        tfj tfjVarA8 = ofyVar.a();
                                        aaa aaaVar8 = aaa.b;
                                        aaaVar8.getClass();
                                        tfjVarA8.f("ParkDownloadContentWorker", "Park download failed", thB, aaaVar8, luv.b(pfj.a));
                                        long jA6 = ((duy) g4yVar).a();
                                        int i11 = xty.b;
                                        dP = wu9.p(wu9.m(jA6, j), cv9.SECONDS);
                                        j4 = s9pVar.b;
                                        w9pVar2.j = null;
                                        w9pVar2.k = null;
                                        w9pVar2.h = j;
                                        w9pVar2.l = dP;
                                        w9pVar2.o = 4;
                                        if (((p9p) parkDownloadContentWorker4.v).a(j4, dP, thB, w9pVar2) == vo6Var) {
                                            return vo6Var;
                                        }
                                    }
                                    return new mpi();
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                str2 = str;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            str2 = str;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        String str12 = str;
                        g4yVar = g4yVar;
                        str2 = str12;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    g4yVar = g4yVar;
                    str2 = str;
                    j = jA;
                    ws00Var = ws00Var;
                    s9pVar = s9pVar3;
                    continuation2 = null;
                    vo6Var = vo6Var;
                    ofyVar = ofyVar2;
                    str3 = "Park download for ";
                    ect ectVar5 = gct.c;
                    fctVar = new fct(th);
                }
            } else if (i2 == 2) {
                double d2 = w9pVar2.l;
                str = "ParkDownloadContentWorker";
                long j11 = w9pVar2.i;
                long j12 = w9pVar2.h;
                ParkDownloadContentWorker parkDownloadContentWorker6 = w9pVar2.k;
                s9pVar = w9pVar2.j;
                try {
                    hzg.W(obj);
                    parkDownloadContentWorker3 = parkDownloadContentWorker6;
                    ofyVar = ofyVar2;
                    str3 = "Park download for ";
                    d = d2;
                    j = j12;
                    j3 = j11;
                    try {
                        ofyVar2 = ofyVar;
                        try {
                            ws00Var = ws00Var;
                            try {
                                String str13 = str;
                                g4yVar = g4yVar;
                                str2 = str13;
                                try {
                                    tfj.i(parkDownloadContentWorker3.r.a(), str2, str3 + s9pVar.d + " succeeded", null, 12);
                                    c6t c6tVar2 = parkDownloadContentWorker3.n;
                                    vo6Var = vo6Var;
                                    try {
                                        long j13 = s9pVar.b;
                                        w9pVar2.j = s9pVar;
                                        w9pVar2.k = parkDownloadContentWorker3;
                                        w9pVar2.h = j;
                                        w9pVar2.i = j3;
                                        w9pVar2.l = d;
                                        w9pVar2.o = 3;
                                        try {
                                            try {
                                                continuation2 = null;
                                                try {
                                                    objK0 = ln1.K0(c6tVar2.e, new z32((Object) c6tVar2, j13, (Continuation) null, (byte) 7), w9pVar2);
                                                    if (objK0 != vo6Var) {
                                                        objK0 = Unit.a;
                                                    }
                                                    if (objK0 == vo6Var) {
                                                        return vo6Var;
                                                    }
                                                    bmg bmgVar2 = parkDownloadContentWorker3.m;
                                                    ofy ofyVar4 = parkDownloadContentWorker3.r;
                                                    php phpVar7 = s9pVar.a;
                                                    bmgVar2.getClass();
                                                    Object obj3 = bmgVar2.a.get();
                                                    obj3.getClass();
                                                    iaj.d0((y830) obj3, phpVar7);
                                                    ((b) parkDownloadContentWorker3.o).b(phpVar7);
                                                    parkDownloadContentWorker3.g(new fbp(phpVar7));
                                                    lcp lcpVar2 = mcp.Companion;
                                                    long j14 = s9pVar.b;
                                                    mcp mcpVar2 = mcp.ParkDownload;
                                                    lcpVar2.getClass();
                                                    ofyVar4.getClass();
                                                    mcpVar2.getClass();
                                                    ofyVar4.m(new dvp(mcp.ParkIdAttributeKey, Long.valueOf(j14)), mcpVar2);
                                                    ofyVar4.c(mcpVar2);
                                                    fctVar = Unit.a;
                                                    ect ectVar6 = gct.c;
                                                    ofyVar = ofyVar2;
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    ofyVar = ofyVar2;
                                                    ect ectVar7 = gct.c;
                                                    fctVar = new fct(th);
                                                }
                                            } catch (Throwable th11) {
                                                th = th11;
                                                continuation2 = null;
                                                ofyVar = ofyVar2;
                                                ect ectVar8 = gct.c;
                                                fctVar = new fct(th);
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                            continuation2 = null;
                                            ofyVar = ofyVar2;
                                            ect ectVar9 = gct.c;
                                            fctVar = new fct(th);
                                            thB = gct.b(fctVar);
                                            if (thB == null) {
                                                return ppi.a();
                                            }
                                            ofyVar.e(mcp.ParkDownload);
                                            z = thB instanceof CancellationException;
                                            if (z) {
                                                tfj tfjVarA9 = ofyVar.a();
                                                String str14 = s9pVar.d;
                                                php phpVar8 = s9pVar.a;
                                                tfj.h(tfjVarA9, "ParkDownloadContentWorker", d6e.B(str3, str14, " cancelled"), thB, null, null, 24);
                                                ((b) ws00Var).a(phpVar8);
                                                parkDownloadContentWorker4 = this;
                                                ebp ebpVar5 = parkDownloadContentWorker4.q;
                                                ebpVar5.getClass();
                                                ebpVar5.b.d((int) phpVar8.a);
                                            } else {
                                                parkDownloadContentWorker4 = this;
                                                if (thB instanceof IOException) {
                                                    iOException = (IOException) thB;
                                                    phpVar = s9pVar.a;
                                                    cause = iOException.getCause();
                                                    if (cause instanceof ErrnoException) {
                                                        errnoException = (ErrnoException) cause;
                                                    } else {
                                                        errnoException = continuation2;
                                                    }
                                                    if (errnoException != 0) {
                                                        numValueOf = Integer.valueOf(errnoException.errno);
                                                    } else {
                                                        numValueOf = continuation2;
                                                    }
                                                    int i12 = OsConstants.ENOSPC;
                                                    zapVar = parkDownloadContentWorker4.x;
                                                    if (numValueOf == 0) {
                                                        tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to IO exception", iOException, null, null, 24);
                                                        long j15 = phpVar.a;
                                                        aaa aaaVar9 = aaa.b;
                                                        aaaVar9.getClass();
                                                        ((swf) zapVar).F("ParkDownloadContentWorker", j15, iOException, aaaVar9);
                                                        parkDownloadContentWorker4.e(iOException, phpVar);
                                                    } else {
                                                        tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to insufficient storage", iOException, null, null, 24);
                                                        ((swf) zapVar).F("ParkDownloadContentWorker", phpVar.a, iOException, rjk.b(new Pair("error_type", abp.INSUFFICIENT_DEVICE_STORAGE)));
                                                        parkDownloadContentWorker4.f(phpVar);
                                                    }
                                                    continuation2 = null;
                                                } else if (thB instanceof r9p) {
                                                    continuation2 = null;
                                                    tfj.i(ofyVar.a(), str2, d6e.B("Park download failure for ", s9pVar.d, " marked handled"), null, 12);
                                                } else {
                                                    continuation2 = null;
                                                    parkDownloadContentWorker4.e(thB, s9pVar.a);
                                                }
                                            }
                                            e5n e5nVar5 = e5n.b;
                                            x9p x9pVar5 = new x9p(parkDownloadContentWorker4, continuation2, (byte) 1);
                                            yo6 yo6Var5 = yo6.DEFAULT;
                                            e5nVar5.getClass();
                                            ln1.e0(parkDownloadContentWorker4.s, e5nVar5, yo6Var5, x9pVar5);
                                            if (!z) {
                                                tfj tfjVarA10 = ofyVar.a();
                                                aaa aaaVar10 = aaa.b;
                                                aaaVar10.getClass();
                                                tfjVarA10.f("ParkDownloadContentWorker", "Park download failed", thB, aaaVar10, luv.b(pfj.a));
                                                long jA7 = ((duy) g4yVar).a();
                                                int i13 = xty.b;
                                                dP = wu9.p(wu9.m(jA7, j), cv9.SECONDS);
                                                j4 = s9pVar.b;
                                                w9pVar2.j = null;
                                                w9pVar2.k = null;
                                                w9pVar2.h = j;
                                                w9pVar2.l = dP;
                                                w9pVar2.o = 4;
                                                if (((p9p) parkDownloadContentWorker4.v).a(j4, dP, thB, w9pVar2) == vo6Var) {
                                                    return vo6Var;
                                                }
                                            }
                                            return new mpi();
                                        }
                                    } catch (Throwable th13) {
                                        th = th13;
                                    }
                                } catch (Throwable th14) {
                                    th = th14;
                                    continuation2 = null;
                                    vo6Var = vo6Var;
                                    ofyVar = ofyVar2;
                                    ect ectVar10 = gct.c;
                                    fctVar = new fct(th);
                                    thB = gct.b(fctVar);
                                    if (thB == null) {
                                        return ppi.a();
                                    }
                                    ofyVar.e(mcp.ParkDownload);
                                    z = thB instanceof CancellationException;
                                    if (z) {
                                        tfj tfjVarA11 = ofyVar.a();
                                        String str15 = s9pVar.d;
                                        php phpVar9 = s9pVar.a;
                                        tfj.h(tfjVarA11, "ParkDownloadContentWorker", d6e.B(str3, str15, " cancelled"), thB, null, null, 24);
                                        ((b) ws00Var).a(phpVar9);
                                        parkDownloadContentWorker4 = this;
                                        ebp ebpVar6 = parkDownloadContentWorker4.q;
                                        ebpVar6.getClass();
                                        ebpVar6.b.d((int) phpVar9.a);
                                    } else {
                                        parkDownloadContentWorker4 = this;
                                        if (thB instanceof IOException) {
                                            iOException = (IOException) thB;
                                            phpVar = s9pVar.a;
                                            cause = iOException.getCause();
                                            if (cause instanceof ErrnoException) {
                                                errnoException = (ErrnoException) cause;
                                            } else {
                                                errnoException = continuation2;
                                            }
                                            if (errnoException != 0) {
                                                numValueOf = Integer.valueOf(errnoException.errno);
                                            } else {
                                                numValueOf = continuation2;
                                            }
                                            int i14 = OsConstants.ENOSPC;
                                            zapVar = parkDownloadContentWorker4.x;
                                            if (numValueOf == 0) {
                                                tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to IO exception", iOException, null, null, 24);
                                                long j16 = phpVar.a;
                                                aaa aaaVar11 = aaa.b;
                                                aaaVar11.getClass();
                                                ((swf) zapVar).F("ParkDownloadContentWorker", j16, iOException, aaaVar11);
                                                parkDownloadContentWorker4.e(iOException, phpVar);
                                            } else {
                                                tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to insufficient storage", iOException, null, null, 24);
                                                ((swf) zapVar).F("ParkDownloadContentWorker", phpVar.a, iOException, rjk.b(new Pair("error_type", abp.INSUFFICIENT_DEVICE_STORAGE)));
                                                parkDownloadContentWorker4.f(phpVar);
                                            }
                                            continuation2 = null;
                                        } else if (thB instanceof r9p) {
                                            continuation2 = null;
                                            tfj.i(ofyVar.a(), str2, d6e.B("Park download failure for ", s9pVar.d, " marked handled"), null, 12);
                                        } else {
                                            continuation2 = null;
                                            parkDownloadContentWorker4.e(thB, s9pVar.a);
                                        }
                                    }
                                    e5n e5nVar6 = e5n.b;
                                    x9p x9pVar6 = new x9p(parkDownloadContentWorker4, continuation2, (byte) 1);
                                    yo6 yo6Var6 = yo6.DEFAULT;
                                    e5nVar6.getClass();
                                    ln1.e0(parkDownloadContentWorker4.s, e5nVar6, yo6Var6, x9pVar6);
                                    if (!z) {
                                        tfj tfjVarA12 = ofyVar.a();
                                        aaa aaaVar12 = aaa.b;
                                        aaaVar12.getClass();
                                        tfjVarA12.f("ParkDownloadContentWorker", "Park download failed", thB, aaaVar12, luv.b(pfj.a));
                                        long jA8 = ((duy) g4yVar).a();
                                        int i15 = xty.b;
                                        dP = wu9.p(wu9.m(jA8, j), cv9.SECONDS);
                                        j4 = s9pVar.b;
                                        w9pVar2.j = null;
                                        w9pVar2.k = null;
                                        w9pVar2.h = j;
                                        w9pVar2.l = dP;
                                        w9pVar2.o = 4;
                                        if (((p9p) parkDownloadContentWorker4.v).a(j4, dP, thB, w9pVar2) == vo6Var) {
                                            return vo6Var;
                                        }
                                    }
                                    return new mpi();
                                }
                            } catch (Throwable th15) {
                                th = th15;
                                String str16 = str;
                                g4yVar = g4yVar;
                                str2 = str16;
                                vo6Var = vo6Var;
                            }
                        } catch (Throwable th16) {
                            th = th16;
                            String str17 = str;
                            g4yVar = g4yVar;
                            str2 = str17;
                            ws00Var = ws00Var;
                            continuation2 = null;
                        }
                    } catch (Throwable th17) {
                        th = th17;
                        str2 = str;
                        continuation2 = null;
                        vo6Var = vo6Var;
                        ect ectVar11 = gct.c;
                        fctVar = new fct(th);
                    }
                } catch (Throwable th18) {
                    th = th18;
                    str2 = str;
                    ofyVar = ofyVar2;
                    str3 = "Park download for ";
                    j = j12;
                    continuation2 = null;
                    vo6Var = vo6Var;
                    ect ectVar12 = gct.c;
                    fctVar = new fct(th);
                    thB = gct.b(fctVar);
                    if (thB == null) {
                        return ppi.a();
                    }
                    ofyVar.e(mcp.ParkDownload);
                    z = thB instanceof CancellationException;
                    if (z) {
                        tfj tfjVarA13 = ofyVar.a();
                        String str18 = s9pVar.d;
                        php phpVar10 = s9pVar.a;
                        tfj.h(tfjVarA13, "ParkDownloadContentWorker", d6e.B(str3, str18, " cancelled"), thB, null, null, 24);
                        ((b) ws00Var).a(phpVar10);
                        parkDownloadContentWorker4 = this;
                        ebp ebpVar7 = parkDownloadContentWorker4.q;
                        ebpVar7.getClass();
                        ebpVar7.b.d((int) phpVar10.a);
                    } else {
                        parkDownloadContentWorker4 = this;
                        if (thB instanceof IOException) {
                            iOException = (IOException) thB;
                            phpVar = s9pVar.a;
                            cause = iOException.getCause();
                            if (cause instanceof ErrnoException) {
                                errnoException = (ErrnoException) cause;
                            } else {
                                errnoException = continuation2;
                            }
                            if (errnoException != 0) {
                                numValueOf = Integer.valueOf(errnoException.errno);
                            } else {
                                numValueOf = continuation2;
                            }
                            int i16 = OsConstants.ENOSPC;
                            zapVar = parkDownloadContentWorker4.x;
                            if (numValueOf == 0) {
                                tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to IO exception", iOException, null, null, 24);
                                long j17 = phpVar.a;
                                aaa aaaVar13 = aaa.b;
                                aaaVar13.getClass();
                                ((swf) zapVar).F("ParkDownloadContentWorker", j17, iOException, aaaVar13);
                                parkDownloadContentWorker4.e(iOException, phpVar);
                            } else {
                                tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to insufficient storage", iOException, null, null, 24);
                                ((swf) zapVar).F("ParkDownloadContentWorker", phpVar.a, iOException, rjk.b(new Pair("error_type", abp.INSUFFICIENT_DEVICE_STORAGE)));
                                parkDownloadContentWorker4.f(phpVar);
                            }
                            continuation2 = null;
                        } else if (thB instanceof r9p) {
                            continuation2 = null;
                            tfj.i(ofyVar.a(), str2, d6e.B("Park download failure for ", s9pVar.d, " marked handled"), null, 12);
                        } else {
                            continuation2 = null;
                            parkDownloadContentWorker4.e(thB, s9pVar.a);
                        }
                    }
                    e5n e5nVar7 = e5n.b;
                    x9p x9pVar7 = new x9p(parkDownloadContentWorker4, continuation2, (byte) 1);
                    yo6 yo6Var7 = yo6.DEFAULT;
                    e5nVar7.getClass();
                    ln1.e0(parkDownloadContentWorker4.s, e5nVar7, yo6Var7, x9pVar7);
                    if (!z) {
                        tfj tfjVarA14 = ofyVar.a();
                        aaa aaaVar14 = aaa.b;
                        aaaVar14.getClass();
                        tfjVarA14.f("ParkDownloadContentWorker", "Park download failed", thB, aaaVar14, luv.b(pfj.a));
                        long jA9 = ((duy) g4yVar).a();
                        int i17 = xty.b;
                        dP = wu9.p(wu9.m(jA9, j), cv9.SECONDS);
                        j4 = s9pVar.b;
                        w9pVar2.j = null;
                        w9pVar2.k = null;
                        w9pVar2.h = j;
                        w9pVar2.l = dP;
                        w9pVar2.o = 4;
                        if (((p9p) parkDownloadContentWorker4.v).a(j4, dP, thB, w9pVar2) == vo6Var) {
                            return vo6Var;
                        }
                    }
                    return new mpi();
                }
                thB = gct.b(fctVar);
                if (thB == null) {
                    return ppi.a();
                }
                ofyVar.e(mcp.ParkDownload);
                z = thB instanceof CancellationException;
                if (z) {
                    tfj tfjVarA15 = ofyVar.a();
                    String str19 = s9pVar.d;
                    php phpVar11 = s9pVar.a;
                    tfj.h(tfjVarA15, "ParkDownloadContentWorker", d6e.B(str3, str19, " cancelled"), thB, null, null, 24);
                    ((b) ws00Var).a(phpVar11);
                    parkDownloadContentWorker4 = this;
                    ebp ebpVar8 = parkDownloadContentWorker4.q;
                    ebpVar8.getClass();
                    ebpVar8.b.d((int) phpVar11.a);
                } else {
                    parkDownloadContentWorker4 = this;
                    if (thB instanceof IOException) {
                        iOException = (IOException) thB;
                        phpVar = s9pVar.a;
                        cause = iOException.getCause();
                        if (cause instanceof ErrnoException) {
                            errnoException = (ErrnoException) cause;
                        } else {
                            errnoException = continuation2;
                        }
                        if (errnoException != 0) {
                            numValueOf = Integer.valueOf(errnoException.errno);
                        } else {
                            numValueOf = continuation2;
                        }
                        int i18 = OsConstants.ENOSPC;
                        zapVar = parkDownloadContentWorker4.x;
                        if (numValueOf == 0) {
                            tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to IO exception", iOException, null, null, 24);
                            long j18 = phpVar.a;
                            aaa aaaVar15 = aaa.b;
                            aaaVar15.getClass();
                            ((swf) zapVar).F("ParkDownloadContentWorker", j18, iOException, aaaVar15);
                            parkDownloadContentWorker4.e(iOException, phpVar);
                        } else {
                            tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to insufficient storage", iOException, null, null, 24);
                            ((swf) zapVar).F("ParkDownloadContentWorker", phpVar.a, iOException, rjk.b(new Pair("error_type", abp.INSUFFICIENT_DEVICE_STORAGE)));
                            parkDownloadContentWorker4.f(phpVar);
                        }
                        continuation2 = null;
                    } else if (thB instanceof r9p) {
                        continuation2 = null;
                        tfj.i(ofyVar.a(), str2, d6e.B("Park download failure for ", s9pVar.d, " marked handled"), null, 12);
                    } else {
                        continuation2 = null;
                        parkDownloadContentWorker4.e(thB, s9pVar.a);
                    }
                }
                e5n e5nVar8 = e5n.b;
                x9p x9pVar8 = new x9p(parkDownloadContentWorker4, continuation2, (byte) 1);
                yo6 yo6Var8 = yo6.DEFAULT;
                e5nVar8.getClass();
                ln1.e0(parkDownloadContentWorker4.s, e5nVar8, yo6Var8, x9pVar8);
                if (!z) {
                    tfj tfjVarA16 = ofyVar.a();
                    aaa aaaVar16 = aaa.b;
                    aaaVar16.getClass();
                    tfjVarA16.f("ParkDownloadContentWorker", "Park download failed", thB, aaaVar16, luv.b(pfj.a));
                    long jA10 = ((duy) g4yVar).a();
                    int i19 = xty.b;
                    dP = wu9.p(wu9.m(jA10, j), cv9.SECONDS);
                    j4 = s9pVar.b;
                    w9pVar2.j = null;
                    w9pVar2.k = null;
                    w9pVar2.h = j;
                    w9pVar2.l = dP;
                    w9pVar2.o = 4;
                    if (((p9p) parkDownloadContentWorker4.v).a(j4, dP, thB, w9pVar2) == vo6Var) {
                        return vo6Var;
                    }
                }
            } else if (i2 == 3) {
                j = w9pVar2.h;
                ParkDownloadContentWorker parkDownloadContentWorker7 = w9pVar2.k;
                s9p s9pVar4 = w9pVar2.j;
                try {
                    hzg.W(obj);
                    ofyVar2 = ofyVar2;
                    str3 = "Park download for ";
                    ws00Var = ws00Var;
                    g4yVar = g4yVar;
                    s9pVar = s9pVar4;
                    parkDownloadContentWorker3 = parkDownloadContentWorker7;
                    continuation2 = null;
                    vo6Var = vo6Var;
                    str2 = "ParkDownloadContentWorker";
                    bmg bmgVar3 = parkDownloadContentWorker3.m;
                    ofy ofyVar5 = parkDownloadContentWorker3.r;
                    php phpVar12 = s9pVar.a;
                    bmgVar3.getClass();
                    Object obj4 = bmgVar3.a.get();
                    obj4.getClass();
                    iaj.d0((y830) obj4, phpVar12);
                    ((b) parkDownloadContentWorker3.o).b(phpVar12);
                    parkDownloadContentWorker3.g(new fbp(phpVar12));
                    lcp lcpVar3 = mcp.Companion;
                    long j19 = s9pVar.b;
                    mcp mcpVar3 = mcp.ParkDownload;
                    lcpVar3.getClass();
                    ofyVar5.getClass();
                    mcpVar3.getClass();
                    ofyVar5.m(new dvp(mcp.ParkIdAttributeKey, Long.valueOf(j19)), mcpVar3);
                    ofyVar5.c(mcpVar3);
                    fctVar = Unit.a;
                    ect ectVar13 = gct.c;
                    ofyVar = ofyVar2;
                } catch (Throwable th19) {
                    th = th19;
                    str3 = "Park download for ";
                    ws00Var = ws00Var;
                    g4yVar = g4yVar;
                    s9pVar = s9pVar4;
                    continuation2 = null;
                    vo6Var = vo6Var;
                    str2 = "ParkDownloadContentWorker";
                    ofyVar = ofyVar2;
                    ect ectVar14 = gct.c;
                    fctVar = new fct(th);
                }
                thB = gct.b(fctVar);
                if (thB == null) {
                    return ppi.a();
                }
                ofyVar.e(mcp.ParkDownload);
                z = thB instanceof CancellationException;
                if (z) {
                    tfj tfjVarA17 = ofyVar.a();
                    String str110 = s9pVar.d;
                    php phpVar13 = s9pVar.a;
                    tfj.h(tfjVarA17, "ParkDownloadContentWorker", d6e.B(str3, str110, " cancelled"), thB, null, null, 24);
                    ((b) ws00Var).a(phpVar13);
                    parkDownloadContentWorker4 = this;
                    ebp ebpVar9 = parkDownloadContentWorker4.q;
                    ebpVar9.getClass();
                    ebpVar9.b.d((int) phpVar13.a);
                } else {
                    parkDownloadContentWorker4 = this;
                    if (thB instanceof IOException) {
                        iOException = (IOException) thB;
                        phpVar = s9pVar.a;
                        cause = iOException.getCause();
                        if (cause instanceof ErrnoException) {
                            errnoException = (ErrnoException) cause;
                        } else {
                            errnoException = continuation2;
                        }
                        if (errnoException != 0) {
                            numValueOf = Integer.valueOf(errnoException.errno);
                        } else {
                            numValueOf = continuation2;
                        }
                        int i110 = OsConstants.ENOSPC;
                        zapVar = parkDownloadContentWorker4.x;
                        if (numValueOf == 0 && numValueOf.intValue() == i110) {
                            tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to insufficient storage", iOException, null, null, 24);
                            ((swf) zapVar).F("ParkDownloadContentWorker", phpVar.a, iOException, rjk.b(new Pair("error_type", abp.INSUFFICIENT_DEVICE_STORAGE)));
                            parkDownloadContentWorker4.f(phpVar);
                        } else {
                            tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to IO exception", iOException, null, null, 24);
                            long j110 = phpVar.a;
                            aaa aaaVar17 = aaa.b;
                            aaaVar17.getClass();
                            ((swf) zapVar).F("ParkDownloadContentWorker", j110, iOException, aaaVar17);
                            parkDownloadContentWorker4.e(iOException, phpVar);
                        }
                        continuation2 = null;
                    } else if (thB instanceof r9p) {
                        continuation2 = null;
                        tfj.i(ofyVar.a(), str2, d6e.B("Park download failure for ", s9pVar.d, " marked handled"), null, 12);
                    } else {
                        continuation2 = null;
                        parkDownloadContentWorker4.e(thB, s9pVar.a);
                    }
                }
                e5n e5nVar9 = e5n.b;
                x9p x9pVar9 = new x9p(parkDownloadContentWorker4, continuation2, (byte) 1);
                yo6 yo6Var9 = yo6.DEFAULT;
                e5nVar9.getClass();
                ln1.e0(parkDownloadContentWorker4.s, e5nVar9, yo6Var9, x9pVar9);
                if (!z) {
                    tfj tfjVarA18 = ofyVar.a();
                    aaa aaaVar18 = aaa.b;
                    aaaVar18.getClass();
                    tfjVarA18.f("ParkDownloadContentWorker", "Park download failed", thB, aaaVar18, luv.b(pfj.a));
                    long jA11 = ((duy) g4yVar).a();
                    int i111 = xty.b;
                    dP = wu9.p(wu9.m(jA11, j), cv9.SECONDS);
                    j4 = s9pVar.b;
                    w9pVar2.j = null;
                    w9pVar2.k = null;
                    w9pVar2.h = j;
                    w9pVar2.l = dP;
                    w9pVar2.o = 4;
                    if (((p9p) parkDownloadContentWorker4.v).a(j4, dP, thB, w9pVar2) == vo6Var) {
                        return vo6Var;
                    }
                }
            } else {
                if (i2 != 4) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            ect ectVar15 = gct.c;
            fctVar = new fct(th);
            thB = gct.b(fctVar);
            if (thB == null) {
                return ppi.a();
            }
            ofyVar.e(mcp.ParkDownload);
            z = thB instanceof CancellationException;
            if (z) {
                tfj tfjVarA19 = ofyVar.a();
                String str111 = s9pVar.d;
                php phpVar14 = s9pVar.a;
                tfj.h(tfjVarA19, "ParkDownloadContentWorker", d6e.B(str3, str111, " cancelled"), thB, null, null, 24);
                ((b) ws00Var).a(phpVar14);
                parkDownloadContentWorker4 = this;
                ebp ebpVar10 = parkDownloadContentWorker4.q;
                ebpVar10.getClass();
                ebpVar10.b.d((int) phpVar14.a);
            } else {
                parkDownloadContentWorker4 = this;
                if (thB instanceof IOException) {
                    iOException = (IOException) thB;
                    phpVar = s9pVar.a;
                    cause = iOException.getCause();
                    if (cause instanceof ErrnoException) {
                        errnoException = (ErrnoException) cause;
                    } else {
                        errnoException = continuation2;
                    }
                    if (errnoException != 0) {
                        numValueOf = Integer.valueOf(errnoException.errno);
                    } else {
                        numValueOf = continuation2;
                    }
                    int i112 = OsConstants.ENOSPC;
                    zapVar = parkDownloadContentWorker4.x;
                    if (numValueOf == 0) {
                        tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to IO exception", iOException, null, null, 24);
                        long j111 = phpVar.a;
                        aaa aaaVar19 = aaa.b;
                        aaaVar19.getClass();
                        ((swf) zapVar).F("ParkDownloadContentWorker", j111, iOException, aaaVar19);
                        parkDownloadContentWorker4.e(iOException, phpVar);
                    } else {
                        tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to insufficient storage", iOException, null, null, 24);
                        ((swf) zapVar).F("ParkDownloadContentWorker", phpVar.a, iOException, rjk.b(new Pair("error_type", abp.INSUFFICIENT_DEVICE_STORAGE)));
                        parkDownloadContentWorker4.f(phpVar);
                    }
                    continuation2 = null;
                } else if (thB instanceof r9p) {
                    continuation2 = null;
                    tfj.i(ofyVar.a(), str2, d6e.B("Park download failure for ", s9pVar.d, " marked handled"), null, 12);
                } else {
                    continuation2 = null;
                    parkDownloadContentWorker4.e(thB, s9pVar.a);
                }
            }
            e5n e5nVar10 = e5n.b;
            x9p x9pVar10 = new x9p(parkDownloadContentWorker4, continuation2, (byte) 1);
            yo6 yo6Var10 = yo6.DEFAULT;
            e5nVar10.getClass();
            ln1.e0(parkDownloadContentWorker4.s, e5nVar10, yo6Var10, x9pVar10);
            if (!z) {
                tfj tfjVarA110 = ofyVar.a();
                aaa aaaVar110 = aaa.b;
                aaaVar110.getClass();
                tfjVarA110.f("ParkDownloadContentWorker", "Park download failed", thB, aaaVar110, luv.b(pfj.a));
                long jA12 = ((duy) g4yVar).a();
                int i113 = xty.b;
                dP = wu9.p(wu9.m(jA12, j), cv9.SECONDS);
                j4 = s9pVar.b;
                w9pVar2.j = null;
                w9pVar2.k = null;
                w9pVar2.h = j;
                w9pVar2.l = dP;
                w9pVar2.o = 4;
                if (((p9p) parkDownloadContentWorker4.v).a(j4, dP, thB, w9pVar2) == vo6Var) {
                    return vo6Var;
                }
            }
        } else {
            str = "ParkDownloadContentWorker";
            hzg.W(obj);
            jA = ((duy) g4yVar).a();
            ofyVar2.f(mcp.ParkDownload);
            z58 inputData = getInputData();
            inputData.getClass();
            s9p s9pVarY = vzd.y(inputData);
            php phpVar15 = s9pVarY.a;
            b bVar = (b) ws00Var;
            bVar.getClass();
            bVar.b.a(tcp.b, new jcp(phpVar15.a));
            try {
                ect ectVar16 = gct.c;
                io6 io6Var = this.t;
                continuation2 = null;
                try {
                    x9p x9pVar11 = new x9p(this, continuation2, (byte) 0);
                    w9pVar2.j = s9pVarY;
                    w9pVar2.k = this;
                    w9pVar2.h = jA;
                    w9pVar2.o = 1;
                    if (ln1.K0(io6Var, x9pVar11, w9pVar2) != vo6Var) {
                        parkDownloadContentWorker = this;
                        s9pVar2 = s9pVarY;
                        jA2 = ((duy) parkDownloadContentWorker.u).a();
                        int i20 = xty.b;
                        double dP3 = wu9.p(wu9.m(jA2, jA), cv9.SECONDS);
                        m9pVar = parkDownloadContentWorker.v;
                        j2 = s9pVar2.b;
                        w9pVar2.j = s9pVar2;
                        w9pVar2.k = parkDownloadContentWorker;
                        w9pVar2.h = jA;
                        w9pVar2.i = jA2;
                        w9pVar2.l = dP3;
                        parkDownloadContentWorker2 = parkDownloadContentWorker;
                        w9pVar2.o = 2;
                        d = dP3;
                        ofyVar = ofyVar2;
                        jA = jA;
                        str3 = "Park download for ";
                        if (((p9p) m9pVar).b(j2, d, w9pVar2) != vo6Var) {
                            s9pVar = s9pVar2;
                            j = jA;
                            parkDownloadContentWorker3 = parkDownloadContentWorker2;
                            j3 = jA2;
                            ofyVar2 = ofyVar;
                            ws00Var = ws00Var;
                            String str112 = str;
                            g4yVar = g4yVar;
                            str2 = str112;
                            tfj.i(parkDownloadContentWorker3.r.a(), str2, str3 + s9pVar.d + " succeeded", null, 12);
                            c6t c6tVar3 = parkDownloadContentWorker3.n;
                            vo6Var = vo6Var;
                            long j112 = s9pVar.b;
                            w9pVar2.j = s9pVar;
                            w9pVar2.k = parkDownloadContentWorker3;
                            w9pVar2.h = j;
                            w9pVar2.i = j3;
                            w9pVar2.l = d;
                            w9pVar2.o = 3;
                            continuation2 = null;
                            objK0 = ln1.K0(c6tVar3.e, new z32((Object) c6tVar3, j112, (Continuation) null, (byte) 7), w9pVar2);
                            if (objK0 != vo6Var) {
                                objK0 = Unit.a;
                            }
                            if (objK0 == vo6Var) {
                                return vo6Var;
                            }
                            bmg bmgVar4 = parkDownloadContentWorker3.m;
                            ofy ofyVar6 = parkDownloadContentWorker3.r;
                            php phpVar16 = s9pVar.a;
                            bmgVar4.getClass();
                            Object obj5 = bmgVar4.a.get();
                            obj5.getClass();
                            iaj.d0((y830) obj5, phpVar16);
                            ((b) parkDownloadContentWorker3.o).b(phpVar16);
                            parkDownloadContentWorker3.g(new fbp(phpVar16));
                            lcp lcpVar4 = mcp.Companion;
                            long j113 = s9pVar.b;
                            mcp mcpVar4 = mcp.ParkDownload;
                            lcpVar4.getClass();
                            ofyVar6.getClass();
                            mcpVar4.getClass();
                            ofyVar6.m(new dvp(mcp.ParkIdAttributeKey, Long.valueOf(j113)), mcpVar4);
                            ofyVar6.c(mcpVar4);
                            fctVar = Unit.a;
                            ect ectVar17 = gct.c;
                            ofyVar = ofyVar2;
                            thB = gct.b(fctVar);
                            if (thB == null) {
                                return ppi.a();
                            }
                            ofyVar.e(mcp.ParkDownload);
                            z = thB instanceof CancellationException;
                            if (z) {
                                tfj tfjVarA111 = ofyVar.a();
                                String str113 = s9pVar.d;
                                php phpVar17 = s9pVar.a;
                                tfj.h(tfjVarA111, "ParkDownloadContentWorker", d6e.B(str3, str113, " cancelled"), thB, null, null, 24);
                                ((b) ws00Var).a(phpVar17);
                                parkDownloadContentWorker4 = this;
                                ebp ebpVar11 = parkDownloadContentWorker4.q;
                                ebpVar11.getClass();
                                ebpVar11.b.d((int) phpVar17.a);
                            } else {
                                parkDownloadContentWorker4 = this;
                                if (thB instanceof IOException) {
                                    iOException = (IOException) thB;
                                    phpVar = s9pVar.a;
                                    cause = iOException.getCause();
                                    if (cause instanceof ErrnoException) {
                                        errnoException = (ErrnoException) cause;
                                    } else {
                                        errnoException = continuation2;
                                    }
                                    if (errnoException != 0) {
                                        numValueOf = Integer.valueOf(errnoException.errno);
                                    } else {
                                        numValueOf = continuation2;
                                    }
                                    int i114 = OsConstants.ENOSPC;
                                    zapVar = parkDownloadContentWorker4.x;
                                    if (numValueOf == 0) {
                                        tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to IO exception", iOException, null, null, 24);
                                        long j114 = phpVar.a;
                                        aaa aaaVar111 = aaa.b;
                                        aaaVar111.getClass();
                                        ((swf) zapVar).F("ParkDownloadContentWorker", j114, iOException, aaaVar111);
                                        parkDownloadContentWorker4.e(iOException, phpVar);
                                    } else {
                                        tfj.k(ofyVar.a(), "ParkDownloadContentWorker", "Park download failed due to insufficient storage", iOException, null, null, 24);
                                        ((swf) zapVar).F("ParkDownloadContentWorker", phpVar.a, iOException, rjk.b(new Pair("error_type", abp.INSUFFICIENT_DEVICE_STORAGE)));
                                        parkDownloadContentWorker4.f(phpVar);
                                    }
                                    continuation2 = null;
                                } else if (thB instanceof r9p) {
                                    continuation2 = null;
                                    tfj.i(ofyVar.a(), str2, d6e.B("Park download failure for ", s9pVar.d, " marked handled"), null, 12);
                                } else {
                                    continuation2 = null;
                                    parkDownloadContentWorker4.e(thB, s9pVar.a);
                                }
                            }
                            e5n e5nVar11 = e5n.b;
                            x9p x9pVar12 = new x9p(parkDownloadContentWorker4, continuation2, (byte) 1);
                            yo6 yo6Var11 = yo6.DEFAULT;
                            e5nVar11.getClass();
                            ln1.e0(parkDownloadContentWorker4.s, e5nVar11, yo6Var11, x9pVar12);
                            if (!z) {
                                tfj tfjVarA112 = ofyVar.a();
                                aaa aaaVar112 = aaa.b;
                                aaaVar112.getClass();
                                tfjVarA112.f("ParkDownloadContentWorker", "Park download failed", thB, aaaVar112, luv.b(pfj.a));
                                long jA13 = ((duy) g4yVar).a();
                                int i115 = xty.b;
                                dP = wu9.p(wu9.m(jA13, j), cv9.SECONDS);
                                j4 = s9pVar.b;
                                w9pVar2.j = null;
                                w9pVar2.k = null;
                                w9pVar2.h = j;
                                w9pVar2.l = dP;
                                w9pVar2.o = 4;
                                if (((p9p) parkDownloadContentWorker4.v).a(j4, dP, thB, w9pVar2) == vo6Var) {
                                    return vo6Var;
                                }
                            }
                        }
                    }
                    return vo6Var;
                } catch (Throwable th20) {
                    th = th20;
                    str2 = str;
                    vo6Var = vo6Var;
                    ofyVar = ofyVar2;
                    str3 = "Park download for ";
                    s9pVar = s9pVarY;
                    j = jA;
                    ect ectVar18 = gct.c;
                    fctVar = new fct(th);
                }
            } catch (Throwable th21) {
                th = th21;
                str2 = str;
                continuation2 = null;
            }
        }
        return new mpi();
    }

    public final void b() {
        if (isStopped()) {
            tfj.b(this.r.a(), "ParkDownloadContentWorker", "Worker has been stopped - canceling download", null, 12);
            throw new CancellationException("Worker has been stopped - canceling download");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0083, code lost:
    
        if (r10 == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.yk6 r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof defpackage.v9p
            if (r0 == 0) goto L13
            r0 = r11
            v9p r0 = (defpackage.v9p) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            v9p r0 = new v9p
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r7 = 0
            r9 = 2
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 == r3) goto L32
            if (r2 != r9) goto L2b
            defpackage.hzg.W(r11)
            goto L86
        L2b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            r10 = 0
            return r10
        L32:
            s9p r2 = r0.h
            defpackage.hzg.W(r11)
            goto L67
        L38:
            defpackage.hzg.W(r11)
            z58 r11 = r10.getInputData()
            r11.getClass()
            s9p r2 = defpackage.vzd.y(r11)
            php r11 = r2.a
            long r5 = r11.a
            r0.h = r2
            r0.k = r3
            j64 r11 = r10.k
            r4 = r11
            k64 r4 = (defpackage.k64) r4
            io6 r11 = r4.c
            pa1 r3 = new pa1
            r8 = 2
            r3.<init>(r4, r5, r7, r8)
            java.lang.Object r11 = defpackage.ln1.K0(r11, r3, r0)
            if (r11 != r1) goto L62
            goto L64
        L62:
            kotlin.Unit r11 = kotlin.Unit.a
        L64:
            if (r11 != r1) goto L67
            goto L85
        L67:
            long r5 = r2.c
            r0.h = r7
            r0.k = r9
            nv8 r10 = r10.l
            r4 = r10
            mv8 r4 = (defpackage.mv8) r4
            io6 r10 = r4.d
            lv8 r3 = new lv8
            r8 = 0
            r3.<init>(r4, r5, r7, r8)
            java.lang.Object r10 = defpackage.ln1.K0(r10, r3, r0)
            if (r10 != r1) goto L81
            goto L83
        L81:
            kotlin.Unit r10 = kotlin.Unit.a
        L83:
            if (r10 != r1) goto L86
        L85:
            return r1
        L86:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qazaqtour.infra.parks.downloads.worker.ParkDownloadContentWorker.c(yk6):java.lang.Object");
    }

    public final void e(Throwable th, php phpVar) {
        tfj.k(this.r.a(), "ParkDownloadContentWorker", "Unknown failure - ID ".concat(q6p.d(phpVar.a)), th, null, null, 24);
        long j = phpVar.a;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        ((swf) this.x).F("ParkDownloadContentWorker", j, th, aaaVar);
        ((b) this.o).c(phpVar);
        g(new gbp(phpVar));
    }

    public final void f(php phpVar) {
        b bVar = (b) this.o;
        bVar.getClass();
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        bx8 bx8Var = bx8.I;
        String string = bVar.a.getString(R.string.park_download_ui_alert_error, phpVar.b);
        string.getClass();
        bVar.b.a(ocp.b, new b810(bx8Var, string, a810.Error, null, new ParkDownloadUiAlertParameters.OutOfDeviceStorageError(phpVar), 210));
        g(new gbp(phpVar));
    }

    public final void g(ibp ibpVar) {
        int i;
        Notification notificationC;
        ebp ebpVar = this.q;
        u8h u8hVar = (u8h) ebpVar.d.c;
        b9n b9nVar = ebpVar.b;
        Context context = (Context) ebpVar.a.get();
        if (context != null) {
            if (ibpVar instanceof hbp) {
                hbp hbpVar = (hbp) ibpVar;
                int i2 = hbpVar.b;
                tfj.b(ebpVar.c.a(), "ParkDownloadPersistentNotification", fbu.f(i2, "Updating notification with progress "), null, 12);
                String strA = b9nVar.a();
                String strC = b9nVar.c();
                String string = context.getString(R.string.park_download_notification_title_in_progress);
                string.getClass();
                String str = hbpVar.a.b;
                IconCompat iconCompatA = IconCompat.a(R.drawable.ic_denali_download_map_subtle, context);
                int i3 = SavedActivity.y1;
                PendingIntent activity = PendingIntent.getActivity(context, 0, sju.h(context, u8hVar, new itl(qnl.Parks, null)), 201326592);
                activity.getClass();
                str.getClass();
                d8n d8nVar = new d8n(context, strA);
                d8nVar.e = d8n.e(string);
                d8nVar.f = d8n.e(str);
                d8nVar.r = strC;
                d8nVar.v = "progress";
                d8nVar.I = nh60.v(iconCompatA, d8nVar.a);
                d8nVar.l(8, true);
                d8nVar.h = activity;
                d8nVar.l(2, true);
                d8nVar.l(16, false);
                d8nVar.H = true;
                d8nVar.E = (byte) 1;
                d8nVar.t = xm9.InProgress.getSortKey();
                d8nVar.p = 100;
                d8nVar.q = i2;
                notificationC = d8nVar.c();
                notificationC.getClass();
            } else if (ibpVar instanceof fbp) {
                String strA2 = b9nVar.a();
                String strC2 = b9nVar.c();
                String string2 = context.getString(R.string.park_download_notification_title_complete);
                string2.getClass();
                String string3 = context.getString(R.string.park_download_notification_text_complete, ((fbp) ibpVar).a.b);
                string3.getClass();
                IconCompat iconCompatA2 = IconCompat.a(R.drawable.ic_denali_download_map_subtle, context);
                int i4 = SavedActivity.y1;
                PendingIntent activity2 = PendingIntent.getActivity(context, 0, sju.h(context, u8hVar, new itl(qnl.Parks, null)), 201326592);
                activity2.getClass();
                d8n d8nVar2 = new d8n(context, strA2);
                d8nVar2.e = d8n.e(string2);
                d8nVar2.f = d8n.e(string3);
                d8nVar2.r = strC2;
                d8nVar2.v = "progress";
                d8nVar2.I = nh60.v(iconCompatA2, d8nVar2.a);
                d8nVar2.l(8, true);
                d8nVar2.h = activity2;
                d8nVar2.l(16, true);
                d8nVar2.H = false;
                d8nVar2.E = (byte) 1;
                d8nVar2.t = xm9.Complete.getSortKey();
                notificationC = d8nVar2.c();
                notificationC.getClass();
            } else {
                if (!(ibpVar instanceof gbp)) {
                    k530.a();
                    return;
                }
                gbp gbpVar = (gbp) ibpVar;
                String strA3 = b9nVar.a();
                String strC3 = b9nVar.c();
                String string4 = context.getString(R.string.park_download_notification_title_error);
                string4.getClass();
                String string5 = context.getString(R.string.park_download_notification_text_error, gbpVar.a.b);
                string5.getClass();
                IconCompat iconCompatA3 = IconCompat.a(R.drawable.ic_denali_error, context);
                if (!(gbpVar instanceof gbp)) {
                    k530.a();
                    return;
                }
                php phpVar = gbpVar.a;
                int i5 = ParkActivity.L;
                PendingIntent activity3 = PendingIntent.getActivity(context, 0, a.a(context, phpVar.a, ParkScreenDeepLink$ParkDownloadError$GeneralErrorSnackbar.b, null, 8), 201326592);
                activity3.getClass();
                d8n d8nVar3 = new d8n(context, strA3);
                d8nVar3.e = d8n.e(string4);
                d8nVar3.f = d8n.e(string5);
                d8nVar3.r = strC3;
                d8nVar3.v = "progress";
                d8nVar3.I = nh60.v(iconCompatA3, d8nVar3.a);
                d8nVar3.l(8, true);
                d8nVar3.h = activity3;
                d8nVar3.l(16, true);
                d8nVar3.H = false;
                d8nVar3.E = (byte) 1;
                d8nVar3.t = xm9.Error.getSortKey();
                notificationC = d8nVar3.c();
                notificationC.getClass();
            }
            b9nVar.b((int) ibpVar.f().a, notificationC);
        }
        if (ibpVar instanceof hbp) {
            i = ((hbp) ibpVar).b;
        } else if (ibpVar instanceof fbp) {
            i = 100;
        } else {
            if (!(ibpVar instanceof gbp)) {
                k530.a();
                return;
            }
            i = 0;
        }
        Pair[] pairArr = {new Pair("progress", Integer.valueOf(i))};
        an1 an1Var = new an1((byte) 1);
        Pair pair = pairArr[0];
        an1Var.e(pair.c, (String) pair.b);
        setProgressAsync(an1Var.b());
    }
}

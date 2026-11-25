package com.alltrails.alltrails;

import android.location.Location;
import android.net.Uri;
import ch.qos.logback.classic.Level;
import defpackage.a73;
import defpackage.aij;
import defpackage.b73;
import defpackage.bfw;
import defpackage.c1w;
import defpackage.cgu;
import defpackage.cn1;
import defpackage.d6e;
import defpackage.ddw;
import defpackage.fbu;
import defpackage.gfw;
import defpackage.gn1;
import defpackage.gow;
import defpackage.hzg;
import defpackage.k530;
import defpackage.k8j;
import defpackage.ljn;
import defpackage.ln1;
import defpackage.lr;
import defpackage.m00;
import defpackage.nn1;
import defpackage.oe00;
import defpackage.ofy;
import defpackage.pd00;
import defpackage.pe;
import defpackage.pin;
import defpackage.pnk;
import defpackage.q0b;
import defpackage.s0o;
import defpackage.s9;
import defpackage.sd00;
import defpackage.t60;
import defpackage.tfj;
import defpackage.ti00;
import defpackage.tr8;
import defpackage.tuc;
import defpackage.tvu;
import defpackage.v30;
import defpackage.v78;
import defpackage.vf3;
import defpackage.vnh;
import defpackage.vo6;
import defpackage.wq10;
import defpackage.ws10;
import defpackage.x63;
import defpackage.xkz;
import defpackage.xme;
import defpackage.y63;
import defpackage.yh00;
import defpackage.yk6;
import defpackage.yvx;
import defpackage.z63;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/BaseTrailPhotoUploadFragment;", "Lcom/alltrails/alltrails/BasePhotoUploadFragment;", "<init>", "()V", "z63", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class BaseTrailPhotoUploadFragment extends BasePhotoUploadFragment {
    public oe00 l;
    public z63 m;
    public sd00 n;
    public ti00 o;
    public s9 p;
    public yvx q;
    public s0o r;
    public tuc s;
    public xme t;
    public ofy u;

    @Override // com.alltrails.alltrails.BasePhotoUploadFragment
    public final ddw b0(File file, Location location) {
        location.getClass();
        tfj.i(getTelemetry().a(), "BaseTrailPhotoUploadFragment", "BasePhotoUploadFragment processCameraTrailPhoto", null, 12);
        t60 t60Var = (t60) gn1.U(h.b, new b73(this, null, (byte) 0));
        if (t60Var != null) {
            ddw ddwVarF0 = f0(t60Var, location);
            q0b q0bVar = tvu.a;
            return new bfw(ddwVarF0.l(q0bVar).g(q0bVar), new pe(new lr((Object) this, (Object) t60Var, (Object) file, (byte) 10), (byte) 24), (byte) 1);
        }
        gow.n(requireView(), R.string.message_cannot_upload_photo, 0).k();
        ddw.f(null);
        throw null;
    }

    @Override // com.alltrails.alltrails.BasePhotoUploadFragment
    public final void c0(Uri uri) {
        uri.getClass();
        tfj.i(getTelemetry().a(), "BaseTrailPhotoUploadFragment", fbu.h(uri, "BasePhotoUploadFragment processGalleryTrailPhoto uri:"), null, 12);
        byte b = 1;
        t60 t60Var = (t60) gn1.U(h.b, new b73(this, null, b));
        byte b2 = 0;
        if (t60Var == null) {
            gow.n(requireView(), R.string.message_cannot_upload_photo, 0).k();
            return;
        }
        pin pinVar = new pin(new x63(this, t60Var, uri, b2), b);
        q0b q0bVar = tvu.a;
        gfw gfwVarG = pinVar.l(q0bVar).g(q0bVar);
        byte b3 = 9;
        gfwVarG.h(new m00(new lr(this, uri, t60Var, b3), (byte) 8), new m00(new y63(this, (byte) 0), b3));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e0(yk6 yk6Var) {
        a73 a73Var;
        if (yk6Var instanceof a73) {
            a73Var = (a73) yk6Var;
            int i = a73Var.j;
            if ((i & Level.ALL_INT) != 0) {
                a73Var.j = i - Level.ALL_INT;
            } else {
                a73Var = new a73(this, yk6Var);
            }
        } else {
            a73Var = new a73(this, yk6Var);
        }
        Object objB = a73Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = a73Var.j;
        t60 t60VarO = null;
        if (i2 == 0) {
            hzg.W(objB);
            long j = this.g;
            if (j > 0) {
                ti00 ti00Var = this.o;
                if (ti00Var == null) {
                    Intrinsics.l("trailRepository");
                    throw null;
                }
                yh00 yh00Var = new yh00(j, null, null, null, 30);
                a73Var.j = 1;
                objB = ti00Var.b(yh00Var, a73Var);
                if (objB == vo6Var) {
                    return vo6Var;
                }
            }
            if (t60VarO == null) {
                String strI = d6e.i(this.g, "Error, cannot establish trail from parentRemoteId:");
                tfj.k(getTelemetry().a(), "BaseTrailPhotoUploadFragment", strI, new IllegalStateException(strI), null, null, 24);
            }
            return t60VarO;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objB);
        t60VarO = aij.O((xkz) objB);
        if (t60VarO == null) {
            String strI2 = d6e.i(this.g, "Error, cannot establish trail from parentRemoteId:");
            tfj.k(getTelemetry().a(), "BaseTrailPhotoUploadFragment", strI2, new IllegalStateException(strI2), null, null, 24);
        }
        return t60VarO;
    }

    public final ddw f0(t60 t60Var, Location location) {
        long j = 0L;
        s9 s9Var = this.p;
        Continuation continuation = null;
        if (s9Var == null) {
            Intrinsics.l("withCurrentUser");
            throw null;
        }
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        long jN = ws10Var.n();
        long j2 = t60Var.f.b;
        if (jN == -1) {
            tfj.k(getTelemetry().a(), "BaseTrailPhotoUploadFragment", "cannot get user, not logged in", new IllegalStateException("cannot get user, not logged in"), null, null, 24);
            return ddw.f(0L);
        }
        pd00 pd00Var = new pd00();
        if (location != null) {
            k8j k8jVar = new k8j();
            k8jVar.setLat(location.getLatitude());
            k8jVar.setLng(location.getLongitude());
            pd00Var.setLocation(k8jVar);
        } else {
            pd00Var.setLocation(null);
        }
        pd00Var.setTrailRemoteId(j2);
        pd00Var.setMarkedForSync(true);
        s9 s9Var2 = this.p;
        if (s9Var2 == null) {
            Intrinsics.l("withCurrentUser");
            throw null;
        }
        ws10 ws10Var2 = s9Var2.a.k;
        ws10Var2.getClass();
        wq10 wq10Var = new wq10();
        wq10Var.setLocalId(jN);
        wq10Var.setRemoteId(ws10Var2.p());
        pd00Var.setUser(wq10Var);
        tfj.i(getTelemetry().a(), "BaseTrailPhotoUploadFragment", "inserting trail photo to db", null, 12);
        sd00 sd00Var = this.n;
        if (sd00Var != null) {
            return new ljn(cn1.j(new cgu(new c1w((Object) sd00Var, (Object) new v30(j2), (Object) pd00Var, continuation, (byte) 7)), sd00Var.c), j, (byte) 0).l(sd00Var.d);
        }
        Intrinsics.l("trailPhotoDatabaseManager");
        throw null;
    }

    public abstract void g0();

    public final ofy getTelemetry() {
        ofy ofyVar = this.u;
        if (ofyVar != null) {
            return ofyVar;
        }
        Intrinsics.l("telemetry");
        throw null;
    }

    public final void h0(long j) {
        z63 z63Var = this.m;
        Continuation continuation = null;
        if (z63Var == null) {
            Intrinsics.l("dataManager");
            throw null;
        }
        pd00 pd00VarA = ((v78) z63Var).A.a(this.i);
        byte b = 2;
        if (this.g > 0) {
            s0o s0oVar = this.r;
            if (s0oVar == null) {
                Intrinsics.l("offlineController");
                throw null;
            }
            if (s0oVar.isConnected()) {
                oe00 oe00Var = this.l;
                if (oe00Var == null) {
                    Intrinsics.l("trailPhotoWorker");
                    throw null;
                }
                new vf3(new tr8(oe00Var, pd00VarA, Long.valueOf(j), false, (byte) 3), b).E(tvu.a).b(new vnh(new m00(new y63(this, (byte) 1), (byte) 10), new pnk("BaseTrailPhotoUploadFragment", "Error uploading photo", (byte) 1), cn1.e));
            }
        }
        ln1.f0(nn1.H(this), null, null, new b73(this, continuation, b), 3);
    }
}

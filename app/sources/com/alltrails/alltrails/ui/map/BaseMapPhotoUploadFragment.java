package com.alltrails.alltrails.ui.map;

import android.location.Location;
import android.media.ExifInterface;
import android.net.Uri;
import com.alltrails.alltrails.BasePhotoUploadFragment;
import com.alltrails.alltrails.R;
import defpackage.a8k;
import defpackage.b40;
import defpackage.ca20;
import defpackage.cn1;
import defpackage.ddw;
import defpackage.gow;
import defpackage.hm2;
import defpackage.k8j;
import defpackage.m00;
import defpackage.n8k;
import defpackage.pd00;
import defpackage.pnk;
import defpackage.q43;
import defpackage.s0o;
import defpackage.t8k;
import defpackage.tvu;
import defpackage.v78;
import defpackage.vf3;
import defpackage.vnh;
import defpackage.w7;
import defpackage.y;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaseMapPhotoUploadFragment extends BasePhotoUploadFragment {
    public t8k l;
    public q43 m;
    public hm2 n;
    public s0o o;

    @Override // com.alltrails.alltrails.BasePhotoUploadFragment
    public final ddw b0(File file, Location location) {
        y.a("BaseMapPhotoUploadFragment", "BasePhotoUploadFragment processCameraMapPhoto");
        b40 b40VarE0 = e0();
        if (b40VarE0 != null) {
            long jF0 = f0(b40VarE0, location);
            this.i = jF0;
            if (jF0 > 0) {
                try {
                    File fileF = w7.f(BasePhotoUploadFragment.a0(jF0, b40VarE0.getLocalId(), b40.PRESENTATION_TYPE_MAP), getActivity());
                    file.renameTo(fileF);
                    ((v78) this.m).S(this.i, fileF.getAbsolutePath());
                    i0();
                    return ddw.f(fileF);
                } catch (IOException e) {
                    y.b("BaseMapPhotoUploadFragment", "Error, unable to rename temp camera file", e);
                    if (getView() != null) {
                        gow.n(getView(), R.string.message_cannot_upload_photo, 0).k();
                    }
                }
            } else if (getView() != null) {
                gow.n(getView(), R.string.message_cannot_upload_photo, 0).k();
                return null;
            }
        } else if (getView() != null) {
            gow.n(getView(), R.string.message_cannot_upload_photo, 0).k();
            return null;
        }
        return null;
    }

    @Override // com.alltrails.alltrails.BasePhotoUploadFragment
    public final void c0(Uri uri) {
        y.a("BaseMapPhotoUploadFragment", "BasePhotoUploadFragment processGalleryMapPhoto uri:" + uri);
        b40 b40VarE0 = e0();
        if (b40VarE0 == null) {
            if (getView() != null) {
                gow.n(getView(), R.string.message_cannot_upload_photo, 0).k();
            }
            y.a("BaseMapPhotoUploadFragment", "Map was found null");
            return;
        }
        y.a("BaseMapPhotoUploadFragment", "we got at least this far");
        File fileC = w7.c(BasePhotoUploadFragment.a0(this.i, b40VarE0.getLocalId(), b40.PRESENTATION_TYPE_MAP), uri, getActivity());
        if (fileC == null) {
            if (getView() != null) {
                gow.n(getView(), R.string.message_cannot_upload_photo, 0).k();
            }
            y.c("BaseMapPhotoUploadFragment", "can't process photo, imageFile not found", true);
            return;
        }
        y.a("BaseMapPhotoUploadFragment", "we got at least this far 2");
        Location location = null;
        try {
            float[] fArr = new float[2];
            if (new ExifInterface(fileC.getAbsolutePath()).getLatLong(fArr)) {
                Location location2 = new Location("");
                try {
                    location2.setLatitude(fArr[0]);
                    location2.setLongitude(fArr[1]);
                    location = location2;
                } catch (Exception e) {
                    e = e;
                    location = location2;
                    y.b("BaseMapPhotoUploadFragment", "Error retrieving EXIF from photo", e);
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        if (location == null) {
            location = new Location("");
            location.setLatitude(0.0d);
            location.setLongitude(0.0d);
        }
        long jF0 = f0(b40VarE0, location);
        this.i = jF0;
        if (jF0 <= 0) {
            if (getView() != null) {
                gow.n(getView(), R.string.message_cannot_upload_photo, 0).k();
                return;
            }
            return;
        }
        y.a("BaseMapPhotoUploadFragment", "we got at least this far 3");
        y.a("BaseMapPhotoUploadFragment", "BasePhotoUploadFragment imageFilePath returned from uri, processing:" + fileC.getAbsolutePath());
        ((v78) this.m).S(this.i, fileC.getAbsolutePath());
        i0();
        y.a("BaseMapPhotoUploadFragment", "we got at least this far 4");
    }

    public final b40 e0() {
        long j = this.g;
        b40 b40VarT = j > 0 ? ((v78) this.m).t(j, false) : null;
        if (b40VarT == null) {
            long j2 = this.h;
            if (j2 > 0) {
                b40VarT = ((v78) this.m).s(j2, false);
            }
        }
        if (b40VarT == null) {
            y.b("BaseMapPhotoUploadFragment", "Error getMap", new IllegalStateException("Error, cannot establish map from parentRemoteId: " + this.g + ", parentLocalId:" + this.h));
        }
        return b40VarT;
    }

    public final long f0(b40 b40Var, Location location) {
        long jN = this.n.k.n();
        if (jN == -1) {
            y.b("BaseMapPhotoUploadFragment", "Error insertMapPhoto", new IllegalStateException("cannot get user, not logged in"));
            return 0L;
        }
        a8k a8kVar = new a8k();
        pd00 pd00Var = new pd00();
        a8kVar.setTrailPhoto(pd00Var);
        a8kVar.setMapLocalId(b40Var.getLocalId());
        if (location != null) {
            k8j k8jVar = new k8j();
            k8jVar.setLat(location.getLatitude());
            k8jVar.setLng(location.getLongitude());
            a8kVar.setLocation(k8jVar);
            pd00Var.setLocation(k8jVar);
        }
        v78 v78Var = (v78) this.m;
        ca20 ca20VarR = v78Var.x.r(jN);
        pd00Var.setUser(ca20VarR == null ? null : v78Var.z(ca20VarR, false));
        long jG = ((v78) this.m).G(b40Var.getLocalId(), a8kVar);
        y.a("BaseMapPhotoUploadFragment", "inserted map photo to db, photo id:" + jG);
        return jG;
    }

    public abstract void g0(a8k a8kVar);

    public abstract void h0(a8k a8kVar);

    /* JADX WARN: Multi-variable type inference failed */
    public final void i0() {
        a8k a8kVarU = ((v78) this.m).u(this.i);
        if (this.g <= 0 || !this.o.isConnected()) {
            if (getView() != null) {
                gow.n(getView(), R.string.message_saving_photo, -1).k();
            }
            g0(a8kVarU);
        } else {
            if (getView() != null) {
                gow.n(getView(), R.string.message_uploading_photo, -1).k();
            }
            t8k t8kVar = this.l;
            t8kVar.getClass();
            new vf3(new n8k(t8kVar, a8kVarU, false, 0 == true ? 1 : 0), (byte) 2).E(tvu.a).b(new vnh(new m00(this, (byte) 3), new pnk("BaseMapPhotoUploadFragment", "Error uploading photo", (byte) 1), cn1.e));
        }
    }
}

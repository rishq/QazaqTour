package defpackage;

import com.qazaqtour.model.rpc.response.BaseResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i8k implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ j8k c;

    public /* synthetic */ i8k(j8k j8kVar, byte b) {
        this.b = b;
        this.c = j8kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        Exception exc;
        Double dValueOf;
        byte b = this.b;
        int i = 0;
        j8k j8kVar = this.c;
        switch (b) {
            case 0:
                lvw lvwVar = (lvw) obj;
                lvwVar.getClass();
                kvw kvwVar = lvwVar.d;
                v78 v78Var = j8kVar.n;
                ArrayList<a8k> arrayList = new ArrayList();
                rz1 rz1Var = v78Var.l;
                rz1Var.getClass();
                osx osxVar = new osx("map_photos");
                osxVar.b = rz1.j;
                osxVar.c = "isMarkedForSync<> 0";
                osxVar.d = null;
                ArrayList<w8k> arrayListH = rz1.h(rz1Var.b.o(osxVar.a()));
                if (!arrayListH.isEmpty()) {
                    for (w8k w8kVar : arrayListH) {
                        a8k a8kVarG = c88.g(w8kVar);
                        k8j k8jVarD = c88.d(v78Var.k.o(w8kVar.i));
                        if (k8jVarD != null) {
                            a8kVarG.setLocation(k8jVarD);
                            if (a8kVarG.getTrailPhoto() != null) {
                                a8kVarG.getTrailPhoto().setLocation(k8jVarD);
                            }
                        }
                        wq10 wq10VarZ = v78Var.z(v78Var.x.r(w8kVar.j), false);
                        if (wq10VarZ != null && a8kVarG.getTrailPhoto() != null) {
                            a8kVarG.getTrailPhoto().setUser(wq10VarZ);
                        }
                        arrayList.add(a8kVarG);
                    }
                }
                int size = arrayList.size();
                lvwVar.g(Integer.valueOf(size), "map_photo_update_photos_to_sync");
                k8k.f.getClass();
                String str = ss4.o;
                tfj.b(kvwVar, "NoFile-MapPhotoUpdateSyncTask", rr4.h(size, " photos to update to the server"), null, 12);
                for (a8k a8kVar : arrayList) {
                    try {
                        pd00 trailPhoto = a8kVar.getTrailPhoto();
                        if (trailPhoto != null) {
                            hyx hyxVar = j8kVar.m;
                            long remoteId = trailPhoto.getRemoteId();
                            String title = trailPhoto.getTitle();
                            title.getClass();
                            k8j location = a8kVar.getLocation();
                            if (location != null) {
                                try {
                                    dValueOf = Double.valueOf(location.getLat());
                                } catch (Exception e) {
                                    exc = e;
                                    z = true;
                                    a8kVar.getClass();
                                    k8k.f.getClass();
                                    String str2 = ss4.o;
                                    tfj.k(kvwVar, "NoFile-MapPhotoUpdateSyncTask", "Error deleting photo " + a8kVar, exc, null, null, 24);
                                    j8kVar.C(exc);
                                }
                            } else {
                                dValueOf = null;
                            }
                            String strValueOf = String.valueOf(dValueOf);
                            k8j location2 = a8kVar.getLocation();
                            qhn qhnVarE = ((iyx) hyxVar).d(remoteId, title, strValueOf, String.valueOf(location2 != null ? Double.valueOf(location2.getLng()) : null)).E(tvu.b);
                            z = true;
                            try {
                                ff3 ff3Var = new ff3(1);
                                try {
                                    try {
                                        qhnVarE.b(new kjn(ff3Var));
                                        Object objB = ff3Var.b();
                                        if (objB == null) {
                                            throw new NoSuchElementException();
                                        }
                                        BaseResponse baseResponse = (BaseResponse) objB;
                                        if (cn3.Y(baseResponse)) {
                                            Iterator it = gzx.b(baseResponse.getErrors()).iterator();
                                            while (it.hasNext()) {
                                                j8kVar.B((String) it.next());
                                            }
                                        } else {
                                            j8kVar.l.a(a8kVar.getLocalId()).k(tvu.a).d();
                                            i++;
                                        }
                                    } catch (Throwable th) {
                                        hvo.K(th);
                                        NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
                                        nullPointerException.initCause(th);
                                        throw nullPointerException;
                                    }
                                } catch (NullPointerException e2) {
                                    throw e2;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                exc = e;
                                a8kVar.getClass();
                                k8k.f.getClass();
                                String str3 = ss4.o;
                                tfj.k(kvwVar, "NoFile-MapPhotoUpdateSyncTask", "Error deleting photo " + a8kVar, exc, null, null, 24);
                                j8kVar.C(exc);
                            }
                            break;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        z = true;
                    }
                }
                int size2 = arrayList.size();
                lvwVar.g(Integer.valueOf(i), "map_photo_update_photos_updated");
                lvwVar.g(Integer.valueOf(size2 - i), "map_photo_update_updates_failed");
                return Unit.a;
            default:
                String str4 = ss4.o;
                lvw lvwVar2 = (lvw) obj;
                lvwVar2.getClass();
                kvw kvwVar2 = lvwVar2.d;
                v78 v78Var2 = j8kVar.n;
                ArrayList<a8k> arrayList2 = new ArrayList();
                rz1 rz1Var2 = v78Var2.l;
                rz1Var2.getClass();
                osx osxVar2 = new osx("map_photos");
                osxVar2.b = rz1.j;
                osxVar2.c = "isMarkedForDeletion<> 0";
                osxVar2.d = null;
                ArrayList<w8k> arrayListH2 = rz1.h(rz1Var2.b.o(osxVar2.a()));
                if (!arrayListH2.isEmpty()) {
                    for (w8k w8kVar2 : arrayListH2) {
                        a8k a8kVarG2 = c88.g(w8kVar2);
                        k8j k8jVarD2 = c88.d(v78Var2.k.o(w8kVar2.i));
                        if (k8jVarD2 != null) {
                            a8kVarG2.setLocation(k8jVarD2);
                            if (a8kVarG2.getTrailPhoto() != null) {
                                a8kVarG2.getTrailPhoto().setLocation(k8jVarD2);
                            }
                        }
                        wq10 wq10VarZ2 = v78Var2.z(v78Var2.x.r(w8kVar2.j), false);
                        if (wq10VarZ2 != null && a8kVarG2.getTrailPhoto() != null) {
                            a8kVarG2.getTrailPhoto().setUser(wq10VarZ2);
                        }
                        arrayList2.add(a8kVarG2);
                    }
                }
                int size3 = arrayList2.size();
                lvwVar2.g(Integer.valueOf(size3), "map_photo_update_photos_to_delete");
                k8k.f.getClass();
                tfj.b(kvwVar2, "NoFile-MapPhotoUpdateSyncTask", "processPhotosToDelete: " + size3 + " photos to delete from the server", null, 12);
                for (a8k a8kVar2 : arrayList2) {
                    a8kVar2.getClass();
                    ss4 ss4Var = k8k.f;
                    ss4Var.getClass();
                    tfj.b(kvwVar2, "NoFile-MapPhotoUpdateSyncTask", d6e.i(a8kVar2.getMapRemoteId(), "processPhotosToDelete: photo to delete, remoteId:"), null, 12);
                    try {
                        pd00 trailPhoto2 = a8kVar2.getTrailPhoto();
                        if (trailPhoto2 != null) {
                            qhn qhnVarE2 = ((iyx) j8kVar.m).a(trailPhoto2.getRemoteId()).E(tvu.b);
                            ff3 ff3Var2 = new ff3(1);
                            try {
                                qhnVarE2.b(new kjn(ff3Var2));
                                Object objB2 = ff3Var2.b();
                                if (objB2 == null) {
                                    throw new NoSuchElementException();
                                }
                                BaseResponse baseResponse2 = (BaseResponse) objB2;
                                if (cn3.Y(baseResponse2)) {
                                    Iterator it2 = gzx.b(baseResponse2.getErrors()).iterator();
                                    while (it2.hasNext()) {
                                        j8kVar.B((String) it2.next());
                                    }
                                    kvw kvwVar3 = lvwVar2.d;
                                    k8k.f.getClass();
                                    String str5 = ss4.o;
                                    tfj.b(kvwVar3, "NoFile-MapPhotoUpdateSyncTask", d6e.i(a8kVar2.getRemoteId(), "processPhotosToDelete: photo deletion failed, remoteId "), null, 12);
                                    tfj.b(kvwVar3, "NoFile-MapPhotoUpdateSyncTask", "processPhotosToDelete: photo deletion failed :: " + baseResponse2, null, 12);
                                } else {
                                    j8kVar.l.a(a8kVar2.getLocalId()).k(tvu.a).d();
                                    i++;
                                    ss4Var.getClass();
                                    tfj.b(kvwVar2, "NoFile-MapPhotoUpdateSyncTask", "processPhotosToDelete: photo deletion succeeded, remoteId " + a8kVar2.getRemoteId(), null, 12);
                                }
                            } catch (NullPointerException e5) {
                                throw e5;
                            } catch (Throwable th2) {
                                hvo.K(th2);
                                NullPointerException nullPointerException2 = new NullPointerException("subscribeActual failed");
                                nullPointerException2.initCause(th2);
                                throw nullPointerException2;
                            }
                        } else {
                            continue;
                        }
                    } catch (Exception e6) {
                        k8k.f.getClass();
                        String str6 = ss4.o;
                        tfj.k(kvwVar2, "NoFile-MapPhotoUpdateSyncTask", "processPhotosToDelete: Error deleting photo " + a8kVar2, e6, null, null, 24);
                        j8kVar.C(e6);
                        arrayList2 = arrayList2;
                    }
                }
                int size4 = arrayList2.size();
                lvwVar2.g(Integer.valueOf(i), "map_photo_update_photos_deleted");
                lvwVar2.g(Integer.valueOf(size4 - i), "map_photo_update_deletes_failed");
                return Unit.a;
        }
    }
}

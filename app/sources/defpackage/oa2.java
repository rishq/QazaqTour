package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.media.Image;
import android.media.ImageWriter;
import com.alltrails.alltrails.ui.dialog.AttributeSelectionDialog;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class oa2 implements d72, vpi, q2y {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oa2(int i, yhq yhqVar, yhq yhqVar2) {
        this.b = i;
        this.c = yhqVar;
        this.d = yhqVar2;
    }

    @Override // defpackage.q2y
    public Object a() {
        iu iuVar = (iu) this.c;
        ((rt60) iuVar.d).D((qv2) this.d, this.b + 1, false);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ee  */
    @Override // defpackage.d72
    /* JADX INFO: renamed from: apply */
    public lpi mo567apply(Object obj) throws Exception {
        b24 b24Var;
        int i;
        qop qopVar;
        ww3 ww3Var;
        icg icgVar;
        ImageWriter imageWriter;
        nz3 nz3Var = (nz3) this.c;
        ArrayList<y74> arrayList = (ArrayList) this.d;
        ky3 ky3Var = (ky3) nz3Var.g;
        tf30 tf30Var = ky3Var.m;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (y74 y74Var : arrayList) {
            vz3 vz3Var = new vz3(y74Var);
            int i2 = y74Var.c;
            try {
                if (i2 == 5 && !tf30Var.e && !tf30Var.d) {
                    try {
                        icgVar = (icg) tf30Var.c.k();
                    } catch (NoSuchElementException unused) {
                        chj.F("ZslControlImpl", "dequeueImageFromBuffer no such element");
                        icgVar = null;
                    }
                    if (icgVar != null) {
                        hys hysVar = tf30Var.j;
                        if (hysVar != null) {
                            Image imageU = icgVar.u();
                            if (!((AtomicBoolean) hysVar.d).get() || (imageWriter = (ImageWriter) hysVar.c) == null || imageU == null) {
                                tf30Var = tf30Var;
                            } else {
                                try {
                                    imageWriter.queueInputImage(imageU);
                                    ImageWriter imageWriter2 = (ImageWriter) hysVar.c;
                                    final sf30 sf30Var = new sf30(icgVar);
                                    final dmv dmvVar = (dmv) hysVar.e;
                                    tf30Var = tf30Var;
                                    try {
                                        imageWriter2.setOnImageReleasedListener(new ImageWriter.OnImageReleasedListener() { // from class: weg
                                            @Override // android.media.ImageWriter.OnImageReleasedListener
                                            public final void onImageReleased(ImageWriter imageWriter3) {
                                                dmvVar.execute(new om8(sf30Var, imageWriter3, (byte) 26));
                                            }
                                        }, coj.D());
                                        sbg sbgVarS0 = icgVar.S0();
                                        b24Var = sbgVarS0 instanceof c24 ? ((c24) sbgVarS0).a : null;
                                    } catch (IllegalStateException e) {
                                        e = e;
                                        chj.F("ZslControlImpl", "enqueueImageToImageWriter throws IllegalStateException = " + e.getMessage());
                                        chj.F("Camera2CapturePipeline", "Failed to enqueue image to image writer");
                                    }
                                } catch (IllegalStateException e2) {
                                    e = e2;
                                    tf30Var = tf30Var;
                                }
                            }
                            chj.F("Camera2CapturePipeline", "Failed to enqueue image to image writer");
                        } else {
                            tf30Var = tf30Var;
                            chj.F("Camera2CapturePipeline", "Failed to enqueue image to image writer");
                        }
                        if (b24Var == null) {
                            icgVar.close();
                        }
                    } else {
                        chj.D("Camera2CapturePipeline", "ZSL capture skipped due to no valid buffer image");
                    }
                    if (b24Var != null) {
                        vz3Var.h = b24Var;
                    } else {
                        if (nz3Var.b != 3 && !nz3Var.c) {
                            i = 4;
                        } else if (i2 != -1 || i2 == 5) {
                            i = 2;
                        } else {
                            i = -1;
                        }
                        if (i != -1) {
                            vz3Var.a = i;
                        }
                        chj.D("Camera2CapturePipeline", "applyStillCaptureTemplate: templateToModify = " + i);
                    }
                    qopVar = (qop) nz3Var.h;
                    if (qopVar.c && this.b == 0 && qopVar.b) {
                        zgl zglVarJ = zgl.j();
                        zglVarJ.n(d04.n0(CaptureRequest.CONTROL_AE_MODE), 3);
                        vz3Var.c(new d04(ebo.i(zglVarJ), (byte) 11));
                    }
                    tw3 tw3Var = new tw3();
                    tw3Var.c = new k8t();
                    ww3Var = new ww3(tw3Var);
                    tw3Var.b = ww3Var;
                    tw3Var.a = cy3.class;
                    vz3Var.b(new mz3(tw3Var, (byte) 0));
                    tw3Var.a = "submitStillCapture";
                    arrayList2.add(ww3Var);
                    arrayList3.add(vz3Var.e());
                    tf30Var = tf30Var;
                }
                vz3Var.b(new mz3(tw3Var, (byte) 0));
                tw3Var.a = "submitStillCapture";
            } catch (Exception e3) {
                ww3Var.a(e3);
            }
            b24Var = null;
            if (b24Var != null) {
                vz3Var.h = b24Var;
            } else {
                if (nz3Var.b != 3) {
                    if (i2 != -1) {
                        i = 2;
                    } else {
                        i = 2;
                    }
                } else if (i2 != -1) {
                    i = 2;
                } else {
                    i = 2;
                }
                if (i != -1) {
                    vz3Var.a = i;
                }
                chj.D("Camera2CapturePipeline", "applyStillCaptureTemplate: templateToModify = " + i);
            }
            qopVar = (qop) nz3Var.h;
            if (qopVar.c) {
                zgl zglVarJ2 = zgl.j();
                zglVarJ2.n(d04.n0(CaptureRequest.CONTROL_AE_MODE), 3);
                vz3Var.c(new d04(ebo.i(zglVarJ2), (byte) 11));
            }
            tw3 tw3Var2 = new tw3();
            tw3Var2.c = new k8t();
            ww3Var = new ww3(tw3Var2);
            tw3Var2.b = ww3Var;
            tw3Var2.a = cy3.class;
            arrayList2.add(ww3Var);
            arrayList3.add(vz3Var.e());
            tf30Var = tf30Var;
        }
        ky3Var.v(arrayList3);
        return new wgi(new ArrayList(arrayList2), true, pg9.b());
    }

    public void b() {
        eev eevVar = (eev) this.c;
        AttributeSelectionDialog attributeSelectionDialog = (AttributeSelectionDialog) this.d;
        dgh[] dghVarArr = AttributeSelectionDialog.y;
        boolean zIsEmpty = ((ArrayList) eevVar.b).isEmpty();
        Integer num = (Integer) CollectionsKt.firstOrNull((ArrayList) eevVar.b);
        attributeSelectionDialog.c0().c.setEnabled(!(zIsEmpty || (num == null || num.intValue() == this.b)));
    }

    @Override // defpackage.vpi
    public void invoke(Object obj) {
        yhq yhqVar = (yhq) this.c;
        yhq yhqVar2 = (yhq) this.d;
        xhq xhqVar = (xhq) obj;
        xhqVar.getClass();
        xhqVar.k(this.b, yhqVar, yhqVar2);
    }

    public /* synthetic */ oa2(int i, Object obj, Object obj2) {
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

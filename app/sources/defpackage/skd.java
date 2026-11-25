package defpackage;

import android.app.Application;
import android.graphics.Bitmap;
import android.hardware.camera2.CameraCharacteristics;
import android.media.ImageReader;
import android.net.Uri;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.model.rpc.response.UserCollectionResponse;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.mapbox.maps.ExtensionUtils;
import com.mapbox.maps.Image;
import io.netty.handler.codec.http.HttpConstants;
import java.io.BufferedInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class skd {
    public static int f;
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;

    public skd(ebg ebgVar, Size size, CameraCharacteristics cameraCharacteristics, boolean z) {
        int iIntValue;
        s96 s96Var;
        p14 p14VarJ;
        p14 p14VarJ2;
        r2l r2lVar;
        lcg lcgVar;
        byte b;
        r2l r2lVar2;
        this.a = (byte) 17;
        egj.R();
        this.b = ebgVar;
        fz3 fz3Var = (fz3) ebgVar.b(mq10.Z0, null);
        if (fz3Var == null) {
            bwm.w((String) ebgVar.b(bey.T0, ebgVar.toString()), "Implementation is missing option unpacker for ");
            throw null;
        }
        vz3 vz3Var = new vz3();
        fz3Var.a(ebgVar, vz3Var);
        this.c = vz3Var.e();
        final sb60 sb60Var = new sb60((byte) 2);
        sb60Var.c = null;
        sb60Var.h = null;
        this.d = sb60Var;
        Executor executor = (Executor) ebgVar.b(a1h.L0, b1h.a());
        Objects.requireNonNull(executor);
        jkh jkhVar = jb9.a;
        final ps00 ps00Var = new ps00();
        if (jb9.a.d(LowMemoryQuirk.class) != null) {
            ps00Var.b = new dmv(executor);
        } else {
            ps00Var.b = executor;
        }
        ps00Var.k = jkhVar;
        ps00Var.a = jkhVar.c(IncorrectJpegMetadataQuirk.class);
        ArrayList arrayList = new ArrayList();
        byte b2 = 0;
        if (((Integer) ebgVar.b(tbg.z0, 0)).intValue() != 0) {
            arrayList.add(32);
            arrayList.add(256);
        } else {
            Integer num = (Integer) ebgVar.b(ebg.f, null);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                Integer num2 = (Integer) ebgVar.b(tbg.y0, null);
                iIntValue = (num2 == null || num2.intValue() != 4101) ? (num2 == null || num2.intValue() != 32) ? 256 : 32 : 4101;
            }
            arrayList.add(Integer.valueOf(iIntValue));
        }
        int iM = ebgVar.m();
        if (ebgVar.b(ebg.h, null) != null) {
            rbc.f();
            throw null;
        }
        xx9 xx9Var = new xx9();
        xx9 xx9Var2 = new xx9();
        br2 br2Var = new br2(size, iM, arrayList, z, xx9Var, xx9Var2);
        this.e = br2Var;
        final byte b3 = 1;
        oo3.D("CaptureNode does not support recreation yet.", ((br2) sb60Var.g) == null && ((wfu) sb60Var.d) == null);
        sb60Var.g = br2Var;
        g84 g84Var = new g84(sb60Var, b2);
        boolean z2 = arrayList.size() > 1;
        if (z) {
            phm phmVar = new phm(new wgw(ImageReader.newInstance(size.getWidth(), size.getHeight(), iM, 4)));
            sb60Var.h = phmVar;
            s96Var = new s96() { // from class: d84
                @Override // defpackage.s96
                public final void accept(Object obj) {
                    byte b4 = b3;
                    boolean z3 = false;
                    sb60 sb60Var2 = sb60Var;
                    switch (b4) {
                        case 0:
                            sb60Var2.y((ubr) obj);
                            break;
                        case 1:
                            ubr ubrVar = (ubr) obj;
                            sb60Var2.y(ubrVar);
                            phm phmVar2 = (phm) sb60Var2.h;
                            oo3.D("Pending request should be null", ((ubr) phmVar2.d) == null);
                            phmVar2.d = ubrVar;
                            break;
                        default:
                            mv2 mv2Var = (mv2) obj;
                            egj.R();
                            ubr ubrVar2 = (ubr) sb60Var2.c;
                            if (ubrVar2 != null && ubrVar2.a == mv2Var.a) {
                                ImageCaptureException imageCaptureException = mv2Var.b;
                                y7t y7tVar = ubrVar2.g;
                                nv2 nv2Var = y7tVar.a;
                                egj.R();
                                if (!y7tVar.g) {
                                    egj.R();
                                    int i = nv2Var.a;
                                    if (i > 0) {
                                        nv2Var.a = i - 1;
                                        z3 = true;
                                    }
                                    if (!z3) {
                                        egj.R();
                                        nv2Var.c.execute(new w0v(nv2Var, imageCaptureException, (byte) 7));
                                    }
                                    y7tVar.a();
                                    y7tVar.e.b(imageCaptureException);
                                    if (z3) {
                                        y7tVar.b.d(nv2Var);
                                    }
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            p14VarJ = g84Var;
            p14VarJ2 = null;
            r2lVar = null;
            lcgVar = phmVar;
        } else {
            if (z2) {
                b = 0;
                r2l r2lVar3 = new r2l(size.getWidth(), size.getHeight(), 256, 4);
                p14 p14VarJ3 = b0f.j(g84Var, r2lVar3.c);
                r2lVar = new r2l(size.getWidth(), size.getHeight(), 32, 4);
                p14VarJ2 = b0f.j(g84Var, r2lVar.c);
                p14VarJ = p14VarJ3;
                r2lVar2 = r2lVar3;
            } else {
                b = 0;
                r2l r2lVar4 = new r2l(size.getWidth(), size.getHeight(), iM, 4);
                p14VarJ = b0f.j(g84Var, r2lVar4.c);
                p14VarJ2 = null;
                r2lVar = null;
                r2lVar2 = r2lVar4;
            }
            final byte b4 = b;
            s96Var = new s96() { // from class: d84
                @Override // defpackage.s96
                public final void accept(Object obj) {
                    byte b5 = b4;
                    boolean z3 = false;
                    sb60 sb60Var2 = sb60Var;
                    switch (b5) {
                        case 0:
                            sb60Var2.y((ubr) obj);
                            break;
                        case 1:
                            ubr ubrVar = (ubr) obj;
                            sb60Var2.y(ubrVar);
                            phm phmVar2 = (phm) sb60Var2.h;
                            oo3.D("Pending request should be null", ((ubr) phmVar2.d) == null);
                            phmVar2.d = ubrVar;
                            break;
                        default:
                            mv2 mv2Var = (mv2) obj;
                            egj.R();
                            ubr ubrVar2 = (ubr) sb60Var2.c;
                            if (ubrVar2 != null && ubrVar2.a == mv2Var.a) {
                                ImageCaptureException imageCaptureException = mv2Var.b;
                                y7t y7tVar = ubrVar2.g;
                                nv2 nv2Var = y7tVar.a;
                                egj.R();
                                if (!y7tVar.g) {
                                    egj.R();
                                    int i = nv2Var.a;
                                    if (i > 0) {
                                        nv2Var.a = i - 1;
                                        z3 = true;
                                    }
                                    if (!z3) {
                                        egj.R();
                                        nv2Var.c.execute(new w0v(nv2Var, imageCaptureException, (byte) 7));
                                    }
                                    y7tVar.a();
                                    y7tVar.e.b(imageCaptureException);
                                    if (z3) {
                                        y7tVar.b.d(nv2Var);
                                    }
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            lcgVar = r2lVar2;
        }
        br2Var.a = p14VarJ;
        if (z2 && p14VarJ2 != null) {
            br2Var.b = p14VarJ2;
        }
        Surface surface = lcgVar.getSurface();
        Objects.requireNonNull(surface);
        oo3.D("The surface is already set.", br2Var.c == null);
        br2Var.c = new ffg(surface, size, iM);
        sb60Var.d = new wfu(lcgVar);
        lcgVar.o(new f84(sb60Var, (byte) 0), doj.D());
        if (z2 && r2lVar != null) {
            Surface surface2 = r2lVar.getSurface();
            oo3.D("The secondary surface is already set.", br2Var.d == null);
            br2Var.d = new ffg(surface2, size, iM);
            sb60Var.e = new wfu(r2lVar);
            r2lVar.o(new f84(sb60Var, (byte) 0), doj.D());
        }
        xx9Var.b = s96Var;
        final byte b5 = 2;
        xx9Var2.b = new s96() { // from class: d84
            @Override // defpackage.s96
            public final void accept(Object obj) {
                byte b6 = b5;
                boolean z3 = false;
                sb60 sb60Var2 = sb60Var;
                switch (b6) {
                    case 0:
                        sb60Var2.y((ubr) obj);
                        break;
                    case 1:
                        ubr ubrVar = (ubr) obj;
                        sb60Var2.y(ubrVar);
                        phm phmVar2 = (phm) sb60Var2.h;
                        oo3.D("Pending request should be null", ((ubr) phmVar2.d) == null);
                        phmVar2.d = ubrVar;
                        break;
                    default:
                        mv2 mv2Var = (mv2) obj;
                        egj.R();
                        ubr ubrVar2 = (ubr) sb60Var2.c;
                        if (ubrVar2 != null && ubrVar2.a == mv2Var.a) {
                            ImageCaptureException imageCaptureException = mv2Var.b;
                            y7t y7tVar = ubrVar2.g;
                            nv2 nv2Var = y7tVar.a;
                            egj.R();
                            if (!y7tVar.g) {
                                egj.R();
                                int i = nv2Var.a;
                                if (i > 0) {
                                    nv2Var.a = i - 1;
                                    z3 = true;
                                }
                                if (!z3) {
                                    egj.R();
                                    nv2Var.c.execute(new w0v(nv2Var, imageCaptureException, (byte) 7));
                                }
                                y7tVar.a();
                                y7tVar.e.b(imageCaptureException);
                                if (z3) {
                                    y7tVar.b.d(nv2Var);
                                }
                                break;
                            }
                        }
                        break;
                }
            }
        };
        xx9 xx9Var3 = new xx9();
        xx9 xx9Var4 = new xx9();
        ku2 ku2Var = new ku2(xx9Var3, xx9Var4, iM, arrayList);
        sb60Var.f = ku2Var;
        ps00Var.c = ku2Var;
        final byte b6 = 0;
        xx9Var3.b = new s96() { // from class: sbr
            @Override // defpackage.s96
            public final void accept(Object obj) throws Exception {
                byte b7 = b6;
                final ps00 ps00Var2 = ps00Var;
                final lu2 lu2Var = (lu2) obj;
                switch (b7) {
                    case 0:
                        if (!lu2Var.a.g.g) {
                            final byte b8 = 1;
                            ((Executor) ps00Var2.b).execute(new Runnable() { // from class: tbr
                                @Override // java.lang.Runnable
                                public final void run() throws Exception {
                                    byte b9 = b8;
                                    lu2 lu2Var2 = lu2Var;
                                    ps00 ps00Var3 = ps00Var2;
                                    switch (b9) {
                                        case 0:
                                            ubr ubrVar = lu2Var2.a;
                                            try {
                                                hu2 hu2Var = (hu2) ((nv5) ps00Var3.d).g(lu2Var2);
                                                int i = hu2Var.c;
                                                oo3.w("Postview only supports to convert YUV, JPEG and JPEG_R format image to the postview output bitmap. Image format: " + i, i == 35 || i == 256 || i == 4101);
                                                ((dif) doj.D()).execute(new c9i(ubrVar, (Bitmap) ((pv5) ps00Var3.j).c(hu2Var), (byte) 25));
                                            } catch (Exception e) {
                                                lu2Var2.b.close();
                                                chj.G("ProcessingNode", "process postview input packet failed.", e);
                                                return;
                                            }
                                            break;
                                        default:
                                            ubr ubrVar2 = lu2Var2.a;
                                            try {
                                                ((ku2) ps00Var3.c).d.size();
                                                ubrVar2.getClass();
                                                ((dif) doj.D()).execute(new c9i(ubrVar2, ps00Var3.k(lu2Var2), (byte) 24));
                                            } catch (ImageCaptureException e2) {
                                                ((dif) doj.D()).execute(new c9i(ubrVar2, e2, (byte) 26));
                                            } catch (OutOfMemoryError e3) {
                                                ((dif) doj.D()).execute(new c9i(ubrVar2, new ImageCaptureException("Processing failed due to low memory.", e3), (byte) 26));
                                                return;
                                            } catch (RuntimeException e4) {
                                                ((dif) doj.D()).execute(new c9i(ubrVar2, new ImageCaptureException("Processing failed.", e4), (byte) 26));
                                                return;
                                            }
                                            break;
                                    }
                                }
                            });
                        } else {
                            lu2Var.b.close();
                        }
                        break;
                    default:
                        if (!lu2Var.a.g.g) {
                            final byte b9 = 0;
                            ((Executor) ps00Var2.b).execute(new Runnable() { // from class: tbr
                                @Override // java.lang.Runnable
                                public final void run() throws Exception {
                                    byte b10 = b9;
                                    lu2 lu2Var2 = lu2Var;
                                    ps00 ps00Var3 = ps00Var2;
                                    switch (b10) {
                                        case 0:
                                            ubr ubrVar = lu2Var2.a;
                                            try {
                                                hu2 hu2Var = (hu2) ((nv5) ps00Var3.d).g(lu2Var2);
                                                int i = hu2Var.c;
                                                oo3.w("Postview only supports to convert YUV, JPEG and JPEG_R format image to the postview output bitmap. Image format: " + i, i == 35 || i == 256 || i == 4101);
                                                ((dif) doj.D()).execute(new c9i(ubrVar, (Bitmap) ((pv5) ps00Var3.j).c(hu2Var), (byte) 25));
                                            } catch (Exception e) {
                                                lu2Var2.b.close();
                                                chj.G("ProcessingNode", "process postview input packet failed.", e);
                                                return;
                                            }
                                            break;
                                        default:
                                            ubr ubrVar2 = lu2Var2.a;
                                            try {
                                                ((ku2) ps00Var3.c).d.size();
                                                ubrVar2.getClass();
                                                ((dif) doj.D()).execute(new c9i(ubrVar2, ps00Var3.k(lu2Var2), (byte) 24));
                                            } catch (ImageCaptureException e2) {
                                                ((dif) doj.D()).execute(new c9i(ubrVar2, e2, (byte) 26));
                                            } catch (OutOfMemoryError e3) {
                                                ((dif) doj.D()).execute(new c9i(ubrVar2, new ImageCaptureException("Processing failed due to low memory.", e3), (byte) 26));
                                                return;
                                            } catch (RuntimeException e4) {
                                                ((dif) doj.D()).execute(new c9i(ubrVar2, new ImageCaptureException("Processing failed.", e4), (byte) 26));
                                                return;
                                            }
                                            break;
                                    }
                                }
                            });
                        } else {
                            chj.c0("ProcessingNode", "The postview image is closed due to request aborted");
                            lu2Var.b.close();
                        }
                        break;
                }
            }
        };
        final byte b7 = 1;
        xx9Var4.b = new s96() { // from class: sbr
            @Override // defpackage.s96
            public final void accept(Object obj) throws Exception {
                byte b8 = b7;
                final ps00 ps00Var2 = ps00Var;
                final lu2 lu2Var = (lu2) obj;
                switch (b8) {
                    case 0:
                        if (!lu2Var.a.g.g) {
                            final byte b9 = 1;
                            ((Executor) ps00Var2.b).execute(new Runnable() { // from class: tbr
                                @Override // java.lang.Runnable
                                public final void run() throws Exception {
                                    byte b10 = b9;
                                    lu2 lu2Var2 = lu2Var;
                                    ps00 ps00Var3 = ps00Var2;
                                    switch (b10) {
                                        case 0:
                                            ubr ubrVar = lu2Var2.a;
                                            try {
                                                hu2 hu2Var = (hu2) ((nv5) ps00Var3.d).g(lu2Var2);
                                                int i = hu2Var.c;
                                                oo3.w("Postview only supports to convert YUV, JPEG and JPEG_R format image to the postview output bitmap. Image format: " + i, i == 35 || i == 256 || i == 4101);
                                                ((dif) doj.D()).execute(new c9i(ubrVar, (Bitmap) ((pv5) ps00Var3.j).c(hu2Var), (byte) 25));
                                            } catch (Exception e) {
                                                lu2Var2.b.close();
                                                chj.G("ProcessingNode", "process postview input packet failed.", e);
                                                return;
                                            }
                                            break;
                                        default:
                                            ubr ubrVar2 = lu2Var2.a;
                                            try {
                                                ((ku2) ps00Var3.c).d.size();
                                                ubrVar2.getClass();
                                                ((dif) doj.D()).execute(new c9i(ubrVar2, ps00Var3.k(lu2Var2), (byte) 24));
                                            } catch (ImageCaptureException e2) {
                                                ((dif) doj.D()).execute(new c9i(ubrVar2, e2, (byte) 26));
                                            } catch (OutOfMemoryError e3) {
                                                ((dif) doj.D()).execute(new c9i(ubrVar2, new ImageCaptureException("Processing failed due to low memory.", e3), (byte) 26));
                                                return;
                                            } catch (RuntimeException e4) {
                                                ((dif) doj.D()).execute(new c9i(ubrVar2, new ImageCaptureException("Processing failed.", e4), (byte) 26));
                                                return;
                                            }
                                            break;
                                    }
                                }
                            });
                        } else {
                            lu2Var.b.close();
                        }
                        break;
                    default:
                        if (!lu2Var.a.g.g) {
                            final byte b10 = 0;
                            ((Executor) ps00Var2.b).execute(new Runnable() { // from class: tbr
                                @Override // java.lang.Runnable
                                public final void run() throws Exception {
                                    byte b11 = b10;
                                    lu2 lu2Var2 = lu2Var;
                                    ps00 ps00Var3 = ps00Var2;
                                    switch (b11) {
                                        case 0:
                                            ubr ubrVar = lu2Var2.a;
                                            try {
                                                hu2 hu2Var = (hu2) ((nv5) ps00Var3.d).g(lu2Var2);
                                                int i = hu2Var.c;
                                                oo3.w("Postview only supports to convert YUV, JPEG and JPEG_R format image to the postview output bitmap. Image format: " + i, i == 35 || i == 256 || i == 4101);
                                                ((dif) doj.D()).execute(new c9i(ubrVar, (Bitmap) ((pv5) ps00Var3.j).c(hu2Var), (byte) 25));
                                            } catch (Exception e) {
                                                lu2Var2.b.close();
                                                chj.G("ProcessingNode", "process postview input packet failed.", e);
                                                return;
                                            }
                                            break;
                                        default:
                                            ubr ubrVar2 = lu2Var2.a;
                                            try {
                                                ((ku2) ps00Var3.c).d.size();
                                                ubrVar2.getClass();
                                                ((dif) doj.D()).execute(new c9i(ubrVar2, ps00Var3.k(lu2Var2), (byte) 24));
                                            } catch (ImageCaptureException e2) {
                                                ((dif) doj.D()).execute(new c9i(ubrVar2, e2, (byte) 26));
                                            } catch (OutOfMemoryError e3) {
                                                ((dif) doj.D()).execute(new c9i(ubrVar2, new ImageCaptureException("Processing failed due to low memory.", e3), (byte) 26));
                                                return;
                                            } catch (RuntimeException e4) {
                                                ((dif) doj.D()).execute(new c9i(ubrVar2, new ImageCaptureException("Processing failed.", e4), (byte) 26));
                                                return;
                                            }
                                            break;
                                    }
                                }
                            });
                        } else {
                            chj.c0("ProcessingNode", "The postview image is closed due to request aborted");
                            lu2Var.b.close();
                        }
                        break;
                }
            }
        };
        ps00Var.d = new nv5();
        ps00Var.e = new ecf((jkh) ps00Var.k);
        ps00Var.g = new ir5();
        ps00Var.f = new elv();
        ps00Var.h = new vs5();
        ps00Var.j = new pv5();
        if (iM == 35 || ps00Var.a) {
            ps00Var.i = new us5((byte) 16, false);
        }
    }

    public static q1x n(List list) {
        switch (list.size()) {
            case 0:
                return o1x.a;
            case 1:
                return new l1x((d1x) CollectionsKt.U(list));
            case 2:
                return new j1x(list);
            case 3:
                return new i1x(list);
            case 4:
                return new g1x(list);
            case 5:
            case 6:
            case 7:
                return new f1x(list);
            default:
                return new h1x(list);
        }
    }

    public void A(hyo hyoVar) {
        ln1.f0((w7i) this.b, (io6) this.c, null, new hkd(this, hyoVar, null, (byte) 26), 2);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        if (r6 == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object B(defpackage.yk6 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.n2h
            if (r0 == 0) goto L13
            r0 = r7
            n2h r0 = (defpackage.n2h) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            n2h r0 = new n2h
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3c
            if (r2 == r5) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2d
            defpackage.hzg.W(r7)
            goto L91
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L34:
            defpackage.hzg.W(r7)
            goto L73
        L38:
            defpackage.hzg.W(r7)
            goto L50
        L3c:
            defpackage.hzg.W(r7)
            java.lang.Object r7 = r6.e
            qf4 r7 = (defpackage.qf4) r7
            r0.j = r5
            hgc r7 = r7.a
            ggc r2 = defpackage.ggc.BaseOfflineMapRollout
            java.lang.Object r7 = r7.b(r2, r0)
            if (r7 != r1) goto L50
            goto L90
        L50:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L94
            java.lang.Object r7 = r6.c
            s0o r7 = (defpackage.s0o) r7
            boolean r7 = r7.isConnected()
            if (r7 != 0) goto L94
            java.lang.Object r7 = r6.b
            yif r7 = (defpackage.yif) r7
            qee r2 = defpackage.qee.b
            r0.j = r4
            zif r7 = (defpackage.zif) r7
            java.lang.Object r7 = r7.b(r2, r0)
            if (r7 != r1) goto L73
            goto L90
        L73:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L94
            java.lang.Object r6 = r6.d
            r53 r6 = (defpackage.r53) r6
            r0.j = r3
            j6b r6 = r6.a
            n53 r7 = defpackage.n53.h
            java.lang.Object r6 = r6.i(r7, r0)
            if (r6 != r1) goto L8c
            goto L8e
        L8c:
            kotlin.Unit r6 = kotlin.Unit.a
        L8e:
            if (r6 != r1) goto L91
        L90:
            return r1
        L91:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L94:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.skd.B(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0053  */
    /* JADX WARN: Code duplicated, block: B:19:0x0073 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0071 -> B:20:0x0074). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object C(defpackage.yk6 r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof defpackage.djf
            if (r0 == 0) goto L13
            r0 = r10
            djf r0 = (defpackage.djf) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            djf r0 = new djf
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.l
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L31
            inx r2 = r0.k
            java.lang.Object r4 = r0.j
            java.util.Iterator r5 = r0.i
            java.util.Collection r6 = r0.h
            java.util.Collection r6 = (java.util.Collection) r6
            defpackage.hzg.W(r10)
            goto L74
        L31:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            r9 = 0
            return r9
        L38:
            defpackage.hzg.W(r10)
            see r10 = defpackage.bge.Companion
            r10.getClass()
            java.util.ArrayList r10 = defpackage.see.c
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r10 = r10.iterator()
            r5 = r10
            r6 = r2
        L4d:
            boolean r10 = r5.hasNext()
            if (r10 == 0) goto L83
            java.lang.Object r4 = r5.next()
            r10 = r4
            bge r10 = (defpackage.bge) r10
            inx r2 = defpackage.onx.Companion
            java.lang.Object r7 = r9.e
            bte r7 = (defpackage.bte) r7
            r8 = r6
            java.util.Collection r8 = (java.util.Collection) r8
            r0.h = r8
            r0.i = r5
            r0.j = r4
            r0.k = r2
            r0.n = r3
            java.lang.Comparable r10 = r7.a(r10, r0)
            if (r10 != r1) goto L74
            return r1
        L74:
            onx r10 = (defpackage.onx) r10
            r2.getClass()
            boolean r10 = defpackage.inx.e(r10)
            if (r10 == 0) goto L4d
            r6.add(r4)
            goto L4d
        L83:
            java.util.List r6 = (java.util.List) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.skd.C(yk6):java.lang.Object");
    }

    public int D() {
        return ((ConcurrentLinkedQueue) this.b).size();
    }

    public ycd a() {
        return j740.v(ut3.f0(((qf4) this.e).a.a(ggc.BaseOfflineMapRollout), new k0(((r53) this.d).a.g(n53.h), (byte) 10), ((s0o) this.c).b(3000L), ((zif) ((yif) this.b)).a(qee.b), new l2h(5, null)));
    }

    public String b(String str, String str2) {
        if (str == null) {
            return null;
        }
        String string = ((Application) this.b).getString(R.string.base_sharing_url);
        string.getClass();
        Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority(string).appendPath("explore").appendPath("recording").appendPath(str);
        builderAppendPath.getClass();
        return cm60.u(builderAppendPath, str2, false);
    }

    public void c(r4g r4gVar) {
        r4gVar.getClass();
        xdj xdjVar = (xdj) this.b;
        xdjVar.getClass();
        y.a("LogLevelPickerFragment", "Changing network logging level to: " + r4gVar);
        ln1.f0(a930.G(xdjVar), xdjVar.e, null, new ibd(xdjVar, r4gVar, null, (byte) 9), 2);
    }

    public void d() {
        ffg ffgVar;
        egj.R();
        sb60 sb60Var = (sb60) this.d;
        egj.R();
        br2 br2Var = (br2) sb60Var.g;
        Objects.requireNonNull(br2Var);
        final wfu wfuVar = (wfu) sb60Var.d;
        Objects.requireNonNull(wfuVar);
        final wfu wfuVar2 = (wfu) sb60Var.e;
        ffg ffgVar2 = br2Var.c;
        Objects.requireNonNull(ffgVar2);
        ffgVar2.a();
        ffg ffgVar3 = br2Var.c;
        Objects.requireNonNull(ffgVar3);
        final byte b = 0;
        k4q.U(ffgVar3.e).k(new Runnable() { // from class: e84
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                wfu wfuVar3 = wfuVar;
                switch (b2) {
                    case 0:
                        wfuVar3.a();
                        break;
                    case 1:
                        if (wfuVar3 != null) {
                            wfuVar3.a();
                        }
                        break;
                    default:
                        if (wfuVar3 != null) {
                            wfuVar3.a();
                        }
                        break;
                }
            }
        }, doj.D());
        ffg ffgVar4 = br2Var.e;
        final byte b2 = 1;
        if (ffgVar4 != null) {
            ffgVar4.a();
            final wfu wfuVar3 = null;
            k4q.U(br2Var.e.e).k(new Runnable() { // from class: e84
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    wfu wfuVar4 = wfuVar3;
                    switch (b3) {
                        case 0:
                            wfuVar4.a();
                            break;
                        case 1:
                            if (wfuVar4 != null) {
                                wfuVar4.a();
                            }
                            break;
                        default:
                            if (wfuVar4 != null) {
                                wfuVar4.a();
                            }
                            break;
                    }
                }
            }, doj.D());
        }
        if (br2Var.h.size() <= 1 || (ffgVar = br2Var.d) == null) {
            return;
        }
        ffgVar.a();
        final byte b3 = 2;
        k4q.U(br2Var.d.e).k(new Runnable() { // from class: e84
            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b3;
                wfu wfuVar4 = wfuVar2;
                switch (b4) {
                    case 0:
                        wfuVar4.a();
                        break;
                    case 1:
                        if (wfuVar4 != null) {
                            wfuVar4.a();
                        }
                        break;
                    default:
                        if (wfuVar4 != null) {
                            wfuVar4.a();
                        }
                        break;
                }
            }
        }, doj.D());
    }

    public void e(sy0 sy0Var) {
        ln1.f0((to6) this.c, null, null, new lfc(this, sy0Var, (Continuation) null, HttpConstants.CR), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object f(bge bgeVar, yk6 yk6Var) {
        ajf ajfVar;
        inx inxVar;
        ofy ofyVar = (ofy) this.b;
        if (yk6Var instanceof ajf) {
            ajfVar = (ajf) yk6Var;
            int i = ajfVar.l;
            if ((i & Level.ALL_INT) != 0) {
                ajfVar.l = i - Level.ALL_INT;
            } else {
                ajfVar = new ajf(this, yk6Var);
            }
        } else {
            ajfVar = new ajf(this, yk6Var);
        }
        Object obj = ajfVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ajfVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            tfj.i(ofyVar.a(), "HasAccessViaEntitlements", "Checking fallback for " + bgeVar, null, 12);
            inx inxVar2 = onx.Companion;
            bte bteVar = (bte) this.e;
            ajfVar.h = bgeVar;
            ajfVar.i = inxVar2;
            ajfVar.l = 1;
            Comparable comparableA = bteVar.a(bgeVar, ajfVar);
            if (comparableA == vo6Var) {
                return vo6Var;
            }
            obj = comparableA;
            inxVar = inxVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            inxVar = ajfVar.i;
            bgeVar = ajfVar.h;
            hzg.W(obj);
        }
        onx onxVar = (onx) obj;
        inxVar.getClass();
        onxVar.getClass();
        boolean z = onxVar instanceof nnx;
        Boolean boolValueOf = Boolean.valueOf(z);
        tfj.i(ofyVar.a(), "HasAccessViaEntitlements", "Is entitled to " + bgeVar + ": " + z, null, 12);
        return boolValueOf;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object g(bge bgeVar, yk6 yk6Var) {
        bjf bjfVar;
        ofy ofyVar = (ofy) this.b;
        if (yk6Var instanceof bjf) {
            bjfVar = (bjf) yk6Var;
            int i = bjfVar.k;
            if ((i & Level.ALL_INT) != 0) {
                bjfVar.k = i - Level.ALL_INT;
            } else {
                bjfVar = new bjf(this, yk6Var);
            }
        } else {
            bjfVar = new bjf(this, yk6Var);
        }
        Object objA = bjfVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bjfVar.k;
        if (i2 == 0) {
            hzg.W(objA);
            tfj.i(ofyVar.a(), "HasAccessViaEntitlements", "Checking fallback for " + bgeVar, null, 12);
            bte bteVar = (bte) this.e;
            bjfVar.h = bgeVar;
            bjfVar.k = 1;
            objA = bteVar.a(bgeVar, bjfVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bgeVar = bjfVar.h;
            hzg.W(objA);
        }
        boolean zF = Intrinsics.f(objA, mnx.INSTANCE);
        Boolean boolValueOf = Boolean.valueOf(zF);
        tfj.i(ofyVar.a(), "HasAccessViaEntitlements", "Is entitled to " + bgeVar + ": " + zF, null, 12);
        return boolValueOf;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object h(sji sjiVar, to6 to6Var, yk6 yk6Var) {
        o1j o1jVar;
        if (yk6Var instanceof o1j) {
            o1jVar = (o1j) yk6Var;
            int i = o1jVar.j;
            if ((i & Level.ALL_INT) != 0) {
                o1jVar.j = i - Level.ALL_INT;
            } else {
                o1jVar = new o1j(this, yk6Var);
            }
        } else {
            o1jVar = new o1j(this, yk6Var);
        }
        Object objK0 = o1jVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = o1jVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            io6 io6Var = (io6) this.d;
            n0j n0jVar = new n0j(this, sjiVar, to6Var, null, (byte) 1);
            o1jVar.j = 1;
            objK0 = ln1.K0(io6Var, n0jVar, o1jVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public Serializable i(ArrayList arrayList, yk6 yk6Var) {
        iue iueVar;
        Object[] objArr;
        if (yk6Var instanceof iue) {
            iueVar = (iue) yk6Var;
            int i = iueVar.j;
            if ((i & Level.ALL_INT) != 0) {
                iueVar.j = i - Level.ALL_INT;
            } else {
                iueVar = new iue(this, yk6Var);
            }
        } else {
            iueVar = new iue(this, yk6Var);
        }
        Object objA0 = iueVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = iueVar.j;
        if (i2 == 0) {
            ArrayList arrayListY = rr4.y(objA0);
            Iterator it = arrayList.iterator();
            while (true) {
                objArr = 0;
                if (!it.hasNext()) {
                    break;
                }
                h17 h17Var = ((xz6) it.next()).d;
                f17 f17Var = h17Var instanceof f17 ? (f17) h17Var : null;
                ulq ulqVar = f17Var != null ? new ulq(f17Var.a) : null;
                if (ulqVar != null) {
                    arrayListY.add(ulqVar);
                }
            }
            List listM0 = CollectionsKt.M0(CollectionsKt.P0(arrayListY));
            if (listM0.isEmpty()) {
                return y9a.b;
            }
            siv sivVarA = tiv.a(10);
            tfj.i((tfj) this.d, "GetRouteDirectionsWithMetadataUseCase", d6e.h(listM0.size(), "Fetching ", " POIs for route directions"), null, 12);
            s36 s36Var = new s36(listM0, sivVarA, this, objArr == true ? 1 : 0, (byte) 28);
            iueVar.j = 1;
            objA0 = al6.a0(s36Var, iueVar);
            if (objA0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA0);
        }
        return CollectionsKt.S((Iterable) objA0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public Object j(long j, yk6 yk6Var) throws Throwable {
        t1j t1jVar;
        Object fctVar;
        wq10 wq10Var;
        long j2 = j;
        ofy ofyVar = (ofy) this.c;
        if (yk6Var instanceof t1j) {
            t1jVar = (t1j) yk6Var;
            int i = t1jVar.k;
            if ((i & Level.ALL_INT) != 0) {
                t1jVar.k = i - Level.ALL_INT;
            } else {
                t1jVar = new t1j(this, yk6Var);
            }
        } else {
            t1jVar = new t1j(this, yk6Var);
        }
        Object objO = t1jVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = t1jVar.k;
        try {
            if (i2 == 0) {
                hzg.W(objO);
                tfj.h(ofyVar.a(), "LoadUserUuidByRemoteId", "Fetching UUID from network", null, null, luv.b(pfj.a), 12);
                ect ectVar = gct.c;
                qhn qhnVarE = ((IAllTrailsService) this.b).getUser(j2).E((q0b) this.d);
                t1jVar.h = j2;
                t1jVar.k = 1;
                objO = p45.o(qhnVarE, k6l.FIRST, t1jVar);
                if (objO == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = t1jVar.h;
                hzg.W(objO);
            }
            List<wq10> users = ((UserCollectionResponse) objO).getUsers();
            fctVar = (users == null || (wq10Var = (wq10) CollectionsKt.firstOrNull(users)) == null) ? null : wq10Var.getUuid();
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null && (thB instanceof CancellationException)) {
            throw thB;
        }
        Throwable thB2 = gct.b(fctVar);
        if (thB2 != null) {
            tfj.k(ofyVar.a(), "LoadUserUuidByRemoteId", d6e.i(j2, "Unable to fetch uuid for user "), thB2, null, null, 24);
        }
        if (fctVar instanceof fct) {
            fctVar = null;
        }
        z30.Companion.getClass();
        mb20 mb20VarA = y30.a((String) fctVar);
        z30 z30Var = mb20VarA != null ? new z30(mb20VarA) : null;
        if (z30Var != null) {
            return z30Var.a;
        }
        return null;
    }

    public isa k() {
        ArrayList arrayList;
        rcj rcjVar;
        skd skdVar = (skd) ((yuf) this.d).c;
        synchronized (skdVar.e) {
            arrayList = new ArrayList(50);
            while (arrayList.size() < 50 && (rcjVar = (rcj) ((ConcurrentLinkedQueue) skdVar.b).poll()) != null) {
                arrayList.add(rcjVar);
            }
        }
        return l(new uej(arrayList));
    }

    public isa l(uej uejVar) {
        Object fctVar;
        List list;
        List list2;
        List list3;
        rcj rcjVar;
        List list4;
        List list5 = uejVar.a;
        zk60 zk60Var = (zk60) this.e;
        if (zk60Var != null) {
            ntp ntpVar = otp.Companion;
            String strA = (list5 == null || (rcjVar = (rcj) CollectionsKt.firstOrNull(list5)) == null || (list4 = rcjVar.e) == null) ? null : v6a.a("emb.type", list4);
            ntpVar.getClass();
            otp otpVarA = ntp.a(strA);
            otp otpVar = otp.NATIVE_CRASH;
            if (otpVarA == otpVar) {
                rcj rcjVar2 = list5 != null ? (rcj) CollectionsKt.firstOrNull(list5) : null;
                String strA2 = (rcjVar2 == null || (list3 = rcjVar2.e) == null) ? null : v6a.a("emb.session_part_id", list3);
                String strA3 = (rcjVar2 == null || (list2 = rcjVar2.e) == null) ? null : v6a.a("emb.process_identifier", list2);
                String strA4 = (rcjVar2 == null || (list = rcjVar2.e) == null) ? null : v6a.a("emb.user_session_id", list);
                String str = strA3;
                ebx ebxVar = new ebx(0L, strA2 == null ? "none" : strA2, str == null ? "none" : str, vsx.CRASH, false, otpVar, strA4 == null ? "" : strA4, strA2 == null ? "" : strA2, 80);
                try {
                    ect ectVar = gct.c;
                    BufferedInputStream bufferedInputStreamH = ((uy2) zk60Var.d).h(ebxVar);
                    fctVar = bufferedInputStreamH != null ? (isa) ((t7a) zk60Var.c).a(bufferedInputStreamH, isa.Companion.serializer(uej.Companion.serializer())) : null;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                isa isaVar = (isa) (fctVar instanceof fct ? null : fctVar);
                if (isaVar != null) {
                    return isa.a(isaVar, uejVar);
                }
            }
        }
        hsa hsaVar = isa.Companion;
        nsa nsaVarB = ((qsa) this.c).b();
        lsa lsaVarE = ((ox50) this.b).e();
        hsaVar.getClass();
        return new isa(nsaVarB, lsaVarE, "0.1.0", "logs", uejVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r7 == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        if (r7 == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m(defpackage.x3b r6, defpackage.yk6 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.mle
            if (r0 == 0) goto L13
            r0 = r7
            mle r0 = (defpackage.mle) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            mle r0 = new mle
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r7)
            goto L5b
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            r5 = 0
            return r5
        L31:
            defpackage.hzg.W(r7)
            goto L4b
        L35:
            defpackage.hzg.W(r7)
            boolean r7 = r6 instanceof defpackage.isp
            java.lang.Object r5 = r5.b
            bic r5 = (defpackage.bic) r5
            if (r7 == 0) goto L52
            isp r6 = (defpackage.isp) r6
            r0.j = r4
            java.lang.Object r7 = r5.e(r6, r0)
            if (r7 != r1) goto L4b
            goto L5a
        L4b:
            cd20 r7 = (defpackage.cd20) r7
            java.lang.String r5 = r7.getKey()
            return r5
        L52:
            r0.j = r3
            java.lang.Object r7 = r5.c(r6, r0)
            if (r7 != r1) goto L5b
        L5a:
            return r1
        L5b:
            cd20 r7 = (defpackage.cd20) r7
            java.lang.String r5 = r7.getKey()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.skd.m(x3b, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:63:0x014a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public Object o(List list, yk6 yk6Var) {
        nwe nweVar;
        Object obj;
        boolean z;
        List list2;
        double dJ;
        s9 s9Var = (s9) this.d;
        if (yk6Var instanceof nwe) {
            nweVar = (nwe) yk6Var;
            int i = nweVar.l;
            if ((i & Level.ALL_INT) != 0) {
                nweVar.l = i - Level.ALL_INT;
            } else {
                nweVar = new nwe(this, yk6Var);
            }
        } else {
            nweVar = new nwe(this, yk6Var);
        }
        Object obj2 = nweVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nweVar.l;
        if (i2 == 0) {
            hzg.W(obj2);
            s9Var.getClass();
            hm2 hm2Var = s9Var.a;
            ws10 ws10Var = hm2Var.k;
            ws10Var.getClass();
            long jN = ws10Var.n();
            ws10 ws10Var2 = hm2Var.k;
            ws10Var2.getClass();
            boolean zU = ws10Var2.u();
            zfk zfkVar = (zfk) this.c;
            nweVar.h = list;
            nweVar.i = zU;
            nweVar.l = 1;
            Object objA = zfkVar.a(jN, nweVar, "track");
            if (objA == vo6Var) {
                return vo6Var;
            }
            obj = objA;
            z = zU;
            list2 = list;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = nweVar.i;
            list2 = nweVar.h;
            hzg.W(obj2);
            obj = ((gct) obj2).b;
        }
        ect ectVar = gct.c;
        if (obj instanceof fct) {
            obj = null;
        }
        Iterable iterableH = (List) obj;
        if (iterableH == null) {
            iterableH = isg.H(new b40[0]);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : iterableH) {
            b40 b40Var = (b40) obj3;
            List list3 = list2;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    List list4 = ((k0x) it.next()).d;
                    if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                        Iterator it2 = list4.iterator();
                        while (it2.hasNext()) {
                            if (((Number) it2.next()).longValue() == b40Var.getRemoteId()) {
                                arrayList.add(obj3);
                                break;
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList2.add(a5i.e((b40) it3.next()));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        Iterator it4 = arrayList2.iterator();
        double d = 0.0d;
        while (it4.hasNext()) {
            r40 r40Var = ((d40) it4.next()).h.b;
            n3l n3lVar = r40Var != null ? new n3l(r40Var.a) : null;
            if (z) {
                if (n3lVar != null) {
                    dJ = n3l.i(n3lVar.a);
                } else {
                    dJ = 0.0d;
                }
            } else if (n3lVar != null) {
                dJ = n3l.j(n3lVar.a);
            } else {
                dJ = 0.0d;
            }
            d += dJ;
        }
        int iA = gmk.a(d);
        Iterator it5 = arrayList2.iterator();
        long j = 0;
        while (it5.hasNext()) {
            z40 z40Var = ((d40) it5.next()).h.j;
            j += z40Var != null ? z40Var.a : 0L;
        }
        long jH0 = bb20.H0(j, cv9.SECONDS);
        vu9 vu9Var = wu9.c;
        cv9 cv9Var = cv9.MINUTES;
        boolean z2 = wu9.q(jH0, cv9Var) < 60;
        return new v1x(iA, z ? new bpy(R.string.distance_kilmometers_label_only) : new bpy(R.string.distance_miles_label_only), (int) (z2 ? wu9.q(jH0, cv9Var) : wu9.q(jH0, cv9.HOURS)), new bpy(z2 ? R.string.minutes_label_short : R.string.time_hours_unit_only_ultra_short), arrayList2.size());
    }

    public String p() {
        return (String) this.e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0079, code lost:
    
        if (r1 == r3) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object q(long r18, defpackage.yk6 r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r20
            boolean r2 = r1 instanceof defpackage.rxe
            if (r2 == 0) goto L17
            r2 = r1
            rxe r2 = (defpackage.rxe) r2
            int r3 = r2.k
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.k = r3
            goto L1c
        L17:
            rxe r2 = new rxe
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.i
            vo6 r3 = defpackage.vo6.COROUTINE_SUSPENDED
            int r4 = r2.k
            r5 = 2
            r6 = 1
            r7 = 0
            if (r4 == 0) goto L3b
            if (r4 == r6) goto L35
            if (r4 != r5) goto L2f
            defpackage.hzg.W(r1)
            goto L7c
        L2f:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r7
        L35:
            long r8 = r2.h
            defpackage.hzg.W(r1)
            goto L5e
        L3b:
            defpackage.hzg.W(r1)
            yh00 r10 = new yh00
            java.lang.Object r1 = r0.e
            r13 = r1
            oxe r13 = (defpackage.oxe) r13
            r15 = 0
            r16 = 28
            r14 = 0
            r11 = r18
            r10.<init>(r11, r13, r14, r15, r16)
            java.lang.Object r1 = r0.b
            ti00 r1 = (defpackage.ti00) r1
            r2.h = r11
            r2.k = r6
            java.lang.Object r1 = r1.b(r10, r2)
            if (r1 != r3) goto L5d
            goto L7b
        L5d:
            r8 = r11
        L5e:
            xkz r1 = (defpackage.xkz) r1
            t60 r1 = defpackage.aij.O(r1)
            if (r1 == 0) goto L7f
            r2.h = r8
            r2.k = r5
            java.lang.Object r4 = r0.d
            io6 r4 = (defpackage.io6) r4
            hkd r5 = new hkd
            r6 = 21
            r5.<init>(r0, r1, r7, r6)
            java.lang.Object r1 = defpackage.ln1.K0(r4, r5, r2)
            if (r1 != r3) goto L7c
        L7b:
            return r3
        L7c:
            b40 r1 = (defpackage.b40) r1
            return r1
        L7f:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.skd.q(long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x0103  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x00c7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x00e0, please report this as an issue */
    public Serializable r(b40 b40Var, boolean z, yk6 yk6Var) {
        are areVar;
        Serializable fctVar;
        skd skdVar;
        String str;
        b40 b40Var2;
        Throwable thB;
        boolean z2;
        if (yk6Var instanceof are) {
            areVar = (are) yk6Var;
            int i = areVar.n;
            if ((i & Level.ALL_INT) != 0) {
                areVar.n = i - Level.ALL_INT;
            } else {
                areVar = new are(this, yk6Var);
            }
        } else {
            areVar = new are(this, yk6Var);
        }
        Object obj = areVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = areVar.n;
        if (i2 == 0) {
            hzg.W(obj);
            try {
                ect ectVar = gct.c;
                ws10 ws10Var = ((s9) this.c).a.k;
                ws10Var.getClass();
                String strO = ws10Var.o();
                fctVar = (String) ((ConcurrentHashMap) this.e).get(new Long(b40Var.getRemoteId()));
                if (fctVar == null) {
                    hys hysVar = (hys) this.d;
                    long remoteId = b40Var.getRemoteId();
                    areVar.h = b40Var;
                    areVar.i = this;
                    areVar.j = strO;
                    areVar.k = z;
                    areVar.n = 1;
                    Object objK = hysVar.k(remoteId, areVar);
                    if (objK == vo6Var) {
                        return vo6Var;
                    }
                    skdVar = this;
                    str = strO;
                    obj = objK;
                    b40Var2 = b40Var;
                }
                ect ectVar2 = gct.c;
            } catch (Throwable th) {
                th = th;
                ect ectVar3 = gct.c;
                fctVar = new fct(th);
            }
            thB = gct.b(fctVar);
            if (thB != null) {
                y.b("GetMemoryLinkUseCase", "Failed to get memory link mapSlug=" + b40Var.getSlug(), thB);
            }
            z2 = fctVar instanceof fct;
            if (!z2) {
                y.a("GetMemoryLinkUseCase", "Memory link generated from: mapSlug=" + b40Var.getSlug() + " - link=" + ((String) fctVar));
            }
            if (z2) {
                return null;
            }
            return fctVar;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = areVar.k;
        str = areVar.j;
        skdVar = areVar.i;
        b40Var2 = areVar.h;
        try {
            hzg.W(obj);
        } catch (Throwable th2) {
            th = th2;
            b40Var = b40Var2;
            ect ectVar4 = gct.c;
            fctVar = new fct(th);
        }
        String str2 = (String) obj;
        if (str2 != null) {
            Uri.Builder builderBuildUpon = Uri.parse(str2).buildUpon();
            builderBuildUpon.getClass();
            String strU = cm60.u(builderBuildUpon, str, z);
            ((ConcurrentHashMap) skdVar.e).put(new Long(b40Var2.getRemoteId()), strU);
            fctVar = strU;
        } else {
            fctVar = null;
        }
        if (fctVar == null) {
            fctVar = skdVar.b(b40Var2.getSlug(), str);
        }
        b40Var = b40Var2;
        ect ectVar5 = gct.c;
        thB = gct.b(fctVar);
        if (thB != null) {
            y.b("GetMemoryLinkUseCase", "Failed to get memory link mapSlug=" + b40Var.getSlug(), thB);
        }
        z2 = fctVar instanceof fct;
        if (!z2) {
            y.a("GetMemoryLinkUseCase", "Memory link generated from: mapSlug=" + b40Var.getSlug() + " - link=" + ((String) fctVar));
        }
        if (z2) {
            return null;
        }
        return fctVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x010d A[PHI: r12
  0x010d: PHI (r12v12 java.lang.Object) = (r12v8 java.lang.Object), (r12v24 java.lang.Object) binds: [B:64:0x010a, B:53:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x0113  */
    /* JADX WARN: Code duplicated, block: B:71:0x011a  */
    /* JADX WARN: Code duplicated, block: B:73:0x011e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0123  */
    /* JADX WARN: Code duplicated, block: B:76:0x0127  */
    /* JADX WARN: Code duplicated, block: B:79:0x0131  */
    /* JADX WARN: Code duplicated, block: B:81:0x013f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0142  */
    /* JADX WARN: Code duplicated, block: B:86:0x0150  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        if (r12 == r6) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008a, code lost:
    
        if (r12 == r6) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f2, code lost:
    
        if (r12 == r6) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0145, code lost:
    
        if (r12 == r6) goto L84;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object s(defpackage.yk6 r12) {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.skd.s(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:42:0x010c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x010d  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public Object t(bge bgeVar, Continuation continuation) {
        cjf cjfVar;
        List list;
        bge bgeVar2;
        List list2;
        List list3;
        Object objF;
        s9 s9Var = (s9) this.d;
        ofy ofyVar = (ofy) this.b;
        if (continuation instanceof cjf) {
            cjfVar = (cjf) continuation;
            int i = cjfVar.m;
            if ((i & Level.ALL_INT) != 0) {
                cjfVar.m = i - Level.ALL_INT;
            } else {
                cjfVar = new cjf(this, continuation);
            }
        } else {
            cjfVar = new cjf(this, continuation);
        }
        Object objR = cjfVar.k;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = cjfVar.m;
        if (i2 == 0) {
            hzg.W(objR);
            tfj.i(ofyVar.a(), "HasAccessViaEntitlements", "Checking entitlements for " + bgeVar, null, 12);
            bne bneVar = (bne) this.c;
            cjfVar.h = bgeVar;
            cjfVar.m = 1;
            ws10 ws10Var = bneVar.a.a.k;
            ws10Var.getClass();
            objR = kf60.R(ws10Var.c());
            if (objR != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    list2 = cjfVar.j;
                    list3 = cjfVar.i;
                    bgeVar2 = cjfVar.h;
                    hzg.W(objR);
                } else if (i2 != 4) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            List list4 = cjfVar.i;
            hzg.W(objR);
            return objR;
        }
        bgeVar = cjfVar.h;
        hzg.W(objR);
        if (!list2.containsAll((Collection) objR)) {
            cjfVar.h = null;
            cjfVar.i = null;
            cjfVar.j = null;
            cjfVar.m = 4;
            objF = f(bgeVar2, cjfVar);
            if (objF != obj) {
                return obj;
            }
            return objF;
        }
        list = list3;
        bgeVar = bgeVar2;
        boolean zContains = list.contains(bgeVar);
        tfj.i(ofyVar.a(), "HasAccessViaEntitlements", "Is entitled to " + bgeVar + ": " + zContains, null, 12);
        return Boolean.valueOf(zContains);
        list = (List) objR;
        if (list.isEmpty()) {
            s9Var.getClass();
            ws10 ws10Var2 = s9Var.a.k;
            ws10Var2.getClass();
            inx inxVar = onx.Companion;
            onx onxVar = ws10Var2.i().a;
            inxVar.getClass();
            if (inx.f(onxVar)) {
                cjfVar.h = null;
                cjfVar.i = null;
                cjfVar.m = 2;
                Object objG = g(bgeVar, cjfVar);
                if (objG != obj) {
                    return objG;
                }
            }
            return obj;
        }
        s9Var.getClass();
        ws10 ws10Var3 = s9Var.a.k;
        ws10Var3.getClass();
        inx inxVar2 = onx.Companion;
        onx onxVar2 = ws10Var3.i().a;
        inxVar2.getClass();
        if (inx.e(onxVar2)) {
            cjfVar.h = bgeVar;
            List list5 = list;
            cjfVar.i = list5;
            cjfVar.j = list5;
            cjfVar.m = 3;
            Object objC = C(cjfVar);
            if (objC != obj) {
                bgeVar2 = bgeVar;
                list2 = list;
                objR = objC;
                list3 = list2;
                if (!list2.containsAll((Collection) objR)) {
                    cjfVar.h = null;
                    cjfVar.i = null;
                    cjfVar.j = null;
                    cjfVar.m = 4;
                    objF = f(bgeVar2, cjfVar);
                    if (objF != obj) {
                        return objF;
                    }
                } else {
                    list = list3;
                    bgeVar = bgeVar2;
                }
            }
            return obj;
        }
        boolean zContains2 = list.contains(bgeVar);
        tfj.i(ofyVar.a(), "HasAccessViaEntitlements", "Is entitled to " + bgeVar + ": " + zContains2, null, 12);
        return Boolean.valueOf(zContains2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public Object u(long j, yk6 yk6Var) {
        u1j u1jVar;
        Object obj;
        long j2;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.e;
        if (yk6Var instanceof u1j) {
            u1jVar = (u1j) yk6Var;
            int i = u1jVar.k;
            if ((i & Level.ALL_INT) != 0) {
                u1jVar.k = i - Level.ALL_INT;
            } else {
                u1jVar = new u1j(this, yk6Var);
            }
        } else {
            u1jVar = new u1j(this, yk6Var);
        }
        Object obj2 = u1jVar.i;
        Object obj3 = vo6.COROUTINE_SUSPENDED;
        int i2 = u1jVar.k;
        if (i2 == 0) {
            hzg.W(obj2);
            tfj.h(((ofy) this.c).a(), "LoadUserUuidByRemoteId", "Missing UUID, fetching.", null, null, null, 28);
            z30 z30Var = (z30) concurrentHashMap.get(new Long(j));
            mb20 mb20Var = z30Var != null ? z30Var.a : null;
            if (mb20Var != null) {
                return mb20Var;
            }
            u1jVar.h = j;
            u1jVar.k = 1;
            Object objJ = j(j, u1jVar);
            if (objJ == obj3) {
                return obj3;
            }
            obj = objJ;
            j2 = j;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = u1jVar.h;
            hzg.W(obj2);
            z30 z30Var2 = (z30) obj2;
            obj = z30Var2 != null ? z30Var2.a : null;
        }
        mb20 mb20Var2 = (mb20) obj;
        if (mb20Var2 == null) {
            return null;
        }
        concurrentHashMap.put(new Long(j2), new z30(mb20Var2));
        return mb20Var2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object v(boolean z, yk6 yk6Var) {
        wte wteVar;
        if (yk6Var instanceof wte) {
            wteVar = (wte) yk6Var;
            int i = wteVar.k;
            if ((i & Level.ALL_INT) != 0) {
                wteVar.k = i - Level.ALL_INT;
            } else {
                wteVar = new wte(this, yk6Var);
            }
        } else {
            wteVar = new wte(this, yk6Var);
        }
        Object objB = wteVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wteVar.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objB);
            vte vteVar = (vte) this.d;
            wteVar.h = z;
            wteVar.k = 1;
            objB = vteVar.b(wteVar);
            if (objB != vo6Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(objB);
                return ((gct) objB).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = wteVar.h;
        hzg.W(objB);
        List list = (List) objB;
        byte b = 12;
        if (list != null) {
            if (z) {
                list = null;
            }
            if (list != null) {
                tfj.i((tfj) this.e, "GetRenewalOffersUseCase", "Got RenewalOffers from cache", null, 12);
                ect ectVar = gct.c;
                return list;
            }
        }
        yza yzaVar = (yza) this.c;
        hp2 hp2Var = new hp2((Object) this, continuation, (byte) 7);
        z1c z1cVar = new z1c(this, continuation, b);
        wteVar.h = z;
        wteVar.k = 2;
        Object objA = yzaVar.a(hp2Var, z1cVar, wteVar);
        return objA == vo6Var ? vo6Var : objA;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x013e A[LOOP:0: B:46:0x0138->B:48:0x013e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x0155  */
    /* JADX WARN: Code duplicated, block: B:53:0x015f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0173  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:66:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[LOOP:1: B:51:0x0159->B:67:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object w(s30 s30Var, yk6 yk6Var) {
        owe oweVar;
        s30 s30Var2;
        List list;
        ArrayList arrayList;
        int i;
        v1x v1xVar;
        ArrayList arrayList2;
        d1x d1xVar;
        if (yk6Var instanceof owe) {
            oweVar = (owe) yk6Var;
            int i2 = oweVar.n;
            if ((i2 & Level.ALL_INT) != 0) {
                oweVar.n = i2 - Level.ALL_INT;
            } else {
                oweVar = new owe(this, yk6Var);
            }
        } else {
            oweVar = new owe(this, yk6Var);
        }
        Object objD = oweVar.l;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i3 = oweVar.n;
        Object obj2 = null;
        if (i3 == 0) {
            hzg.W(objD);
            ov9 ov9Var = (ov9) this.b;
            oweVar.h = s30Var;
            oweVar.n = 1;
            objD = ov9Var.D(oweVar);
            if (objD != obj) {
            }
            return obj;
        }
        if (i3 == 1) {
            s30Var = oweVar.h;
            hzg.W(objD);
        } else {
            if (i3 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = oweVar.k;
            arrayList = oweVar.j;
            list = oweVar.i;
            s30Var2 = oweVar.h;
            hzg.W(objD);
        }
        v1xVar = (v1x) objD;
        List<k0x> list2 = list;
        arrayList2 = new ArrayList(jz4.q(10, list2));
        for (k0x k0xVar : list2) {
            arrayList2.add(new d1x(k0xVar.a, k0xVar.b, k0xVar.c));
        }
        if (s30Var2 != null) {
            for (Object obj3 : arrayList2) {
                if (((d1x) obj3).a == s30Var2.a) {
                    obj2 = obj3;
                    break;
                }
            }
            d1xVar = (d1x) obj2;
            if (d1xVar != null) {
                n6p n6pVar = d1xVar.c;
                o6p o6pVar = o6p.Monochrome;
                String str = n6pVar.a;
                str.getClass();
                o6pVar.getClass();
                n6p n6pVar2 = new n6p(str, o6pVar);
                long j = d1xVar.a;
                String str2 = d1xVar.b;
                str2.getClass();
                d1x d1xVar2 = new d1x(j, str2, n6pVar2);
                arrayList.add(new e1x(new n1x(d1xVar), v1xVar));
                arrayList.add(new e1x(new n1x(d1xVar2), v1xVar));
                return arrayList;
            }
        } else {
            arrayList.add(new e1x(n(arrayList2), v1xVar));
            if (i >= 5) {
                arrayList.add(new e1x(new p1x(arrayList2), v1xVar));
            }
        }
        return arrayList;
        n0x n0xVar = (n0x) objD;
        List list3 = n0xVar instanceof m0x ? ((m0x) n0xVar).a : y9a.b;
        if (((Boolean) ((l9y) this.e).a.a(iip.ParkPassportMockStampBookAssets, Boolean.FALSE, kzq.Apply)).booleanValue()) {
            ArrayList arrayListS = p9q.S(list3);
            ArrayList arrayList3 = new ArrayList();
            int i4 = 0;
            while (i4 < 8) {
                i4++;
                arrayList3.add(new e1x(n(CollectionsKt.F0(i4, a.d(arrayListS))), z0x.a));
            }
            arrayList3.add(new e1x(new p1x(arrayListS), z0x.a));
            ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(new e1x(((e1x) it.next()).a, null));
            }
            arrayList3.addAll(arrayList4);
            return arrayList3;
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : list3) {
            if (((k0x) obj4).e) {
                arrayList5.add(obj4);
            }
        }
        List listB0 = CollectionsKt.B0(arrayList5, new ms7((byte) 25));
        int size = listB0.size();
        ArrayList arrayList6 = new ArrayList();
        oweVar.h = s30Var;
        oweVar.i = listB0;
        oweVar.j = arrayList6;
        oweVar.k = size;
        oweVar.n = 2;
        Object objO = o(listB0, oweVar);
        if (objO != obj) {
            s30Var2 = s30Var;
            list = listB0;
            arrayList = arrayList6;
            objD = objO;
            i = size;
            v1xVar = (v1x) objD;
            List<k0x> list4 = list;
            arrayList2 = new ArrayList(jz4.q(10, list4));
            while (r1.hasNext()) {
                arrayList2.add(new d1x(k0xVar.a, k0xVar.b, k0xVar.c));
            }
            if (s30Var2 != null) {
                while (r9.hasNext()) {
                    if (((d1x) obj3).a == s30Var2.a) {
                        obj2 = obj3;
                        break;
                    }
                }
                d1xVar = (d1x) obj2;
                if (d1xVar != null) {
                    n6p n6pVar3 = d1xVar.c;
                    o6p o6pVar2 = o6p.Monochrome;
                    String str3 = n6pVar3.a;
                    str3.getClass();
                    o6pVar2.getClass();
                    n6p n6pVar4 = new n6p(str3, o6pVar2);
                    long j2 = d1xVar.a;
                    String str4 = d1xVar.b;
                    str4.getClass();
                    d1x d1xVar3 = new d1x(j2, str4, n6pVar4);
                    arrayList.add(new e1x(new n1x(d1xVar), v1xVar));
                    arrayList.add(new e1x(new n1x(d1xVar3), v1xVar));
                    return arrayList;
                }
            } else {
                arrayList.add(new e1x(n(arrayList2), v1xVar));
                if (i >= 5) {
                    arrayList.add(new e1x(new p1x(arrayList2), v1xVar));
                }
            }
            return arrayList;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:50:0x012d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object x(long j, vie vieVar, yk6 yk6Var) {
        mpe mpeVar;
        Object fctVar;
        vie vieVar2;
        skd skdVar;
        vie vieVar3;
        skd skdVar2;
        z67 z67Var;
        long j2;
        vie vieVar4;
        long j3 = j;
        if (yk6Var instanceof mpe) {
            mpeVar = (mpe) yk6Var;
            int i = mpeVar.o;
            if ((i & Level.ALL_INT) != 0) {
                mpeVar.o = i - Level.ALL_INT;
            } else {
                mpeVar = new mpe(this, yk6Var);
            }
        } else {
            mpeVar = new mpe(this, yk6Var);
        }
        Object objJ = mpeVar.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mpeVar.o;
        npe npeVar = npe.a;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(objJ);
                ect ectVar = gct.c;
                wu7 wu7Var = (wu7) this.b;
                vieVar2 = vieVar;
                mpeVar.i = vieVar2;
                mpeVar.j = this;
                mpeVar.h = j3;
                mpeVar.o = 1;
                b40 b40VarS = ((v78) ((jv7) wu7Var).d).s(j3, true);
                objJ = b40VarS != null ? b3j.J(b40VarS) : null;
                if (objJ != vo6Var) {
                    skdVar = this;
                }
                return vo6Var;
            }
            if (i2 == 1) {
                j3 = mpeVar.h;
                skd skdVar3 = mpeVar.j;
                vie vieVar5 = mpeVar.i;
                hzg.W(objJ);
                skdVar = skdVar3;
                vieVar2 = vieVar5;
            } else {
                if (i2 == 2) {
                    long j4 = mpeVar.h;
                    z67 z67Var2 = mpeVar.k;
                    skd skdVar4 = mpeVar.j;
                    vie vieVar6 = mpeVar.i;
                    hzg.W(objJ);
                    skdVar2 = skdVar4;
                    vieVar3 = vieVar6;
                    j2 = j4;
                    z67Var = z67Var2;
                    List list = (List) objJ;
                    io6 io6Var = (io6) skdVar2.d;
                    snc sncVar = new snc(skdVar2, list, vieVar3, continuation, (byte) 6);
                    mpeVar.i = vieVar3;
                    mpeVar.j = null;
                    mpeVar.k = null;
                    mpeVar.l = z67Var;
                    mpeVar.h = j2;
                    mpeVar.o = 3;
                    objJ = ln1.K0(io6Var, sncVar, mpeVar);
                    if (objJ != vo6Var) {
                        vieVar4 = vieVar3;
                    }
                    return vo6Var;
                }
                if (i2 != 3) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z67Var = mpeVar.l;
                vieVar4 = mpeVar.i;
                hzg.W(objJ);
            }
            z67 z67Var3 = z67Var;
            Pair pair = (Pair) objJ;
            List list2 = (List) pair.b;
            fctVar = new ope(z67.a(z67Var3, null, list2, CollectionsKt.t0(z67Var3.e, vieVar4), a.c(r0u.a(iaj.f0(y9a.b), null, null, list2, null, false, false, null, 503)), null, 171), ((Number) pair.c).intValue());
            ect ectVar2 = gct.c;
            if (gct.b(fctVar) == null) {
                return (ope) fctVar;
            }
            tfj.h(((ofy) this.e).a(), "GetFollowedMapForOutAndBackUseCase", "Problem generating tap anywhere out and back map", null, null, null, 28);
            return npeVar;
            z67 z67Var4 = (z67) objJ;
            if (z67Var4 == null) {
                return npeVar;
            }
            io6 io6Var2 = (io6) skdVar.d;
            hkd hkdVar = new hkd(skdVar, z67Var4, continuation, (byte) 17);
            mpeVar.i = vieVar2;
            mpeVar.j = skdVar;
            mpeVar.k = z67Var4;
            mpeVar.h = j3;
            mpeVar.o = 2;
            Object objK0 = ln1.K0(io6Var2, hkdVar, mpeVar);
            if (objK0 != vo6Var) {
                vieVar3 = vieVar2;
                skdVar2 = skdVar;
                long j5 = j3;
                z67Var = z67Var4;
                objJ = objK0;
                j2 = j5;
                List list3 = (List) objJ;
                io6 io6Var3 = (io6) skdVar2.d;
                snc sncVar2 = new snc(skdVar2, list3, vieVar3, continuation, (byte) 6);
                mpeVar.i = vieVar3;
                mpeVar.j = null;
                mpeVar.k = null;
                mpeVar.l = z67Var;
                mpeVar.h = j2;
                mpeVar.o = 3;
                objJ = ln1.K0(io6Var3, sncVar2, mpeVar);
                if (objJ != vo6Var) {
                    vieVar4 = vieVar3;
                    z67 z67Var5 = z67Var;
                    Pair pair2 = (Pair) objJ;
                    List list4 = (List) pair2.b;
                    fctVar = new ope(z67.a(z67Var5, null, list4, CollectionsKt.t0(z67Var5.e, vieVar4), a.c(r0u.a(iaj.f0(y9a.b), null, null, list4, null, false, false, null, 503)), null, 171), ((Number) pair2.c).intValue());
                    ect ectVar3 = gct.c;
                    if (gct.b(fctVar) == null) {
                        return (ope) fctVar;
                    }
                    tfj.h(((ofy) this.e).a(), "GetFollowedMapForOutAndBackUseCase", "Problem generating tap anywhere out and back map", null, null, null, 28);
                    return npeVar;
                }
            }
            return vo6Var;
        } catch (Throwable th) {
            ect ectVar4 = gct.c;
            fctVar = new fct(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object y(bef befVar, yk6 yk6Var) throws Exception {
        off offVar;
        Object fctVar;
        skd skdVar;
        if (yk6Var instanceof off) {
            offVar = (off) yk6Var;
            int i = offVar.k;
            if ((i & Level.ALL_INT) != 0) {
                offVar.k = i - Level.ALL_INT;
            } else {
                offVar = new off(this, yk6Var);
            }
        } else {
            offVar = new off(this, yk6Var);
        }
        Object objB = offVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = offVar.k;
        try {
            if (i2 == 0) {
                hzg.W(objB);
                ect ectVar = gct.c;
                kef kefVar = (kef) this.b;
                String str = befVar.d;
                ArrayList arrayList = befVar.b;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new Long(((aef) it.next()).a));
                }
                offVar.h = this;
                offVar.k = 1;
                objB = kefVar.b(str, arrayList2, offVar);
                if (objB == obj) {
                    return obj;
                }
                skdVar = this;
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                skdVar = offVar.h;
                hzg.W(objB);
            }
            Serializable serializableY = j62.Y((String) skdVar.c, (List) objB);
            hzg.W(serializableY);
            fctVar = (List) serializableY;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            return new qff((List) fctVar);
        }
        ofy ofyVar = (ofy) this.d;
        caz cazVar = (caz) this.e;
        ofyVar.f(cazVar);
        try {
            tfj.k(new laz(ofyVar, cazVar).d, cazVar.c, "error fetching guides landing content", thB, null, null, 24);
            ofyVar.c(cazVar);
            return pff.a;
        } catch (Exception e) {
            ofyVar.e(cazVar);
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object z(sji sjiVar, mr4 mr4Var, yk6 yk6Var) {
        p1j p1jVar;
        if (yk6Var instanceof p1j) {
            p1jVar = (p1j) yk6Var;
            int i = p1jVar.j;
            if ((i & Level.ALL_INT) != 0) {
                p1jVar.j = i - Level.ALL_INT;
            } else {
                p1jVar = new p1j(this, yk6Var);
            }
        } else {
            p1jVar = new p1j(this, yk6Var);
        }
        Object obj = p1jVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = p1jVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            p1jVar.j = 1;
            Object objH = h(sjiVar, mr4Var, p1jVar);
            return objH == obj2 ? obj2 : objH;
        }
        if (i2 == 1) {
            hzg.W(obj);
            return ((gct) obj).b;
        }
        k530.f("call to 'resume' before 'invoke' with coroutine");
        return null;
    }

    public skd(aga agaVar, yza yzaVar, vte vteVar, tfj tfjVar) {
        this.a = (byte) 6;
        agaVar.getClass();
        yzaVar.getClass();
        tfjVar.getClass();
        this.b = agaVar;
        this.c = yzaVar;
        this.d = vteVar;
        this.e = tfjVar;
    }

    public skd(kef kefVar, String str, ofy ofyVar) {
        this.a = HttpConstants.CR;
        this.b = kefVar;
        this.c = str;
        this.d = ofyVar;
        daz dazVar = eaz.V0;
        nfy[] nfyVarArr = {s2l.u};
        dazVar.getClass();
        this.e = new caz("GuidesLandingParksRepository", nfyVarArr);
    }

    public skd(g1s g1sVar, w7i w7iVar) {
        this.a = (byte) 1;
        t4x t4xVarA = i5w.a(2);
        gvb gvbVar = new gvb(g1sVar, (byte) 19);
        c6x c6xVar = g1sVar.b;
        this.b = oo3.U(gvbVar, w7iVar, t4xVarA, ((s2e) c6xVar.getValue()).b);
        oo3.U(new gvb(g1sVar, (byte) 20), w7iVar, i5w.a(2), ((s2e) c6xVar.getValue()).c);
        this.c = oo3.U(new gvb(g1sVar, (byte) 21), w7iVar, i5w.a(2), new zqi(((s2e) c6xVar.getValue()).d));
        this.d = oo3.U(new gvb(g1sVar, (byte) 22), w7iVar, i5w.a(2), new zqi(((s2e) c6xVar.getValue()).f));
        this.e = oo3.U(new gvb(g1sVar, (byte) 23), w7iVar, i5w.a(2), Integer.valueOf(doy.c(((s2e) c6xVar.getValue()).e)));
    }

    public skd() {
        this.a = (byte) 28;
        this.b = new ConcurrentLinkedQueue();
        this.c = new ConcurrentLinkedQueue();
        this.e = new Object();
    }

    public skd(j3h j3hVar, ofy ofyVar, io6 io6Var) {
        this.a = (byte) 26;
        ofyVar.getClass();
        io6Var.getClass();
        this.b = j3hVar;
        this.c = ofyVar;
        this.d = io6Var;
        this.e = al6.L(u8h.d, new r3j((byte) 3));
    }

    public skd(ov9 ov9Var, dte dteVar, ez6 ez6Var, ez6 ez6Var2) {
        this.a = (byte) 9;
        dteVar.getClass();
        this.b = ov9Var;
        this.c = dteVar;
        this.d = ez6Var;
        this.e = ez6Var2;
    }

    public skd(afj afjVar, ad2 ad2Var, hat hatVar, api apiVar) {
        this.a = (byte) 29;
        hatVar.getClass();
        this.b = afjVar;
        this.c = ad2Var;
        this.d = hatVar;
        this.e = apiVar;
    }

    public skd(yif yifVar, s0o s0oVar, r53 r53Var, qf4 qf4Var) {
        this.a = (byte) 18;
        yifVar.getClass();
        s0oVar.getClass();
        this.b = yifVar;
        this.c = s0oVar;
        this.d = r53Var;
        this.e = qf4Var;
    }

    public skd(zkg zkgVar, a9o a9oVar, qua quaVar, xs5 xs5Var, ov9 ov9Var, ka30 ka30Var, itp itpVar) {
        this.a = (byte) 27;
        zkgVar.getClass();
        a9oVar.getClass();
        quaVar.getClass();
        xs5Var.getClass();
        ka30Var.getClass();
        itpVar.getClass();
        this.b = new fej(xs5Var);
        this.c = new rej(ka30Var.a(da30.e), ((blg) zkgVar).b, ((d9o) a9oVar).m, ov9Var != null ? (ltp) ov9Var.g : null, ((ktp) itpVar).e);
        this.d = new m92();
        this.e = myh.a(f2i.PUBLICATION, new f32(quaVar, xs5Var, this, zkgVar, (byte) 14));
    }

    public skd(w7i w7iVar, io6 io6Var, FirebaseCrashlytics firebaseCrashlytics, String str) {
        this.a = (byte) 12;
        io6Var.getClass();
        this.b = w7iVar;
        this.c = io6Var;
        this.d = firebaseCrashlytics;
        this.e = str;
    }

    public skd(hm2 hm2Var, sfk sfkVar, cgn cgnVar, v1k v1kVar, j1k j1kVar, xi50 xi50Var) {
        this.a = (byte) 20;
        hm2Var.getClass();
        sfkVar.getClass();
        cgnVar.getClass();
        v1kVar.getClass();
        j1kVar.getClass();
        this.b = new o7i(this, (byte) 0);
        al5 al5Var = new al5();
        this.c = al5Var;
        this.d = new LinkedHashSet();
        this.e = new zyj(hm2Var, sfkVar, cgnVar, v1kVar, j1kVar, al5Var, new p7i(this), xi50Var);
    }

    public skd(bic bicVar, thc thcVar) {
        this.a = (byte) 2;
        bicVar.getClass();
        thcVar.getClass();
        this.b = bicVar;
        this.c = thcVar;
        this.d = new nv5();
        this.e = new pv5();
    }

    public skd(sqc sqcVar, zdk zdkVar, io6 io6Var) {
        this.a = (byte) 22;
        io6Var.getClass();
        this.b = sqcVar;
        this.c = zdkVar;
        this.d = io6Var;
    }

    public skd(tuc tucVar, dc8 dc8Var, io6 io6Var, ofy ofyVar) {
        this.a = (byte) 21;
        dc8Var.getClass();
        io6Var.getClass();
        ofyVar.getClass();
        this.b = tucVar;
        this.c = dc8Var;
        this.d = io6Var;
        this.e = ofyVar;
    }

    public skd(ti00 ti00Var, b5i b5iVar, io6 io6Var) {
        this.a = (byte) 11;
        ti00Var.getClass();
        b5iVar.getClass();
        io6Var.getClass();
        this.b = ti00Var;
        this.c = b5iVar;
        this.d = io6Var;
        this.e = oxe.GetTrailCanonicalMapFromTrailCanonicalId;
    }

    public skd(IAllTrailsService iAllTrailsService, ofy ofyVar, q0b q0bVar) {
        this.a = (byte) 23;
        ofyVar.getClass();
        this.b = iAllTrailsService;
        this.c = ofyVar;
        this.d = q0bVar;
        this.e = new ConcurrentHashMap();
    }

    public skd(Application application, s9 s9Var, hys hysVar) {
        this.a = (byte) 4;
        s9Var.getClass();
        this.b = application;
        this.c = s9Var;
        this.d = hysVar;
        this.e = new ConcurrentHashMap();
    }

    public skd(hz0 hz0Var, to6 to6Var, io6 io6Var) {
        this.a = (byte) 0;
        hz0Var.getClass();
        to6Var.getClass();
        io6Var.getClass();
        this.b = hz0Var;
        this.c = to6Var;
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.d = m4wVarC;
        this.e = oo3.r(m4wVarC);
        ln1.f0(to6Var, io6Var, null, new jn5((Object) this, (Continuation) null, (byte) 22), 2);
    }

    public skd(rt60 rt60Var, ofy ofyVar, io6 io6Var, anc ancVar) {
        this.a = (byte) 5;
        ofyVar.getClass();
        io6Var.getClass();
        this.b = rt60Var;
        this.c = ofyVar;
        this.d = io6Var;
        this.e = ancVar;
    }

    public skd(c0u c0uVar, wpq wpqVar, tfj tfjVar, io6 io6Var) {
        this.a = (byte) 7;
        wpqVar.getClass();
        tfjVar.getClass();
        io6Var.getClass();
        this.b = c0uVar;
        this.c = wpqVar;
        this.d = tfjVar;
        this.e = io6Var;
    }

    public skd(itj itjVar, azj azjVar, mlw mlwVar, io6 io6Var) {
        this.a = (byte) 10;
        itjVar.getClass();
        azjVar.getClass();
        mlwVar.getClass();
        io6Var.getClass();
        this.b = itjVar;
        this.c = azjVar;
        this.d = mlwVar;
        this.e = io6Var;
    }

    public skd(ov9 ov9Var, zfk zfkVar, s9 s9Var, l9y l9yVar) {
        this.a = (byte) 8;
        s9Var.getClass();
        this.b = ov9Var;
        this.c = zfkVar;
        this.d = s9Var;
        this.e = l9yVar;
    }

    public skd(wu7 wu7Var, u1b u1bVar, io6 io6Var, ofy ofyVar) {
        this.a = (byte) 3;
        wu7Var.getClass();
        u1bVar.getClass();
        io6Var.getClass();
        ofyVar.getClass();
        this.b = wu7Var;
        this.c = u1bVar;
        this.d = io6Var;
        this.e = ofyVar;
    }

    public skd(ofy ofyVar, bne bneVar, s9 s9Var, bte bteVar) {
        this.a = (byte) 14;
        ofyVar.getClass();
        bneVar.getClass();
        s9Var.getClass();
        bteVar.getClass();
        this.b = ofyVar;
        this.c = bneVar;
        this.d = s9Var;
        this.e = bteVar;
    }

    public skd(e6x e6xVar, l8i l8iVar, xdj xdjVar, w7i w7iVar) {
        byte b = 25;
        this.a = (byte) 25;
        e6xVar.getClass();
        l8iVar.getClass();
        xdjVar.getClass();
        this.b = xdjVar;
        t4x t4xVarA = i5w.a(2);
        p2d p2dVar = new p2d(e6xVar, (byte) 24);
        boolean z = ((ydj) e6xVar.getValue()).a == r4g.BASIC;
        y.a("LogLevelPickerFragment", "Is basic network option selected: " + z);
        this.c = oo3.U(p2dVar, w7iVar, t4xVarA, Boolean.valueOf(z));
        t4x t4xVarA2 = i5w.a(2);
        p2d p2dVar2 = new p2d(e6xVar, b);
        boolean z2 = ((ydj) e6xVar.getValue()).a == r4g.BODY;
        y.a("LogLevelPickerFragment", "Is detailed network option selected: " + z2);
        this.d = oo3.U(p2dVar2, w7iVar, t4xVarA2, Boolean.valueOf(z2));
        this.e = oo3.U(new p2d(e6xVar, (byte) 26), w7iVar, i5w.a(2), Boolean.valueOf(((ydj) e6xVar.getValue()).b));
    }

    public skd(Bitmap bitmap, String str) {
        this.a = (byte) 16;
        bitmap.getClass();
        y9a y9aVar = y9a.b;
        this.d = y9aVar;
        this.e = y9aVar;
        this.b = str;
        Image mapboxImage = ExtensionUtils.toMapboxImage(bitmap);
        mapboxImage.getClass();
        this.c = mapboxImage;
    }

    public skd(pxm pxmVar) {
        this.a = (byte) 15;
        this.b = new ouf();
        this.c = new ouf();
        this.e = new iyu((byte) 3);
    }

    public /* synthetic */ skd(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}

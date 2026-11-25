package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.os.Trace;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.CameraValidator$CameraIdListIncorrectException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l54 implements Runnable {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ n54 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Executor e;
    public final /* synthetic */ int f;
    public final /* synthetic */ tw3 g;
    public final /* synthetic */ long h;

    public /* synthetic */ l54(n54 n54Var, Context context, Executor executor, int i, tw3 tw3Var, long j) {
        this.c = n54Var;
        this.d = context;
        this.e = executor;
        this.f = i;
        this.g = tw3Var;
        this.h = j;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0161 A[Catch: all -> 0x020a, TryCatch #6 {all -> 0x020a, blocks: (B:5:0x0022, B:7:0x002a, B:9:0x0047, B:11:0x005e, B:13:0x0062, B:15:0x006c, B:17:0x0082, B:24:0x0094, B:25:0x00b9, B:27:0x00bf, B:28:0x00cf, B:30:0x0103, B:32:0x0109, B:33:0x010f, B:34:0x0111, B:37:0x0117, B:41:0x0121, B:42:0x0122, B:43:0x012e, B:54:0x0150, B:56:0x0161, B:57:0x0168, B:61:0x0176, B:62:0x01a9, B:63:0x01ab, B:66:0x01b1, B:68:0x01b5, B:69:0x01b7, B:72:0x01bd, B:76:0x01c4, B:77:0x01c5, B:79:0x01c9, B:80:0x01f3, B:82:0x01f7, B:83:0x01fc, B:88:0x0209, B:50:0x0136, B:51:0x0142, B:52:0x0143, B:53:0x014f, B:70:0x01b8, B:71:0x01bc, B:64:0x01ac, B:65:0x01b0), top: B:98:0x0022, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0171  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a9 A[Catch: all -> 0x020a, TryCatch #6 {all -> 0x020a, blocks: (B:5:0x0022, B:7:0x002a, B:9:0x0047, B:11:0x005e, B:13:0x0062, B:15:0x006c, B:17:0x0082, B:24:0x0094, B:25:0x00b9, B:27:0x00bf, B:28:0x00cf, B:30:0x0103, B:32:0x0109, B:33:0x010f, B:34:0x0111, B:37:0x0117, B:41:0x0121, B:42:0x0122, B:43:0x012e, B:54:0x0150, B:56:0x0161, B:57:0x0168, B:61:0x0176, B:62:0x01a9, B:63:0x01ab, B:66:0x01b1, B:68:0x01b5, B:69:0x01b7, B:72:0x01bd, B:76:0x01c4, B:77:0x01c5, B:79:0x01c9, B:80:0x01f3, B:82:0x01f7, B:83:0x01fc, B:88:0x0209, B:50:0x0136, B:51:0x0142, B:52:0x0143, B:53:0x014f, B:70:0x01b8, B:71:0x01bc, B:64:0x01ac, B:65:0x01b0), top: B:98:0x0022, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01b5 A[Catch: all -> 0x020a, TryCatch #6 {all -> 0x020a, blocks: (B:5:0x0022, B:7:0x002a, B:9:0x0047, B:11:0x005e, B:13:0x0062, B:15:0x006c, B:17:0x0082, B:24:0x0094, B:25:0x00b9, B:27:0x00bf, B:28:0x00cf, B:30:0x0103, B:32:0x0109, B:33:0x010f, B:34:0x0111, B:37:0x0117, B:41:0x0121, B:42:0x0122, B:43:0x012e, B:54:0x0150, B:56:0x0161, B:57:0x0168, B:61:0x0176, B:62:0x01a9, B:63:0x01ab, B:66:0x01b1, B:68:0x01b5, B:69:0x01b7, B:72:0x01bd, B:76:0x01c4, B:77:0x01c5, B:79:0x01c9, B:80:0x01f3, B:82:0x01f7, B:83:0x01fc, B:88:0x0209, B:50:0x0136, B:51:0x0142, B:52:0x0143, B:53:0x014f, B:70:0x01b8, B:71:0x01bc, B:64:0x01ac, B:65:0x01b0), top: B:98:0x0022, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01c5 A[Catch: all -> 0x020a, TryCatch #6 {all -> 0x020a, blocks: (B:5:0x0022, B:7:0x002a, B:9:0x0047, B:11:0x005e, B:13:0x0062, B:15:0x006c, B:17:0x0082, B:24:0x0094, B:25:0x00b9, B:27:0x00bf, B:28:0x00cf, B:30:0x0103, B:32:0x0109, B:33:0x010f, B:34:0x0111, B:37:0x0117, B:41:0x0121, B:42:0x0122, B:43:0x012e, B:54:0x0150, B:56:0x0161, B:57:0x0168, B:61:0x0176, B:62:0x01a9, B:63:0x01ab, B:66:0x01b1, B:68:0x01b5, B:69:0x01b7, B:72:0x01bd, B:76:0x01c4, B:77:0x01c5, B:79:0x01c9, B:80:0x01f3, B:82:0x01f7, B:83:0x01fc, B:88:0x0209, B:50:0x0136, B:51:0x0142, B:52:0x0143, B:53:0x014f, B:70:0x01b8, B:71:0x01bc, B:64:0x01ac, B:65:0x01b0), top: B:98:0x0022, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01c9 A[Catch: all -> 0x020a, TryCatch #6 {all -> 0x020a, blocks: (B:5:0x0022, B:7:0x002a, B:9:0x0047, B:11:0x005e, B:13:0x0062, B:15:0x006c, B:17:0x0082, B:24:0x0094, B:25:0x00b9, B:27:0x00bf, B:28:0x00cf, B:30:0x0103, B:32:0x0109, B:33:0x010f, B:34:0x0111, B:37:0x0117, B:41:0x0121, B:42:0x0122, B:43:0x012e, B:54:0x0150, B:56:0x0161, B:57:0x0168, B:61:0x0176, B:62:0x01a9, B:63:0x01ab, B:66:0x01b1, B:68:0x01b5, B:69:0x01b7, B:72:0x01bd, B:76:0x01c4, B:77:0x01c5, B:79:0x01c9, B:80:0x01f3, B:82:0x01f7, B:83:0x01fc, B:88:0x0209, B:50:0x0136, B:51:0x0142, B:52:0x0143, B:53:0x014f, B:70:0x01b8, B:71:0x01bc, B:64:0x01ac, B:65:0x01b0), top: B:98:0x0022, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01f3 A[Catch: all -> 0x020a, TryCatch #6 {all -> 0x020a, blocks: (B:5:0x0022, B:7:0x002a, B:9:0x0047, B:11:0x005e, B:13:0x0062, B:15:0x006c, B:17:0x0082, B:24:0x0094, B:25:0x00b9, B:27:0x00bf, B:28:0x00cf, B:30:0x0103, B:32:0x0109, B:33:0x010f, B:34:0x0111, B:37:0x0117, B:41:0x0121, B:42:0x0122, B:43:0x012e, B:54:0x0150, B:56:0x0161, B:57:0x0168, B:61:0x0176, B:62:0x01a9, B:63:0x01ab, B:66:0x01b1, B:68:0x01b5, B:69:0x01b7, B:72:0x01bd, B:76:0x01c4, B:77:0x01c5, B:79:0x01c9, B:80:0x01f3, B:82:0x01f7, B:83:0x01fc, B:88:0x0209, B:50:0x0136, B:51:0x0142, B:52:0x0143, B:53:0x014f, B:70:0x01b8, B:71:0x01bc, B:64:0x01ac, B:65:0x01b0), top: B:98:0x0022, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01f7 A[Catch: all -> 0x020a, TryCatch #6 {all -> 0x020a, blocks: (B:5:0x0022, B:7:0x002a, B:9:0x0047, B:11:0x005e, B:13:0x0062, B:15:0x006c, B:17:0x0082, B:24:0x0094, B:25:0x00b9, B:27:0x00bf, B:28:0x00cf, B:30:0x0103, B:32:0x0109, B:33:0x010f, B:34:0x0111, B:37:0x0117, B:41:0x0121, B:42:0x0122, B:43:0x012e, B:54:0x0150, B:56:0x0161, B:57:0x0168, B:61:0x0176, B:62:0x01a9, B:63:0x01ab, B:66:0x01b1, B:68:0x01b5, B:69:0x01b7, B:72:0x01bd, B:76:0x01c4, B:77:0x01c5, B:79:0x01c9, B:80:0x01f3, B:82:0x01f7, B:83:0x01fc, B:88:0x0209, B:50:0x0136, B:51:0x0142, B:52:0x0143, B:53:0x014f, B:70:0x01b8, B:71:0x01bc, B:64:0x01ac, B:65:0x01b0), top: B:98:0x0022, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01fc A[Catch: all -> 0x020a, TRY_LEAVE, TryCatch #6 {all -> 0x020a, blocks: (B:5:0x0022, B:7:0x002a, B:9:0x0047, B:11:0x005e, B:13:0x0062, B:15:0x006c, B:17:0x0082, B:24:0x0094, B:25:0x00b9, B:27:0x00bf, B:28:0x00cf, B:30:0x0103, B:32:0x0109, B:33:0x010f, B:34:0x0111, B:37:0x0117, B:41:0x0121, B:42:0x0122, B:43:0x012e, B:54:0x0150, B:56:0x0161, B:57:0x0168, B:61:0x0176, B:62:0x01a9, B:63:0x01ab, B:66:0x01b1, B:68:0x01b5, B:69:0x01b7, B:72:0x01bd, B:76:0x01c4, B:77:0x01c5, B:79:0x01c9, B:80:0x01f3, B:82:0x01f7, B:83:0x01fc, B:88:0x0209, B:50:0x0136, B:51:0x0142, B:52:0x0143, B:53:0x014f, B:70:0x01b8, B:71:0x01bc, B:64:0x01ac, B:65:0x01b0), top: B:98:0x0022, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x01ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x01c9, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        m44 m44Var;
        edt edtVarB;
        switch (this.b) {
            case 0:
                n54 n54Var = this.c;
                Executor executor = this.e;
                executor.execute(new l54(n54Var, this.d, executor, this.f + 1, this.g, this.h));
                return;
            default:
                n54 n54Var2 = this.c;
                Context context = this.d;
                Executor executor2 = this.e;
                int i = this.f;
                tw3 tw3Var = this.g;
                long j = this.h;
                Trace.beginSection(u9z.f("CX:initAndRetryRecursively"));
                Context contextZ = cb60.z(context);
                try {
                    try {
                        if (n54Var2.c.j() == null) {
                            throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                        }
                        ar2 ar2Var = new ar2(n54Var2.d, n54Var2.e);
                        t44 t44VarI = n54Var2.c.i();
                        long jK = n54Var2.c.k();
                        if (n54Var2.c.n() == null) {
                            throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                        }
                        h04 h04Var = new h04(contextZ);
                        n54Var2.i = h04Var;
                        zxm zxmVar = new zxm(h04Var);
                        n54Var2.j = zxmVar;
                        try {
                            n54Var2.g = new oy3(contextZ, ar2Var, t44VarI, jK, n54Var2.c, zxmVar);
                            if (n54Var2.c.l() == null) {
                                throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                            }
                            oy3 oy3Var = n54Var2.g;
                            b04 b04VarA = zz3.a(contextZ, oy3Var.e, oy3Var.a());
                            n54Var2.h = b04VarA;
                            n54Var2.j.d = b04VarA;
                            if (executor2 instanceof w24) {
                                ((w24) executor2).a(n54Var2.g);
                            }
                            n54Var2.a.d(n54Var2.g);
                            ly3 ly3Var = n54Var2.g.b;
                            ly3Var.getClass();
                            n54Var2.k = new n640(n54Var2.a, ly3Var, n54Var2.i, n54Var2.j);
                            Iterator it = n54Var2.a.c().iterator();
                            while (it.hasNext()) {
                                ((k34) it.next()).g().d(n54Var2.k);
                            }
                            n54Var2.n.j(n54Var2.g, n54Var2.a);
                            l44 l44Var = n54Var2.n;
                            b04 b04Var = n54Var2.h;
                            l44Var.getClass();
                            b04Var.getClass();
                            ((CopyOnWriteArrayList) l44Var.h).add(b04Var);
                            l44 l44Var2 = n54Var2.n;
                            ly3 ly3Var2 = n54Var2.g.b;
                            l44Var2.getClass();
                            ly3Var2.getClass();
                            ((CopyOnWriteArrayList) l44Var2.h).add(ly3Var2);
                            j54.a(contextZ, n54Var2.a, t44VarI);
                            if (i > 1 && u9z.d()) {
                                u9z.e(-1, "CX:CameraProvider-RetryStatus");
                            }
                            synchronized (n54Var2.b) {
                                n54Var2.o = m54.INITIALIZED;
                                break;
                            }
                            tw3Var.a(null);
                            Trace.endSection();
                            return;
                        } catch (InitializationException e) {
                            e = e;
                            contextZ = contextZ;
                            m44Var = new m44(j, e);
                            edtVarB = n54Var2.l.b(m44Var);
                            if (u9z.d()) {
                                u9z.e(m44Var.a, "CX:CameraProvider-RetryStatus");
                            }
                            n54Var2.n.i();
                            if (edtVarB.b || i >= Integer.MAX_VALUE) {
                                synchronized (n54Var2.b) {
                                    n54Var2.o = m54.INITIALIZING_ERROR;
                                    break;
                                }
                                if (edtVarB.c) {
                                    synchronized (n54Var2.b) {
                                        n54Var2.o = m54.INITIALIZED;
                                        break;
                                    }
                                    tw3Var.a(null);
                                } else if (e instanceof CameraValidator$CameraIdListIncorrectException) {
                                    String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator$CameraIdListIncorrectException) e).b;
                                    chj.G("CameraX", str, e);
                                    tw3Var.b(new InitializationException(new CameraUnavailableException(str)));
                                } else if (e instanceof InitializationException) {
                                    tw3Var.b(e);
                                } else {
                                    tw3Var.b(new InitializationException(e));
                                }
                            } else {
                                chj.d0("CameraX", "Retry init. Start time " + j + " current time " + SystemClock.elapsedRealtime(), e);
                                n54Var2.e.postDelayed(new l54(n54Var2, executor2, j, i, contextZ, tw3Var), "retry_token", (long) edtVarB.a);
                            }
                        } catch (CameraValidator$CameraIdListIncorrectException e2) {
                            e = e2;
                            contextZ = contextZ;
                            m44Var = new m44(j, e);
                            edtVarB = n54Var2.l.b(m44Var);
                            if (u9z.d()) {
                                u9z.e(m44Var.a, "CX:CameraProvider-RetryStatus");
                            }
                            n54Var2.n.i();
                            if (edtVarB.b) {
                                synchronized (n54Var2.b) {
                                    n54Var2.o = m54.INITIALIZING_ERROR;
                                    if (edtVarB.c) {
                                        synchronized (n54Var2.b) {
                                            n54Var2.o = m54.INITIALIZED;
                                            tw3Var.a(null);
                                        }
                                    } else if (e instanceof CameraValidator$CameraIdListIncorrectException) {
                                        String str2 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator$CameraIdListIncorrectException) e).b;
                                        chj.G("CameraX", str2, e);
                                        tw3Var.b(new InitializationException(new CameraUnavailableException(str2)));
                                    } else if (e instanceof InitializationException) {
                                        tw3Var.b(e);
                                    } else {
                                        tw3Var.b(new InitializationException(e));
                                    }
                                }
                            } else {
                                synchronized (n54Var2.b) {
                                    n54Var2.o = m54.INITIALIZING_ERROR;
                                    if (edtVarB.c) {
                                        synchronized (n54Var2.b) {
                                            n54Var2.o = m54.INITIALIZED;
                                            tw3Var.a(null);
                                        }
                                    } else if (e instanceof CameraValidator$CameraIdListIncorrectException) {
                                        String str3 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator$CameraIdListIncorrectException) e).b;
                                        chj.G("CameraX", str3, e);
                                        tw3Var.b(new InitializationException(new CameraUnavailableException(str3)));
                                    } else if (e instanceof InitializationException) {
                                        tw3Var.b(e);
                                    } else {
                                        tw3Var.b(new InitializationException(e));
                                    }
                                }
                            }
                        } catch (RuntimeException e3) {
                            e = e3;
                            contextZ = contextZ;
                            m44Var = new m44(j, e);
                            edtVarB = n54Var2.l.b(m44Var);
                            if (u9z.d()) {
                                u9z.e(m44Var.a, "CX:CameraProvider-RetryStatus");
                            }
                            n54Var2.n.i();
                            if (edtVarB.b) {
                                synchronized (n54Var2.b) {
                                    n54Var2.o = m54.INITIALIZING_ERROR;
                                    if (edtVarB.c) {
                                        synchronized (n54Var2.b) {
                                            n54Var2.o = m54.INITIALIZED;
                                            tw3Var.a(null);
                                        }
                                    } else if (e instanceof CameraValidator$CameraIdListIncorrectException) {
                                        String str4 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator$CameraIdListIncorrectException) e).b;
                                        chj.G("CameraX", str4, e);
                                        tw3Var.b(new InitializationException(new CameraUnavailableException(str4)));
                                    } else if (e instanceof InitializationException) {
                                        tw3Var.b(e);
                                    } else {
                                        tw3Var.b(new InitializationException(e));
                                    }
                                }
                            } else {
                                synchronized (n54Var2.b) {
                                    n54Var2.o = m54.INITIALIZING_ERROR;
                                    if (edtVarB.c) {
                                        synchronized (n54Var2.b) {
                                            n54Var2.o = m54.INITIALIZED;
                                            tw3Var.a(null);
                                        }
                                    } else if (e instanceof CameraValidator$CameraIdListIncorrectException) {
                                        String str5 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator$CameraIdListIncorrectException) e).b;
                                        chj.G("CameraX", str5, e);
                                        tw3Var.b(new InitializationException(new CameraUnavailableException(str5)));
                                    } else if (e instanceof InitializationException) {
                                        tw3Var.b(e);
                                    } else {
                                        tw3Var.b(new InitializationException(e));
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } catch (InitializationException e4) {
                    e = e4;
                } catch (CameraValidator$CameraIdListIncorrectException e5) {
                    e = e5;
                } catch (RuntimeException e6) {
                    e = e6;
                }
                break;
        }
    }

    public /* synthetic */ l54(n54 n54Var, Executor executor, long j, int i, Context context, tw3 tw3Var) {
        this.c = n54Var;
        this.e = executor;
        this.h = j;
        this.f = i;
        this.d = context;
        this.g = tw3Var;
    }
}

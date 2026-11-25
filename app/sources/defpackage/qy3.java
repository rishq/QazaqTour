package defpackage;

import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qy3 implements uw3 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bz3 c;

    public /* synthetic */ qy3(bz3 bz3Var, byte b) {
        this.b = b;
        this.c = bz3Var;
    }

    @Override // defpackage.uw3
    public Object u(final tw3 tw3Var) {
        byte b = this.b;
        char c = 1;
        final byte b2 = 0;
        final bz3 bz3Var = this.c;
        switch (b) {
            case 0:
                try {
                    ArrayList arrayList = new ArrayList(bz3Var.b.p().b().c);
                    arrayList.add((r24) bz3Var.D.h);
                    arrayList.add(new uy3(bz3Var, tw3Var));
                    bz3Var.c.a.F(bz3Var.k.a, bz3Var.d, c0f.r(arrayList));
                    return "configAndCloseTask";
                } catch (CameraAccessExceptionCompat | RuntimeException e) {
                    bz3Var.u("Unable to open camera for configAndClose: " + e.getMessage(), e);
                    tw3Var.b(e);
                    return "configAndCloseTask";
                }
            case 1:
            default:
                bz3Var.d.execute(new Runnable() { // from class: ry3
                    @Override // java.lang.Runnable
                    public final void run() {
                        ko40 ko40Var;
                        boolean z = false;
                        switch (b2) {
                            case 0:
                                bz3 bz3Var2 = bz3Var;
                                tw3 tw3Var2 = tw3Var;
                                lpi lpiVarG = bz3Var2.p;
                                if (lpiVarG == null) {
                                    if (bz3Var2.f != xy3.RELEASED) {
                                        lpiVarG = dl5.G(new qy3(bz3Var2, (byte) 2));
                                        bz3Var2.p = lpiVarG;
                                    } else {
                                        lpiVarG = dfg.d;
                                        bz3Var2.p = lpiVarG;
                                    }
                                }
                                switch (bz3Var2.f.ordinal()) {
                                    case 1:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                        if (bz3Var2.j.a() || ((ko40Var = (ko40) bz3Var2.M.c) != null && !((AtomicBoolean) ko40Var.d).get())) {
                                            z = true;
                                        }
                                        bz3Var2.M.e();
                                        bz3Var2.E(xy3.RELEASING);
                                        if (z) {
                                            oo3.D(null, bz3Var2.r.isEmpty());
                                            bz3Var2.s();
                                        }
                                        break;
                                    case 2:
                                    case 3:
                                    case 4:
                                        oo3.D(null, bz3Var2.l == null);
                                        bz3Var2.E(xy3.RELEASING);
                                        oo3.D(null, bz3Var2.r.isEmpty());
                                        bz3Var2.s();
                                        break;
                                    case 9:
                                    case 10:
                                        bz3Var2.E(xy3.RELEASING);
                                        bz3Var2.r();
                                        break;
                                    default:
                                        bz3Var2.u("release() ignored due to being in state: " + bz3Var2.f, null);
                                        break;
                                }
                                k4q.V(lpiVarG, tw3Var2);
                                break;
                            default:
                                bz3 bz3Var3 = bz3Var;
                                tw3 tw3Var3 = tw3Var;
                                k3l k3lVar = bz3Var3.C;
                                tw3Var3.a(Boolean.valueOf(k3lVar != null ? bz3Var3.b.v(bz3.x(k3lVar)) : false));
                                break;
                        }
                    }
                });
                return "Release[request=" + bz3Var.o.getAndIncrement() + "]";
            case 2:
                oo3.D("Camera can only be released once, so release completer should be null on creation.", bz3Var.q == null);
                bz3Var.q = tw3Var;
                return "Release[camera=" + bz3Var + "]";
            case 3:
                try {
                    dmv dmvVar = bz3Var.d;
                    final char c2 = c == true ? 1 : 0;
                    dmvVar.execute(new Runnable() { // from class: ry3
                        @Override // java.lang.Runnable
                        public final void run() {
                            ko40 ko40Var;
                            boolean z = false;
                            switch (c2) {
                                case 0:
                                    bz3 bz3Var2 = bz3Var;
                                    tw3 tw3Var2 = tw3Var;
                                    lpi lpiVarG = bz3Var2.p;
                                    if (lpiVarG == null) {
                                        if (bz3Var2.f != xy3.RELEASED) {
                                            lpiVarG = dl5.G(new qy3(bz3Var2, (byte) 2));
                                            bz3Var2.p = lpiVarG;
                                        } else {
                                            lpiVarG = dfg.d;
                                            bz3Var2.p = lpiVarG;
                                        }
                                    }
                                    switch (bz3Var2.f.ordinal()) {
                                        case 1:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                            if (bz3Var2.j.a() || ((ko40Var = (ko40) bz3Var2.M.c) != null && !((AtomicBoolean) ko40Var.d).get())) {
                                                z = true;
                                            }
                                            bz3Var2.M.e();
                                            bz3Var2.E(xy3.RELEASING);
                                            if (z) {
                                                oo3.D(null, bz3Var2.r.isEmpty());
                                                bz3Var2.s();
                                            }
                                            break;
                                        case 2:
                                        case 3:
                                        case 4:
                                            oo3.D(null, bz3Var2.l == null);
                                            bz3Var2.E(xy3.RELEASING);
                                            oo3.D(null, bz3Var2.r.isEmpty());
                                            bz3Var2.s();
                                            break;
                                        case 9:
                                        case 10:
                                            bz3Var2.E(xy3.RELEASING);
                                            bz3Var2.r();
                                            break;
                                        default:
                                            bz3Var2.u("release() ignored due to being in state: " + bz3Var2.f, null);
                                            break;
                                    }
                                    k4q.V(lpiVarG, tw3Var2);
                                    break;
                                default:
                                    bz3 bz3Var3 = bz3Var;
                                    tw3 tw3Var3 = tw3Var;
                                    k3l k3lVar = bz3Var3.C;
                                    tw3Var3.a(Boolean.valueOf(k3lVar != null ? bz3Var3.b.v(bz3.x(k3lVar)) : false));
                                    break;
                            }
                        }
                    });
                    return "isMeteringRepeatingAttached";
                } catch (RejectedExecutionException unused) {
                    tw3Var.b(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
                    return "isMeteringRepeatingAttached";
                }
        }
    }
}
